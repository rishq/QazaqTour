package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nl implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ b4e f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ nl(ncf ncfVar, int i, boolean z, int i2, mbf mbfVar, nbf nbfVar, mbf mbfVar2, boolean z2, c6x c6xVar, uxd uxdVar, o7l o7lVar, int i3) {
        this.j = ncfVar;
        this.h = i;
        this.d = z;
        this.i = i2;
        this.k = mbfVar;
        this.l = nbfVar;
        this.e = mbfVar2;
        this.g = z2;
        this.c = c6xVar;
        this.f = uxdVar;
        this.m = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.i;
        Object obj3 = this.m;
        b4e b4eVar = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ol.a((tfg) obj7, this.h, this.d, this.g, (ncr) obj6, (pur) obj5, this.e, (Function0) obj4, (Function0) b4eVar, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                z0v.c((Function0) obj4, (xsk) obj7, (dk2) obj6, this.d, this.e, (Function1) obj5, (Function0) b4eVar, this.g, (Function1) obj3, this.h, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                e250.r((ncf) obj7, this.h, this.d, this.i, (mbf) obj6, (nbf) obj5, (mbf) this.e, this.g, (c6x) obj4, (uxd) b4eVar, (o7l) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ nl(tfg tfgVar, int i, boolean z, boolean z2, ncr ncrVar, pur purVar, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, int i2) {
        this.j = tfgVar;
        this.h = i;
        this.d = z;
        this.g = z2;
        this.k = ncrVar;
        this.l = purVar;
        this.e = function1;
        this.c = function0;
        this.f = function2;
        this.m = o7lVar;
        this.i = i2;
    }

    public /* synthetic */ nl(Function0 function0, xsk xskVar, dk2 dk2Var, boolean z, Function1 function1, Function1 function2, Function0 function3, boolean z2, Function1 function4, int i, int i2) {
        this.c = function0;
        this.j = xskVar;
        this.k = dk2Var;
        this.d = z;
        this.e = function1;
        this.l = function2;
        this.f = function3;
        this.g = z2;
        this.m = function4;
        this.h = i;
        this.i = i2;
    }
}
