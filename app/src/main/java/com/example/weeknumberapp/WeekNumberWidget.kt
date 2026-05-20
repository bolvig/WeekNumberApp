package com.example.weeknumberapp

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields
import java.util.Locale

class WeekNumberWidget : AppWidgetProvider() {
    
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        // Opdater alle widgets
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }
    
    override fun onEnabled(context: Context) {
        // Widget bliver tilføjet for første gang
    }
    
    override fun onDisabled(context: Context) {
        // Sidste widget bliver fjernet
    }
}

internal fun updateAppWidget(
    context: Context,
    appWidgetManager: AppWidgetManager,
    appWidgetId: Int
) {
    // Hent dagens dato
    val today = LocalDate.now()
    
    // Beregn ugenummer
    val weekFields = WeekFields.of(Locale.getDefault())
    val weekNumber = today.get(weekFields.weekOfWeekBasedYear())
    
    // Bestem om det er lige eller ulige uge
    val isEvenWeek = weekNumber % 2 == 0
    val weekType = if (isEvenWeek) "Lige uge" else "Ulige uge"
    
    // Hent ugedag på dansk
    val danishLocale = Locale("da", "DK")
    val dayOfWeek = today.dayOfWeek.getDisplayName(
        java.time.format.TextStyle.FULL,
        danishLocale
    ).replaceFirstChar { it.uppercase() }
    
    // Formater kort dato (f.eks. "25. nov")
    val dateFormatter = DateTimeFormatter.ofPattern("d. MMM", danishLocale)
    val formattedDate = today.format(dateFormatter)
    
    // Opret RemoteViews og opdater widget indhold
    val views = RemoteViews(context.packageName, R.layout.widget_layout)
    
    // Sæt baggrundsfarve baseret på lige/ulige
    val backgroundColor = if (isEvenWeek) {
        android.R.color.holo_green_light
    } else {
        android.R.color.holo_orange_light
    }
    views.setInt(R.id.widgetBackground, "setBackgroundResource", backgroundColor)
    
    // Opdater tekstfelter
    views.setTextViewText(R.id.widgetWeekNumber, "Uge $weekNumber")
    views.setTextViewText(R.id.widgetWeekDay, dayOfWeek)
    views.setTextViewText(R.id.widgetWeekType, weekType)
    views.setTextViewText(R.id.widgetDate, formattedDate)
    
    // Bed widget manager om at opdatere widget
    appWidgetManager.updateAppWidget(appWidgetId, views)
}
