package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jl5 extends d53 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // defpackage.d53
    public final void c() {
        for (il5 il5Var : this.i.values()) {
            il5Var.a.b(il5Var.b);
        }
    }

    @Override // defpackage.d53
    public final void e() {
        for (il5 il5Var : this.i.values()) {
            il5Var.a.d(il5Var.b);
        }
    }

    @Override // defpackage.d53
    public void i() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((il5) it.next()).a.i();
        }
    }

    @Override // defpackage.d53
    public void o() {
        HashMap map = this.i;
        for (il5 il5Var : map.values()) {
            d53 d53Var = il5Var.a;
            hl5 hl5Var = il5Var.c;
            d53Var.n(il5Var.b);
            d53Var.q(hl5Var);
            d53Var.p(hl5Var);
        }
        map.clear();
    }

    public abstract ark s(Object obj, ark arkVar);

    public abstract void v(Object obj, d53 d53Var, avy avyVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [brk, gl5] */
    public final void w(final Integer num, d53 d53Var) {
        HashMap map = this.i;
        ln1.w(!map.containsKey(num));
        ?? r1 = new brk() { // from class: gl5
            @Override // defpackage.brk
            public final void a(d53 d53Var2, avy avyVar) {
                this.a.v(num, d53Var2, avyVar);
            }
        };
        hl5 hl5Var = new hl5(this, num);
        map.put(num, new il5(d53Var, r1, hl5Var));
        Handler handler = this.j;
        handler.getClass();
        d53Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = d53Var.c.c;
        drk drkVar = new drk();
        drkVar.a = handler;
        drkVar.b = hl5Var;
        copyOnWriteArrayList.add(drkVar);
        this.j.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = d53Var.d.c;
        jt9 jt9Var = new jt9();
        jt9Var.a = hl5Var;
        copyOnWriteArrayList2.add(jt9Var);
        tiq tiqVar = this.g;
        tiqVar.getClass();
        nl8 nl8Var = this.h;
        nl8Var.getClass();
        d53Var.j(r1, tiqVar, nl8Var);
        if (this.b.isEmpty()) {
            d53Var.b(r1);
        }
    }

    public long t(long j, Object obj) {
        return j;
    }

    public int u(int i, Object obj) {
        return i;
    }
}
