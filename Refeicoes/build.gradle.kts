// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// Utiliza as configs no gradle.properties
subprojects {
    afterEvaluate {
        val devUrl = project.findProperty("DEV_API_BASE_URL") ?: ""
        val prodUrl = project.findProperty("PROD_API_BASE_URL") ?: ""
        println("DEV_API_BASE_URL: $devUrl")
        println("PROD_API_BASE_URL: $prodUrl")
    }
}
