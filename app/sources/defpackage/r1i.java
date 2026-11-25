package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r1i implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gh5 c;

    public /* synthetic */ r1i(gh5 gh5Var, int i) {
        this.b = (byte) 0;
        this.c = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                e78.a(gh5Var, rk5Var, p45.i0(7));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var.invoke(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var.invoke(Boolean.TRUE, wceVar2, 6);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ r1i(gh5 gh5Var, byte b) {
        this.b = b;
        this.c = gh5Var;
    }
}
