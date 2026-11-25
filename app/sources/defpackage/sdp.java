package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sdp implements a4e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ dol c;
    public final /* synthetic */ el20 d;
    public final /* synthetic */ m1i e;
    public final /* synthetic */ i8e f;
    public final /* synthetic */ float g;
    public final /* synthetic */ Function1 h;

    public /* synthetic */ sdp(dol dolVar, m1i m1iVar, i8e i8eVar, float f, Function1 function1, el20 el20Var) {
        this.c = dolVar;
        this.e = m1iVar;
        this.f = i8eVar;
        this.g = f;
        this.h = function1;
        this.d = el20Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        el20 el20Var = this.d;
        dol dolVar = this.c;
        switch (b) {
            case 0:
                nml nmlVar = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                wce wceVar = (wce) ((rk5) obj3);
                boolean zJ = wceVar.j(dolVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new sj2(dolVar, (byte) 5);
                    wceVar.R0(objO0);
                }
                Function1 function1 = (Function1) objO0;
                ll20 ll20VarH = nmlVar.i.h();
                fw6 fw6Var = fw6.b;
                el20Var.getClass();
                fw6Var.getClass();
                z9e z9eVar = (z9e) euw.m(new euw(ll20VarH, el20Var, fw6Var), tos.a.b(z9e.class));
                i1r i1rVar = (i1r) ut3.d0(z9eVar.d, wceVar, 0).getValue();
                gh5 gh5VarK = szr.K(313633608, wceVar, new zt1(function1, (byte) 6));
                Function1 function2 = this.h;
                u8o.i(this.e, this.f, gh5VarK, szr.K(-729367357, wceVar, new gae(i1rVar, function1, z9eVar, function2)), this.g, function2, wceVar, 3464);
                break;
            default:
                nml nmlVar2 = (nml) obj2;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar2.getClass();
                ivf ivfVar = nmlVar2.i;
                wce wceVar2 = (wce) ((rk5) obj3);
                boolean zJ2 = wceVar2.j(dolVar);
                Object objO1 = wceVar2.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new sj2(dolVar, (byte) 6);
                    wceVar2.R0(objO1);
                }
                Function1 function3 = (Function1) objO1;
                el20Var.getClass();
                euw euwVar = new euw(ivfVar.h(), el20Var, nmlVar2.getDefaultViewModelCreationExtras());
                uos uosVar = tos.a;
                b8z b8zVar = (b8z) euw.m(euwVar, uosVar.b(b8z.class));
                ll20 ll20VarH2 = ivfVar.h();
                fw6 fw6Var2 = fw6.b;
                z9e z9eVar2 = (z9e) euw.m(yjx.d(fw6Var2, ll20VarH2, el20Var, fw6Var2), uosVar.b(z9e.class));
                j7i j7iVar = j7i.ON_RESUME;
                boolean zJ3 = wceVar2.j(b8zVar);
                Object objO2 = wceVar2.o0();
                if (zJ3 || objO2 == pk5Var) {
                    objO2 = new pdp(b8zVar, (byte) 1);
                    wceVar2.R0(objO2);
                }
                d0f.h(j7iVar, null, (Function0) objO2, wceVar2, 6);
                i1r i1rVar2 = (i1r) ut3.d0(z9eVar2.d, wceVar2, 0).getValue();
                gh5 gh5VarK2 = szr.K(-1769032558, wceVar2, new zt1(function3, (byte) 7));
                Function1 function4 = this.h;
                u8o.i(this.e, this.f, gh5VarK2, szr.K(1039605005, wceVar2, new gae(z9eVar2, function3, i1rVar2, function4, (byte) 2)), this.g, function4, wceVar2, 3464);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sdp(dol dolVar, el20 el20Var, m1i m1iVar, i8e i8eVar, float f, Function1 function1) {
        this.c = dolVar;
        this.d = el20Var;
        this.e = m1iVar;
        this.f = i8eVar;
        this.g = f;
        this.h = function1;
    }
}
