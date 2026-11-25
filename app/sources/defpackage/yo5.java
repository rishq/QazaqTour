package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yo5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yo5(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2, boolean z) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = o7lVar;
        this.d = z;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                v5g.k((ufx) obj4, (i1r) obj3, this.c, this.d, (rk5) obj, iI0, this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                uwm.e((iym) obj4, (Function0) obj3, this.c, this.d, (rk5) obj, iI1, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                ymz.a((ynz) obj4, (Function0) obj3, this.c, this.d, (rk5) obj, iI2, this.e);
                break;
        }
        return Unit.a;
    }
}
