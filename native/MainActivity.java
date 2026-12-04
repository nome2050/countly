package com.countly.app;

import android.content.Intent;
import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    /** Action chosen on a reminder notification, picked up by the web app (see WidgetBridgePlugin.pendingAction). */
    static volatile String pendingAct = null, pendingId = null;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(WidgetBridgePlugin.class);
        super.onCreate(savedInstanceState);
        remember(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        remember(intent);
        try {
            if (getBridge() != null && getBridge().getWebView() != null) {
                getBridge().getWebView().evaluateJavascript("window.countlyPoll&&countlyPoll()", null);
            }
        } catch (Exception ignored) { }
    }

    private static void remember(Intent i) {
        if (i == null) return;
        String act = i.getStringExtra(Notifier.EXTRA_ACT), id = i.getStringExtra(Notifier.EXTRA_ID);
        if (act != null && id != null) {
            pendingAct = act;
            pendingId = id;
            i.removeExtra(Notifier.EXTRA_ACT);
            i.removeExtra(Notifier.EXTRA_ID);
        }
    }
}
