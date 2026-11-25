package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class udf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ udf(int i, int i2, Function0 function0, int i3, byte b) {
        this.b = b;
        this.c = i;
        this.d = i2;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wv7.o(this.c, this.d, p45.i0(1), rk5Var, this.e);
                break;
            default:
                chj.n(this.c, this.d, p45.i0(1), rk5Var, this.e);
                break;
        }
        return Unit.a;
    }
}
