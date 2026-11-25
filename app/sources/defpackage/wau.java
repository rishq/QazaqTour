package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wau implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lf7 c;
    public final /* synthetic */ abu d;

    public /* synthetic */ wau(lf7 lf7Var, abu abuVar) {
        this.b = (byte) 1;
        this.c = lf7Var;
        this.d = abuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        lf7 lf7Var = this.c;
        abu abuVar = this.d;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                thj.p(abuVar, lf7Var, rk5Var, p45.i0(49));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e250.c(null, null, false, szr.K(-74622377, wceVar, new xau(lf7Var, abuVar)), wceVar, 3072, 7);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                thj.p(abuVar, lf7Var, rk5Var, p45.i0(49));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wau(abu abuVar, lf7 lf7Var, int i, byte b) {
        this.b = b;
        this.d = abuVar;
        this.c = lf7Var;
    }
}
