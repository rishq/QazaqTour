package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ct9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ ct9(int i, int i2, Function0 function0, o7l o7lVar, int i3) {
        this.b = (byte) 2;
        this.c = i;
        this.f = i2;
        this.d = function0;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.f | 1);
                o2o.f(this.c, iI0, (rk5) obj, this.e, this.d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(this.f | 1);
                baj.a(this.c, iI1, (rk5) obj, this.e, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                k220.c(this.c, this.f, this.d, this.e, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ct9(int i, Function0 function0, o7l o7lVar, int i2, byte b) {
        this.b = b;
        this.c = i;
        this.d = function0;
        this.e = o7lVar;
        this.f = i2;
    }
}
