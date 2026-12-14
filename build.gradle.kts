buildscript {
    dependencies {
        constraints {
            classpath("com.google.guava:guava:${libs.versions.guava.get()}")
            classpath("org.bouncycastle:bcprov-jdk18on:${libs.versions.bouncycastle.get()}")
            classpath("org.bouncycastle:bcpkix-jdk18on:${libs.versions.bouncycastle.get()}")
            classpath("org.bouncycastle:bcutil-jdk18on:${libs.versions.bouncycastle.get()}")
        }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.google.ksp) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}