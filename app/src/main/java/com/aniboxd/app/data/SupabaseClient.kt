package com.aniboxd.app.data

import io.github.jan_tennert.supabase.createSupabaseClient
import io.github.jan_tennert.supabase.auth.Auth
import io.github.jan_tennert.supabase.postgrest.Postgrest
import io.github.jan_tennert.supabase.storage.Storage

object SupabaseClient {
    private const val SUPABASE_URL = "https://byzsaqsllltcmfmrrogc.supabase.co"
    private const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ5enNhcXNsbGx0Y21mbXJyb2djIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzgxMjQ4NjcsImV4cCI6MjA5MzcwMDg2N30.FPqmgRTxGJG28LfU6FCt5dhqo3SqQhxlJUn3LT3JZxM"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }
}
