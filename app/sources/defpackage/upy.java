package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class upy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uw2 c;

    public /* synthetic */ upy(uw2 uw2Var) {
        this.b = (byte) 0;
        this.c = uw2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        uw2 uw2Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    iaj.g(uw2Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                num.getClass();
                iaj.g(uw2Var, rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                iaj.a(uw2Var, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ upy(uw2 uw2Var, int i, byte b) {
        this.b = b;
        this.c = uw2Var;
    }
}
