package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cte implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sjx c;
    public final /* synthetic */ dte d;

    public /* synthetic */ cte(sjx sjxVar, dte dteVar, byte b) {
        this.b = b;
        this.c = sjxVar;
        this.d = dteVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object b3rVar;
        byte b = this.b;
        dte dteVar = this.d;
        sjx sjxVar = this.c;
        switch (b) {
            case 0:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                onx onxVar = ws10Var.i().a;
                lnx lnxVar = lnx.INSTANCE;
                mnx mnxVar = mnx.INSTANCE;
                cte cteVar = new cte(sjxVar, dteVar, (byte) 1);
                y2r y2rVar = (y2r) cteVar.invoke(lnxVar);
                y2r y2rVar2 = (y2r) cteVar.invoke(mnxVar);
                y2r.Companion.getClass();
                x2r x2rVarE = o2r.e(mnxVar);
                if (!ws10Var.t()) {
                    return c3r.a;
                }
                onx.Companion.getClass();
                if (inx.f(onxVar)) {
                    b3rVar = new e3r(y2rVar, null);
                } else {
                    if (onxVar.equals(lnxVar)) {
                        return new d3r(x2rVarE, null);
                    }
                    b3rVar = new b3r(y2rVar2, y2rVar);
                }
                return b3rVar;
            default:
                uye uyeVar = dteVar.e;
                nnx nnxVar = (nnx) obj;
                nnxVar.getClass();
                if (Intrinsics.f(sjxVar, pjx.b)) {
                    y2r.Companion.getClass();
                    if (nnxVar.equals(mnx.INSTANCE)) {
                        return new r2r("com.qazaqtour.plus.int", "introprice", "");
                    }
                    if (nnxVar.equals(lnx.INSTANCE)) {
                        return new r2r("com.qazaqtour.peak.int", "introprice", "");
                    }
                    k530.a();
                    return null;
                }
                if (Intrinsics.f(sjxVar, qjx.b)) {
                    y2r.Companion.getClass();
                    return o2r.e(nnxVar);
                }
                if (!Intrinsics.f(sjxVar, rjx.b)) {
                    k530.a();
                    return null;
                }
                y2r.Companion.getClass();
                if (nnxVar.equals(mnx.INSTANCE)) {
                    return new u2r("com.qazaqtour.plus.int", new h20(uyeVar.a(nnxVar)).a);
                }
                if (nnxVar.equals(lnx.INSTANCE)) {
                    return new u2r("com.qazaqtour.peak.int", new h20(uyeVar.a(nnxVar)).a);
                }
                k530.a();
                return null;
        }
    }
}
