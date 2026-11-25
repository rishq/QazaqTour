package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class xk2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zk2 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ xk2(Function1 function1, zk2 zk2Var) {
        this.b = (byte) 2;
        this.d = function1;
        this.c = zk2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        zk2 zk2Var = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                p510.G(zk2Var, function1, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                p510.d(zk2Var, function1, (rk5) obj, p45.i0(1));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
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
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Reset Referral Preferences");
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new q0(function1, (byte) 23);
                        wceVar.R0(objO0);
                    }
                    jy9Var.E(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    vlf vlfVar = vlf.u;
                    apy apyVar2 = new apy(d6e.p("hasCompletedReferralSignUp: ", zk2Var.a));
                    uiy uiyVar = uiy.Size200;
                    vlfVar.I(apyVar2, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    vlfVar.I(new apy(d6e.p("hasShownThanksForJoiningDialog: ", zk2Var.b)), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p510.F(zk2Var, function1, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xk2(zk2 zk2Var, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = zk2Var;
        this.d = function1;
    }
}
