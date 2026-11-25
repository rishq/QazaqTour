package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yq implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ yq(String str, Function0 function0) {
        this.b = (byte) 2;
        this.c = str;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                v5g.q(str, function0, (rk5) obj, p45.i0(7));
                break;
            case 1:
                ((Integer) obj2).getClass();
                p510.k(str, function0, (rk5) obj, p45.i0(1));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    egc.p.t(new apy(str), null, null, null, this.d, 1, 2, wceVar, 1769472, 14);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                c5q.r(str, function0, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                qej.i(str, function0, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yq(String str, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = function0;
    }
}
