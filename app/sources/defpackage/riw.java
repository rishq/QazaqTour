package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class riw implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ pr4 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ pr4 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ riw(pr4 pr4Var, Function1 function1, o7l o7lVar, pr4 pr4Var2, int i, Function0 function0, qq8 qq8Var, int i2, int i3) {
        this.c = pr4Var;
        this.d = function1;
        this.e = o7lVar;
        this.f = pr4Var2;
        this.g = i;
        this.j = function0;
        this.k = qq8Var;
        this.h = i2;
        this.i = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.h;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((elv) obj4).z(this.c, this.f, this.g, this.d, this.e, (Function1) obj3, (rk5) obj, iI0, this.i);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                rjw.b(this.c, this.d, this.e, this.f, this.g, (Function0) obj4, (qq8) obj3, (rk5) obj, iI1, this.i);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ riw(elv elvVar, pr4 pr4Var, pr4 pr4Var2, int i, Function1 function1, o7l o7lVar, Function1 function2, int i2, int i3) {
        this.j = elvVar;
        this.c = pr4Var;
        this.f = pr4Var2;
        this.g = i;
        this.d = function1;
        this.e = o7lVar;
        this.k = function2;
        this.h = i2;
        this.i = i3;
    }
}
