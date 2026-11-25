package defpackage;

import android.app.Activity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class igm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ igm(npm npmVar, tgm tgmVar, t6m t6mVar, t1m t1mVar, i4m i4mVar, uhl uhlVar, aum aumVar, uhl uhlVar2, Activity activity, foj fojVar, uhl uhlVar3, uhl uhlVar4) {
        this.c = npmVar;
        this.d = tgmVar;
        this.e = t6mVar;
        this.f = t1mVar;
        this.g = i4mVar;
        this.h = uhlVar;
        this.l = aumVar;
        this.i = uhlVar2;
        this.m = activity;
        this.n = fojVar;
        this.j = uhlVar3;
        this.k = uhlVar4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object tamVar;
        pk5 pk5Var;
        wce wceVar;
        t6m t6mVar;
        byte b = this.b;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.j;
        Object obj8 = this.i;
        Object obj9 = this.h;
        Object obj10 = this.g;
        Object obj11 = this.f;
        Object obj12 = this.e;
        Object obj13 = this.d;
        Object obj14 = this.c;
        switch (b) {
            case 0:
                npm npmVar = (npm) obj14;
                tgm tgmVar = (tgm) obj13;
                t6m t6mVar2 = (t6m) obj12;
                t1m t1mVar = (t1m) obj11;
                i4m i4mVar = (i4m) obj10;
                w5x w5xVar = (w5x) obj9;
                aum aumVar = (aum) obj5;
                w5x w5xVar2 = (w5x) obj8;
                Activity activity = (Activity) obj4;
                foj fojVar = (foj) obj3;
                w5x w5xVar3 = (w5x) obj7;
                w5x w5xVar4 = (w5x) obj6;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var;
                if (!wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar2.w0();
                } else if (npmVar.n.isEditingWaypoint()) {
                    wceVar2.F0(1821388015);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1819380486);
                    uhl uhlVarU = hvo.u(tgmVar.h(), wceVar2, 0);
                    re7 re7Var = (re7) w5xVar3.getValue();
                    int iIntValue2 = ((Number) w5xVar.getValue()).intValue();
                    boolean zBooleanValue = ((Boolean) uhlVarU.getValue()).booleanValue();
                    la0 la0Var = (la0) w5xVar2.getValue();
                    boolean z = ((bum) w5xVar4.getValue()).d;
                    boolean zJ = wceVar2.j(t6mVar2);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var2 = qk5.a;
                    if (zJ || objO0 == pk5Var2) {
                        pk5Var = pk5Var2;
                        wceVar = wceVar2;
                        tamVar = new tam(0, t6mVar2, t6m.class, "handleRecordingReport", "handleRecordingReport()V", 0, (byte) 14);
                        t6mVar = t6mVar2;
                        wceVar.R0(tamVar);
                    } else {
                        tamVar = objO0;
                        t6mVar = t6mVar2;
                        pk5Var = pk5Var2;
                        wceVar = wceVar2;
                    }
                    dfh dfhVar = (dfh) tamVar;
                    zfx.b.getClass();
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7);
                    boolean zH = wceVar.h(tgmVar) | wceVar.h(w5xVar);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new nam(tgmVar, w5xVar, (byte) 6);
                        wceVar.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zJ2 = wceVar.j(aumVar) | wceVar.h(w5xVar2) | wceVar.j(activity) | wceVar.j(fojVar);
                    Object objO2 = wceVar.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new f32(aumVar, activity, fojVar, w5xVar2, (byte) 16);
                        wceVar.R0(objO2);
                    }
                    la0 la0Var2 = la0.j;
                    vzd.f(re7Var, t1mVar, t6mVar, i4mVar, iIntValue2, function0, o7lVarJ0, zBooleanValue, la0Var, (Function0) objO2, z, (Function0) dfhVar, wceVar, 0);
                    wceVar.w(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                zfj.h((Set) obj14, (y50) obj13, (String) obj12, (t7k) obj11, (ofy) obj10, (Function1) obj9, (Function2) obj8, (tfg) obj7, (Function1) obj6, (Function1) obj5, (mac) obj4, (cmf) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ igm(Set set, y50 y50Var, String str, t7k t7kVar, ofy ofyVar, Function1 function1, Function2 function2, tfg tfgVar, Function1 function3, Function1 function4, mac macVar, cmf cmfVar, int i) {
        this.c = set;
        this.d = y50Var;
        this.e = str;
        this.f = t7kVar;
        this.g = ofyVar;
        this.h = function1;
        this.i = function2;
        this.j = tfgVar;
        this.k = function3;
        this.l = function4;
        this.m = macVar;
        this.n = cmfVar;
    }
}
