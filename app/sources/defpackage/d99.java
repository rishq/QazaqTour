package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d99 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ d99(float f, x1a x1aVar, cpy cpyVar, cpy cpyVar2, uoy uoyVar, Function0 function0, Function0 function1, o7l o7lVar, int i) {
        this.c = f;
        this.h = x1aVar;
        this.i = cpyVar;
        this.j = cpyVar2;
        this.k = uoyVar;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                sao.g((g99) obj6, this.d, this.f, this.e, (Function0) obj5, (String) obj4, (String) obj3, this.c, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                hj30.k(this.c, (x1a) obj6, (cpy) obj5, (cpy) obj4, (uoy) obj3, this.d, this.e, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d99(g99 g99Var, Function0 function0, o7l o7lVar, Function0 function1, Function0 function2, String str, String str2, float f, int i) {
        this.h = g99Var;
        this.d = function0;
        this.f = o7lVar;
        this.e = function1;
        this.i = function2;
        this.j = str;
        this.k = str2;
        this.c = f;
        this.g = i;
    }
}
