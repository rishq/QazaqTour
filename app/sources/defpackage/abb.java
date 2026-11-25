package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class abb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ short g;
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ abb(tfg tfgVar, String str, boolean z, fuq fuqVar, duh duhVar, int i, int i2) {
        this.b = (byte) 2;
        this.i = tfgVar;
        this.c = str;
        this.f = z;
        this.d = fuqVar;
        this.e = duhVar;
        this.g = i;
        this.h = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.g;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                hbb.i((iab) obj6, (Function1) obj5, (Function1) obj4, (o7l) obj3, this.f, (rk5) obj, iI0, this.h);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                hbb.f((gab) obj6, (Function1) obj5, (Function1) obj4, (o7l) obj3, this.f, (rk5) obj, iI1, this.h);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(s | 1);
                f9j.d((tfg) obj6, (String) obj5, this.f, (fuq) obj4, (duh) obj3, (rk5) obj, iI2, this.h);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(s | 1);
                bti.k((nkp) obj6, (Function2) obj5, (Function0) obj4, this.f, (o7l) obj3, (rk5) obj, iI3, this.h);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(s | 1);
                syi.s((azz) obj6, this.f, (xyz) obj5, (oxz) obj4, (o7l) obj3, (rk5) obj, iI4, this.h);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ abb(kab kabVar, Function1 function1, Function1 function2, o7l o7lVar, boolean z, int i, int i2, byte b) {
        this.b = b;
        this.i = kabVar;
        this.c = function1;
        this.d = function2;
        this.e = o7lVar;
        this.f = z;
        this.g = i;
        this.h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ abb(nkp nkpVar, Function2 function2, Function0 function0, boolean z, o7l o7lVar, int i, int i2) {
        this.b = (byte) 3;
        this.i = nkpVar;
        this.c = function2;
        this.d = function0;
        this.f = z;
        this.e = o7lVar;
        this.g = i;
        this.h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ abb(azz azzVar, boolean z, xyz xyzVar, oxz oxzVar, o7l o7lVar, int i, int i2) {
        this.b = (byte) 4;
        this.i = azzVar;
        this.f = z;
        this.c = xyzVar;
        this.d = oxzVar;
        this.e = o7lVar;
        this.g = i;
        this.h = i2;
    }
}
