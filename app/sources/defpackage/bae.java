package defpackage;

import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bae implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ b4e d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ bae(dol dolVar, wpn wpnVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3) {
        this.b = (byte) 1;
        this.c = dolVar;
        this.e = wpnVar;
        this.d = function1;
        this.f = function2;
        this.g = function0;
        this.h = function3;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 0;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        b4e b4eVar = this.d;
        Object obj8 = this.c;
        Object obj9 = this.e;
        switch (b) {
            case 0:
                i8e i8eVar = (i8e) obj9;
                dol dolVar = (dol) obj8;
                Function1 function1 = (Function1) b4eVar;
                doj dojVar = (doj) obj6;
                zae zaeVar = (zae) obj5;
                nml nmlVar = (nml) obj2;
                rk5 rk5Var = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar.getClass();
                ll20 ll20VarH = nmlVar.i.h();
                swf swfVar = new swf((byte) 1);
                iae iaeVar = new iae((l18) obj7, dojVar, zaeVar, nmlVar, (byte) 0);
                uos uosVar = tos.a;
                swfVar.w(uosVar.b(pae.class), iaeVar);
                kk kkVarX = swfVar.x();
                fw6 fw6Var = fw6.b;
                fw6Var.getClass();
                pae paeVar = (pae) euw.m(new euw(ll20VarH, kkVarX, fw6Var), uosVar.b(pae.class));
                m1i m1iVarA = p1i.a(paeVar.c, rk5Var);
                wce wceVar = (wce) rk5Var;
                boolean zH = wceVar.h(m1iVarA.d());
                Object objO0 = wceVar.o0();
                Object obj10 = objO0;
                if (zH || objO0 == pk5Var) {
                    ArrayList arrayList = m1iVarA.d().e;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj11 : arrayList) {
                        if (obj11 instanceof w9v) {
                            arrayList2.add(obj11);
                        }
                    }
                    wceVar.R0(arrayList2);
                    obj10 = arrayList2;
                }
                List list = (List) obj10;
                uhl uhlVarU = hvo.u(nmlVar.a().a("CurrentPhotoIndex"), wceVar, 0);
                o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                boolean zJ = wceVar.j(nmlVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new dae(nmlVar, b2);
                    wceVar.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                boolean zJ2 = wceVar.j(list) | wceVar.j(dolVar);
                Object objO2 = wceVar.o0();
                if (zJ2 || objO2 == pk5Var) {
                    objO2 = new eae(list, dolVar, (byte) 0);
                    wceVar.R0(objO2);
                }
                hvo.g(paeVar, i8eVar, uhlVarU, function0, (Function1) objO2, function1, o7lVarJ0, null, null, null, null, wceVar, 1572872, 0, 1920);
                break;
            case 1:
                dol dolVar2 = (dol) obj8;
                wpn wpnVar = (wpn) obj9;
                Function1 function2 = (Function1) b4eVar;
                Function1 function3 = (Function1) obj7;
                Function0 function4 = (Function0) obj6;
                Function0 function5 = (Function0) obj5;
                nml nmlVar2 = (nml) obj2;
                rk5 rk5Var2 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar2.getClass();
                LogbookEntryPoint logbookEntryPoint = ((rwn) gfj.j0(nmlVar2, tos.a.b(rwn.class))).b;
                boolean z = dolVar2.b.o() != null;
                wce wceVar2 = (wce) rk5Var2;
                boolean zJ3 = wceVar2.j(wpnVar);
                Object objO3 = wceVar2.o0();
                if (zJ3 || objO3 == pk5Var) {
                    q31 q31Var = new q31(3, wpnVar, wpn.class, "onLogbookItemClick", "onLogbookItemClick(JLjava/lang/String;Z)V", 0, (byte) 6);
                    wceVar2.R0(q31Var);
                    objO3 = q31Var;
                }
                y3e y3eVar = (y3e) ((dfh) objO3);
                boolean zJ4 = wceVar2.j(dolVar2);
                Object objO4 = wceVar2.o0();
                if (zJ4 || objO4 == pk5Var) {
                    objO4 = new sj2(dolVar2, (byte) 2);
                    wceVar2.R0(objO4);
                }
                Function1 function6 = (Function1) objO4;
                boolean zJ5 = wceVar2.j(dolVar2);
                Object objO5 = wceVar2.o0();
                if (zJ5 || objO5 == pk5Var) {
                    objO5 = new pqg(dolVar2, (byte) 15);
                    wceVar2.R0(objO5);
                }
                y3e y3eVar2 = (y3e) objO5;
                boolean zH2 = wceVar2.h(function2);
                Object objO6 = wceVar2.o0();
                if (zH2 || objO6 == pk5Var) {
                    objO6 = new qhm(function2, (byte) 27);
                    wceVar2.R0(objO6);
                }
                Function0 function7 = (Function0) objO6;
                boolean zH3 = wceVar2.h(function3);
                Object objO7 = wceVar2.o0();
                if (zH3 || objO7 == pk5Var) {
                    objO7 = new qhm(function3, (byte) 28);
                    wceVar2.R0(objO7);
                }
                Function0 function8 = (Function0) objO7;
                boolean zJ6 = wceVar2.j(wpnVar) | wceVar2.h(function4);
                Object objO8 = wceVar2.o0();
                if (zJ6 || objO8 == pk5Var) {
                    objO8 = new nam(wpnVar, function4, (byte) 24);
                    wceVar2.R0(objO8);
                }
                int i = wpn.y;
                j61.x(wpnVar, logbookEntryPoint, z, y3eVar, function6, y3eVar2, function7, function8, (Function0) objO8, function5, wceVar2, 8);
                break;
            case 2:
                fvs fvsVar = (fvs) obj9;
                Function0 function9 = (Function0) obj7;
                Function2 function10 = (Function2) obj6;
                dol dolVar3 = (dol) obj8;
                Function1 function11 = (Function1) b4eVar;
                Function0 function12 = (Function0) obj5;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar3 = (wce) ((rk5) obj3);
                boolean zJ7 = wceVar3.j(dolVar3);
                Object objO9 = wceVar3.o0();
                if (zJ7 || objO9 == pk5Var) {
                    objO9 = new tj2(dolVar3, HttpConstants.CR);
                    wceVar3.R0(objO9);
                }
                mbj.z(fvsVar, function9, function10, (Function0) objO9, function11, function12, wceVar3, 8);
                break;
            default:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                bxz.b((h000) obj9, (z340) obj8, (Function0) b4eVar, (d000) obj7, (baw) obj6, (o7l) obj5, (rk5) obj3, h000.D);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bae(fvs fvsVar, Function0 function0, Function2 function2, dol dolVar, Function1 function1, Function0 function3) {
        this.b = (byte) 2;
        this.e = fvsVar;
        this.f = function0;
        this.g = function2;
        this.c = dolVar;
        this.d = function1;
        this.h = function3;
    }

    public /* synthetic */ bae(Object obj, Object obj2, b4e b4eVar, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.d = b4eVar;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
    }
}
