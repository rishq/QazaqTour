package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class izc implements Function2 {
    public final /* synthetic */ byte b = 3;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ izc(int i, int i2, boolean z, Function1 function1, o7l o7lVar, int i3) {
        this.d = i;
        this.f = i2;
        this.c = z;
        this.g = function1;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.e;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ozc.a((sq1) obj4, this.d, this.f, this.c, (Function0) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iI1 = p45.i0(this.f | 1);
                boolean z = this.c;
                int i = this.d;
                r9j.o(z, i, (Integer) obj4, (Function0) obj3, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                fz10.l(this.c, this.d, this.f, (Function0) obj3, (o7l) obj4, (rk5) obj, iI2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(1);
                qri.s(this.d, this.f, this.c, (Function1) obj4, (o7l) obj3, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ izc(sq1 sq1Var, int i, int i2, boolean z, Function0 function0, int i3) {
        this.g = sq1Var;
        this.d = i;
        this.f = i2;
        this.c = z;
        this.e = function0;
    }

    public /* synthetic */ izc(boolean z, int i, int i2, Function0 function0, o7l o7lVar, int i3) {
        this.c = z;
        this.d = i;
        this.f = i2;
        this.e = function0;
        this.g = o7lVar;
    }

    public /* synthetic */ izc(boolean z, int i, Integer num, Function0 function0, int i2) {
        this.c = z;
        this.d = i;
        this.g = num;
        this.e = function0;
        this.f = i2;
    }
}
