package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dz10 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ o7l h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ b4e m;
    public final /* synthetic */ b4e n;
    public final /* synthetic */ b4e o;
    public final /* synthetic */ Object p;

    public /* synthetic */ dz10(e020 e020Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function0 function7, c6x c6xVar, Function0 function8, o7l o7lVar, int i, int i2) {
        this.k = e020Var;
        this.d = function0;
        this.e = function1;
        this.f = function2;
        this.g = function3;
        this.l = function4;
        this.c = function5;
        this.m = function6;
        this.n = function7;
        this.p = c6xVar;
        this.o = function8;
        this.h = o7lVar;
        this.i = i;
        this.j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.j;
        int i2 = this.i;
        Object obj3 = this.p;
        b4e b4eVar = this.o;
        b4e b4eVar2 = this.n;
        b4e b4eVar3 = this.m;
        b4e b4eVar4 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                fz10.c((e020) obj4, this.d, this.e, this.f, this.g, (Function0) b4eVar4, this.c, (Function0) b4eVar3, (Function0) b4eVar2, (c6x) obj3, (Function0) b4eVar, this.h, (rk5) obj, iI0, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                waj.K((w820) obj4, this.c, (Function1) b4eVar4, (Function1) b4eVar3, (Function1) b4eVar2, (Function2) b4eVar, (Function1) obj3, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI2, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dz10(w820 w820Var, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function2 function5, Function1 function6, Function0 function0, Function0 function7, Function0 function8, Function0 function9, o7l o7lVar, int i, int i2) {
        this.k = w820Var;
        this.c = function1;
        this.l = function2;
        this.m = function3;
        this.n = function4;
        this.o = function5;
        this.p = function6;
        this.d = function0;
        this.e = function7;
        this.f = function8;
        this.g = function9;
        this.h = o7lVar;
        this.i = i;
        this.j = i2;
    }
}
