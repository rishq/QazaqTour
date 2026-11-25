package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sz5 implements Function2 {
    public final /* synthetic */ byte b = 4;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ sz5(bs bsVar, lko lkoVar, boolean z, ks ksVar, ipo ipoVar, t6m t6mVar, Function0 function0, int i) {
        this.f = bsVar;
        this.g = lkoVar;
        this.c = z;
        this.h = ksVar;
        this.i = ipoVar;
        this.d = t6mVar;
        this.j = function0;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x019b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.d;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        Object obj8 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hvo.c((i1r) obj8, (bpy) obj7, (bpy) obj6, (iy5) obj5, this.c, (Function1) obj3, (gh5) obj4, (rk5) obj, p45.i0(1 | i));
                break;
            case 1:
                lly llyVar = (lly) obj8;
                x5i x5iVar = (x5i) obj7;
                Function1 function1 = (Function1) obj3;
                vly vlyVar = (vly) obj6;
                e2o e2oVar = (e2o) obj5;
                j39 j39Var = (j39) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ln6 ln6Var = new ln6(x5iVar, function1, vlyVar, e2oVar, j39Var, this.e);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, ln6Var, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    wceVar.w(true);
                    rhf rhfVarB = x5iVar.b();
                    rhf rhfVar = rhf.None;
                    boolean z2 = this.c;
                    if (rhfVarB == rhfVar || x5iVar.g() == null) {
                        z = false;
                    } else {
                        guh guhVarG = x5iVar.g();
                        guhVarG.getClass();
                        if (guhVarG.h() && z2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    cn3.k(llyVar, z, wceVar, 0);
                    if (x5iVar.b() == rhf.Cursor && z2) {
                        wceVar.F0(-714666198);
                        cn3.l(llyVar, wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-714589318);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                e250.p((ncf) obj8, this.c, (c6x) obj7, (mbf) obj6, (nbf) obj5, (mbf) obj3, (o7l) obj4, (rk5) obj, p45.i0(1 | i));
                break;
            case 3:
                ((Integer) obj2).getClass();
                dl5.x(this.c, (List) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1 | i));
                break;
            case 4:
                ((Integer) obj2).getClass();
                z7j.d((bs) obj8, (lko) obj7, this.c, (ks) obj6, (ipo) obj5, (t6m) obj3, (Function0) obj4, (rk5) obj, p45.i0(1 | i));
                break;
            case 5:
                ((Integer) obj2).getClass();
                rzi.n((tmw) obj8, (emw) obj7, (ahz) obj6, this.c, (Function1) obj3, (Function0) obj5, (o7l) obj4, (rk5) obj, p45.i0(1 | i));
                break;
            default:
                ((Integer) obj2).getClass();
                chj.A((oiu) obj8, (vt00) obj7, (qt00) obj6, this.c, (Function0) obj5, (Function0) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sz5(ncf ncfVar, boolean z, c6x c6xVar, mbf mbfVar, nbf nbfVar, mbf mbfVar2, o7l o7lVar, int i) {
        this.f = ncfVar;
        this.c = z;
        this.g = c6xVar;
        this.h = mbfVar;
        this.i = nbfVar;
        this.d = mbfVar2;
        this.j = o7lVar;
        this.e = i;
    }

    public /* synthetic */ sz5(i1r i1rVar, bpy bpyVar, bpy bpyVar2, iy5 iy5Var, boolean z, Function1 function1, gh5 gh5Var, int i) {
        this.f = i1rVar;
        this.g = bpyVar;
        this.h = bpyVar2;
        this.i = iy5Var;
        this.c = z;
        this.d = function1;
        this.j = gh5Var;
        this.e = i;
    }

    public /* synthetic */ sz5(oiu oiuVar, vt00 vt00Var, qt00 qt00Var, boolean z, Function0 function0, Function0 function1, Function1 function2, int i) {
        this.f = oiuVar;
        this.g = vt00Var;
        this.h = qt00Var;
        this.c = z;
        this.i = function0;
        this.j = function1;
        this.d = function2;
        this.e = i;
    }

    public /* synthetic */ sz5(tmw tmwVar, emw emwVar, ahz ahzVar, boolean z, Function1 function1, Function0 function0, o7l o7lVar, int i) {
        this.f = tmwVar;
        this.g = emwVar;
        this.h = ahzVar;
        this.c = z;
        this.d = function1;
        this.i = function0;
        this.j = o7lVar;
        this.e = i;
    }

    public /* synthetic */ sz5(lly llyVar, x5i x5iVar, boolean z, Function1 function1, vly vlyVar, e2o e2oVar, j39 j39Var, int i) {
        this.f = llyVar;
        this.g = x5iVar;
        this.c = z;
        this.d = function1;
        this.h = vlyVar;
        this.i = e2oVar;
        this.j = j39Var;
        this.e = i;
    }

    public /* synthetic */ sz5(boolean z, List list, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, int i) {
        this.c = z;
        this.f = list;
        this.g = function0;
        this.h = function1;
        this.i = function2;
        this.d = function3;
        this.j = o7lVar;
        this.e = i;
    }
}
