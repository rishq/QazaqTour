package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class af20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ af20(Function2 function2, Function0 function0) {
        this.b = (byte) 0;
        this.c = function2;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.d;
        Function2 function2 = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r2j.d(function2, function0, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                num.getClass();
                r2j.v(function2, function0, rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                r2j.d(function2, function0, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ af20(Function2 function2, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = function2;
        this.d = function0;
    }
}
