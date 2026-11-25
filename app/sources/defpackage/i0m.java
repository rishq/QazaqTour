package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i0m implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ i0m(uhs uhsVar, int i, int i2, boolean z, Function2 function2, boolean z2, int i3) {
        this.g = uhsVar;
        this.d = i;
        this.e = i2;
        this.c = z;
        this.h = function2;
        this.f = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                zti.o((uhs) this.g, this.d, this.e, this.c, (Function2) this.h, this.f, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                fz10.m(this.c, this.d, this.e, (Function0) this.g, (o7l) this.h, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ i0m(boolean z, int i, int i2, Function0 function0, o7l o7lVar, boolean z2, int i3) {
        this.c = z;
        this.d = i;
        this.e = i2;
        this.g = function0;
        this.h = o7lVar;
        this.f = z2;
    }
}
