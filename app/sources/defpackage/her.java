package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class her {
    public final dte a;
    public final hgc b;
    public final xmx c;
    public final f1e d;

    public her(dte dteVar, hgc hgcVar, xmx xmxVar, f1e f1eVar) {
        dteVar.getClass();
        hgcVar.getClass();
        xmxVar.getClass();
        f1eVar.getClass();
        this.a = dteVar;
        this.b = hgcVar;
        this.c = xmxVar;
        this.d = f1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(b3r b3rVar, yk6 yk6Var) {
        ger gerVar;
        if (yk6Var instanceof ger) {
            gerVar = (ger) yk6Var;
            int i = gerVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gerVar.j = i - Level.ALL_INT;
            } else {
                gerVar = new ger(this, yk6Var);
            }
        } else {
            gerVar = new ger(this, yk6Var);
        }
        Object objA = gerVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gerVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objA);
            y2r y2rVar = b3rVar.a;
            ucr ucrVar = new ucr(this, b);
            ibc ibcVar = new ibc(new bpy(R.string.unlock_more_with_plus), new bpy(R.string.try_plus_free));
            gerVar.j = 1;
            objA = nw4.A(y2rVar, this.c, ucrVar, ibcVar, gerVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return new eer((cpy) objA, chj.Z(mnx.INSTANCE), ber.a);
    }
}
