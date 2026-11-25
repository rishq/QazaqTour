package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tnl {
    public static final /* synthetic */ dgh[] c = {new khl(tnl.class, "cachedValue", "getCachedValue()Z", 0)};
    public final hgc a;
    public final v0s b;

    public tnl(hgc hgcVar, ozq ozqVar) {
        hgcVar.getClass();
        ozqVar.getClass();
        this.a = hgcVar;
        this.b = ozqVar.c(rnl.b, Boolean.valueOf(ggc.NavFlexMap.getClientDefaultValue()), kzq.Apply);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        snl snlVar;
        if (yk6Var instanceof snl) {
            snlVar = (snl) yk6Var;
            int i = snlVar.k;
            if ((i & Level.ALL_INT) != 0) {
                snlVar.k = i - Level.ALL_INT;
            } else {
                snlVar = new snl(this, yk6Var);
            }
        } else {
            snlVar = new snl(this, yk6Var);
        }
        Object objB = snlVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = snlVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            ggc ggcVar = ggc.NavFlexMap;
            snlVar.h = this;
            snlVar.k = 1;
            objB = this.a.b(ggcVar, snlVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = snlVar.h;
            hzg.W(objB);
        }
        Boolean bool = (Boolean) objB;
        bool.getClass();
        this.b.setValue(this, c[0], bool);
        return Unit.a;
    }
}
