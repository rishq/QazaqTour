package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u80 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i90 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ int e;

    public /* synthetic */ u80(i90 i90Var, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = i90Var;
        this.d = function0;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                pjf.g(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            default:
                doj.b(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
        }
        return Unit.a;
    }
}
