Reproducer for https://github.com/bugsnag/bugsnag-gradle-plugin/issues/57

- Change the project API key to a valid value inside `AndroidManifest.xml` and `app/build.gradle.kts`
- Comment-out the manifest `<meta-data>` declaration, then run the app
  - See the app crash: SDK init. will fail unless the project key is defined in the manifest
- re-add the manifest key, then comment-out the key in the gradle configuration within `app/build.gradle.kts`.
  - Run `./gradlew bugsnagUploadStagingReleaseProguardMapping`, see the task fail with a 401
