package com.vintagelp.music

import android.graphics.Bitmap
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSession
import android.media.session.PlaybackState
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Base64
import org.json.JSONObject
import java.io.ByteArrayOutputStream

/** Reads the currently active media session after the user grants notification-listener access. */
class MusicNotificationListener : NotificationListenerService() {
    override fun onListenerConnected() {
        super.onListenerConnected()
        refreshFromNotifications()
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        refreshFromNotification(sbn)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        refreshFromNotifications()
    }

    private fun refreshFromNotifications() {
        try {
            activeNotifications?.forEach { refreshFromNotification(it) }
        } catch (_: Exception) { }
    }

    private fun refreshFromNotification(sbn: StatusBarNotification) {
        try {
            val token = sbn.notification.extras.getParcelable<MediaSession.Token>("android.mediaSession") ?: return
            val controller = MediaController(this, token)
            publish(controller)
        } catch (_: Exception) { }
    }

    private fun publish(controller: MediaController) {
        val metadata = controller.metadata
        val state = controller.playbackState?.state ?: PlaybackState.STATE_NONE
        val title = metadata?.getString(MediaMetadata.METADATA_KEY_TITLE).orEmpty()
        val artist = metadata?.getString(MediaMetadata.METADATA_KEY_ARTIST)
            ?: metadata?.getString(MediaMetadata.METADATA_KEY_ALBUM_ARTIST).orEmpty()
        val album = metadata?.getString(MediaMetadata.METADATA_KEY_ALBUM).orEmpty()
        val art = metadata?.getBitmap(MediaMetadata.METADATA_KEY_ART)
            ?: metadata?.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART)
        val json = JSONObject().apply {
            put("title", title)
            put("artist", artist)
            put("album", album)
            put("playing", state == PlaybackState.STATE_PLAYING || state == PlaybackState.STATE_BUFFERING)
            put("duration", metadata?.getLong(MediaMetadata.METADATA_KEY_DURATION) ?: 0L)
            put("artwork", art?.let { bitmapToDataUri(it) } ?: "")
            put("source", controller.packageName)
        }.toString()
        latestTrackJson = json
    }

    private fun bitmapToDataUri(bitmap: Bitmap): String {
        val scaled = if (bitmap.width > 640 || bitmap.height > 640) {
            val ratio = minOf(640f / bitmap.width, 640f / bitmap.height)
            Bitmap.createScaledBitmap(bitmap, (bitmap.width * ratio).toInt(), (bitmap.height * ratio).toInt(), true)
        } else bitmap
        val output = ByteArrayOutputStream()
        scaled.compress(Bitmap.CompressFormat.JPEG, 82, output)
        return "data:image/jpeg;base64," + Base64.encodeToString(output.toByteArray(), Base64.NO_WRAP)
    }

    companion object {
        @Volatile var latestTrackJson: String = JSONObject().put("title", "유튜브 뮤직 재생을 기다리는 중")
            .put("artist", "알림 접근 권한을 허용해 주세요")
            .put("album", "").put("playing", false).put("duration", 0).put("artwork", "").toString()
    }
}
