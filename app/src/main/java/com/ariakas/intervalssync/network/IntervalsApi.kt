package com.ariakas.intervalssync.network

import com.ariakas.intervalssync.model.ExportFormat
import java.io.ByteArrayInputStream
import java.util.zip.GZIPInputStream

class IntervalsApi(private val apiKey: String) {

    fun activityFile(activityId: String, format: ExportFormat = ExportFormat.ORIGINAL_FIT): ByteArray {
        val raw = when (format) {
            ExportFormat.PROCESSED_FIT -> downloadRaw("https://intervals.icu/api/v1/activity/$activityId/fit-file")
            ExportFormat.ORIGINAL_FIT,
            ExportFormat.GPX,
            ExportFormat.TCX -> downloadRaw("https://intervals.icu/api/v1/activity/$activityId/file")
        }
        return gunzipIfNeeded(raw)
    }

    private fun downloadRaw(url: String): ByteArray {
        // Reutiliza tu cliente HTTP autenticado con basic auth (API_KEY : apiKey)
        // y devuelve los bytes crudos de la respuesta.
        TODO("Conecta aquí con tu método HTTP existente de IntervalsApi")
    }

    private fun gunzipIfNeeded(bytes: ByteArray): ByteArray {
        if (bytes.size >= 2 && bytes[0] == 0x1F.toByte() && bytes[1] == 0x8B.toByte()) {
            GZIPInputStream(ByteArrayInputStream(bytes)).use { gzip ->
                return gzip.readBytes()
            }
        }
        return bytes
    }
}