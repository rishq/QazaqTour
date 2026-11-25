package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qf9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf9(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        long j = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                hj30.i(j, rk5Var, p45.i0(7));
                break;
            case 1:
                num.getClass();
                d8j.k(j, rk5Var, p45.i0(1));
                break;
            case 2:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rj3.a(yg8.n(l7lVar, j, pwt.d(1.0f, 1.0f, 0.0f, 0.0f, 12)), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rj3.a(yg8.n(l7lVar, j, bb20.k), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qf9(long j, int i, byte b) {
        this.b = b;
        this.c = j;
    }
}
