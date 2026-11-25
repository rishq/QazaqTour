package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nae implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ b4e h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    public /* synthetic */ nae(s9z s9zVar, cso csoVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, Function1 function8, int i, int i2) {
        this.b = (byte) 2;
        this.c = s9zVar;
        this.d = csoVar;
        this.k = function0;
        this.f = function1;
        this.j = function2;
        this.e = function3;
        this.g = function4;
        this.h = function5;
        this.i = function6;
        this.l = function7;
        this.m = function8;
        this.n = i;
        this.o = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.o;
        int i2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.i;
        b4e b4eVar = this.h;
        b4e b4eVar2 = this.g;
        Object obj6 = this.e;
        Object obj7 = this.d;
        Object obj8 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                hvo.h((w5x) obj8, (m1i) obj7, (i8e) obj6, this.f, (y3e) b4eVar2, (y3e) b4eVar, (l42) obj5, this.j, this.k, (aso) obj4, (o7l) obj3, (rk5) obj, iI0, iI1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                hvo.e((w5x) obj8, (m1i) obj7, (i8e) obj6, this.f, (y3e) b4eVar2, (y3e) b4eVar, (l42) obj5, this.j, this.k, (aso) obj4, (o7l) obj3, (rk5) obj, iI2, iI3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i2 | 1);
                int iI5 = p45.i0(i);
                baj.H((s9z) obj8, (cso) obj7, this.k, this.f, this.j, (Function0) obj6, (Function0) b4eVar2, (Function0) b4eVar, (Function0) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, iI4, iI5);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ nae(w5x w5xVar, m1i m1iVar, i8e i8eVar, Function1 function1, y3e y3eVar, y3e y3eVar2, l42 l42Var, Function1 function2, Function0 function0, aso asoVar, o7l o7lVar, int i, int i2, byte b) {
        this.b = b;
        this.c = w5xVar;
        this.d = m1iVar;
        this.e = i8eVar;
        this.f = function1;
        this.g = y3eVar;
        this.h = y3eVar2;
        this.i = l42Var;
        this.j = function2;
        this.k = function0;
        this.l = asoVar;
        this.m = o7lVar;
        this.n = i;
        this.o = i2;
    }
}
