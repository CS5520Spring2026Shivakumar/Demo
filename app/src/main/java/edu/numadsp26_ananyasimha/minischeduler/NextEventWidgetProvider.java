package edu.numadsp26_ananyasimha.minischeduler;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class NextEventWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context,
                         AppWidgetManager appWidgetManager,
                         int[] appWidgetIds) {

        for (int appWidgetId : appWidgetIds) {

            RemoteViews views = new RemoteViews(
                    context.getPackageName(),
                    R.layout.simple_widget
            );

            // For Week 4, keep static text; Week 5 can sync with real data
            views.setTextViewText(R.id.widgetTitle, "Next Event: CS5520");
            views.setTextViewText(R.id.widgetSubtitle, "Fri 9:00 AM • Room 916");

            Intent intent = new Intent(context, MainActivity.class);
            PendingIntent pendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
            );
            views.setOnClickPendingIntent(R.id.widgetRoot, pendingIntent);

            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}
