package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wpn extends bl20 {
    public static final long x;
    public static final /* synthetic */ int y = 0;
    public final kpe c;
    public final g830 d;
    public final dsn e;
    public final fvn f;
    public final ene g;
    public final tuc h;
    public final xvn i;
    public final zct j;
    public final aa9 k;
    public final c6x l;
    public final g1s m;
    public final e6x n;
    public final g1s o;
    public final m4w p;
    public final e1s q;
    public final e6x r;
    public final e6x s;
    public final e6x t;
    public final s4j u;
    public final g1s v;
    public final e1s w;

    static {
        vu9 vu9Var = wu9.c;
        x = bb20.G0(5, cv9.SECONDS);
    }

    public wpn(kpe kpeVar, g830 g830Var, dsn dsnVar, fvn fvnVar, ene eneVar, tuc tucVar, kx50 kx50Var, xvn xvnVar, zct zctVar, aa9 aa9Var) {
        kpeVar.getClass();
        g830Var.getClass();
        dsnVar.getClass();
        eneVar.getClass();
        zctVar.getClass();
        this.c = kpeVar;
        this.d = g830Var;
        this.e = dsnVar;
        this.f = fvnVar;
        this.g = eneVar;
        this.h = tucVar;
        this.i = xvnVar;
        this.j = zctVar;
        this.k = aa9Var;
        this.l = zctVar.offlineRetryStateFlow(a930.G(this));
        e6x e6xVar = eneVar.c;
        rwj rwjVar = new rwj(oo3.s(e6xVar), (byte) 9);
        mr4 mr4VarG = a930.G(this);
        lxm lxmVarA = eneVar.a();
        jxm jxmVar = jxm.c;
        this.m = oo3.U(rwjVar, mr4VarG, i5w.a, Boolean.valueOf(Intrinsics.f(lxmVarA, jxmVar)));
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        byte b = 0;
        byte b2 = 7;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.p = m4wVarC;
        this.q = oo3.r(m4wVarC);
        this.r = al6.O(null);
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO2 = al6.O(bool);
        this.s = e6xVarO2;
        this.t = al6.O(bool);
        byte b3 = 27;
        this.u = new s4j(e6xVarO2, this, b3);
        this.v = oo3.U(kx50Var.l(), a930.G(this), new t4x(0L, Long.MAX_VALUE), null);
        jnn jnnVar = (jnn) dsnVar;
        this.w = nw4.r(new vpn(new s4j(new eto(new gb1(new tck(jnnVar, b3), continuation, b2), new o0p(20, 0, 0, 58), new swf(jnnVar)).e, jnnVar, (byte) 26), b), a930.G(this));
        uq50.O(new ced(new qm(new Pair(jxmVar, jxmVar), oo3.s(e6xVar), new e6m(3, continuation, b2), (byte) 5), new hpn(this, continuation, b), (byte) 2), a930.G(this));
        ln1.f0(a930.G(this), null, null, new ibd(this, continuation, (byte) 17), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(boolean z, boolean z2, boolean z3, cpn cpnVar, yk6 yk6Var) {
        jpn jpnVar;
        if (yk6Var instanceof jpn) {
            jpnVar = (jpn) yk6Var;
            int i = jpnVar.m;
            if ((i & Level.ALL_INT) != 0) {
                jpnVar.m = i - Level.ALL_INT;
            } else {
                jpnVar = new jpn(this, yk6Var);
            }
        } else {
            jpnVar = new jpn(this, yk6Var);
        }
        Object objA = jpnVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = jpnVar.m;
        if (i2 == 0) {
            hzg.W(objA);
            if (z) {
                return z2 ? new xpn(cpnVar) : new zpn(igj.c);
            }
            ife ifeVar = ife.b;
            jpnVar.j = cpnVar;
            jpnVar.h = z2;
            jpnVar.i = z3;
            jpnVar.m = 1;
            objA = this.c.a(ifeVar, jpnVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = jpnVar.i;
            z2 = jpnVar.h;
            cpnVar = jpnVar.j;
            hzg.W(objA);
        }
        i1r i1rVar = (i1r) objA;
        Pair pair = new Pair(Boolean.valueOf(z2), Boolean.valueOf(z3));
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        if (pair.equals(new Pair(bool, bool2))) {
            return new xpn(cpnVar);
        }
        if (pair.equals(new Pair(bool, bool))) {
            return new ypn(cpnVar, i1rVar);
        }
        if (pair.equals(new Pair(bool2, bool2))) {
            return new zpn(new hgj(i1rVar));
        }
        if (pair.equals(new Pair(bool2, bool))) {
            return new zpn(new ggj(i1rVar));
        }
        k530.f("Not possible on an exhaustive switch statement");
        return null;
    }
}
