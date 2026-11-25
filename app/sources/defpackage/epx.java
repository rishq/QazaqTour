package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class epx implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hpx c;

    public /* synthetic */ epx(hpx hpxVar, byte b) {
        this.b = b;
        this.c = hpxVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        hpx hpxVar = this.c;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    Object objA = hpxVar.a(continuation);
                    return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
                }
                hpxVar.i.l(null);
                return Unit.a;
            default:
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue == 0) {
                    return Unit.a;
                }
                zt9 zt9Var = (zt9) hpxVar.c.c;
                tfj.i(((ofy) zt9Var.e).a(), "NavigatorTrailTrackingRepository", "tracking navigator trail ".concat(v30.d(jLongValue)), null, 12);
                Object objK0 = ln1.K0((io6) zt9Var.f, new pa1(zt9Var, jLongValue, null, (byte) 22), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                return objK0 == vo6Var ? objK0 : Unit.a;
        }
    }
}
