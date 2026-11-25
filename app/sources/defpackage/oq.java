package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oq implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq(ss4 ss4Var, ta4 ta4Var, o7l o7lVar, na4 na4Var, oa4 oa4Var, h94 h94Var, Function0 function0, y3e y3eVar, int i, int i2) {
        this.b = (byte) 1;
        this.h = ss4Var;
        this.i = ta4Var;
        this.c = o7lVar;
        this.j = na4Var;
        this.k = oa4Var;
        this.l = h94Var;
        this.d = function0;
        this.e = y3eVar;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.e;
        Object obj7 = this.i;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((evg) obj8).f((ks) obj7, this.c, (y3e) obj6, (ufx) obj5, (Function1) obj4, this.d, (Function1) obj3, (rk5) obj, iI0, this.g);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((ss4) obj8).g((ta4) obj7, this.c, (na4) obj5, (oa4) obj4, (h94) obj3, this.d, (y3e) obj6, (rk5) obj, iI1, this.g);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                ((nk6) obj8).a((tfg) obj7, this.c, (z1o) obj6, (jzk) obj5, (uhl) obj4, this.d, (gh5) obj3, (rk5) obj, iI2, this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                ((ss4) obj8).s((bpy) obj7, this.c, (cpy) obj6, (Function2) obj5, this.d, (de9) obj4, (vd9) obj3, (rk5) obj, iI3, this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq(ss4 ss4Var, bpy bpyVar, o7l o7lVar, cpy cpyVar, Function2 function2, Function0 function0, de9 de9Var, vd9 vd9Var, int i, int i2) {
        this.b = (byte) 3;
        this.h = ss4Var;
        this.i = bpyVar;
        this.c = o7lVar;
        this.e = cpyVar;
        this.j = function2;
        this.d = function0;
        this.k = de9Var;
        this.l = vd9Var;
        this.f = i;
        this.g = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq(Object obj, Object obj2, o7l o7lVar, Object obj3, Object obj4, Object obj5, Function0 function0, b4e b4eVar, int i, int i2, byte b) {
        this.b = b;
        this.h = obj;
        this.i = obj2;
        this.c = o7lVar;
        this.e = obj3;
        this.j = obj4;
        this.k = obj5;
        this.d = function0;
        this.l = b4eVar;
        this.f = i;
        this.g = i2;
    }
}
