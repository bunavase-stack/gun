package com.kunci.lockscreen;

import android.app.Activity;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

/**
 * Ketuk ikon -> layar langsung terkunci.
 * Pertama kali dibuka, minta pengguna mengaktifkan Device Admin (sekali saja).
 */
public class LockActivity extends Activity {
    private static final int REQ_ADMIN = 1;

    private DevicePolicyManager dpm;
    private ComponentName admin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dpm = (DevicePolicyManager) getSystemService(DEVICE_POLICY_SERVICE);
        admin = new ComponentName(this, AdminReceiver.class);

        if (dpm.isAdminActive(admin)) {
            lockAndFinish();
        } else {
            Intent intent = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
            intent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, admin);
            intent.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                    getString(R.string.admin_explanation));
            startActivityForResult(intent, REQ_ADMIN);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_ADMIN && dpm.isAdminActive(admin)) {
            lockAndFinish();
        } else {
            Toast.makeText(this, R.string.admin_denied, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void lockAndFinish() {
        try {
            dpm.lockNow();
        } catch (SecurityException e) {
            Toast.makeText(this, R.string.admin_denied, Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
