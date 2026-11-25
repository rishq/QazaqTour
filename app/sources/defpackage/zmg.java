package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zmg implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ zmg(tfg tfgVar, Function1 function1, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    int i = 0;
                    for (Object obj3 : tfgVar.b) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        gng gngVar = (gng) obj3;
                        egc egcVar = egc.o;
                        boolean zF = wceVar.f(i);
                        Object objO0 = wceVar.o0();
                        if (zF || objO0 == pk5Var) {
                            objO0 = new ng2(i, (byte) 12);
                            wceVar.R0(objO0);
                        }
                        egcVar.a(gngVar, yhv.c(l7lVar, false, (Function1) objO0), this.d, wceVar, 3072, 0);
                        i = i2;
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    int i3 = 0;
                    for (Object obj4 : tfgVar.b) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            iz4.p();
                            throw null;
                        }
                        gng gngVar2 = (gng) obj4;
                        egc egcVar2 = egc.o;
                        boolean zF2 = wceVar2.f(i3);
                        Object objO1 = wceVar2.o0();
                        if (zF2 || objO1 == pk5Var) {
                            objO1 = new ng2(i3, HttpConstants.CR);
                            wceVar2.R0(objO1);
                        }
                        egcVar2.a(gngVar2, yhv.c(l7lVar, false, (Function1) objO1), this.d, wceVar2, 3072, 0);
                        i3 = i4;
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
