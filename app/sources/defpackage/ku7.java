package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ku7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ku7(egc egcVar, String str, boolean z, o7l o7lVar, boolean z2, Function0 function0, lgl lglVar, int i, int i2) {
        this.j = egcVar;
        this.c = str;
        this.d = z;
        this.e = o7lVar;
        this.f = z2;
        this.g = function0;
        this.k = lglVar;
        this.h = i;
        this.i = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.h;
        Object obj3 = this.e;
        Object obj4 = this.g;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                u84.i((String) obj7, (String) obj6, this.d, (Function2) obj5, (Function0) obj4, (o7l) obj3, this.f, (rk5) obj, iI0, this.i);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((egc) obj6).i((String) obj7, this.d, (o7l) obj3, this.f, (Function0) obj4, (lgl) obj5, (rk5) obj, iI1, this.i);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                chj.y((tfg) obj7, (ofy) obj6, (gf00) obj5, this.d, (wcq) obj4, this.f, (mf00) obj3, (rk5) obj, iI2, this.i);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ku7(tfg tfgVar, ofy ofyVar, gf00 gf00Var, boolean z, wcq wcqVar, boolean z2, mf00 mf00Var, int i, int i2) {
        this.c = tfgVar;
        this.j = ofyVar;
        this.k = gf00Var;
        this.d = z;
        this.g = wcqVar;
        this.f = z2;
        this.e = mf00Var;
        this.h = i;
        this.i = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ku7(String str, String str2, boolean z, Function2 function2, Function0 function0, o7l o7lVar, boolean z2, int i, int i2) {
        this.c = str;
        this.j = str2;
        this.d = z;
        this.k = function2;
        this.g = function0;
        this.e = o7lVar;
        this.f = z2;
        this.h = i;
        this.i = i2;
    }
}
