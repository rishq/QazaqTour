package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r110 {
    public final x7s a;
    public final h210 b;
    public final to6 c;
    public final io6 d;
    public final yif e;
    public final kvf f;
    public final mxt g;
    public final dwe h;
    public final kpe i;
    public final e6x j;
    public final g1s k;
    public final e6x l;
    public final g1s m;
    public final e6x n;
    public final g1s o;
    public final e6x p;
    public final e6x q;
    public final e6x r;
    public final e6x s;
    public volatile int t;
    public volatile wer u;
    public volatile y1x v;

    public r110(x7s x7sVar, h210 h210Var, to6 to6Var, io6 io6Var, yif yifVar, kvf kvfVar, mxt mxtVar, dwe dweVar, kpe kpeVar) {
        x7sVar.getClass();
        h210Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        yifVar.getClass();
        kpeVar.getClass();
        this.a = x7sVar;
        this.b = h210Var;
        this.c = to6Var;
        this.d = io6Var;
        this.e = yifVar;
        this.f = kvfVar;
        this.g = mxtVar;
        this.h = dweVar;
        this.i = kpeVar;
        e6x e6xVarO = al6.O(new g210());
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(new d110(false, false));
        this.l = e6xVarO2;
        this.m = oo3.s(e6xVarO2);
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO3 = al6.O(bool);
        this.n = e6xVarO3;
        this.o = oo3.s(e6xVarO3);
        Continuation continuation = null;
        this.p = al6.O(null);
        this.q = al6.O(new ei9());
        this.r = al6.O(bool);
        this.s = al6.O(null);
        ln1.f0(to6Var, null, null, new e110((byte) 0, this, continuation), 3);
        ln1.f0(to6Var, null, null, new e110((byte) 1, this, continuation), 3);
    }

    public final void a(n03 n03Var) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        ei9 ei9Var;
        wer werVar;
        n03Var.getClass();
        if (n03Var instanceof k03) {
            e6x e6xVar = this.q;
            do {
                value4 = e6xVar.getValue();
                ei9Var = (ei9) value4;
                werVar = this.u;
            } while (!e6xVar.k(value4, ei9.a(ei9Var, false, n03Var, werVar != null ? new n3l(werVar.i) : null, 3)));
            return;
        }
        if (n03Var.equals(m03.a)) {
            e6x e6xVar2 = this.q;
            do {
                value3 = e6xVar2.getValue();
            } while (!e6xVar2.k(value3, ei9.a((ei9) value3, false, null, null, 14)));
        } else if (n03Var.equals(j03.a)) {
            e6x e6xVar3 = this.q;
            do {
                value2 = e6xVar3.getValue();
            } while (!e6xVar3.k(value2, ei9.a((ei9) value2, false, null, null, 13)));
        } else {
            if (!n03Var.equals(l03.a)) {
                k530.a();
                return;
            }
            e6x e6xVar4 = this.r;
            do {
                value = e6xVar4.getValue();
                ((Boolean) value).getClass();
            } while (!e6xVar4.k(value, Boolean.FALSE));
        }
    }

    public final void b() {
        Object value;
        this.t++;
        if (this.t == 3) {
            this.t = 0;
            e6x e6xVar = this.j;
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, g210.a((g210) value, null, null, false, true, null, 23)));
        }
    }

    public final void c() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        e6x e6xVar3;
        Object value3;
        e6x e6xVar4;
        Object value4;
        e6x e6xVar5;
        Object value5;
        do {
            e6xVar = this.p;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, null));
        do {
            e6xVar2 = this.q;
            value2 = e6xVar2.getValue();
        } while (!e6xVar2.k(value2, new ei9()));
        do {
            e6xVar3 = this.j;
            value3 = e6xVar3.getValue();
        } while (!e6xVar3.k(value3, g210.a((g210) value3, null, isg.H(new z110[0]), false, false, null, 28)));
        do {
            e6xVar4 = this.r;
            value4 = e6xVar4.getValue();
            ((Boolean) value4).getClass();
        } while (!e6xVar4.k(value4, Boolean.FALSE));
        do {
            e6xVar5 = this.l;
            value5 = e6xVar5.getValue();
        } while (!e6xVar5.k(value5, new d110(false, false)));
    }
}
