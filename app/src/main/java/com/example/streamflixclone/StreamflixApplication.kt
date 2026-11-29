package com.example.streamflixclone

import android.app.Application
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.auth.Auth

class StreamflixApplication : Application() {
    companion object {
        lateinit var supabase: io.github.jan.supabase.SupabaseClient
            private set
    }

    override fun onCreate() {
        super.onCreate()
        // Configurable Supabase client clone setup
        supabase = createSupabaseClient(
            supabaseUrl = "https://your-supabase-project.supabase.co",
            supabaseKey = "your-anon-key"
        ) {
            install(Postgrest)
            install(Auth)
        }
    }
}
