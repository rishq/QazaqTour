package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h2r {
    public final k98 a;
    public final ozq b;
    public final g4y c;
    public final ofy d;

    public h2r(k98 k98Var, ozq ozqVar, g4y g4yVar, ofy ofyVar) {
        k98Var.getClass();
        ozqVar.getClass();
        g4yVar.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ozqVar;
        this.c = g4yVar;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Comparable a(c2r c2rVar, yk6 yk6Var) {
        g2r g2rVar;
        if (yk6Var instanceof g2r) {
            g2rVar = (g2r) yk6Var;
            int i = g2rVar.k;
            if ((i & Level.ALL_INT) != 0) {
                g2rVar.k = i - Level.ALL_INT;
            } else {
                g2rVar = new g2r(this, yk6Var);
            }
        } else {
            g2rVar = new g2r(this, yk6Var);
        }
        Object objJ = g2rVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g2rVar.k;
        if (i2 == 0) {
            hzg.W(objJ);
            g2rVar.h = c2rVar;
            g2rVar.k = 1;
            c2rVar.getClass();
            objJ = p9q.J(this.a, new d0r(rr4.l("PlusFeaturePreviewDataStoreKey", c2rVar.name())), Boolean.FALSE, new xb8((byte) 16), g2rVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c2rVar = g2rVar.h;
            hzg.W(objJ);
        }
        return new wu9(!((Boolean) objJ).booleanValue() ? c2rVar.m42getInitialDurationUwyO8pc() : c2rVar.m43getSubsequentDurationUwyO8pc());
    }

    public final String b(z1r z1rVar) {
        z1rVar.getClass();
        Object objA = this.b.a(new t9(d6e.m(z1rVar.name(), "TokenKey"), (byte) 3), "", kzq.Apply);
        if (StringsKt.T((String) objA)) {
            objA = null;
        }
        String str = (String) objA;
        tfj.i(this.d.a(), "PremiumFeaturePreviewRepository", rr4.l("getStoredAuthToken: token=", str), null, 12);
        return str;
    }

    public final Object c(c2r c2rVar, boolean z, yk6 yk6Var) {
        c2rVar.getClass();
        Object objL = p9q.L(this.a, new d0r(rr4.l("PlusFeaturePreviewDataStoreKey", c2rVar.name())), Boolean.valueOf(z), new egn((Object) this, (byte) 25), yk6Var);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }
}
