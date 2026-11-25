package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dc3 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ y3e j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dc3(o7l o7lVar, fc3 fc3Var, boolean z, boolean z2, Function1 function1, gh5 gh5Var, int i, int i2) {
        this.h = o7lVar;
        this.i = fc3Var;
        this.d = z;
        this.e = z2;
        this.c = function1;
        this.j = gh5Var;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o2o.b((o7l) obj4, (fc3) obj3, this.d, this.e, this.c, (gh5) this.j, (rk5) obj, p45.i0(i | 1), this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                Function1 function1 = this.c;
                boolean z = this.d;
                boolean z2 = this.e;
                l3j.s((l3w) obj4, function1, z, z2, (Function1) obj3, this.j, (rk5) obj, iI0, this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dc3(l3w l3wVar, Function1 function1, boolean z, boolean z2, Function1 function2, y3e y3eVar, int i, int i2) {
        this.h = l3wVar;
        this.c = function1;
        this.d = z;
        this.e = z2;
        this.i = function2;
        this.j = y3eVar;
        this.f = i;
        this.g = i2;
    }
}
