package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bg1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ short f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bg1(e0t e0tVar, vie vieVar, x6d x6dVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function0, boolean z, int i, int i2) {
        this.b = (byte) 0;
        this.g = e0tVar;
        this.h = vieVar;
        this.i = x6dVar;
        this.d = function1;
        this.j = function2;
        this.k = function3;
        this.l = function4;
        this.m = function0;
        this.c = z;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        Object obj9 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((e0t) obj9).o((vie) obj8, (x6d) obj7, this.d, (Function1) obj6, (Function1) obj5, (Function1) obj4, (Function0) obj3, this.c, (rk5) obj, iI0, this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                p45.d((o7l) obj9, (e1i) obj8, (aso) obj7, (l42) obj6, (yy) obj5, (nbd) obj4, this.c, (t51) obj3, this.d, (rk5) obj, iI1, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                p45.f((o7l) obj9, (e1i) obj8, (aso) obj7, (i42) obj6, (ja3) obj5, (nbd) obj4, this.c, (t51) obj3, this.d, (rk5) obj, iI2, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bg1(o7l o7lVar, e1i e1iVar, aso asoVar, Object obj, Object obj2, nbd nbdVar, boolean z, t51 t51Var, Function1 function1, int i, int i2, byte b) {
        this.b = b;
        this.g = o7lVar;
        this.h = e1iVar;
        this.i = asoVar;
        this.j = obj;
        this.k = obj2;
        this.l = nbdVar;
        this.c = z;
        this.m = t51Var;
        this.d = function1;
        this.e = i;
        this.f = i2;
    }
}
