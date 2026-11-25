package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i07 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i07(byte b, int i, int i2, o7l o7lVar) {
        this.b = b;
        this.c = o7lVar;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                int iI0 = p45.i0(this.d | 1);
                boolean z = this.e;
                doj.e(iI0, z ? 1 : 0, rk5Var, this.c);
                break;
            case 1:
                int iI1 = p45.i0(this.d | 1);
                boolean z2 = this.e;
                tsi.B(iI1, z2 ? 1 : 0, rk5Var, this.c);
                break;
            default:
                int iI2 = p45.i0(this.d | 1);
                boolean z3 = this.e;
                mbj.n(iI2, z3 ? 1 : 0, rk5Var, this.c);
                break;
        }
        return Unit.a;
    }
}
