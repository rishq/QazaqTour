package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.a3y;
import defpackage.nq20;
import defpackage.oq20;
import defpackage.tgj;
import defpackage.w8i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class SystemAlarmService extends w8i {
    public static final String e = tgj.f("SystemAlarmService");
    public a3y c;
    public boolean d;

    public final void a() {
        this.d = true;
        tgj.d().a(e, "All commands completed in dispatcher");
        String str = nq20.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (oq20.a) {
            linkedHashMap.putAll(oq20.b);
            Unit unit = Unit.a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                tgj.d().g(nq20.a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a3y a3yVar = new a3y(this);
        this.c = a3yVar;
        if (a3yVar.j != null) {
            tgj.d().b(a3y.l, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            a3yVar.j = this;
        }
        this.d = false;
    }

    @Override // defpackage.w8i, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.d = true;
        a3y a3yVar = this.c;
        a3yVar.getClass();
        tgj.d().a(a3y.l, "Destroying SystemAlarmDispatcher");
        a3yVar.e.e(a3yVar);
        a3yVar.j = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.d) {
            tgj.d().e(e, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            a3y a3yVar = this.c;
            a3yVar.getClass();
            tgj tgjVarD = tgj.d();
            String str = a3y.l;
            tgjVarD.a(str, "Destroying SystemAlarmDispatcher");
            a3yVar.e.e(a3yVar);
            a3yVar.j = null;
            a3y a3yVar2 = new a3y(this);
            this.c = a3yVar2;
            if (a3yVar2.j != null) {
                tgj.d().b(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                a3yVar2.j = this;
            }
            this.d = false;
        }
        if (intent == null) {
            return 3;
        }
        this.c.b(intent, i2);
        return 3;
    }
}
