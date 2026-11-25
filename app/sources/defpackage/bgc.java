package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bgc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ bgc(boolean z, int i) {
        this.b = (byte) 1;
        this.c = z;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                num.getClass();
                cb60.i(this.d, p45.i0(1), rk5Var, this.c);
                break;
            case 1:
                num.intValue();
                isi.u(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            default:
                num.getClass();
                j0x.b(this.d, p45.i0(391), rk5Var, this.c);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bgc(int i, int i2, byte b, boolean z) {
        this.b = b;
        this.d = i;
        this.c = z;
    }
}
