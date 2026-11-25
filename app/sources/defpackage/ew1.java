package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ew1 implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ew1(yy1 yy1Var, os1 os1Var, Function1 function1, g6d g6dVar, Function1 function2, o7l o7lVar, int i, int i2) {
        this.g = yy1Var;
        this.h = os1Var;
        this.d = function1;
        this.i = g6dVar;
        this.e = function2;
        this.j = o7lVar;
        this.c = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                u84.b((yy1) obj6, (os1) obj5, this.d, (g6d) obj4, this.e, (o7l) obj3, this.c, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                p9q.a((Function0) obj6, (xsk) obj5, (dk2) obj4, this.c, this.d, (Function0) obj3, this.e, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                zwk.c((h0p) obj6, this.c, (r1w) obj5, this.d, this.e, (Function1) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ew1(h0p h0pVar, int i, r1w r1wVar, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, int i2) {
        this.g = h0pVar;
        this.c = i;
        this.h = r1wVar;
        this.d = function1;
        this.e = function2;
        this.i = function3;
        this.j = o7lVar;
        this.f = i2;
    }

    public /* synthetic */ ew1(Function0 function0, xsk xskVar, dk2 dk2Var, int i, Function1 function1, Function0 function2, Function1 function3, int i2) {
        this.g = function0;
        this.h = xskVar;
        this.i = dk2Var;
        this.c = i;
        this.d = function1;
        this.j = function2;
        this.e = function3;
        this.f = i2;
    }
}
