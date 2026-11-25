package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jjb implements a4e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ dol d;
    public final /* synthetic */ bl20 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ b4e i;

    public /* synthetic */ jjb(emn emnVar, htn htnVar, Function0 function0, dol dolVar, Function1 function1, Function1 function2, Function1 function3) {
        this.e = emnVar;
        this.f = htnVar;
        this.c = function0;
        this.d = dolVar;
        this.g = function1;
        this.h = function2;
        this.i = function3;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        dol dolVar = this.d;
        Object obj7 = this.f;
        bl20 bl20Var = this.e;
        switch (b) {
            case 0:
                tmw tmwVar = (tmw) bl20Var;
                ahz ahzVar = (ahz) obj7;
                gjb gjbVar = (gjb) obj6;
                ekb ekbVar = (ekb) obj5;
                acb acbVar = (acb) b4eVar;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                wce wceVar = (wce) ((rk5) obj3);
                boolean zH = wceVar.h(dolVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new njb(dolVar, this.c);
                    wceVar.R0(objO0);
                }
                njb njbVar = (njb) objO0;
                boolean zF = Intrinsics.f(gjbVar, cjb.INSTANCE);
                boolean zJ = wceVar.j(ekbVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new kjb(ekbVar, (byte) 0);
                    wceVar.R0(objO1);
                }
                rzi.n(tmwVar, njbVar, ahzVar, zF, (Function1) objO1, acbVar, null, wceVar, 8);
                break;
            default:
                emn emnVar = (emn) bl20Var;
                htn htnVar = (htn) obj7;
                Function1 function1 = (Function1) obj6;
                Function1 function2 = (Function1) obj5;
                Function1 function3 = (Function1) b4eVar;
                nml nmlVar = (nml) obj2;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar.getClass();
                xwn xwnVar = (xwn) gfj.j0(nmlVar, tos.a.b(xwn.class));
                wce wceVar2 = (wce) ((rk5) obj3);
                boolean zJ2 = wceVar2.j(emnVar) | wceVar2.j(xwnVar) | wceVar2.j(htnVar);
                Object objO2 = wceVar2.o0();
                if (zJ2 || objO2 == pk5Var) {
                    qcm qcmVar = new qcm(emnVar, xwnVar, htnVar, (Continuation) null, (byte) 15);
                    htnVar = htnVar;
                    wceVar2.R0(qcmVar);
                    objO2 = qcmVar;
                }
                isg.k(wceVar2, xwnVar, (Function2) objO2);
                boolean zJ3 = wceVar2.j(dolVar);
                Object objO3 = wceVar2.o0();
                if (zJ3 || objO3 == pk5Var) {
                    objO3 = new tj2(dolVar, (byte) 6);
                    wceVar2.R0(objO3);
                }
                Function0 function0 = (Function0) objO3;
                boolean zJ4 = wceVar2.j(dolVar);
                Object objO4 = wceVar2.o0();
                if (zJ4 || objO4 == pk5Var) {
                    objO4 = new tj2(dolVar, (byte) 7);
                    wceVar2.R0(objO4);
                }
                Function0 function4 = (Function0) objO4;
                boolean zJ5 = wceVar2.j(dolVar);
                Object objO5 = wceVar2.o0();
                if (zJ5 || objO5 == pk5Var) {
                    objO5 = new tj2(dolVar, (byte) 8);
                    wceVar2.R0(objO5);
                }
                Function0 function5 = (Function0) objO5;
                boolean zJ6 = wceVar2.j(dolVar);
                Object objO6 = wceVar2.o0();
                if (zJ6 || objO6 == pk5Var) {
                    objO6 = new rj2(dolVar, (byte) 1);
                    wceVar2.R0(objO6);
                }
                Function2 function6 = (Function2) objO6;
                boolean zH2 = wceVar2.h(function1) | wceVar2.j(xwnVar);
                Object objO7 = wceVar2.o0();
                if (zH2 || objO7 == pk5Var) {
                    objO7 = new nam(function1, xwnVar, (byte) 25);
                    wceVar2.R0(objO7);
                }
                j61.s(htnVar, this.c, function0, function4, function5, function6, (Function0) objO7, function2, function3, wceVar2, 8);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jjb(tmw tmwVar, dol dolVar, ahz ahzVar, gjb gjbVar, ekb ekbVar, acb acbVar, Function0 function0) {
        this.e = tmwVar;
        this.d = dolVar;
        this.f = ahzVar;
        this.g = gjbVar;
        this.h = ekbVar;
        this.i = acbVar;
        this.c = function0;
    }
}
