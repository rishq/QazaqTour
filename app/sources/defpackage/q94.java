package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q94 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ int d;
    public final /* synthetic */ short e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q94(ss4 ss4Var, String str, h94 h94Var, o7l o7lVar, sa4 sa4Var, na4 na4Var, oa4 oa4Var, gh5 gh5Var, int i, int i2) {
        this.f = ss4Var;
        this.g = str;
        this.h = h94Var;
        this.c = o7lVar;
        this.i = sa4Var;
        this.j = na4Var;
        this.k = oa4Var;
        this.l = gh5Var;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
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
                ((ss4) obj9).j((String) obj8, (h94) obj7, this.c, (sa4) obj6, (na4) obj5, (oa4) obj4, (gh5) obj3, (rk5) obj, iI0, this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                t2j.j((bpy) obj9, (x8g) obj8, (Function0) obj7, (jrq) obj6, (goz) obj5, (k200) obj4, this.c, (e9g) obj3, (rk5) obj, iI1, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                z7j.t((d020) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, this.c, (rk5) obj, iI2, this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q94(bpy bpyVar, x8g x8gVar, Function0 function0, jrq jrqVar, goz gozVar, k200 k200Var, o7l o7lVar, e9g e9gVar, int i, int i2) {
        this.f = bpyVar;
        this.g = x8gVar;
        this.h = function0;
        this.i = jrqVar;
        this.j = gozVar;
        this.k = k200Var;
        this.c = o7lVar;
        this.l = e9gVar;
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q94(d020 d020Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, o7l o7lVar, int i, int i2) {
        this.f = d020Var;
        this.g = function0;
        this.h = function1;
        this.i = function2;
        this.j = function3;
        this.k = function4;
        this.l = function5;
        this.c = o7lVar;
        this.d = i;
        this.e = i2;
    }
}
