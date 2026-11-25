package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sn implements Function2 {
    public final /* synthetic */ byte b = 3;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ sn(npm npmVar, boolean z, t1m t1mVar, boolean z2, dpm dpmVar, Function1 function1, Function1 function2) {
        this.e = npmVar;
        this.c = z;
        this.f = t1mVar;
        this.d = z2;
        this.g = dpmVar;
        this.h = function1;
        this.i = function2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f9  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        byte b = this.b;
        Object obj3 = this.f;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dl5.a(this.c, (Function0) obj7, (o7l) obj3, (List) obj6, (Function1) obj5, this.d, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pjf.j(this.c, this.d, (pm9) obj6, (bpy) obj5, (Function0) obj7, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 2:
                npm npmVar = (npm) obj7;
                t1m t1mVar = (t1m) obj3;
                dpm dpmVar = (dpm) obj6;
                Function1 function1 = (Function1) obj5;
                Function1 function2 = (Function1) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(phw.e(l7l.b, 1.0f), y29.G, 0.0f, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    tfg tfgVar = npmVar.d;
                    if (tfgVar.b.size() < 2) {
                        tfgVar = null;
                    }
                    if (tfgVar == null) {
                        wceVar.F0(-1990121804);
                        wceVar.w(false);
                    } else {
                        List list = tfgVar.b;
                        wceVar.F0(-1990121803);
                        vpm vpmVar = (vpm) list.get(0);
                        vpm vpmVar2 = (vpm) list.get(1);
                        if (this.c) {
                            t1mVar.getClass();
                            if (npmVar.a && t1mVar == t1m.InProgress) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        boolean z2 = this.d && dpmVar.a.g() == f7w.Collapsed;
                        boolean zH = wceVar.h(function1) | wceVar.h(dpmVar) | wceVar.h(function2);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == qk5.a) {
                            objO0 = new zfm(function1, dpmVar, function2, (byte) 1);
                            wceVar.R0(objO0);
                        }
                        cqm.b(vpmVar, vpmVar2, z, z2, (Function0) objO0, wceVar, 0);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ((e0t) obj7).f((p2v) obj6, this.c, (i2v) obj5, (n2v) obj4, this.d, (o7l) obj3, (rk5) obj, p45.i0(1572865));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sn(e0t e0tVar, p2v p2vVar, boolean z, i2v i2vVar, n2v n2vVar, boolean z2, o7l o7lVar, int i) {
        this.e = e0tVar;
        this.g = p2vVar;
        this.c = z;
        this.h = i2vVar;
        this.i = n2vVar;
        this.d = z2;
        this.f = o7lVar;
    }

    public /* synthetic */ sn(boolean z, Function0 function0, o7l o7lVar, List list, Function1 function1, boolean z2, Function1 function2, int i) {
        this.c = z;
        this.e = function0;
        this.f = o7lVar;
        this.g = list;
        this.h = function1;
        this.d = z2;
        this.i = function2;
    }

    public /* synthetic */ sn(boolean z, boolean z2, pm9 pm9Var, bpy bpyVar, Function0 function0, Function0 function1, o7l o7lVar, int i) {
        this.c = z;
        this.d = z2;
        this.g = pm9Var;
        this.h = bpyVar;
        this.e = function0;
        this.i = function1;
        this.f = o7lVar;
    }
}
