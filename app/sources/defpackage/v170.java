package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v170 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final m370 c = new m370(new CopyOnWriteArrayList(), null);
    public final m330 d = new m330(new CopyOnWriteArrayList(), null, false, 26);
    public Looper e;
    public ci40 f;
    public ix60 g;

    public void a(y270 y270Var) {
        j470 j470Var = (j470) y270Var;
        if (j470Var.t) {
            for (n470 n470Var : j470Var.q) {
                n470Var.l();
                if (n470Var.z != null) {
                    n470Var.z = null;
                    n470Var.e = null;
                }
            }
        }
        mq50 mq50Var = j470Var.i;
        exs exsVar = (exs) mq50Var.c;
        p670 p670Var = (p670) mq50Var.d;
        if (p670Var != null) {
            p670Var.a(true);
        }
        exsVar.execute(new s370(j470Var, (byte) 3));
        ((y060) exsVar.d).mo635a(exsVar.c);
        j470Var.n.removeCallbacksAndMessages(null);
        j470Var.o = null;
        j470Var.L = true;
    }

    public abstract y270 b(z270 z270Var, m670 m670Var, long j);

    public abstract o040 c();

    public final void e(a370 a370Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(a370Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        f();
    }

    public final void g(a370 a370Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(a370Var);
        if (zIsEmpty) {
            h();
        }
    }

    public final void i(a370 a370Var, qe60 qe60Var, ix60 ix60Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        i150.d(z);
        this.g = ix60Var;
        ci40 ci40Var = this.f;
        this.a.add(a370Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(a370Var);
            j(qe60Var);
        } else if (ci40Var != null) {
            g(a370Var);
            a370Var.a(this, ci40Var);
        }
    }

    public abstract void j(qe60 qe60Var);

    public final void k(ci40 ci40Var) {
        this.f = ci40Var;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((a370) arrayList.get(i)).a(this, ci40Var);
        }
    }

    public final void l(a370 a370Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(a370Var);
        if (!arrayList.isEmpty()) {
            e(a370Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        m();
    }

    public final void n(v070 v070Var) {
        CopyOnWriteArrayList<u070> copyOnWriteArrayList = (CopyOnWriteArrayList) this.d.d;
        for (u070 u070Var : copyOnWriteArrayList) {
            if (u070Var.a == v070Var) {
                copyOnWriteArrayList.remove(u070Var);
            }
        }
    }

    public final void o(n370 n370Var) {
        CopyOnWriteArrayList<l370> copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.b;
        for (l370 l370Var : copyOnWriteArrayList) {
            if (l370Var.b == n370Var) {
                copyOnWriteArrayList.remove(l370Var);
            }
        }
    }

    public abstract void p(o040 o040Var);

    public void d() {
    }

    public void f() {
    }

    public void h() {
    }

    public void m() {
    }

    public void q() {
    }

    public void r() {
    }
}
