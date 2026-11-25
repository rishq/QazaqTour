package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nct implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ nct(ztb ztbVar, s6w s6wVar, Function0 function0, w5x w5xVar, bfo bfoVar, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, Function0 function7, o7l o7lVar, int i) {
        this.i = ztbVar;
        this.j = s6wVar;
        this.f = function0;
        this.n = w5xVar;
        this.o = bfoVar;
        this.c = function1;
        this.g = function2;
        this.k = function3;
        this.l = function4;
        this.d = function5;
        this.e = function6;
        this.m = function7;
        this.p = o7lVar;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.h;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        Object obj8 = this.k;
        Object obj9 = this.j;
        Object obj10 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                t2j.u((ztb) obj10, (s6w) obj9, this.f, (w5x) obj5, (bfo) obj4, this.c, this.g, (Function0) obj8, (Function0) obj7, this.d, this.e, (Function0) obj6, (o7l) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                baj.w((prt) obj10, (ib30) obj9, (nyr) obj8, (myr) obj7, (wbq) obj6, this.c, this.d, this.e, (Function1) obj5, (Function1) obj4, this.f, this.g, (f7w) obj3, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ nct(prt prtVar, ib30 ib30Var, nyr nyrVar, myr myrVar, wbq wbqVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function0, Function0 function6, f7w f7wVar, int i) {
        this.i = prtVar;
        this.j = ib30Var;
        this.k = nyrVar;
        this.l = myrVar;
        this.m = wbqVar;
        this.c = function1;
        this.d = function2;
        this.e = function3;
        this.n = function4;
        this.o = function5;
        this.f = function0;
        this.g = function6;
        this.p = f7wVar;
        this.h = i;
    }
}
