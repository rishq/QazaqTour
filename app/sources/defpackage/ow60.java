package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ow60 implements n370, v070 {
    public final we50 a;
    public final tg40 b;
    public final nh40 c;
    public final k3l d;
    public final SparseArray e;
    public q7c f;
    public x0 g;
    public ch50 h;
    public boolean i;

    public ow60(we50 we50Var) {
        we50Var.getClass();
        this.a = we50Var;
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        this.f = new q7c(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, we50Var, new r160((byte) 10));
        tg40 tg40Var = new tg40();
        this.b = tg40Var;
        this.c = new nh40();
        this.d = new k3l(tg40Var);
        this.e = new SparseArray();
    }

    @Override // defpackage.n370
    public final void a(int i, z270 z270Var, r270 r270Var, w270 w270Var, int i2) {
        i(k(i, z270Var), 1000, new i660((byte) 11));
    }

    @Override // defpackage.n370
    public final void b(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        i(k(i, z270Var), 1001, new a960((byte) 9));
    }

    @Override // defpackage.n370
    public final void c(int i, z270 z270Var, r270 r270Var, w270 w270Var, IOException iOException, boolean z) {
        gu60 gu60VarK = k(i, z270Var);
        i(gu60VarK, 1003, new w030(gu60VarK, r270Var, w270Var, iOException, z));
    }

    @Override // defpackage.n370
    public final void d(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        i(k(i, z270Var), 1002, new i660((byte) 10));
    }

    @Override // defpackage.n370
    public final void e(int i, z270 z270Var, w270 w270Var) {
        gu60 gu60VarK = k(i, z270Var);
        i(gu60VarK, 1004, new m330(gu60VarK, w270Var, (byte) 25));
    }

    public final void f(bu60 bu60Var, Looper looper) {
        boolean z = true;
        if (this.g != null && !((o160) this.d.d).isEmpty()) {
            z = false;
        }
        i150.f(z);
        bu60Var.getClass();
        this.g = bu60Var;
        this.h = this.a.a(looper, null);
        q7c q7cVar = this.f;
        this.f = new q7c((CopyOnWriteArraySet) q7cVar.f, looper, (we50) q7cVar.c, new f000((Object) this, (Object) bu60Var, (byte) 28), q7cVar.b);
    }

    public final gu60 g() {
        return j((z270) this.d.f);
    }

    public final gu60 h(ci40 ci40Var, int i, z270 z270Var) {
        z270 z270Var2 = true == ci40Var.o() ? null : z270Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        if (ci40Var.equals(this.g.N1()) && i == this.g.G1()) {
            z = true;
        }
        long jW = 0;
        if (z270Var2 == null || !z270Var2.b()) {
            if (z) {
                jW = this.g.J1();
            } else if (!ci40Var.o()) {
                ci40Var.e(i, this.c, 0L).getClass();
                jW = vi50.w(0L);
            }
        } else if (z && this.g.D1() == z270Var2.b && this.g.F1() == z270Var2.c) {
            jW = this.g.L1();
        }
        return new gu60(jElapsedRealtime, ci40Var, i, z270Var2, jW, this.g.N1(), this.g.G1(), (z270) this.d.f, this.g.L1(), this.g.M1());
    }

    public final void i(gu60 gu60Var, int i, g750 g750Var) {
        this.e.put(i, gu60Var);
        q7c q7cVar = this.f;
        q7cVar.i(i, g750Var);
        q7cVar.h();
    }

    public final gu60 j(z270 z270Var) {
        this.g.getClass();
        ci40 ci40Var = z270Var == null ? null : (ci40) ((l260) this.d.e).get(z270Var);
        if (z270Var != null && ci40Var != null) {
            return h(ci40Var, ci40Var.n(z270Var.a, this.b).c, z270Var);
        }
        int iG1 = this.g.G1();
        ci40 ci40VarN1 = this.g.N1();
        if (iG1 >= ci40VarN1.c()) {
            ci40VarN1 = ci40.a;
        }
        return h(ci40VarN1, iG1, null);
    }

    public final gu60 k(int i, z270 z270Var) {
        x0 x0Var = this.g;
        x0Var.getClass();
        if (z270Var != null) {
            return ((ci40) ((l260) this.d.e).get(z270Var)) != null ? j(z270Var) : h(ci40.a, i, z270Var);
        }
        ci40 ci40VarN1 = x0Var.N1();
        if (i >= ci40VarN1.c()) {
            ci40VarN1 = ci40.a;
        }
        return h(ci40VarN1, i, null);
    }

    public final gu60 l() {
        return j((z270) this.d.h);
    }
}
