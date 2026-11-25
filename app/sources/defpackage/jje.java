package defpackage;

import ch.qos.logback.classic.Level;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jje {
    public final oil a = uq50.f();
    public final HashMap b = new HashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(double d, double d2, double d3, rje rjeVar, yk6 yk6Var) {
        hje hjeVar;
        gje gjeVar;
        oil oilVar;
        rje rjeVar2;
        if (yk6Var instanceof hje) {
            hjeVar = (hje) yk6Var;
            int i = hjeVar.m;
            if ((i & Level.ALL_INT) != 0) {
                hjeVar.m = i - Level.ALL_INT;
            } else {
                hjeVar = new hje(this, yk6Var);
            }
        } else {
            hjeVar = new hje(this, yk6Var);
        }
        Object obj = hjeVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hjeVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            wie wieVar = wie.TenMeters;
            gje gjeVar2 = new gje(uf30.G(d, wieVar), uf30.G(d2, wieVar), gmk.a(d3));
            hjeVar.h = rjeVar;
            hjeVar.i = gjeVar2;
            oil oilVar2 = this.a;
            hjeVar.j = oilVar2;
            hjeVar.m = 1;
            if (oilVar2.a(hjeVar) == vo6Var) {
                return vo6Var;
            }
            gjeVar = gjeVar2;
            oilVar = oilVar2;
            rjeVar2 = rjeVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = hjeVar.j;
            gjeVar = hjeVar.i;
            rjeVar2 = hjeVar.h;
            hzg.W(obj);
        }
        try {
            this.b.put(gjeVar, rjeVar2);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(double d, double d2, double d3, yk6 yk6Var) {
        ije ijeVar;
        double d4;
        double d5;
        double d6;
        oil oilVar;
        if (yk6Var instanceof ije) {
            ijeVar = (ije) yk6Var;
            int i = ijeVar.n;
            if ((i & Level.ALL_INT) != 0) {
                ijeVar.n = i - Level.ALL_INT;
            } else {
                ijeVar = new ije(this, yk6Var);
            }
        } else {
            ijeVar = new ije(this, yk6Var);
        }
        Object obj = ijeVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ijeVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.a;
            ijeVar.k = oilVar2;
            ijeVar.h = d;
            ijeVar.i = d2;
            d4 = d3;
            ijeVar.j = d4;
            ijeVar.n = 1;
            if (oilVar2.a(ijeVar) == vo6Var) {
                return vo6Var;
            }
            d5 = d;
            d6 = d2;
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d7 = ijeVar.j;
            d6 = ijeVar.i;
            d5 = ijeVar.h;
            oilVar = ijeVar.k;
            hzg.W(obj);
            d4 = d7;
        }
        try {
            HashMap map = this.b;
            wie wieVar = wie.TenMeters;
            return (rje) map.get(new gje(uf30.G(d5, wieVar), uf30.G(d6, wieVar), gmk.a(d4)));
        } finally {
            oilVar.c(null);
        }
    }
}
