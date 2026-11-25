package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sdf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sdf(int i, int i2) {
        this.b = (byte) 2;
        this.c = i;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                num.getClass();
                nh60.k(this.c, this.d, rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                chj.i(this.c, this.d, rk5Var, p45.i0(1));
                break;
            default:
                num.intValue();
                shj.m(this.c, rk5Var, p45.i0(this.d | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sdf(int i, int i2, byte b, int i3) {
        this.b = b;
        this.c = i;
        this.d = i2;
    }
}
