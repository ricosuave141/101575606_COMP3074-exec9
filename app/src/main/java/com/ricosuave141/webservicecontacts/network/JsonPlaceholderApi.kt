// Aaron Balayo - 101575606
// COMP3074 - Web Service Lab 1

package com.ricosuave141.webservicecontacts.network

import com.ricosuave141.webservicecontacts.model.User
import retrofit2.http.GET
import retrofit2.http.Path

interface JsonPlaceholderApi {

    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User
}
