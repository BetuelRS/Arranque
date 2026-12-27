// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // Declara o plugin da Firebase (com a versão do catálogo), mas não o aplica aqui.
    alias(libs.plugins.google.services) apply false
    // Declara o KSP (com a versão do catálogo), mas não o aplica aqui.
    alias(libs.plugins.ksp) apply false
}