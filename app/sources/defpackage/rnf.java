package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rnf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rnf(Object obj, boolean z, boolean z2, Object obj2, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = z2;
        this.f = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                doj.j(this.e, this.c, this.d, (o7l) this.f, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                mbj.j((zel) this.e, this.c, this.d, (Function1) this.f, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                shj.k((wkg) this.e, this.c, this.d, (Function1) this.f, (rk5) obj, iI2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(1);
                x9j.p((CharSequence) this.e, this.c, this.d, (o7l) this.f, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }
}
