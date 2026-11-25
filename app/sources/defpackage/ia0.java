package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ia0 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ia0(m1i m1iVar, xot xotVar, Function1 function1, e1i e1iVar, boolean z, ket ketVar, int i) {
        this.b = (byte) 8;
        this.g = m1iVar;
        this.d = xotVar;
        this.h = function1;
        this.e = e1iVar;
        this.c = z;
        this.f = ketVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.f;
        Object obj4 = this.h;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                oy2.b((Set) obj7, this.c, (Function1) obj4, (Function0) obj6, (Function0) obj5, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                si3.b((sv1) obj7, (g6d) obj4, this.c, (Function0) obj6, (Function0) obj5, (o7l) obj3, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                o2o.m((cpy) obj7, (wu5) obj4, this.c, (xp3) obj5, (Function0) obj6, (o7l) obj3, (rk5) obj, iI2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(1);
                dl5.h((String) obj7, (String) obj4, this.c, (Function2) obj5, (Function0) obj6, (o7l) obj3, (rk5) obj, iI3);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(9);
                p510.J((p5b) obj7, this.c, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, iI4);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iI5 = p45.i0(4097);
                hj30.E((cpy) obj7, (cpy) obj4, (uiy) obj6, (o7) obj5, this.c, (o7l) obj3, (rk5) obj, iI5);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iI6 = p45.i0(1);
                qri.i((o4q) obj7, this.c, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI6);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iI7 = p45.i0(1);
                u2j.j((sxo) obj7, (vok) obj4, this.c, (Function0) obj6, (Function0) obj5, (o7l) obj3, (rk5) obj, iI7);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iI8 = p45.i0(3081);
                zti.t((m1i) obj7, (xot) obj6, (Function1) obj4, (e1i) obj5, this.c, (ket) obj3, (rk5) obj, iI8);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iI9 = p45.i0(1);
                t2j.L((l200) obj7, (jrq) obj4, (goz) obj6, (oxz) obj5, this.c, (o7l) obj3, (rk5) obj, iI9);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI10 = p45.i0(1);
                qri.z((or20) obj7, this.c, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI10);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ia0(Object obj, Object obj2, Object obj3, Object obj4, boolean z, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.d = obj3;
        this.e = obj4;
        this.c = z;
        this.f = o7lVar;
    }

    public /* synthetic */ ia0(Object obj, Object obj2, boolean z, Object obj3, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.c = z;
        this.e = obj3;
        this.d = function0;
        this.f = o7lVar;
    }

    public /* synthetic */ ia0(Object obj, Object obj2, boolean z, Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.c = z;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
    }

    public /* synthetic */ ia0(Object obj, boolean z, Function0 function0, Function0 function1, Function0 function2, Object obj2, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.c = z;
        this.d = function0;
        this.e = function1;
        this.h = function2;
        this.f = obj2;
    }

    public /* synthetic */ ia0(Set set, boolean z, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, int i) {
        this.b = (byte) 0;
        this.g = set;
        this.c = z;
        this.h = function1;
        this.d = function0;
        this.e = function2;
        this.f = o7lVar;
    }
}
