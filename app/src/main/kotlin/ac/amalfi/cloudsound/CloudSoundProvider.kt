package ac.amalfi.cloudsound

import ac.mdiq.podcini.shared.HTTPAttribs
import ac.roma.npeconnector.BaseProvider
import android.util.Log
import io.ktor.http.Url

class CloudSoundProvider : BaseProvider(1) {
    override val hasVideo: Boolean = false
    override val isAudio: Boolean = true

    override fun httpAtribsFor(url: String): HTTPAttribs {
        return HTTPAttribs("", "", "")
    }

    override fun canHandleUrl(url_: String): Int {
        //        Log.d("canHandleUrl", "url: $url_")
        return if (url_.contains("soundcloud.com")) 1 else -1
    }

    override fun isChannel(url: String): Boolean {
        try {
            //            Log.d(TAG, "isChannel url: $url ${Url(url).encodedPath}")
            return !Url(url).encodedPath.contains("/sets/")
        } catch (e: Exception) {
            Log.e(TAG, "isChannel urlInit is not valid $url")
            return false
        }
    }

    override fun isPlaylist(url: String): Boolean {
        try {
            return Url(url).encodedPath.contains("/sets/")
        } catch (e: Exception) {
            Log.e(TAG, "isPTPlaylist urlInit is not valid $url")
            return false
        }
    }

    companion object {
        private const val TAG = "CloudSoundProvider"
    }
}
