package com.countly.app;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** "Tomorrow" / "Next week" buttons on the reminder notification: dismiss it and remind again later. */
public class SnoozeReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        long ms = i == null ? 86400000L : i.getLongExtra("ms", 86400000L);
        Notifier.snooze(c, ms);
        NotificationManager m = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (m != null) m.cancel(Notifier.NOTIF_ID);
    }
}
