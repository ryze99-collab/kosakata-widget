package com.example.kosakata

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class VocabWidget : AppWidgetProvider() {

    // Dipanggil otomatis oleh sistem (sekitar tiap 30 menit) dan saat widget pertama dipasang.
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        advance(context)
        render(context, manager, ids)
    }

    // Dipanggil saat widget diketuk -> kata berikutnya.
    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_NEXT) {
            advance(context)
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, VocabWidget::class.java))
            render(context, manager, ids)
        }
    }

    companion object {
        const val ACTION_NEXT = "com.example.kosakata.ACTION_NEXT"
        private const val PREFS = "vocab_prefs"
        private const val KEY_INDEX = "index"

        private fun advance(context: Context) {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val next = (prefs.getInt(KEY_INDEX, -1) + 1) % WORDS.size
            prefs.edit().putInt(KEY_INDEX, next).apply()
        }

        private fun render(context: Context, manager: AppWidgetManager, ids: IntArray) {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val word = WORDS[prefs.getInt(KEY_INDEX, 0).coerceIn(0, WORDS.size - 1)]

            val tapIntent = Intent(context, VocabWidget::class.java).apply { action = ACTION_NEXT }
            val pending = PendingIntent.getBroadcast(
                context, 0, tapIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            for (id in ids) {
                val views = RemoteViews(context.packageName, R.layout.widget_vocab)
                views.setTextViewText(R.id.tv_kanji, word.kanji)
                views.setTextViewText(R.id.tv_kana, word.kana)
                views.setTextViewText(R.id.tv_romaji, word.romaji)
                views.setTextViewText(R.id.tv_arti, word.arti)
                views.setOnClickPendingIntent(R.id.root, pending)
                manager.updateAppWidget(id, views)
            }
        }
    }
}
