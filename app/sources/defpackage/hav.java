package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hav implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;
    public final /* synthetic */ Object o;

    public /* synthetic */ hav(e1i e1iVar, m1i m1iVar, o7l o7lVar, aso asoVar, y3e y3eVar, y3e y3eVar2, l42 l42Var, Function1 function1, Integer num, boolean z, Function0 function0, int i, int i2) {
        this.h = e1iVar;
        this.i = m1iVar;
        this.c = o7lVar;
        this.j = asoVar;
        this.k = y3eVar;
        this.l = y3eVar2;
        this.m = l42Var;
        this.n = function1;
        this.o = num;
        this.e = z;
        this.d = function0;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        int i2 = this.f;
        Object obj3 = this.o;
        b4e b4eVar = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.j;
        Object obj8 = this.i;
        Object obj9 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                f9j.l((e1i) obj9, (m1i) obj8, this.c, (aso) obj7, (y3e) obj6, (y3e) obj5, (l42) obj4, (Function1) b4eVar, (Integer) obj3, this.e, this.d, (rk5) obj, iI0, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                ((e3o) obj9).a((ufx) obj8, this.c, this.d, (c39) obj7, (owy) obj6, (owy) obj5, (Function0) obj4, (Function0) b4eVar, this.e, (gh5) obj3, (rk5) obj, iI2, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hav(e3o e3oVar, ufx ufxVar, o7l o7lVar, Function0 function0, c39 c39Var, owy owyVar, owy owyVar2, Function0 function1, Function0 function2, boolean z, gh5 gh5Var, int i, int i2) {
        this.h = e3oVar;
        this.i = ufxVar;
        this.c = o7lVar;
        this.d = function0;
        this.j = c39Var;
        this.k = owyVar;
        this.l = owyVar2;
        this.m = function1;
        this.n = function2;
        this.e = z;
        this.o = gh5Var;
        this.f = i;
        this.g = i2;
    }
}
