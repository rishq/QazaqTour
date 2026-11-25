package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zr(bs bsVar, q9v q9vVar, Function2 function2, oav oavVar, oav oavVar2, gh5 gh5Var, int i, int i2) {
        this.b = (byte) 1;
        this.c = bsVar;
        this.d = q9vVar;
        this.e = function2;
        this.f = oavVar;
        this.j = oavVar2;
        this.g = gh5Var;
        this.h = i;
        this.i = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.d;
        int i = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.j;
        Object obj8 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((bs) obj8).d((q9v) obj3, (fp9) obj7, (Function2) obj6, (oav) obj5, (gh5) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((bs) obj8).a((q9v) obj3, (Function2) obj6, (oav) obj5, (oav) obj7, (gh5) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((egc) obj8).A((tfg) obj3, (o7l) obj7, (jl4) obj6, (Function1) obj5, (e9g) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((egc) obj8).r((tfg) obj3, (o7l) obj7, (Function1) obj6, (bgg) obj5, (e9g) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((evg) obj8).n((pm9) obj3, (jm9) obj7, (m8g) obj6, (o7l) obj5, (Boolean) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 5:
                ((Integer) obj2).getClass();
                fos.j((cpy) obj8, (bpy) obj3, (i1r) obj7, (Function0) obj6, (o7l) obj5, (mce) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((ofj) obj8).g((cm60) obj3, (String) obj7, (o7l) obj6, (o8g) obj5, (ufx) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((ss4) obj8).C((jai) obj3, (o7l) obj7, (fbi) obj6, (y3e) obj5, (gh5) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 8:
                ((Integer) obj2).getClass();
                bti.g((cpy) obj8, (o7l) obj3, (x8g) obj7, (e9g) obj6, (xp3) obj5, (Function0) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 9:
                ((Integer) obj2).getClass();
                iaj.w((zhq) obj8, (o7l) obj3, (Function1) obj7, (Function2) obj6, (Function2) obj5, (Function1) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            case 10:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                syi.k((List) obj8, this.d, (Function1) obj7, (o7l) obj6, (cpy) obj5, (gh5) obj4, (rk5) obj, iI0, this.i);
                break;
            case 11:
                ((Integer) obj2).getClass();
                voz.c((fxz) obj8, (t2v) obj3, (ooz) obj7, (Function0) obj6, (o7l) obj5, (Function0) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
            default:
                ((Integer) obj2).getClass();
                p2j.C((kl10) obj8, (String) obj3, (o7l) obj7, (zh6) obj6, (Function0) obj5, (Function0) obj4, (rk5) obj, p45.i0(i | 1), this.i);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.j = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.h = i;
        this.i = i2;
    }
}
