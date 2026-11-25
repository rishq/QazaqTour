package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vv1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ vv1(Function1 function1, Function1 function2, byte b) {
        this.b = b;
        this.c = function1;
        this.d = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 0;
        switch (this.b) {
            case 0:
                uy1 uy1Var = (uy1) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                uy1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(uy1Var) : ((wce) rk5Var).j(uy1Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = Integer.valueOf(uy1Var.a.b.size());
                        wceVar.R0(objO0);
                    }
                    int iIntValue2 = ((Number) objO0).intValue();
                    boolean z = (iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && wceVar.j(uy1Var));
                    Object objO1 = wceVar.o0();
                    if (z || objO1 == pk5Var) {
                        objO1 = new u8(uy1Var, (byte) 18);
                        wceVar.R0(objO1);
                    }
                    yp8 yp8VarB = k0p.b(0, 6, 2, wceVar, (Function0) objO1);
                    x05 x05VarA = v05.a(new j42(y29.E, false, null), jy9.p, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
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
                    zi3.g(yp8VarB, iIntValue2, wceVar, 48);
                    zi3.f(yp8VarB, uy1Var, this.c, this.d, wceVar, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    apy apyVar = new apy("Park Downloads");
                    Function1 function1 = this.c;
                    syi.l(apyVar, null, true, false, szr.K(-785201266, wceVar2, new r5p(function1, this.d)), wceVar2, 24960, 10);
                    syi.l(new apy("Area Downloads"), null, true, false, szr.K(-81022089, wceVar2, new de(function1, (byte) 29)), wceVar2, 24960, 10);
                    syi.l(new apy("Route"), null, true, false, szr.K(221865302, wceVar2, new s5p(function1, b)), wceVar2, 24960, 10);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
