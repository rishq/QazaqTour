package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qqi implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qqi(egc egcVar, o7l o7lVar, ufx ufxVar, float f, Function0 function0, int i) {
        this.b = (byte) 2;
        this.d = egcVar;
        this.e = o7lVar;
        this.g = ufxVar;
        this.c = f;
        this.f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 20;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        float f = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj6;
                e1i e1iVar = (e1i) obj5;
                Function0 function0 = (Function0) obj4;
                Function0 function1 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    o7l o7lVarD = phw.d(ut3.J0(o41.Y(l7lVar), 0.0f, y29.C, 0.0f, 0.0f, 13), 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    z110 z110Var = (z110) CollectionsKt.firstOrNull(tfgVar);
                    if (z110Var == null) {
                        wceVar.F0(-1957136376);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1957136375);
                        tqi.a(z110Var, function0, wceVar, 0);
                        wceVar.w(false);
                    }
                    byte b3 = 7;
                    cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.J + y29.H + f, 7);
                    o7l o7lVarE = phw.e(new uvh(1.0f, true), 1.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
                    boolean zH = wceVar.h(tfgVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new wl(tfgVar, b3);
                        wceVar.R0(objO0);
                    }
                    p45.d(o7lVarN, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, 0, 504);
                    wceVar.w(true);
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1356779967, wceVar, new zw(function1, (byte) 20)), wceVar, 3120, 4);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                zjo zjoVar = (zjo) obj6;
                lgl lglVar = (lgl) obj5;
                String str = (String) obj4;
                Function1 function2 = (Function1) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    mvp mvpVar = zjoVar.a;
                    yjo yjoVar = (yjo) zjoVar.c.b.get(zjoVar.d);
                    boolean expanded = zjoVar.b.a.getExpanded();
                    o7l o7lVarR = phw.r(l7lVar, f);
                    sig sigVar = (sig) wceVar2.n(tig.a);
                    put putVar = new put(6);
                    boolean zH2 = wceVar2.h(function2);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new hxn(function2, b2);
                        wceVar2.R0(objO1);
                    }
                    a3j.c(mvpVar, yjoVar, expanded, b.b(o7lVarR, lglVar, sigVar, false, str, putVar, (Function0) objO1, 4), wceVar2, 0, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((egc) obj6).v((o7l) obj5, (ufx) obj3, this.c, (Function0) obj4, (rk5) obj, p45.i0(24577));
                break;
            default:
                ((Integer) obj2).getClass();
                rjw.a((Function1) obj6, (pr4) obj5, (or4) obj4, (uhl) obj3, this.c, (rk5) obj, p45.i0(3073));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qqi(Object obj, float f, Object obj2, Object obj3, b4e b4eVar, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
        this.e = obj2;
        this.f = obj3;
        this.g = b4eVar;
    }

    public /* synthetic */ qqi(Function1 function1, pr4 pr4Var, or4 or4Var, uhl uhlVar, float f, int i) {
        this.b = (byte) 3;
        this.d = function1;
        this.e = pr4Var;
        this.f = or4Var;
        this.g = uhlVar;
        this.c = f;
    }
}
