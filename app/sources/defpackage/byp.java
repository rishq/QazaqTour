package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class byp implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ byp(int i, gh5 gh5Var, int i2) {
        this.b = (byte) 1;
        this.c = i;
        this.d = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        gh5 gh5Var = this.d;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                z7j.g(gh5Var, rk5Var, p45.i0(i | 1));
                break;
            case 1:
                num.getClass();
                shj.u(i, gh5Var, rk5Var, p45.i0(49));
                break;
            default:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var.invoke(Integer.valueOf(i), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ byp(gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.d = gh5Var;
        this.c = i;
    }
}
