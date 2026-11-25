package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dzm implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d0n c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ dzm(d0n d0nVar, Function1 function1, int i) {
        this.b = (byte) 2;
        this.c = d0nVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        d0n d0nVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    fzm.c(d0nVar, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf vlfVar = vlf.v;
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    apy apyVar = new apy("Custom Environment");
                    String str = d0nVar.a;
                    boolean zH = wceVar2.h(function1);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new g5m(function1, (byte) 14);
                        wceVar2.R0(objO0);
                    }
                    vlfVar.M(o7lVarE, str, null, null, apyVar, null, false, null, null, null, null, (Function1) objO0, null, null, wceVar2, 6, 0, 14316);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                fzm.c(d0nVar, function1, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dzm(d0n d0nVar, Function1 function1, byte b) {
        this.b = b;
        this.c = d0nVar;
        this.d = function1;
    }
}
