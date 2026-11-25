package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ i9(dp5 dp5Var, Function1 function1, Function0 function0, Function1 function2, a4e a4eVar, Function1 function3, boolean z, boolean z2, int i) {
        this.b = (byte) 1;
        this.f = dp5Var;
        this.g = function1;
        this.h = function0;
        this.i = function2;
        this.j = a4eVar;
        this.k = function3;
        this.c = z;
        this.d = z2;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        Object obj8 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((egc) obj8).q((apy) obj7, (cpy) obj6, (gh5) obj5, this.c, (p9) obj4, this.d, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                khg.d((dp5) obj8, (Function1) obj7, (Function0) obj6, (Function1) obj5, (a4e) obj4, (Function1) obj3, this.c, this.d, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(100663297);
                ((gjk) obj8).I0((cpy) obj6, this.c, (ufx) obj7, (yiy) obj5, this.e, this.d, (Function1) obj4, (Function2) obj3, (rk5) obj, iI2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                nw4.i((flb) obj8, (String) obj7, (cpy) obj6, (Function0) obj5, this.c, (Function0) obj4, this.d, (Function0) obj3, (rk5) obj, iI3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(1);
                waj.r(this.c, (String) obj8, this.d, this.e, (ylt) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, iI4);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ i9(gjk gjkVar, cpy cpyVar, boolean z, ufx ufxVar, yiy yiyVar, int i, boolean z2, Function1 function1, Function2 function2, int i2) {
        this.b = (byte) 2;
        this.f = gjkVar;
        this.h = cpyVar;
        this.c = z;
        this.g = ufxVar;
        this.i = yiyVar;
        this.e = i;
        this.d = z2;
        this.j = function1;
        this.k = function2;
    }

    public /* synthetic */ i9(Object obj, Object obj2, cpy cpyVar, b4e b4eVar, boolean z, Object obj3, boolean z2, Object obj4, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.h = cpyVar;
        this.i = b4eVar;
        this.c = z;
        this.j = obj3;
        this.d = z2;
        this.k = obj4;
        this.e = i;
    }

    public /* synthetic */ i9(boolean z, String str, boolean z2, int i, ylt yltVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i2) {
        this.b = (byte) 4;
        this.c = z;
        this.f = str;
        this.d = z2;
        this.e = i;
        this.g = yltVar;
        this.h = function0;
        this.i = function1;
        this.j = function2;
        this.k = function3;
    }
}
