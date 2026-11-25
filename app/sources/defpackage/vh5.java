package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh5 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ vh5(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object j210Var;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    jq6.g(null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                pow powVar = (pow) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(powVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ln1.e(powVar, null, null, wceVar2, iIntValue2 & 14, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                pow powVar2 = (pow) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(powVar2) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ln1.e(powVar2, null, null, wceVar3, iIntValue3 & 14, 6);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarC = phw.c(ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
                    x05 x05VarA = v05.a(al6.f, jy9.o, wceVar4, 6);
                    int iHashCode = Long.hashCode(wceVar4.N());
                    q2q q2qVarP = wceVar4.P();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.U()) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    ofj ofjVar = ofj.p;
                    o7l o7lVarN = phw.n(l7lVar, 20.0f);
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(ex8.s, "Search", o7lVarN, null, null, wceVar4, 432, 24);
                    wceVar4.z();
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                how howVar = (how) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ((wce) rk5Var5).h(howVar) : ((wce) rk5Var5).j(howVar) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    u2j.t(howVar, null, null, 0L, 0L, 0L, 0.0f, wceVar5, iIntValue5 & 14);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, szr.K(-1829064737, wceVar6, new l07((byte) 17)), wceVar6, 48, 1);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                List list3 = (List) obj3;
                list.getClass();
                list2.getClass();
                list3.getClass();
                return new tz00(list, list2, list3);
            default:
                gp00 gp00Var = (gp00) obj;
                ((Integer) obj3).getClass();
                wce wceVar7 = (wce) ((rk5) obj2);
                wceVar7.F0(1849239065);
                rng rngVar = rng.Focused;
                rng rngVar2 = rng.UnfocusedEmpty;
                if (gp00Var.c(rngVar, rngVar2)) {
                    j210Var = uq50.o0(67, 0, wx9.d, 2);
                } else {
                    j210Var = (gp00Var.c(rngVar2, rngVar) || gp00Var.c(rng.UnfocusedNotEmpty, rngVar2)) ? new j210(83, 67, wx9.d) : uq50.b0(0.0f, 7, null);
                }
                wceVar7.C();
                return j210Var;
        }
    }
}
