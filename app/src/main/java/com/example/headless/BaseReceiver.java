package com.example.headless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class BaseReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            // YAHAN SE TERA LOGIC SHURU HOGA
            Log.d("HEADLESS_APP", "Bhai, system boot ho gaya, logic running!");
        }
    }
}