package defpackage;

import java.time.LocalDate;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s6p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ s6p(int i, gh5 gh5Var, o7l o7lVar, uhl uhlVar, List list, Function1 function1) {
        this.b = (byte) 12;
        this.f = o7lVar;
        this.g = uhlVar;
        this.h = list;
        this.d = function1;
        this.e = gh5Var;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.f;
        Object obj6 = this.h;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s2j.l((v6p) obj7, (wkb) obj6, (Function0) obj4, (Function0) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                isi.q((lkp) obj7, this.c, (yi7) obj6, (Function0) obj4, (Function0) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                d8j.n((gzp) obj7, (Function1) obj6, (Function0) obj4, (Function1) obj3, (Function2) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                zfj.k((p0q) obj7, (Function0) obj4, (Function1) obj6, (Function2) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                h1q.g((tfg) obj7, (LocalDate) obj6, (i1q) obj4, (Function1) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((a0t) obj7).E((o7l) obj5, (vfx) obj6, (h62) obj4, (gh5) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                waj.o((wxq) obj7, (Function1) obj6, (Function0) obj4, (Function1) obj3, (Function1) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                waj.h((bpy) obj7, (e9g) obj6, (List) obj3, (Function1) obj5, (Function0) obj4, (rk5) obj, p45.i0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                szi.k((Long) obj7, (i1r) obj6, (Function0) obj4, (o7l) obj5, (qw2) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                rgr.a((lfr) obj7, (rfr) obj6, (Integer) obj4, (Function2) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                rzi.g((String) obj7, (m4g) obj6, (Function0) obj4, (o7l) obj5, (gh5) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                r2j.r((frx) obj7, (e1i) obj6, (brx) obj4, (onu) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 12:
                o7l o7lVar = (o7l) obj5;
                uhl uhlVar = (uhl) obj7;
                List list = (List) obj6;
                Function1 function1 = (Function1) obj4;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new kmt(uhlVar, (byte) 23);
                        wceVar.R0(objO0);
                    }
                    k71.a(zBooleanValue, (Function0) objO0, o7lVar, 0L, null, null, szr.K(-1137461965, wceVar, new kzc(this.c, gh5Var, o7lVar, uhlVar, list, function1)), wceVar, 1572912, 56);
                } else {
                    wceVar.w0();
                }
                break;
            case 13:
                ((Integer) obj2).getClass();
                hzg.c((pp00) obj7, (ip00) obj6, this.d, this.e, (u2d) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((evg) obj7).D((vfx) obj6, (gh5) obj4, (gh5) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                bti.G((w5x) obj7, (qj7) obj6, (w5x) obj4, (lf7) obj3, (o7l) obj5, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ s6p(lkp lkpVar, int i, yi7 yi7Var, Function0 function0, Function0 function1, o7l o7lVar, int i2) {
        this.b = (byte) 1;
        this.g = lkpVar;
        this.c = i;
        this.h = yi7Var;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
    }

    public /* synthetic */ s6p(gzp gzpVar, Function1 function1, Function0 function0, Function1 function2, Function2 function3, int i) {
        this.b = (byte) 2;
        this.g = gzpVar;
        this.h = function1;
        this.d = function0;
        this.e = function2;
        this.f = function3;
        this.c = i;
    }

    public /* synthetic */ s6p(p0q p0qVar, Function0 function0, Function1 function1, Function2 function2, o7l o7lVar, int i) {
        this.b = (byte) 3;
        this.g = p0qVar;
        this.d = function0;
        this.h = function1;
        this.e = function2;
        this.f = o7lVar;
        this.c = i;
    }

    public /* synthetic */ s6p(a0t a0tVar, o7l o7lVar, vfx vfxVar, h62 h62Var, gh5 gh5Var, int i) {
        this.b = (byte) 5;
        this.g = a0tVar;
        this.f = o7lVar;
        this.h = vfxVar;
        this.d = h62Var;
        this.e = gh5Var;
        this.c = i;
    }

    public /* synthetic */ s6p(bpy bpyVar, e9g e9gVar, List list, Function1 function1, Function0 function0, int i) {
        this.b = (byte) 7;
        this.g = bpyVar;
        this.h = e9gVar;
        this.e = list;
        this.f = function1;
        this.d = function0;
        this.c = i;
    }

    public /* synthetic */ s6p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.c = i;
    }

    public /* synthetic */ s6p(Object obj, Object obj2, Function0 function0, o7l o7lVar, Object obj3, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.d = function0;
        this.f = o7lVar;
        this.e = obj3;
        this.c = i;
    }
}
