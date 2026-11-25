package defpackage;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ja4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ja4(cpy cpyVar, Function0 function0, o7l o7lVar, boolean z, boolean z2, int i) {
        this.b = (byte) 8;
        this.h = cpyVar;
        this.c = function0;
        this.f = o7lVar;
        this.d = z;
        this.e = z2;
        this.g = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                la4.a(iI0, rk5Var, (o7l) obj3, (Function0) obj4, (Function0) obj5, this.d, this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                doj.l((Function0) obj4, this.d, this.e, (a4e) obj5, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                boolean z = this.d;
                boolean z2 = this.e;
                hj30.x((hba) obj5, z, z2, (Function0) obj4, (o7l) obj3, (rk5) obj, iI1);
                break;
            case 3:
                ((Integer) obj2).getClass();
                svk.a((ncr) obj5, (Function0) obj4, this.d, this.e, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                int iI2 = p45.i0(i | 1);
                boolean z3 = this.d;
                boolean z4 = this.e;
                r9j.g(z3, z4, (File) obj3, (Function0) obj4, (Function0) obj5, (rk5) obj, iI2);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                boolean z5 = this.d;
                boolean z6 = this.e;
                vwr.a(z5, (o7l) obj3, z6, (lgl) obj4, (hpk) obj5, (rk5) obj, iI3);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i | 1);
                boolean z7 = this.d;
                boolean z8 = this.e;
                r2j.n((ktt) obj4, z7, (Function1) obj5, z8, (ket) obj3, (rk5) obj, iI4);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iI5 = p45.i0(i | 1);
                boolean z9 = this.d;
                ((elv) obj5).I((cpy) obj3, z9, (Function0) obj4, this.e, (rk5) obj, iI5);
                break;
            case 8:
                ((Integer) obj2).getClass();
                l3j.t((cpy) obj5, (Function0) obj4, (o7l) obj3, this.d, this.e, (rk5) obj, p45.i0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iI6 = p45.i0(i | 1);
                boolean z10 = this.d;
                boolean z11 = this.e;
                wxx.b(z10, z11, (hr8) obj5, (Function0) obj4, (lgl) obj3, (rk5) obj, iI6);
                break;
            case 10:
                ((Integer) obj2).getClass();
                int iI7 = p45.i0(i | 1);
                boolean z12 = this.d;
                boolean z13 = this.e;
                wxx.a(z12, (Function1) obj4, (o7l) obj3, z13, (hr8) obj5, (rk5) obj, iI7);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI8 = p45.i0(i | 1);
                boolean z14 = this.d;
                boolean z15 = this.e;
                fti.h((vey) obj5, z14, z15, (Function0) obj4, (o7l) obj3, (rk5) obj, iI8);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ja4(ncr ncrVar, Function0 function0, boolean z, boolean z2, o7l o7lVar, int i) {
        this.b = (byte) 3;
        this.h = ncrVar;
        this.c = function0;
        this.d = z;
        this.e = z2;
        this.f = o7lVar;
        this.g = i;
    }

    public /* synthetic */ ja4(ktt kttVar, boolean z, Function1 function1, boolean z2, ket ketVar, int i) {
        this.b = (byte) 6;
        this.c = kttVar;
        this.d = z;
        this.h = function1;
        this.e = z2;
        this.f = ketVar;
        this.g = i;
    }

    public /* synthetic */ ja4(elv elvVar, cpy cpyVar, boolean z, Function0 function0, boolean z2, int i) {
        this.b = (byte) 7;
        this.h = elvVar;
        this.f = cpyVar;
        this.d = z;
        this.c = function0;
        this.e = z2;
        this.g = i;
    }

    public /* synthetic */ ja4(int i, o7l o7lVar, Function0 function0, Function0 function1, boolean z, boolean z2) {
        this.b = (byte) 0;
        this.d = z;
        this.c = function0;
        this.h = function1;
        this.e = z2;
        this.f = o7lVar;
        this.g = i;
    }

    public /* synthetic */ ja4(Object obj, boolean z, boolean z2, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.h = obj;
        this.d = z;
        this.e = z2;
        this.c = function0;
        this.f = o7lVar;
        this.g = i;
    }

    public /* synthetic */ ja4(Function0 function0, boolean z, boolean z2, a4e a4eVar, o7l o7lVar, int i) {
        this.b = (byte) 1;
        this.c = function0;
        this.d = z;
        this.e = z2;
        this.h = a4eVar;
        this.f = o7lVar;
        this.g = i;
    }

    public /* synthetic */ ja4(boolean z, o7l o7lVar, boolean z2, lgl lglVar, hpk hpkVar, int i) {
        this.b = (byte) 5;
        this.d = z;
        this.f = o7lVar;
        this.e = z2;
        this.c = lglVar;
        this.h = hpkVar;
        this.g = i;
    }

    public /* synthetic */ ja4(boolean z, Function1 function1, o7l o7lVar, boolean z2, hr8 hr8Var, int i) {
        this.b = (byte) 10;
        this.d = z;
        this.c = function1;
        this.f = o7lVar;
        this.e = z2;
        this.h = hr8Var;
        this.g = i;
    }

    public /* synthetic */ ja4(boolean z, boolean z2, hr8 hr8Var, Function0 function0, lgl lglVar, int i) {
        this.b = (byte) 9;
        this.d = z;
        this.e = z2;
        this.h = hr8Var;
        this.c = function0;
        this.f = lglVar;
        this.g = i;
    }

    public /* synthetic */ ja4(boolean z, boolean z2, File file, Function0 function0, Function0 function1, int i) {
        this.b = (byte) 4;
        this.d = z;
        this.e = z2;
        this.f = file;
        this.c = function0;
        this.h = function1;
        this.g = i;
    }
}
