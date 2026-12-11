package ac.amalfi.cloudsound

import ac.mdiq.podcini.shared.PROVIDER_API_VERSION
import ac.mdiq.podcini.shared.ProviderAttrs
import ac.mdiq.podcini.sources.IFeedSearchProvider
import ac.mdiq.podcini.sources.IMediaSearchProvider
import ac.mdiq.podcini.sources.IPodciniGateway
import ac.mdiq.podcini.sources.Provider
import ac.roma.npeconnector.FeedSearcher
import ac.roma.npeconnector.FeedType
import ac.roma.npeconnector.MediaSearcher
import ac.roma.npeconnector.gatewayInit
import android.app.Service
import android.content.Intent
import android.os.IBinder

class GatewayService : Service() {
    private val providerBinder = CloudSoundProvider()
    private val searchProviderBinder = FeedSearcher("CloudSound", 1)
    private val mediaSearcherBinder = MediaSearcher("CloudSound", 1)
    private val gatewayBinder = object : IPodciniGateway.Stub() {
        override fun getAttributes(): ProviderAttrs {
            return ProviderAttrs(
                name = "CloudSound",
                apiVersion = PROVIDER_API_VERSION,
                feedType = FeedType.SoundCloud.name,
                hasVideo = false,
                hasMultiQualities = true,
                hasSeparateAVs = false,
                hasViewCount = true,
                hasLikeCount = true,
                hasTranscripts = false
            )
        }

        override fun getSearchProvider(): IFeedSearchProvider {
            return searchProviderBinder
        }

        override fun getMediaSearcher(): IMediaSearchProvider {
            return mediaSearcherBinder
        }

        override fun getProvider(): Provider {
            return providerBinder
        }
    }

    override fun onCreate() {
        gatewayInit()
    }

    override fun onBind(intent: Intent): IBinder? {
        return gatewayBinder
    }
}
