package com.example.flownixmobile.data.remote

import com.example.flownixmobile.data.model.AlertDto
import com.example.flownixmobile.data.model.AuthResponseDto
import com.example.flownixmobile.data.model.CreatePumpDto
import com.example.flownixmobile.data.model.CreateSensorDto
import com.example.flownixmobile.data.model.CreateSensorReadingDto
import com.example.flownixmobile.data.model.CreateWaterObjectDto
import com.example.flownixmobile.data.model.LoginDto
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.model.RefreshTokenDto
import com.example.flownixmobile.data.model.RegisterDto
import com.example.flownixmobile.data.model.SensorDto
import com.example.flownixmobile.data.model.SensorReadingDto
import com.example.flownixmobile.data.model.UpdatePumpDto
import com.example.flownixmobile.data.model.UpdateSensorDto
import com.example.flownixmobile.data.model.UpdateWaterObjectDto
import com.example.flownixmobile.data.model.WaterObjectDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @Headers("Accept: application/json")
    @POST("api/Auth/Login")
    suspend fun login(@Body body: LoginDto): AuthResponseDto

    @Headers("Accept: application/json")
    @POST("api/Auth/Register")
    suspend fun register(@Body body: RegisterDto): String

    @Headers("Accept: application/json")
    @POST("api/Auth/RefreshToken")
    suspend fun refreshToken(@Body body: RefreshTokenDto): AuthResponseDto

    @Headers("Accept: application/json")
    @GET("api/WaterObjects")
    suspend fun getWaterObjects(): List<WaterObjectDto>

    @Headers("Accept: application/json")
    @POST("api/WaterObjects")
    suspend fun createWaterObject(@Body body: CreateWaterObjectDto): WaterObjectDto

    @Headers("Accept: application/json")
    @GET("api/WaterObjects/{id}")
    suspend fun getWaterObject(@Path("id") id: String): WaterObjectDto

    @Headers("Accept: application/json")
    @PUT("api/WaterObjects/{id}")
    suspend fun updateWaterObject(
        @Path("id") id: String,
        @Body body: UpdateWaterObjectDto
    ): WaterObjectDto

    @DELETE("api/WaterObjects/{id}")
    suspend fun deleteWaterObject(@Path("id") id: String): Response<Unit>

    @Headers("Accept: application/json")
    @GET("api/Pumps")
    suspend fun getPumps(): List<PumpDto>

    @Headers("Accept: application/json")
    @POST("api/Pumps")
    suspend fun createPump(@Body body: CreatePumpDto): String

    @Headers("Accept: application/json")
    @GET("api/Pumps/{id}")
    suspend fun getPump(@Path("id") id: String): PumpDto

    @PUT("api/Pumps/{id}")
    suspend fun updatePump(
        @Path("id") id: String,
        @Body body: UpdatePumpDto
    ): Response<Unit>

    @DELETE("api/Pumps/{id}")
    suspend fun deletePump(@Path("id") id: String): Response<Unit>

    @POST("api/Pumps/{id}/turn-on")
    suspend fun turnPumpOn(@Path("id") id: String): Response<Unit>

    @POST("api/Pumps/{id}/turn-off")
    suspend fun turnPumpOff(@Path("id") id: String): Response<Unit>

    @Headers("Accept: application/json")
    @GET("api/Sensors")
    suspend fun getSensors(
        @Query("waterObjectId") waterObjectId: String? = null,
        @Query("isActive") isActive: Boolean? = null,
        @Query("type") type: Int? = null
    ): List<SensorDto>

    @Headers("Accept: application/json")
    @POST("api/Sensors")
    suspend fun createSensor(@Body body: CreateSensorDto): SensorDto

    @Headers("Accept: application/json")
    @GET("api/Sensors/{id}")
    suspend fun getSensor(@Path("id") id: String): SensorDto

    @PUT("api/Sensors/{id}")
    suspend fun updateSensor(
        @Path("id") id: String,
        @Body body: UpdateSensorDto
    ): Response<Unit>

    @Headers("Accept: application/json")
    @GET("api/Sensors/my")
    suspend fun getMySensors(): List<SensorDto>

    @Headers("Accept: application/json")
    @GET("api/SensorReading")
    suspend fun getSensorReadings(
        @Query("sensorId") sensorId: String? = null,
        @Query("take") take: Int? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): List<SensorReadingDto>

    @Headers("Accept: application/json")
    @POST("api/SensorReading")
    suspend fun createSensorReading(@Body body: CreateSensorReadingDto): SensorReadingDto

    @Headers("Accept: application/json")
    @GET("api/SensorReading/{id}")
    suspend fun getSensorReading(@Path("id") id: String): SensorReadingDto

    @Headers("Accept: application/json")
    @GET("api/Alerts")
    suspend fun getAlerts(): List<AlertDto>

    @Headers("Accept: application/json")
    @GET("api/Alerts/{id}")
    suspend fun getAlert(@Path("id") id: String): AlertDto
}
