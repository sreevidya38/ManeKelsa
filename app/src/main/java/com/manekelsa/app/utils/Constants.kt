package com.manekelsa.app.utils

object Constants {

    const val PREF_NAME = "ManeKelsa"
    const val KEY_USER_TYPE = "user_type"
    const val KEY_USER_ID = "user_id"

    const val USER_TYPE_WORKER = "worker"
    const val USER_TYPE_EMPLOYER = "employer"

    val SKILLS = listOf(
        "ಶುಚಿಗೊಳಿಸುವಿಕೆ",   // Cleaning
        "ತೋಟಗಾರಿಕೆ",       // Gardening
        "ಅಡುಗೆ",           // Cooking
        "ಕಾವಲು",           // Security / Guarding
        "ನಿರ್ಮಾಣ ಕಾರ್ಮಿಕ", // Construction worker
        "ಚಾಲಕ",           // Driver
        "ಮನೆ ಕೆಲಸ",        // House work
        "ಪ್ಲಂಬಿಂಗ್",       // Plumbing
        "ವಿದ್ಯುತ್ ಕೆಲಸ"    // Electrical work
    )
}