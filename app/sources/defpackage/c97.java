package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c97 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ b4e m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ c97(w5x w5xVar, w5x w5xVar2, boolean z, boolean z2, bb9 bb9Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, boolean z3, o7l o7lVar, int i, int i2) {
        this.h = w5xVar;
        this.i = w5xVar2;
        this.c = z;
        this.d = z2;
        this.j = bb9Var;
        this.k = function0;
        this.l = function1;
        this.m = function2;
        this.n = function3;
        this.o = function4;
        this.p = function5;
        this.q = function6;
        this.e = z3;
        this.r = o7lVar;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        int i2 = this.f;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        Object obj6 = this.o;
        Object obj7 = this.n;
        b4e b4eVar = this.m;
        b4e b4eVar2 = this.l;
        Object obj8 = this.k;
        Object obj9 = this.j;
        Object obj10 = this.i;
        Object obj11 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                p510.i((w5x) obj11, (w5x) obj10, this.c, this.d, (bb9) obj9, (Function0) obj8, (Function0) b4eVar2, (Function0) b4eVar, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, this.e, (o7l) obj3, (rk5) obj, iI0, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                a930.c((uly) obj11, (String) obj10, (Function2) obj9, (np20) obj8, (Function2) b4eVar2, (Function2) b4eVar, this.c, this.d, this.e, (lgl) obj7, (aso) obj6, (rwv) obj5, (mr8) obj4, (Function2) obj3, (rk5) obj, iI2, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ c97(uly ulyVar, String str, Function2 function2, np20 np20Var, Function2 function3, Function2 function4, boolean z, boolean z2, boolean z3, lgl lglVar, aso asoVar, rwv rwvVar, mr8 mr8Var, Function2 function5, int i, int i2) {
        this.h = ulyVar;
        this.i = str;
        this.j = function2;
        this.k = np20Var;
        this.l = function3;
        this.m = function4;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.n = lglVar;
        this.o = asoVar;
        this.p = rwvVar;
        this.q = mr8Var;
        this.r = function5;
        this.f = i;
        this.g = i2;
    }
}
