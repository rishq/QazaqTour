package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kgk implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ uad e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ h5k j;
    public final /* synthetic */ q9d k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ gh5 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ b4e p;
    public final /* synthetic */ Function2 q;

    public /* synthetic */ kgk(mek mekVar, Function0 function0, String str, uad uadVar, Function0 function1, Function0 function2, Function1 function3, o7l o7lVar, h5k h5kVar, luq luqVar, q9d q9dVar, Function1 function4, gh5 gh5Var, gh5 gh5Var2, int i) {
        this.o = mekVar;
        this.c = function0;
        this.d = str;
        this.e = uadVar;
        this.f = function1;
        this.g = function2;
        this.h = function3;
        this.i = o7lVar;
        this.j = h5kVar;
        this.p = luqVar;
        this.k = q9dVar;
        this.l = function4;
        this.m = gh5Var;
        this.q = gh5Var2;
        this.n = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.n;
        b4e b4eVar = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                shj.c((w5x) obj3, this.c, this.f, this.d, this.e, this.g, (Function0) b4eVar, this.h, this.i, this.q, this.j, this.k, this.l, this.m, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                aij.a((mek) obj3, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (luq) b4eVar, this.k, this.l, this.m, (gh5) this.q, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kgk(w5x w5xVar, Function0 function0, Function0 function1, String str, uad uadVar, Function0 function2, Function0 function3, Function1 function4, o7l o7lVar, Function2 function5, h5k h5kVar, q9d q9dVar, Function1 function6, gh5 gh5Var, int i) {
        this.o = w5xVar;
        this.c = function0;
        this.f = function1;
        this.d = str;
        this.e = uadVar;
        this.g = function2;
        this.p = function3;
        this.h = function4;
        this.i = o7lVar;
        this.q = function5;
        this.j = h5kVar;
        this.k = q9dVar;
        this.l = function6;
        this.m = gh5Var;
        this.n = i;
    }
}
