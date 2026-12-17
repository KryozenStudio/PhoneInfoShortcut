package com.example.phoneinfoshortcut;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Most AOSP-derived Android builds expose the testing/phone-information screen here.
        if (tryActivity("com.android.settings", "com.android.settings.TestingSettingsActivity")) {
            finish();
            return;
        }

        // Some builds expose the radio-information screen through the Phone app instead.
        if (tryActivity("com.android.phone", "com.android.phone.settings.RadioInfo")) {
            finish();
            return;
        }

        // Last attempt: ask the system's secret-code receivers to handle *#*#4636#*#*.
        // OEMs may block third-party apps from triggering this broadcast.
        try {
            Intent secretCode = new Intent("android.provider.Telephony.SECRET_CODE");
            secretCode.setData(Uri.parse("android_secret_code://4636"));
            sendBroadcast(secretCode);
            Toast.makeText(this,
                    "Sent the 4636 menu request. If nothing opened, this phone blocks third-party access.",
                    Toast.LENGTH_LONG).show();
        } catch (Exception ignored) {
            Toast.makeText(this, "This phone does not allow the Phone Information menu to be opened by this app.",
                    Toast.LENGTH_LONG).show();
        }
        finish();
    }

    private boolean tryActivity(String packageName, String className) {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.setComponent(new ComponentName(packageName, className));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException | SecurityException e) {
            return false;
        }
    }
}
