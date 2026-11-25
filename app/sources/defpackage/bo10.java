package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bo10 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ bo10(List list, Function1 function1) {
        this.c = list;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        List<e3h> list = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    wceVar.F0(1566590266);
                    for (e3h e3hVar : list) {
                        vlf vlfVar = vlf.u;
                        apy apyVarF = dpy.f(e3hVar.a.name());
                        riy riyVar = riy.Size200;
                        mx8 mx8Var = zfx.a;
                        vlfVar.y(apyVarF, null, null, z19.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                        idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar2);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA, ik5.g);
                        h7z.f(wceVar, q2qVarP2, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF2, ik5.d);
                        boolean z = e3hVar.b;
                        wce wceVar2 = wceVar;
                        vlfVar.I(new apy("Is Upsell Available: "), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                        vlfVar.I(dpy.f(String.valueOf(!z)), null, null, !z ? vz8.d : d29.d, null, 0, 0, null, null, null, wceVar2, 0, 0, 1014);
                        wceVar2.w(true);
                        vlfVar.I(new apy(rr4.l("Self Cooloff End: ", e3hVar.c)), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                        vlfVar.I(new apy(rr4.l("Snooze End: ", e3hVar.d)), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                        wceVar = wceVar2;
                        jy9 jy9Var = jy9.r;
                        apy apyVar = new apy(d6e.B("Clear ", e3hVar.a.name(), " Cooloff"));
                        xp3 xp3Var = xp3.SMALL;
                        boolean zH = wceVar.h(function1) | wceVar.j(e3hVar);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == qk5.a) {
                            objO0 = new hny((Object) function1, (Object) e3hVar, (byte) 29);
                            wceVar.R0(objO0);
                        }
                        jy9Var.E(apyVar, null, (Function0) objO0, null, xp3Var, false, false, null, null, 0, 0, wceVar, 24624, 4072);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                go10.h(list, function1, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bo10(List list, Function1 function1, int i) {
        this.c = list;
        this.d = function1;
    }
}
