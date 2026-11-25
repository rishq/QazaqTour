package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uql {
    public final itj a;
    public final pxm b;
    public final faj c;
    public final zt9 d;
    public final io6 e;
    public final p7o f;
    public final eql g;
    public final ijc h;
    public final tuc i;
    public final ofy j;
    public final s9 k;
    public final hz0 l;
    public final qf4 m;
    public final wv n;
    public final und o;
    public final e6x p;
    public final g1s q;
    public final e6x r;
    public final g1s s;
    public final e6x t;
    public final e6x u;
    public final e6x v;

    public uql(itj itjVar, pxm pxmVar, faj fajVar, zt9 zt9Var, io6 io6Var, p7o p7oVar, eql eqlVar, ijc ijcVar, tuc tucVar, ofy ofyVar, s9 s9Var, hz0 hz0Var, qf4 qf4Var, wv wvVar, und undVar) {
        itjVar.getClass();
        fajVar.getClass();
        io6Var.getClass();
        p7oVar.getClass();
        ofyVar.getClass();
        s9Var.getClass();
        hz0Var.getClass();
        undVar.getClass();
        this.a = itjVar;
        this.b = pxmVar;
        this.c = fajVar;
        this.d = zt9Var;
        this.e = io6Var;
        this.f = p7oVar;
        this.g = eqlVar;
        this.h = ijcVar;
        this.i = tucVar;
        this.j = ofyVar;
        this.k = s9Var;
        this.l = hz0Var;
        this.m = qf4Var;
        this.n = wvVar;
        this.o = undVar;
        e6x e6xVarO = al6.O(new gql(false, new bpy(R.string.navigator_free_blue_dot_detected_description)));
        this.p = e6xVarO;
        this.q = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.r = e6xVarO2;
        this.s = oo3.s(e6xVarO2);
        this.t = al6.O(Boolean.FALSE);
        e6x e6xVarO3 = al6.O(null);
        this.u = e6xVarO3;
        this.v = e6xVarO3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(wpl wplVar, yk6 yk6Var) {
        oql oqlVar;
        e6x e6xVar;
        Object value;
        bpy bpyVar;
        if (yk6Var instanceof oql) {
            oqlVar = (oql) yk6Var;
            int i = oqlVar.j;
            if ((i & Level.ALL_INT) != 0) {
                oqlVar.j = i - Level.ALL_INT;
            } else {
                oqlVar = new oql(this, yk6Var);
            }
        } else {
            oqlVar = new oql(this, yk6Var);
        }
        oql oqlVar2 = oqlVar;
        Object objG = oqlVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oqlVar2.j;
        if (i2 == 0) {
            hzg.W(objG);
            if (Intrinsics.f(wplVar, vpl.a)) {
                do {
                    e6xVar = this.p;
                    value = e6xVar.getValue();
                    gql gqlVar = (gql) value;
                    ws10 ws10Var = this.k.a.k;
                    ws10Var.getClass();
                    boolean zS = ws10Var.s();
                    if (zS) {
                        bpyVar = new bpy(R.string.navigator_free_blue_dot_detected_description);
                    } else {
                        if (zS) {
                            k530.a();
                            return null;
                        }
                        bpyVar = new bpy(R.string.navigator_paid_blue_dot_detected_description);
                    }
                    gqlVar.getClass();
                } while (!e6xVar.k(value, new gql(true, bpyVar)));
                Boolean bool = Boolean.TRUE;
                e6x e6xVar2 = this.t;
                e6xVar2.getClass();
                e6xVar2.m(null, bool);
            } else if (wplVar instanceof upl) {
                upl uplVar = (upl) wplVar;
                long j = uplVar.a;
                double d = uplVar.b;
                oqlVar2.j = 1;
                objG = this.h.g(j, d, oqlVar2);
                if (objG == vo6Var) {
                    return vo6Var;
                }
            } else if (wplVar != null) {
                k530.a();
                return null;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objG);
        dhm dhmVar = (dhm) objG;
        if (dhmVar != null) {
            e6x e6xVar3 = this.r;
            e6xVar3.getClass();
            e6xVar3.m(null, dhmVar);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        tql tqlVar;
        dhm dhmVar;
        if (yk6Var instanceof tql) {
            tqlVar = (tql) yk6Var;
            int i = tqlVar.k;
            if ((i & Level.ALL_INT) != 0) {
                tqlVar.k = i - Level.ALL_INT;
            } else {
                tqlVar = new tql(this, yk6Var);
            }
        } else {
            tqlVar = new tql(this, yk6Var);
        }
        Object obj = tqlVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tqlVar.k;
        e6x e6xVar = this.r;
        if (i2 == 0) {
            hzg.W(obj);
            dhm dhmVar2 = (dhm) e6xVar.getValue();
            if (dhmVar2 != null) {
                long j = dhmVar2.a;
                tqlVar.h = dhmVar2;
                tqlVar.k = 1;
                if (this.i.B(j, tqlVar) == vo6Var) {
                    return vo6Var;
                }
                dhmVar = dhmVar2;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        dhmVar = tqlVar.h;
        hzg.W(obj);
        this.l.b(new jf3(ud0.MarkAsCompleted, new Long(dhmVar.a)));
        e6xVar.l(null);
        bpy bpyVar = new bpy(R.string.navigator_marked_trail_as_completed);
        e6x e6xVar2 = this.u;
        e6xVar2.getClass();
        e6xVar2.m(null, bpyVar);
        return Unit.a;
    }
}
