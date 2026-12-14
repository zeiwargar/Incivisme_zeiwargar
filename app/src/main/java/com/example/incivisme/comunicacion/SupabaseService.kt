package com.example.incivisme.comunicacion

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth

object SupabaseService {
    val client = createSupabaseClient(
        supabaseUrl = "https://wsbvzutdbxmtrypotdzr.supabase.co", //no me funciona con BuildConfig.SUPABASE_URL
        supabaseKey = "sb_publishable_iXRYjFTB_DiqRUSfWTzSoQ_dtmhg-fh" // no me funciona con BuildConfig.SUPABASE_KEY
    ) {
        install(Auth)
    }
}

