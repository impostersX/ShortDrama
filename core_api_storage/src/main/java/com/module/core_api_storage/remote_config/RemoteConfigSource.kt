package com.module.core_api_storage.remote_config

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfig
import com.google.firebase.storage.FirebaseStorage
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.module.core_api_storage.common.toEntity
import com.module.core_api_storage.database.DramaRepository
import com.module.core_api_storage.model_dto.DramaCategoryModel
import com.module.core_api_storage.model_dto.DramaEpisodeModel
import com.module.core_api_storage.model_dto.DramaGenresModel
import com.module.core_api_storage.model_dto.DramaModel
import com.module.core_api_storage.model_dto_relational.DramaCategoryCrossModel
import com.module.core_api_storage.model_dto_relational.DramaGenresCrossModel
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

class RemoteConfigSource @Inject constructor(
    private val dramaRepository: DramaRepository,
    @ApplicationContext private val context: Context
) {

    companion object {
        private const val TAG_EXPORT = "RemoteConfigExport"
        private const val LOG_CHUNK_SIZE = 3500
        private const val STORAGE_URL_EXPORT_TIMEOUT_MINUTES = 5L

        private const val KEY_DRAMA = "drama"
        private const val KEY_EPISODE = "episode"
        private const val KEY_CATEGORY = "category"
        private const val KEY_GENRES = "genres"

        //relationship
        private const val KEY_DRAMA_CATEGORY = "drama_category_cross"
        private const val KEY_DRAMA_GENRES = "drama_genres_cross"
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val gson = Gson()

    private data class StorageUrlTarget(
        val type: String,
        val dramaId: String,
        val dramaName: String,
        val episodeId: String? = null,
        val serialNo: String? = null,
        val fileName: String,
        val storagePath: String
    )

    private data class StorageUrlResult(
        val type: String,
        val dramaId: String,
        val dramaName: String,
        val episodeId: String?,
        val serialNo: String?,
        val fileName: String,
        val storagePath: String,
        val downloadUrl: String?,
        val error: String?
    )

    fun initRemoteConfigDatabase(onComplete: () -> Unit = {}) {
        val auth = FirebaseAuth.getInstance()
        if (auth.currentUser == null) {
            auth.signInAnonymously()
                .addOnSuccessListener {
                    Log.e("TAG_test_all_data", "initRemoteConfigDatabase: 1", )
                    initRemoteConfig(onComplete)
                }
                .addOnFailureListener { e ->
                    Log.e("TAG_test_all_data", "initRemoteConfigDatabase: 2" + e.localizedMessage+ "----" + e.message )
                    initRemoteConfig(onComplete)
                }
        } else {
            initRemoteConfig(onComplete)
        }
    }

    private fun initRemoteConfig(onComplete: () -> Unit) {
        Log.e("TAG_test_all_data", "initRemoteConfig: 1")
        val remoteConfig = Firebase.remoteConfig
        remoteConfig.fetchAndActivate()
            .addOnCompleteListener { task ->
                Log.e("TAG_test_all_data", "initRemoteConfig: 2")
                if (task.isSuccessful) {
                    Log.e("TAG_test_all_data", "initRemoteConfig: 3")
                    getAllDataRemote(remoteConfig, onComplete)
                } else {
                    Log.e("TAG_test_all_data", "Fetch Remote Config FAILED", task.exception)
                    onComplete()
                }
            }
    }

    private fun getAllDataRemote(remoteConfig: FirebaseRemoteConfig, onComplete: () -> Unit = {}) {
        scope.launch {
            var callbackCalled = false
            suspend fun completeOnce() {
                if (!callbackCalled) {
                    callbackCalled = true
                    withContext(Dispatchers.Main) {
                        onComplete()
                    }
                }
            }

            try {
                val rawConfig = mapOf(
                    KEY_DRAMA to remoteConfig.getString(KEY_DRAMA),
                    KEY_EPISODE to remoteConfig.getString(KEY_EPISODE),
                    KEY_CATEGORY to remoteConfig.getString(KEY_CATEGORY),
                    KEY_GENRES to remoteConfig.getString(KEY_GENRES),
                    KEY_DRAMA_CATEGORY to remoteConfig.getString(KEY_DRAMA_CATEGORY),
                    KEY_DRAMA_GENRES to remoteConfig.getString(KEY_DRAMA_GENRES)
                )
                exportRemoteConfigData(rawConfig)

                // drama
                val dramas = rawConfig[KEY_DRAMA]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaModel>>() {}.type
                    val dramas: List<DramaModel> = Gson().fromJson(json, type)
                    Log.e("TAG_test_all_data", "getAllDataRemote: ${dramas.size}")
                    dramaRepository.addDrama(dramas.map { it.toEntity() })
                    dramas
                } ?: emptyList()

                // episode
                val episodes = rawConfig[KEY_EPISODE]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaEpisodeModel>>() {}.type
                    val episodes: List<DramaEpisodeModel> = Gson().fromJson(json, type)
                    dramaRepository.addEpisode(episodes.map { it.toEntity() })
                    episodes
                } ?: emptyList()

                // category
                rawConfig[KEY_CATEGORY]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaCategoryModel>>() {}.type
                    val categories: List<DramaCategoryModel> = Gson().fromJson(json, type)
                    dramaRepository.addCategory(categories.map { it.toEntity() })
                }

                // genres
                rawConfig[KEY_GENRES]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaGenresModel>>() {}.type
                    val genres: List<DramaGenresModel> = Gson().fromJson(json, type)
                    dramaRepository.addGenres(genres.map { it.toEntity() })
                }

                // drama category cross
                rawConfig[KEY_DRAMA_CATEGORY]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaCategoryCrossModel>>() {}.type
                    val dramaCategories: List<DramaCategoryCrossModel> = Gson().fromJson(json, type)
                    dramaRepository.addDramaCategoryCross(dramaCategories.map { it.toEntity() })
                }

                // drama genres cross
                rawConfig[KEY_DRAMA_GENRES]?.takeIf { it.isNotEmpty() }?.let { json ->
                    val type = object : TypeToken<List<DramaGenresCrossModel>>() {}.type
                    val dramaGenres: List<DramaGenresCrossModel> = Gson().fromJson(json, type)
                    dramaRepository.addDramaGenresCross(dramaGenres.map { it.toEntity() })
                }

                completeOnce()
                exportStorageDownloadUrls(dramas, episodes)

            } catch (e: Exception) {
                Log.e("RemoteConfigSource", "Parse or insert failed", e)
            } finally {
                completeOnce()
            }
        }
    }

    private fun exportRemoteConfigData(rawConfig: Map<String, String>) {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val exportDir = File(
            context.getExternalFilesDir("remote_config_export") ?: context.filesDir,
            "remote_config_$timestamp"
        )
        if (!exportDir.exists()) {
            exportDir.mkdirs()
        }

        val manifest = StringBuilder()
        rawConfig.forEach { (key, value) ->
            val file = File(exportDir, "$key.json")
            file.writeText(value)
            manifest.appendLine("$key=${value.length} chars -> ${file.absolutePath}")
            logRemoteConfigValue(key, value)
        }

        File(exportDir, "manifest.txt").writeText(manifest.toString())
        Log.i(TAG_EXPORT, "Exported Remote Config data to: ${exportDir.absolutePath}")
        Log.i(TAG_EXPORT, manifest.toString())
    }

    private fun logRemoteConfigValue(key: String, value: String) {
        if (value.isEmpty()) {
            Log.i(TAG_EXPORT, "$key is empty")
            return
        }

        val totalChunks = (value.length + LOG_CHUNK_SIZE - 1) / LOG_CHUNK_SIZE
        Log.i(TAG_EXPORT, "BEGIN $key length=${value.length} chunks=$totalChunks")
        value.chunked(LOG_CHUNK_SIZE).forEachIndexed { index, chunk ->
            Log.i(TAG_EXPORT, "$key chunk ${index + 1}/$totalChunks: $chunk")
        }
        Log.i(TAG_EXPORT, "END $key")
    }

    private fun exportStorageDownloadUrls(
        dramas: List<DramaModel>,
        episodes: List<DramaEpisodeModel>
    ) {
        if (dramas.isEmpty() || episodes.isEmpty()) {
            Log.i(TAG_EXPORT, "Skip storage URL export: dramas=${dramas.size}, episodes=${episodes.size}")
            return
        }

        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val exportDir = File(
            context.getExternalFilesDir("storage_url_export") ?: context.filesDir,
            "storage_urls_$timestamp"
        )
        if (!exportDir.exists()) {
            exportDir.mkdirs()
        }

        val dramasById = dramas.associateBy { it.dramaId }
        val targets = buildList {
            dramas.forEach { drama ->
                add(
                    StorageUrlTarget(
                        type = "trailer",
                        dramaId = drama.dramaId,
                        dramaName = drama.dramaName,
                        fileName = drama.dramaTrailer,
                        storagePath = "${drama.dramaName}/${drama.dramaTrailer}"
                    )
                )
            }

            episodes.forEach { episode ->
                val drama = dramasById[episode.dramaOwnerId] ?: return@forEach
                add(
                    StorageUrlTarget(
                        type = "episode",
                        dramaId = episode.dramaOwnerId,
                        dramaName = drama.dramaName,
                        episodeId = episode.episodeId,
                        serialNo = episode.serialNo,
                        fileName = episode.urlStream,
                        storagePath = "${drama.dramaName}/${episode.urlStream}"
                    )
                )
            }
        }

        val results = mutableListOf<StorageUrlResult>()
        val resultLock = Any()
        val latch = CountDownLatch(targets.size)
        val completed = AtomicInteger(0)
        val storage = FirebaseStorage.getInstance()

        Log.i(TAG_EXPORT, "BEGIN storage URL export targets=${targets.size}")
        targets.forEach { target ->
            storage.reference.child(target.storagePath).downloadUrl
                .addOnSuccessListener { uri ->
                    synchronized(resultLock) {
                        results.add(
                            target.toResult(
                                downloadUrl = uri.toString(),
                                error = null
                            )
                        )
                    }
                    logStorageUrlProgress(completed.incrementAndGet(), targets.size)
                    latch.countDown()
                }
                .addOnFailureListener { error ->
                    synchronized(resultLock) {
                        results.add(
                            target.toResult(
                                downloadUrl = null,
                                error = error.message ?: error.javaClass.simpleName
                            )
                        )
                    }
                    logStorageUrlProgress(completed.incrementAndGet(), targets.size)
                    latch.countDown()
                }
        }

        val completedBeforeTimeout = latch.await(
            STORAGE_URL_EXPORT_TIMEOUT_MINUTES,
            TimeUnit.MINUTES
        )
        val sortedResults = synchronized(resultLock) {
            results.sortedWith(
                compareBy<StorageUrlResult> { it.dramaId }
                    .thenBy { it.type }
                    .thenBy { it.serialNo?.toIntOrNull() ?: 0 }
                    .thenBy { it.storagePath }
            )
        }

        val successCount = sortedResults.count { it.downloadUrl != null }
        val failedCount = sortedResults.count { it.error != null }
        val output = File(exportDir, "storage_video_urls.json")
        val manifest = File(exportDir, "manifest.txt")

        output.writeText(gson.toJson(sortedResults))
        manifest.writeText(
            """
            targets=${targets.size}
            completed=${sortedResults.size}
            success=$successCount
            failed=$failedCount
            completedBeforeTimeout=$completedBeforeTimeout
            output=${output.absolutePath}
            """.trimIndent()
        )

        Log.i(TAG_EXPORT, "Exported storage URLs to: ${output.absolutePath}")
        Log.i(
            TAG_EXPORT,
            "END storage URL export targets=${targets.size}, success=$successCount, failed=$failedCount, completedBeforeTimeout=$completedBeforeTimeout"
        )
    }

    private fun StorageUrlTarget.toResult(
        downloadUrl: String?,
        error: String?
    ): StorageUrlResult {
        return StorageUrlResult(
            type = type,
            dramaId = dramaId,
            dramaName = dramaName,
            episodeId = episodeId,
            serialNo = serialNo,
            fileName = fileName,
            storagePath = storagePath,
            downloadUrl = downloadUrl,
            error = error
        )
    }

    private fun logStorageUrlProgress(done: Int, total: Int) {
        if (done == total || done % 25 == 0) {
            Log.i(TAG_EXPORT, "storage URL export progress $done/$total")
        }
    }
}
