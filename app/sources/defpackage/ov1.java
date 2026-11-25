package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ov1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ov1(float f, lgl lglVar, qq8 qq8Var, o7l o7lVar, int i) {
        this.b = (byte) 8;
        this.d = f;
        this.f = lglVar;
        this.g = qq8Var;
        this.c = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                float f = this.d;
                si3.c((sv1) obj5, f, (Function0) obj4, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                si3.e((gh5) obj5, (gh5) obj4, (o7l) obj3, this.d, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((evg) obj5).o((elj) obj4, this.d, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                v5g.s((vyc) obj5, (Function1) obj4, this.d, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                float f2 = this.d;
                syi.c((Map) obj5, f2, (guh) obj4, (y3e) obj3, (rk5) obj, iI1);
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((e0t) obj5).B((ufx) obj4, this.d, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                r9j.t((lpu) obj5, (kpu) obj4, this.d, (vmd) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                float f3 = this.d;
                qej.A((adv) obj5, f3, (Function0) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                rjw.g(this.d, (lgl) obj5, (qq8) obj4, (o7l) obj3, (rk5) obj, iI3);
                break;
            case 9:
                ((Integer) obj2).getClass();
                awz.a((uvz) obj5, (Function1) obj4, (o7l) obj3, this.d, (rk5) obj, p45.i0(i | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                iyi.k((em00) obj5, (dm00) obj4, (Function1) obj3, this.d, (rk5) obj, p45.i0(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                rzi.u((i1r) obj5, (Function0) obj4, (o7l) obj3, this.d, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i | 1);
                float f4 = this.d;
                fz10.a((tf5) obj5, f4, (Function0) obj4, (Function0) obj3, (rk5) obj, iI4);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ov1(Object obj, float f, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.d = f;
        this.g = obj2;
        this.c = obj3;
        this.e = i;
    }

    public /* synthetic */ ov1(Object obj, Object obj2, float f, Object obj3, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.d = f;
        this.c = obj3;
        this.e = i;
    }

    public /* synthetic */ ov1(Object obj, Object obj2, Object obj3, float f, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = obj3;
        this.d = f;
        this.e = i;
    }
}
