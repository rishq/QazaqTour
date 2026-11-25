package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bu1 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ bu1(a0t a0tVar, gw9 gw9Var, gw9 gw9Var2, cpy cpyVar, cpy cpyVar2, int i, float f, Integer num, boolean z, o7l o7lVar, int i2) {
        this.g = a0tVar;
        this.h = gw9Var;
        this.i = gw9Var2;
        this.j = cpyVar;
        this.k = cpyVar2;
        this.c = i;
        this.d = f;
        this.l = num;
        this.e = z;
        this.f = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.c | 1);
                ta20.b(this.e, (wy1) obj8, (rs1) obj7, (jph) obj6, (os1) obj5, this.d, (Function1) obj4, (Function1) obj3, this.f, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(805306369);
                ((a0t) obj8).n((gw9) obj7, (gw9) obj6, (cpy) obj5, (cpy) obj4, this.c, this.d, (Integer) obj3, this.e, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bu1(boolean z, wy1 wy1Var, rs1 rs1Var, jph jphVar, os1 os1Var, float f, Function1 function1, Function1 function2, o7l o7lVar, int i) {
        this.e = z;
        this.g = wy1Var;
        this.h = rs1Var;
        this.i = jphVar;
        this.j = os1Var;
        this.d = f;
        this.k = function1;
        this.l = function2;
        this.f = o7lVar;
        this.c = i;
    }
}
