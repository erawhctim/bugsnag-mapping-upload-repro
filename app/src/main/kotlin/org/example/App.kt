package org.example

import android.app.Application
import com.bugsnag.android.Bugsnag
import com.bugsnag.android.Configuration
import org.example.BuildConfig

class App: Application() {

  override fun onCreate() {
    super.onCreate()

    Bugsnag.start(this, Configuration.load(this)
      .apply {
        releaseStage = BuildConfig.BUILD_ENVIRONMENT.name
      }
    )
  }
}