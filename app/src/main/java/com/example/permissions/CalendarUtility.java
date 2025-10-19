package com.example.permissions;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

import java.util.ArrayList;

public class CalendarUtility {
    public static void readCalendarEvent(Context context, ArrayList<String> strName) {
        Cursor cursor = context.getContentResolver()
                .query(
                        Uri.parse("content://com.android.calendar/events"),
                        new String[]{"calendar_id", "title", "description",
                                "dtstart", "dtend", "eventLocation"}, null,
                        null, null);
        cursor.moveToFirst();
        // fetching calendars name
        String CNames[] = new String[cursor.getCount()];

        strName.clear();
        for (int i = 0; i < CNames.length; i++) {

            strName.add(cursor.getString(1));
            cursor.moveToNext();

        }
    }
}
