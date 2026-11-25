package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.d660;
import defpackage.j3y;
import defpackage.tgj;
import defpackage.v64;
import defpackage.w8i;
import defpackage.y830;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class SystemForegroundService extends w8i {
    public static final String g = tgj.f("SystemFgService");
    public Handler c;
    public boolean d;
    public j3y e;
    public NotificationManager f;

    public final void a() {
        this.c = new Handler(Looper.getMainLooper());
        this.f = (NotificationManager) getApplicationContext().getSystemService("notification");
        j3y j3yVar = new j3y(getApplicationContext());
        this.e = j3yVar;
        if (j3yVar.j != null) {
            tgj.d().b(j3y.k, "A callback already exists.");
        } else {
            j3yVar.j = this;
        }
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.e.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.d;
        boolean z2 = false;
        String str = g;
        if (z) {
            tgj.d().e(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.e.g();
            a();
            this.d = false;
        }
        if (intent == null) {
            return 3;
        }
        j3y j3yVar = this.e;
        j3yVar.getClass();
        String str2 = j3y.k;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            tgj.d().e(str2, "Started foreground service " + intent);
            j3yVar.c.a(new d660(j3yVar, intent.getStringExtra("KEY_WORKSPEC_ID"), z2, (byte) 11));
            j3yVar.f(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            j3yVar.f(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            tgj.d().e(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = j3yVar.j;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.d = true;
            tgj.d().a(str, "All commands completed.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        tgj.d().e(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        y830 y830Var = j3yVar.b;
        UUID uuidFromString = UUID.fromString(stringExtra);
        y830Var.getClass();
        y830Var.d.a(new v64(y830Var, uuidFromString));
        return 3;
    }
}
