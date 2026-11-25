package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d53 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kt9 c;
    public final kt9 d;
    public Looper e;
    public avy f;
    public tiq g;
    public nl8 h;

    public d53() {
        int i = 0;
        ark arkVar = null;
        this.c = new kt9(new CopyOnWriteArrayList(), i, arkVar);
        this.d = new kt9(new CopyOnWriteArrayList(), i, arkVar);
    }

    public abstract uqk a(ark arkVar, mq50 mq50Var, long j);

    public final void b(brk brkVar) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(brkVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        c();
    }

    public final void d(brk brkVar) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(brkVar);
        if (zIsEmpty) {
            e();
        }
    }

    public avy f() {
        return null;
    }

    public abstract hqk g();

    public boolean h() {
        return true;
    }

    public final void j(brk brkVar, tiq tiqVar, nl8 nl8Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        ln1.w(looper == null || looper == looperMyLooper);
        this.g = tiqVar;
        this.h = nl8Var;
        avy avyVar = this.f;
        this.a.add(brkVar);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(brkVar);
            nl8Var.getClass();
            k(nl8Var);
            return;
        }
        if (avyVar != null) {
            d(brkVar);
            brkVar.a(this, avyVar);
        }
    }

    public abstract void k(nl8 nl8Var);

    public final void l(avy avyVar) {
        this.f = avyVar;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((brk) it.next()).a(this, avyVar);
        }
    }

    public void m(uqk uqkVar) {
        lvf lvfVar = (lvf) uqkVar;
        lvfVar.c.f.remove(lvfVar);
        for (jwf jwfVar : lvfVar.u) {
            if (jwfVar.E) {
                for (iwf iwfVar : jwfVar.w) {
                    iwfVar.j();
                    pxm pxmVar = iwfVar.h;
                    if (pxmVar != null) {
                        pxmVar.A(iwfVar.e);
                        iwfVar.h = null;
                        iwfVar.g = null;
                    }
                }
            }
            gvf gvfVar = jwfVar.e;
            int iQ = gvfVar.s.q();
            mn8 mn8Var = gvfVar.g;
            Uri uriB = gvfVar.e[iQ].b();
            ln8 ln8Var = (ln8) mn8Var.e.get(uriB);
            if (ln8Var != null) {
                HashMap map = ln8Var.b;
                ln1.F(map.containsKey(uriB));
                kn8 kn8Var = (kn8) map.get(uriB);
                kn8Var.getClass();
                kn8Var.m = false;
            }
            gvfVar.o = null;
            jwfVar.k.z(jwfVar);
            jwfVar.s.removeCallbacksAndMessages(null);
            jwfVar.I = true;
            jwfVar.t.clear();
        }
        lvfVar.r = null;
    }

    public final void n(brk brkVar) {
        ArrayList arrayList = this.a;
        arrayList.remove(brkVar);
        if (!arrayList.isEmpty()) {
            b(brkVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        o();
    }

    public abstract void o();

    public final void p(lt9 lt9Var) {
        CopyOnWriteArrayList<jt9> copyOnWriteArrayList = this.d.c;
        for (jt9 jt9Var : copyOnWriteArrayList) {
            if (jt9Var.a == lt9Var) {
                copyOnWriteArrayList.remove(jt9Var);
            }
        }
    }

    public final void q(erk erkVar) {
        CopyOnWriteArrayList<drk> copyOnWriteArrayList = this.c.c;
        for (drk drkVar : copyOnWriteArrayList) {
            if (drkVar.b == erkVar) {
                copyOnWriteArrayList.remove(drkVar);
            }
        }
    }

    public abstract void r(hqk hqkVar);

    public void c() {
    }

    public void e() {
    }

    public void i() {
    }
}
