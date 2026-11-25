package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import defpackage.c6j;
import defpackage.hb9;
import defpackage.lz1;
import defpackage.psg;
import defpackage.vbh;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            vbh.j0(context, new lz1((byte) 1), new c6j(this, (byte) 11), true);
            return;
        }
        if (!"androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                Process.sendSignal(Process.myPid(), 10);
                Log.d("ProfileInstaller", "");
                setResultCode(12);
                return;
            } else {
                if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string = extras.getString("EXTRA_BENCHMARK_OPERATION");
                c6j c6jVar = new c6j(this, (byte) 11);
                if ("DROP_SHADER_CACHE".equals(string)) {
                    psg.J(context, c6jVar);
                    return;
                } else {
                    c6jVar.i(16, null);
                    return;
                }
            }
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            String string2 = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
            if (!"WRITE_SKIP_FILE".equals(string2)) {
                if ("DELETE_SKIP_FILE".equals(string2)) {
                    c6j c6jVar2 = new c6j(this, (byte) 11);
                    new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                    new hb9(c6jVar2, 11, null, (byte) 1).run();
                    return;
                }
                return;
            }
            c6j c6jVar3 = new c6j(this, (byte) 11);
            try {
                vbh.W(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                new hb9(c6jVar3, 10, null, (byte) 1).run();
            } catch (PackageManager.NameNotFoundException e) {
                new hb9(c6jVar3, 7, e, (byte) 1).run();
            }
        }
    }
}
