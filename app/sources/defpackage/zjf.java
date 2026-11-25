package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zjf implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zjf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        Object obj9 = this.c;
        switch (b) {
            case 0:
                xt20 xt20Var = (xt20) obj9;
                tt20 tt20Var = (tt20) obj8;
                tt20 tt20Var2 = (tt20) obj7;
                tt20 tt20Var3 = (tt20) obj6;
                js10 js10Var = (js10) obj5;
                ((Integer) obj2).getClass();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                    dl5.o(xt20Var, tt20Var, tt20Var2, tt20Var3, js10Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                h0p h0pVar = (h0p) obj9;
                r1w r1wVar = (r1w) obj8;
                Function2 function2 = (Function2) obj7;
                Function1 function1 = (Function1) obj6;
                Function1 function3 = (Function1) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((wce) rk5Var2).f(iIntValue2) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    o7l o7lVarH0 = ut3.H0(l7lVar, y29.C, 0.0f, 2);
                    boolean zH = wceVar2.h(function2);
                    int i = iIntValue3 & SyslogConstants.LOG_ALERT;
                    boolean z = zH | (i == 32);
                    Object objO0 = wceVar2.o0();
                    if (z || objO0 == pk5Var) {
                        objO0 = new uwk(function2, iIntValue2, (byte) 0);
                        wceVar2.R0(objO0);
                    }
                    zwk.c(h0pVar, iIntValue2, r1wVar, (Function1) objO0, function1, function3, o7lVarH0, wceVar2, i);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                wkb wkbVar = (wkb) obj9;
                h0p h0pVar2 = (h0p) obj8;
                uhl uhlVar = (uhl) obj7;
                uhl uhlVar2 = (uhl) obj6;
                v6p v6pVar = (v6p) obj5;
                int iIntValue4 = ((Integer) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ((wce) rk5Var3).f(iIntValue4) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    vkb vkbVar = (vkb) wkbVar;
                    int size = iIntValue4 % vkbVar.a.size();
                    Object objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = pqw.b(new nbf((Object) h0pVar2, iIntValue4, (Object) uhlVar, (Object) uhlVar2, (byte) 3));
                        wceVar3.R0(objO1);
                    }
                    tkb tkbVar = (tkb) vkbVar.a.get(size);
                    pcg pcgVar = new pcg((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b));
                    pcgVar.c = tkbVar.a;
                    rcg rcgVarA = pcgVar.a();
                    String str = v6pVar.c;
                    yh6 yh6Var = ofj.g;
                    h0pVar2.getClass();
                    o7l o7lVarD = cm60.D(phw.d(ln1.Z(l7lVar, new l0p(h0pVar2, iIntValue4, (byte) 3)), 1.0f), ((Boolean) ((w5x) objO1).getValue()).booleanValue(), ugh.SCALE, 6);
                    gh5 gh5Var = oie.d;
                    Object objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new edc(uhlVar, (byte) 25);
                        wceVar3.R0(objO2);
                    }
                    thj.s(rcgVarA, str, o7lVarD, gh5Var, null, null, null, (Function1) objO2, null, yh6Var, wceVar3, 100687872, 48, 128744);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                nml nmlVar = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                ll20 ll20VarH = nmlVar.i.h();
                fw6 fw6Var = fw6.b;
                egc.u.N((fvs) euw.m(yjx.d(fw6Var, ll20VarH, (el20) obj5, fw6Var), tos.a.b(fvs.class)), (Function0) obj9, (Function2) obj8, (Function1) obj7, (Function0) obj6, (rk5) obj3, 196616);
                break;
        }
        return Unit.a;
    }
}
