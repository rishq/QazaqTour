package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aae implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ dol c;
    public final /* synthetic */ float d;
    public final /* synthetic */ i8e e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ aae(zae zaeVar, dol dolVar, float f, i8e i8eVar, Function1 function1, l18 l18Var, doj dojVar, Function1 function2) {
        this.g = zaeVar;
        this.c = dolVar;
        this.d = f;
        this.e = i8eVar;
        this.f = function1;
        this.h = l18Var;
        this.i = dojVar;
        this.j = function2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        switch (b) {
            case 0:
                cpy cpyVar = (cpy) obj8;
                y2e y2eVar = (y2e) obj7;
                el20 el20Var = (el20) obj6;
                m1i m1iVar = (m1i) obj5;
                nml nmlVar = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                ll20 ll20VarH = nmlVar.i.h();
                fw6 fw6Var = fw6.b;
                el20Var.getClass();
                fw6Var.getClass();
                z9e z9eVar = (z9e) euw.m(new euw(ll20VarH, el20Var, fw6Var), tos.a.b(z9e.class));
                wce wceVar = (wce) ((rk5) obj3);
                u7e u7eVar = (u7e) wceVar.n(q5j.a);
                Function1 function1 = this.f;
                boolean zH = wceVar.h(function1);
                i8e i8eVar = this.e;
                boolean zF = zH | wceVar.f(i8eVar.ordinal()) | wceVar.j(u7eVar);
                dol dolVar = this.c;
                boolean zJ = zF | wceVar.j(dolVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new ai(dolVar, function1, i8eVar, u7eVar, (byte) 18);
                    wceVar.R0(objO0);
                }
                gh5 gh5VarK = szr.K(1706452834, wceVar, new ec4(m1iVar, i8eVar, this.d, function1, (Function1) objO0, z9eVar, (i1r) ut3.d0(z9eVar.d, wceVar, 0).getValue()));
                if (cpyVar != null) {
                    wceVar.F0(-144971803);
                    q2j.l(cpyVar, y2eVar, null, gh5VarK, wceVar, 3072);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-144758647);
                    gh5VarK.invoke(wceVar, 6);
                    wceVar.w(false);
                }
                break;
            default:
                zae zaeVar = (zae) obj8;
                l18 l18Var = (l18) obj7;
                doj dojVar = (doj) obj6;
                Function1 function2 = (Function1) obj5;
                nml nmlVar2 = (nml) obj2;
                rk5 rk5Var = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar2.getClass();
                ll20 ll20VarH2 = nmlVar2.i.h();
                swf swfVar = new swf((byte) 1);
                iae iaeVar = new iae(l18Var, dojVar, zaeVar, nmlVar2, (byte) 2);
                uos uosVar = tos.a;
                swfVar.w(uosVar.b(pae.class), iaeVar);
                kk kkVarX = swfVar.x();
                fw6 fw6Var2 = fw6.b;
                fw6Var2.getClass();
                pae paeVar = (pae) euw.m(new euw(ll20VarH2, kkVarX, fw6Var2), uosVar.b(pae.class));
                m1i m1iVarA = p1i.a(paeVar.c, rk5Var);
                boolean zEquals = zaeVar.equals(xae.c);
                wce wceVar2 = (wce) rk5Var;
                boolean zH2 = wceVar2.h(m1iVarA.d());
                Object objO1 = wceVar2.o0();
                Object obj9 = objO1;
                if (zH2 || objO1 == pk5Var) {
                    ArrayList arrayList = m1iVarA.d().e;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj10 : arrayList) {
                        if (obj10 instanceof w9v) {
                            arrayList2.add(obj10);
                        }
                    }
                    wceVar2.R0(arrayList2);
                    obj9 = arrayList2;
                }
                List list = (List) obj9;
                boolean zJ2 = wceVar2.j(list);
                dol dolVar2 = this.c;
                boolean zJ3 = zJ2 | wceVar2.j(dolVar2);
                Object objO2 = wceVar2.o0();
                if (zJ3 || objO2 == pk5Var) {
                    objO2 = new eae(list, dolVar2, (byte) 1);
                    wceVar2.R0(objO2);
                }
                Function1 function3 = (Function1) objO2;
                Function1 function4 = this.f;
                gh5 gh5VarK2 = szr.K(1041458332, wceVar2, new ggm(function3, function4, function2, (byte) 6));
                uhl uhlVarU = hvo.u(nmlVar2.a().a("CurrentPhotoIndex"), wceVar2, 0);
                cso csoVarN = zEquals ? ut3.N(0.0f, this.d, 0.0f, 0.0f, 13) : ut3.M(3, 0.0f, 0.0f);
                o7l o7lVarQ = yg8.Q(l7l.b, !zEquals, new ti5((byte) 27), wceVar2, 6);
                boolean zJ4 = wceVar2.j(nmlVar2);
                Object objO3 = wceVar2.o0();
                if (zJ4 || objO3 == pk5Var) {
                    objO3 = new dae(nmlVar2, (byte) 2);
                    wceVar2.R0(objO3);
                }
                hvo.g(paeVar, this.e, uhlVarU, (Function0) objO3, function3, function4, o7lVarQ, csoVarN, null, khg.d, gh5VarK2, wceVar2, 805306376, 6, 256);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ aae(Function1 function1, i8e i8eVar, dol dolVar, bpy bpyVar, y2e y2eVar, el20 el20Var, m1i m1iVar, float f) {
        this.f = function1;
        this.e = i8eVar;
        this.c = dolVar;
        this.g = bpyVar;
        this.h = y2eVar;
        this.i = el20Var;
        this.j = m1iVar;
        this.d = f;
    }
}
