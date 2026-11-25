package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fbb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ hl4 c;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        hl4 hl4Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    hbb.d(hl4Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                hbb.d(hl4Var, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
