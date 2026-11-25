package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ut8 implements t4o {
    public static final String p = tgj.f("DelayMetCommandHandler");
    public final Context b;
    public final int c;
    public final r830 d;
    public final a3y e;
    public final p410 f;
    public final Object g;
    public byte h;
    public final imv i;
    public final bif j;
    public PowerManager.WakeLock k;
    public boolean l;
    public final o4x m;
    public final io6 n;
    public volatile n7h o;

    public ut8(Context context, int i, a3y a3yVar, o4x o4xVar) {
        this.b = context;
        this.c = i;
        this.e = a3yVar;
        this.d = o4xVar.a;
        this.m = o4xVar;
        bfz bfzVar = a3yVar.f.j;
        i930 i930Var = (i930) a3yVar.c;
        this.i = i930Var.a;
        this.j = i930Var.d;
        this.n = i930Var.b;
        this.f = new p410(bfzVar);
        this.l = false;
        this.h = (byte) 0;
        this.g = new Object();
    }

    public final void a() {
        synchronized (this.g) {
            try {
                if (this.o != null) {
                    this.o.a(null);
                }
                this.e.d.a(this.d);
                PowerManager.WakeLock wakeLock = this.k;
                if (wakeLock != null && wakeLock.isHeld()) {
                    tgj.d().a(p, "Releasing wakelock " + this.k + "for WorkSpec " + this.d);
                    this.k.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() throws Throwable {
        String str = this.d.a;
        this.k = nq20.a(this.b, str + " (" + this.c + ")");
        tgj tgjVarD = tgj.d();
        String str2 = p;
        tgjVarD.a(str2, "Acquiring wakelock " + this.k + "for WorkSpec " + str);
        this.k.acquire();
        t930 t930VarM = this.e.f.c.E().m(str);
        if (t930VarM == null) {
            this.i.execute(new tt8(this, (byte) 0));
            return;
        }
        boolean zB = t930VarM.b();
        this.l = zB;
        if (zB) {
            this.o = k830.a(this.f, t930VarM, this.n, this);
            return;
        }
        tgj.d().a(str2, "No constraints for " + str);
        this.i.execute(new tt8(this, (byte) 1));
    }

    public final void c(boolean z) {
        tgj tgjVarD = tgj.d();
        StringBuilder sb = new StringBuilder("onExecuted ");
        r830 r830Var = this.d;
        sb.append(r830Var);
        sb.append(", ");
        sb.append(z);
        tgjVarD.a(p, sb.toString());
        a();
        byte b = 6;
        int i = this.c;
        a3y a3yVar = this.e;
        bif bifVar = this.j;
        Context context = this.b;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            p15.d(intent, r830Var);
            bifVar.execute(new hm1(a3yVar, intent, i, b));
        }
        if (this.l) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            bifVar.execute(new hm1(a3yVar, intent2, i, b));
        }
    }

    @Override // defpackage.t4o
    public final void d(t930 t930Var, l96 l96Var) {
        boolean z = l96Var instanceof j96;
        imv imvVar = this.i;
        if (z) {
            imvVar.execute(new tt8(this, (byte) 1));
        } else {
            imvVar.execute(new tt8(this, (byte) 0));
        }
    }
}
