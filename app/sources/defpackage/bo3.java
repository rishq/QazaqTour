package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bo3 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ bo3(s2l s2lVar, tfg tfgVar, gh5 gh5Var, float f, float f2, cso csoVar, o7l o7lVar, int i) {
        py8 py8Var = py8.d;
        this.f = s2lVar;
        this.g = tfgVar;
        this.h = gh5Var;
        this.c = f;
        this.d = f2;
        this.i = csoVar;
        this.j = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                s2l s2lVar = (s2l) obj6;
                py8 py8Var = py8.d;
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                s2lVar.j((tfg) obj7, (gh5) obj5, this.c, this.d, (cso) obj4, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iI1 = p45.i0(i | 1);
                otz.e((xxu) obj6, (hb1) obj7, this.c, (hb1) obj5, this.d, (hb1) obj4, (e1i) obj3, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                baj.M((tfg) obj7, (tfg) obj6, (r03) obj5, (g13) obj4, this.c, (o7l) obj3, this.d, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bo3(tfg tfgVar, tfg tfgVar2, r03 r03Var, g13 g13Var, float f, o7l o7lVar, float f2, int i) {
        this.g = tfgVar;
        this.f = tfgVar2;
        this.h = r03Var;
        this.i = g13Var;
        this.c = f;
        this.j = o7lVar;
        this.d = f2;
        this.e = i;
    }

    public /* synthetic */ bo3(xxu xxuVar, hb1 hb1Var, float f, hb1 hb1Var2, float f2, hb1 hb1Var3, e1i e1iVar, int i) {
        this.f = xxuVar;
        this.g = hb1Var;
        this.c = f;
        this.h = hb1Var2;
        this.d = f2;
        this.i = hb1Var3;
        this.j = e1iVar;
        this.e = i;
    }
}
