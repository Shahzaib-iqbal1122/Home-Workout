package com.example.homeworkout.AllAds.InterstitialAds

import android.app.Activity
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object AdManager {

    // 🔹 Dummy/Test IDs (replace with real ones later)
    private const val TEST_INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712"

    // 🔹 Define your screen-wise ad unit IDs here
    private val adUnitMap = mapOf(
        "Splash" to TEST_INTERSTITIAL_ID,
        "Home" to TEST_INTERSTITIAL_ID,
        "MenWorkout" to TEST_INTERSTITIAL_ID,
        "WomenWorkout" to TEST_INTERSTITIAL_ID,
        "Result" to TEST_INTERSTITIAL_ID,
        "Settings" to TEST_INTERSTITIAL_ID
    )

    // 🔹 Store currently loaded ad
    private var interstitialAd: InterstitialAd? = null

    fun getAdUnitId(screenName: String): String {
        return adUnitMap[screenName] ?: TEST_INTERSTITIAL_ID
    }

    // ✅ Load ad manually — call this before showing (e.g. screen open hone par)
    fun loadAd(context: Context, screenName: String) {
        val adUnitId = getAdUnitId(screenName)
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            context,
            adUnitId,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                }
            }
        )
    }

    // ✅ Show ad anywhere (non-composable)
    fun showAd(activity: Activity) {
        interstitialAd?.let { ad ->
            ad.show(activity)
            interstitialAd = null
        }
    }



    /**
     * 🔹 Composable helper to show interstitial ad instantly when screen loads
     */
    @Composable
    fun ShowInterstitialAd(
        context: Context,
        activity: Activity,
        screenName: String
    ) {
        val adUnitId = getAdUnitId(screenName)
        val interstitialAd: InterstitialAd? = LoadInterstitialAd(context, adUnitId)

        // 👇 Show ad as soon as it's ready
        LaunchedEffect(interstitialAd) {
            interstitialAd?.show(activity)
        }
    }
}


