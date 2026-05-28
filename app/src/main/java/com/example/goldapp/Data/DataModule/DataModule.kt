package com.example.goldapp.Data.DataModule

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import org.koin.dsl.module
import io.github.jan.supabase.auth.Auth           // ✅ REQUIRED
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.storage.Storage
import java.util.stream.DoubleStream.builder

val datamodule = module {
    single {
        createSupabaseClient(
            supabaseUrl = "https://ggljwqngiynxmlmugvbw.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImdnbGp3cW5naXlueG1sbXVndmJ3Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzU1NTI4ODUsImV4cCI6MjA5MTEyODg4NX0.F0eL7F2IKe5hDSZttas3ftmh3tkSpRt1JI-MbMjVObc",
        ) {
            install(Auth)
            install(Postgrest)
            install(Storage)
        }
    }
}

