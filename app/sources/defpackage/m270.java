package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m270 extends v170 {
    public final HashMap h = new HashMap();
    public Handler i;
    public qe60 j;

    @Override // defpackage.v170
    public final void f() {
        for (l270 l270Var : this.h.values()) {
            l270Var.a.e(l270Var.b);
        }
    }

    @Override // defpackage.v170
    public final void h() {
        for (l270 l270Var : this.h.values()) {
            l270Var.a.g(l270Var.b);
        }
    }

    @Override // defpackage.v170
    public void m() {
        HashMap map = this.h;
        for (l270 l270Var : map.values()) {
            v170 v170Var = l270Var.a;
            k270 k270Var = l270Var.c;
            v170Var.l(l270Var.b);
            v170Var.o(k270Var);
            v170Var.n(k270Var);
        }
        map.clear();
    }

    public abstract void s(Object obj, v170 v170Var, ci40 ci40Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [a370, j270] */
    public final void t(final Integer num, v170 v170Var) {
        HashMap map = this.h;
        i150.d(!map.containsKey(num));
        ?? r1 = new a370() { // from class: j270
            @Override // defpackage.a370
            public final void a(v170 v170Var2, ci40 ci40Var) {
                this.a.s(num, v170Var2, ci40Var);
            }
        };
        k270 k270Var = new k270(this, num);
        map.put(num, new l270(v170Var, r1, k270Var));
        Handler handler = this.i;
        handler.getClass();
        ((CopyOnWriteArrayList) v170Var.c.b).add(new l370(handler, k270Var));
        this.i.getClass();
        ((CopyOnWriteArrayList) v170Var.d.d).add(new u070(k270Var));
        qe60 qe60Var = this.j;
        ix60 ix60Var = this.g;
        i150.c(ix60Var);
        v170Var.i(r1, qe60Var, ix60Var);
        if (this.b.isEmpty()) {
            v170Var.e(r1);
        }
    }

    public abstract z270 w(Object obj, z270 z270Var);

    public void u(Object obj) {
    }

    public void v(long j, Object obj) {
    }
}
