package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class xez {
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int e = Integer.MAX_VALUE;
    public int f = Integer.MAX_VALUE;
    public boolean g = true;
    public boolean h = true;
    public sfg i;
    public sfg j;
    public sfg k;
    public sfg l;
    public sfg m;
    public int n;
    public int o;
    public sfg p;
    public wez q;
    public sfg r;
    public boolean s;
    public sfg t;
    public int u;
    public HashMap v;
    public HashSet w;

    public xez() {
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        this.i = cqsVar;
        this.j = cqsVar;
        this.k = cqsVar;
        this.l = cqsVar;
        this.m = cqsVar;
        this.n = Integer.MAX_VALUE;
        this.o = Integer.MAX_VALUE;
        this.p = cqsVar;
        this.q = wez.a;
        this.r = cqsVar;
        this.s = true;
        this.t = cqsVar;
        this.u = 0;
        this.v = new HashMap();
        this.w = new HashSet();
    }

    public yez a() {
        return new yez(this);
    }

    public xez b(int i) {
        Iterator it = this.v.values().iterator();
        while (it.hasNext()) {
            if (((vez) it.next()).a.c == i) {
                it.remove();
            }
        }
        return this;
    }

    public final void c(yez yezVar) {
        this.a = yezVar.a;
        this.b = yezVar.b;
        this.c = yezVar.c;
        this.d = yezVar.d;
        this.e = yezVar.e;
        this.f = yezVar.f;
        this.g = yezVar.g;
        this.h = yezVar.h;
        this.j = yezVar.j;
        this.i = yezVar.i;
        this.k = yezVar.k;
        this.l = yezVar.l;
        this.m = yezVar.m;
        this.n = yezVar.n;
        this.o = yezVar.o;
        this.p = yezVar.p;
        this.q = yezVar.q;
        this.r = yezVar.r;
        this.s = yezVar.t;
        this.t = yezVar.s;
        this.u = yezVar.u;
        this.w = new HashSet(yezVar.w);
        this.v = new HashMap(yezVar.v);
    }

    public xez d() {
        this.u = -3;
        return this;
    }

    public xez e(vez vezVar) {
        gbz gbzVar = vezVar.a;
        b(gbzVar.c);
        this.v.put(gbzVar, vezVar);
        return this;
    }

    public xez f() {
        return g(new String[0]);
    }

    public xez g(String... strArr) {
        nfg nfgVarS = sfg.s();
        for (String str : strArr) {
            str.getClass();
            nfgVarS.b(va20.R(str));
        }
        this.r = nfgVarS.g();
        this.s = false;
        return this;
    }

    public xez h() {
        this.s = false;
        return this;
    }

    public xez i(int i, boolean z) {
        HashSet hashSet = this.w;
        if (z) {
            hashSet.add(Integer.valueOf(i));
            return this;
        }
        hashSet.remove(Integer.valueOf(i));
        return this;
    }
}
