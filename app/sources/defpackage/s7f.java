package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s7f extends bl20 {
    public static final eke s = new eke(2.0d, 1.5d);
    public final z3t c;
    public final io6 d;
    public final io6 e;
    public final ofy f;
    public final iib g;
    public final yif h;
    public final g2k i;
    public final s9 j;
    public final g1s k;
    public final e6x l;
    public final e6x m;
    public y1x n;
    public dke o;
    public final e6x p;
    public final g1s q;
    public final g1s r;

    public s7f(z3t z3tVar, io6 io6Var, io6 io6Var2, ofy ofyVar, iib iibVar, yif yifVar, g2k g2kVar, s9 s9Var) {
        z3tVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        ofyVar.getClass();
        yifVar.getClass();
        s9Var.getClass();
        this.c = z3tVar;
        this.d = io6Var;
        this.e = io6Var2;
        this.f = ofyVar;
        this.g = iibVar;
        this.h = yifVar;
        this.i = g2kVar;
        this.j = s9Var;
        this.k = oo3.U(new ubk(iibVar.b.g(ynl.h), (byte) 4), a930.G(this), i5w.a(2), Boolean.FALSE);
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.l = e6xVarO;
        e6x e6xVarO2 = al6.O(null);
        this.m = e6xVarO2;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO3 = al6.O(aaaVar);
        this.p = e6xVarO3;
        w8b w8bVar = new w8b(e6xVarO2, (byte) 3);
        vu9 vu9Var = wu9.c;
        byte b = 5;
        ycd ycdVarG = p45.G(j740.v(ued.c(j740.v(new w8b(new qm(continuation, o41.u(w8bVar, bb20.H0(500L, cv9.MILLISECONDS)), new fd(3, continuation, (byte) 18), b), (byte) 3)), new fo7(continuation, this, b))), io6Var2);
        mr4 mr4VarG = a930.G(this);
        t4x t4xVarA = i5w.a(2);
        y9a y9aVar = y9a.b;
        g1s g1sVarU = oo3.U(ycdVarG, mr4VarG, t4xVarA, y9aVar);
        this.q = g1sVarU;
        this.r = oo3.U(p45.G(j740.v(ut3.g0(g1sVarU, e6xVarO, e6xVarO3, new hx1(this, continuation, (byte) 2))), io6Var2), a930.G(this), i5w.a(2), new o7f(y9aVar, null, null));
        ln1.f0(a930.G(this), io6Var, null, new ibd(this, continuation, (byte) 4), 2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object B6(dke dkeVar, Continuation continuation) {
        q7f q7fVar;
        Object objC;
        if (continuation instanceof q7f) {
            q7fVar = (q7f) continuation;
            int i = q7fVar.k;
            if ((i & Level.ALL_INT) != 0) {
                q7fVar.k = i - Level.ALL_INT;
            } else {
                q7fVar = new q7f(this, continuation);
            }
        } else {
            q7fVar = new q7f(this, continuation);
        }
        q7f q7fVar2 = q7fVar;
        Object obj = q7fVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q7fVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            rie rieVar = dkeVar.c;
            vie vieVar = rieVar.a;
            double d = vieVar.b;
            vie vieVar2 = rieVar.d;
            double d2 = vieVar2.b;
            double d3 = vieVar.c;
            double d4 = vieVar2.c;
            q7fVar2.h = dkeVar;
            q7fVar2.k = 1;
            objC = ((k4t) this.c).c(d, d2, d3, d4, 30, q7fVar2);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dkeVar = q7fVar2.h;
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (!(objC instanceof fct)) {
            this.o = dkeVar;
        }
        Throwable thB = gct.b(objC);
        if (thB != null) {
            tfj.k(this.f.a(), "GroundReportsViewModel", "Failed to fetch condition reports for bounds", thB, null, null, 24);
        }
        return Unit.a;
    }

    public final void C6(v6f v6fVar) {
        e6x e6xVar;
        Object value;
        Object p7fVar;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
            p7fVar = null;
            if (v6fVar != null) {
                for (Object obj : (Iterable) this.q.b.getValue()) {
                    Long l = ((no5) obj).d;
                    long j = v6fVar.i;
                    if (l != null && l.longValue() == j) {
                        p7fVar = obj;
                        break;
                    }
                }
                p7fVar = new p7f(v6fVar, (no5) p7fVar);
            }
        } while (!e6xVar.k(value, p7fVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(yk6 yk6Var) {
        r7f r7fVar;
        Object objC;
        if (yk6Var instanceof r7f) {
            r7fVar = (r7f) yk6Var;
            int i = r7fVar.j;
            if ((i & Level.ALL_INT) != 0) {
                r7fVar.j = i - Level.ALL_INT;
            } else {
                r7fVar = new r7f(this, yk6Var);
            }
        } else {
            r7fVar = new r7f(this, yk6Var);
        }
        Object objA = r7fVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r7fVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            r7fVar.j = 1;
            objA = this.g.a(r7fVar);
            if (objA != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    hzg.W(objA);
                    return objA;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            qlo qloVar = qlo.GroundReportsOverlay;
            r7fVar.j = 3;
            objC = this.i.c(qloVar, r7fVar);
            if (objC != vo6Var) {
                return vo6Var;
            }
            return objC;
        }
        return Boolean.FALSE;
        if (((Boolean) objA).booleanValue()) {
            wee weeVar = wee.b;
            r7fVar.j = 2;
            objA = ((zif) this.h).b(weeVar, r7fVar);
            if (objA != vo6Var) {
                if (((Boolean) objA).booleanValue()) {
                    qlo qloVar2 = qlo.GroundReportsOverlay;
                    r7fVar.j = 3;
                    objC = this.i.c(qloVar2, r7fVar);
                    if (objC != vo6Var) {
                        return objC;
                    }
                }
            }
            return vo6Var;
        }
        return Boolean.FALSE;
    }
}
