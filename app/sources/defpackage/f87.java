package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f87 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ f87(pz6 pz6Var, vn9 vn9Var, boolean z, boolean z2, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i) {
        this.f = pz6Var;
        this.g = vn9Var;
        this.c = z;
        this.d = z2;
        this.h = o7lVar;
        this.i = function0;
        this.j = function1;
        this.k = function2;
        this.l = function3;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                nat.g((n77) obj9, (o89) obj8, (h99) obj7, (nr7) obj6, (i6r) obj5, this.c, (bb9) obj4, this.d, (t77) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                fti.c((pz6) obj9, (vn9) obj8, this.c, this.d, (o7l) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                fti.b((vey) obj9, this.c, (vn9) obj8, this.d, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ f87(n77 n77Var, o89 o89Var, h99 h99Var, nr7 nr7Var, i6r i6rVar, boolean z, bb9 bb9Var, boolean z2, t77 t77Var, int i) {
        this.f = n77Var;
        this.g = o89Var;
        this.h = h99Var;
        this.i = nr7Var;
        this.j = i6rVar;
        this.c = z;
        this.k = bb9Var;
        this.d = z2;
        this.l = t77Var;
        this.e = i;
    }

    public /* synthetic */ f87(vey veyVar, boolean z, vn9 vn9Var, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, int i) {
        this.f = veyVar;
        this.c = z;
        this.g = vn9Var;
        this.d = z2;
        this.h = function0;
        this.i = function1;
        this.j = function2;
        this.k = function3;
        this.l = o7lVar;
        this.e = i;
    }
}
