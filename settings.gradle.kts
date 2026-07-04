pluginManagement {
    repositories {

        maven {
            url = uri("https://maven.myket.ir")
        }
        //Add Neshan maven repo here
        maven {
            url = uri( "https://maven.neshan.org/artifactory/public-maven" )
        }
//        google {
//            content {
//                includeGroupByRegex("com\\.android.*")
//                includeGroupByRegex("com\\.google.*")
//                includeGroupByRegex("androidx.*")
//            }
//        }
//        mavenCentral()
//        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id.startsWith("org.gradle")) {
                useModule("gradle:gradle:${requested.version}")
            }
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        maven {
            url = uri("https://maven.myket.ir")
        }
        maven {
            url = uri( "https://maven.neshan.org/artifactory/public-maven" )
        }
//        google()
//        mavenCentral()
    }
}

rootProject.name = "Marjet"
include(":app")
 