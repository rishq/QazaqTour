package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z29 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k8 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ phy e;
    public final /* synthetic */ gh5 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ byte h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z29(k8 k8Var, boolean z, phy phyVar, gh5 gh5Var, int i, int i2, byte b) {
        this.b = b;
        this.c = k8Var;
        this.d = z;
        this.e = phyVar;
        this.f = gh5Var;
        this.g = i;
        this.h = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                b39.a(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(i | 1), this.h);
                break;
            default:
                ((Integer) obj2).getClass();
                b39.b(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(i | 1), this.h);
                break;
        }
        return Unit.a;
    }
}
