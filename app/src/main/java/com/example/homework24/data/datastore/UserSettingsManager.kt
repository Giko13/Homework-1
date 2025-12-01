package com.homework24.data.datastore
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import java.io.IOException
private val Context.dataStore: DataStore<UserSettings> by dataStore(
    fileName = "user_settings.pb",
)
class UserSettingsManager(context: Context) {
    private val dataStore = context.dataStore
    val userSettingsFlow: Flow<UserSettings> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(UserSettings.getDefaultInstance())
            } else {
                throw exception
            }
        }
    suspend fun saveSettings(firstName: String, lastName: String, email: String) {
        dataStore.updateData { settings ->
            settings.toBuilder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .build()
        }
    }
}