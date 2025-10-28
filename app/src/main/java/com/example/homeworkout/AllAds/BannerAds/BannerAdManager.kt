package com.example.homeworkout.AllAds.BannerAds

object BannerAdManager {
    // 🔹 Test AdMob Banner ID
    private const val TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111"

    // 🔹 Screen-wise Banner IDs (replace with your real ones later)
    private val bannerAdMap = mapOf(
        "WomenWorkout" to TEST_BANNER_ID,
        "MenWorkout" to TEST_BANNER_ID,
        "Home" to TEST_BANNER_ID,
        "Result" to TEST_BANNER_ID,
        "Settings" to TEST_BANNER_ID
    )

    fun getBannerAdUnit(screenName: String): String {
        return bannerAdMap[screenName] ?: TEST_BANNER_ID
    }
}
