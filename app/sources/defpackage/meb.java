package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class meb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ meb(ua4 ua4Var, boolean z, boolean z2, int i) {
        this.b = (byte) 2;
        this.f = ua4Var;
        this.c = z;
        this.d = z2;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.e | 1);
                wq60.h(this.c, this.d, (Function1) this.f, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iI1 = p45.i0(this.e | 1);
                egj.E(this.c, this.d, (lf7) this.f, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).intValue();
                int iI2 = p45.i0(this.e | 1);
                i3z.a((ua4) this.f, this.c, this.d, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ meb(byte b, int i, Object obj, boolean z, boolean z2) {
        this.b = b;
        this.c = z;
        this.d = z2;
        this.f = obj;
        this.e = i;
    }
}
