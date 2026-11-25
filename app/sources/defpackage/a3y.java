package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a3y implements a0b {
    public static final String l = tgj.f("SystemAlarmDispatcher");
    public final Context b;
    public final iey c;
    public final ba30 d;
    public final wbr e;
    public final y830 f;
    public final p15 g;
    public final ArrayList h;
    public Intent i;
    public SystemAlarmService j;
    public final s39 k;

    public a3y(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.b = applicationContext;
        s39 s39Var = new s39((byte) 22);
        y830 y830VarD = y830.d(systemAlarmService);
        this.f = y830VarD;
        this.g = new p15(applicationContext, y830VarD.b.c, s39Var);
        this.d = new ba30(y830VarD.b.e);
        wbr wbrVar = y830VarD.f;
        this.e = wbrVar;
        iey ieyVar = y830VarD.d;
        this.c = ieyVar;
        this.k = new s39(wbrVar, ieyVar);
        wbrVar.a(this);
        this.h = new ArrayList();
        this.i = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        k530.f("Needs to be invoked on the main thread.");
    }

    @Override // defpackage.a0b
    public final void a(r830 r830Var, boolean z) {
        bif bifVar = ((i930) this.c).d;
        String str = p15.g;
        Intent intent = new Intent(this.b, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        p15.d(intent, r830Var);
        bifVar.execute(new hm1((Object) this, (Object) intent, 0, (byte) 6));
    }

    public final void b(Intent intent, int i) {
        tgj tgjVarD = tgj.d();
        String str = l;
        tgjVarD.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            tgj.d().g(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.h) {
                try {
                    Iterator it = this.h.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.h) {
            try {
                boolean zIsEmpty = this.h.isEmpty();
                this.h.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockA = nq20.a(this.b, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f.d.a(new z2y(this, (byte) 0));
        } finally {
            wakeLockA.release();
        }
    }
}
