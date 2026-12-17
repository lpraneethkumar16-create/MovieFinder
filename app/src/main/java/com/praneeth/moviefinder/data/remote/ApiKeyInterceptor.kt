package com.praneeth.moviefinder.data.remote

import okhttp3.Interceptor
import okhttp3.Response

private const val API_KEY_PARAM = "apikey"

class ApiKeyInterceptor(private val apiKey: String) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()

        val urlWithKey = original.url.newBuilder()
            .addQueryParameter(API_KEY_PARAM, apiKey)
            .build()

        val requestWithKey = original.newBuilder()
            .url(urlWithKey)
            .build()

        return chain.proceed(requestWithKey)
    }
}
