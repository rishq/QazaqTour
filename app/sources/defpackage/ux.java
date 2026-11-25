package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ux implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gh5 c;

    public /* synthetic */ ux(gh5 gh5Var, rgm rgmVar) {
        this.b = (byte) 26;
        this.c = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        float f = 1.0f;
        l7l l7lVar = l7l.b;
        gh5 gh5Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                zx.c(gh5Var, rk5Var, p45.i0(439));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bx9 bx9Var = ka6.a;
                    long j = ((vz4) wceVar.n(wa6.a)).a;
                    if (!((t05) wceVar.n(u05.a)).g() ? uq50.R(j) >= 0.5d : uq50.R(j) <= 0.5d) {
                        f = 0.87f;
                    }
                    isg.b(bx9Var.a(Float.valueOf(f)), gh5Var, wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                num.getClass();
                x94.h(gh5Var, rk5Var, p45.i0(7));
                break;
            case 3:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var.invoke(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                int iIntValue3 = num.intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gh5Var.invoke(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            case 5:
                int iIntValue4 = num.intValue();
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    hza.i(0, gh5Var, wceVar4, true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 6:
                int iIntValue5 = num.intValue();
                wce wceVar5 = (wce) rk5Var;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    gh5Var.invoke(wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
            case 7:
                int iIntValue6 = num.intValue();
                wce wceVar6 = (wce) rk5Var;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    gh5Var.invoke(wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                break;
            case 8:
                num.getClass();
                wv7.k(gh5Var, rk5Var, p45.i0(7));
                break;
            case 9:
                int iIntValue7 = num.intValue();
                wce wceVar7 = (wce) rk5Var;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    gh5Var.invoke(wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                break;
            case 10:
                int iIntValue8 = num.intValue();
                wce wceVar8 = (wce) rk5Var;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    gh5Var.invoke(agd.a, wceVar8, 6);
                } else {
                    wceVar8.w0();
                }
                break;
            case 11:
                int iIntValue9 = num.intValue();
                wce wceVar9 = (wce) rk5Var;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    gh5Var.invoke(wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                break;
            case 12:
                int iIntValue10 = num.intValue();
                wce wceVar10 = (wce) rk5Var;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    gh5Var.invoke(wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                break;
            case 13:
                int iIntValue11 = num.intValue();
                wce wceVar11 = (wce) rk5Var;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar11.T);
                    q2q q2qVarP2 = wceVar11.p();
                    o7l o7lVarF2 = e78.F(wceVar11, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar2);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, mokVarC, ik5.g);
                    h7z.f(wceVar11, q2qVarP2, ik5.f);
                    h7z.b(wceVar11, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar11, ik5.k);
                    h7z.f(wceVar11, o7lVarF2, ik5.d);
                    hza.i(0, gh5Var, wceVar11, true);
                } else {
                    wceVar11.w0();
                }
                break;
            case 14:
                int iIntValue12 = num.intValue();
                wce wceVar12 = (wce) rk5Var;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP3 = wceVar12.p();
                    o7l o7lVarF3 = e78.F(wceVar12, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, mokVarC2, ik5.g);
                    h7z.f(wceVar12, q2qVarP3, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF3, ik5.d);
                    hza.i(0, gh5Var, wceVar12, true);
                } else {
                    wceVar12.w0();
                }
                break;
            case 15:
                int iIntValue13 = num.intValue();
                wce wceVar13 = (wce) rk5Var;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    mok mokVarC3 = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar13.T);
                    q2q q2qVarP4 = wceVar13.p();
                    o7l o7lVarF4 = e78.F(wceVar13, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar13.J0();
                    if (wceVar13.S) {
                        wceVar13.o(vuhVar4);
                    } else {
                        wceVar13.U0();
                    }
                    h7z.f(wceVar13, mokVarC3, ik5.g);
                    h7z.f(wceVar13, q2qVarP4, ik5.f);
                    h7z.b(wceVar13, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar13, ik5.k);
                    h7z.f(wceVar13, o7lVarF4, ik5.d);
                    hza.i(0, gh5Var, wceVar13, true);
                } else {
                    wceVar13.w0();
                }
                break;
            case 16:
                int iIntValue14 = num.intValue();
                wce wceVar14 = (wce) rk5Var;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    mok mokVarC4 = rj3.c(jy9.c, false);
                    int iHashCode5 = Long.hashCode(wceVar14.T);
                    q2q q2qVarP5 = wceVar14.p();
                    o7l o7lVarF5 = e78.F(wceVar14, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar14.J0();
                    if (wceVar14.S) {
                        wceVar14.o(vuhVar5);
                    } else {
                        wceVar14.U0();
                    }
                    h7z.f(wceVar14, mokVarC4, ik5.g);
                    h7z.f(wceVar14, q2qVarP5, ik5.f);
                    h7z.b(wceVar14, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar14, ik5.k);
                    h7z.f(wceVar14, o7lVarF5, ik5.d);
                    hza.i(0, gh5Var, wceVar14, true);
                } else {
                    wceVar14.w0();
                }
                break;
            case 17:
                int iIntValue15 = num.intValue();
                wce wceVar15 = (wce) rk5Var;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    gh5Var.invoke(wceVar15, 0);
                } else {
                    wceVar15.w0();
                }
                break;
            case 18:
                num.getClass();
                ml6.n(gh5Var, rk5Var, p45.i0(7));
                break;
            case 19:
                num.getClass();
                xfj.d(gh5Var, rk5Var, p45.i0(7));
                break;
            case 20:
                int iIntValue16 = num.intValue();
                wce wceVar16 = (wce) rk5Var;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    t2j.n(gh5Var, wceVar16, 0);
                } else {
                    wceVar16.w0();
                }
                break;
            case 21:
                num.getClass();
                t2j.n(gh5Var, rk5Var, p45.i0(1));
                break;
            case 22:
                int iIntValue17 = num.intValue();
                wce wceVar17 = (wce) rk5Var;
                if (wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    gh5Var.invoke(Boolean.TRUE, wceVar17, 6);
                } else {
                    wceVar17.w0();
                }
                break;
            case 23:
                int iIntValue18 = num.intValue();
                wce wceVar18 = (wce) rk5Var;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    gh5Var.invoke(Boolean.FALSE, wceVar18, 6);
                } else {
                    wceVar18.w0();
                }
                break;
            case 24:
                int iIntValue19 = num.intValue();
                wce wceVar19 = (wce) rk5Var;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar19, 0);
                    int iQ0 = al6.q0(wceVar19);
                    q2q q2qVarP6 = wceVar19.p();
                    o7l o7lVarF6 = e78.F(wceVar19, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar6 = ik5.b;
                    wceVar19.J0();
                    if (wceVar19.S) {
                        wceVar19.o(vuhVar6);
                    } else {
                        wceVar19.U0();
                    }
                    h7z.f(wceVar19, x05VarA2, ik5.g);
                    h7z.f(wceVar19, q2qVarP6, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar19.S || !Intrinsics.f(wceVar19.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar19, iQ0, wa1Var);
                    }
                    h7z.f(wceVar19, o7lVarF6, ik5.d);
                    gh5Var.invoke(y05.a, wceVar19, 6);
                    wceVar19.w(true);
                } else {
                    wceVar19.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                num.getClass();
                a3j.p(gh5Var, rk5Var, p45.i0(7));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int iIntValue20 = num.intValue();
                wce wceVar20 = (wce) rk5Var;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    wceVar20.F0(-1287758015);
                    wceVar20.w(false);
                    wceVar20.F0(-1287699363);
                    wceVar20.w(false);
                    wceVar20.F0(-1287637890);
                    wceVar20.w(false);
                    gh5Var.invoke(wceVar20, 0);
                    wceVar20.F0(-1287534660);
                    wceVar20.w(false);
                    wceVar20.F0(-1287466088);
                    wceVar20.w(false);
                    wceVar20.F0(-1287402879);
                    wceVar20.w(false);
                    wceVar20.F0(-1287337066);
                    wceVar20.w(false);
                    wceVar20.F0(-1287265797);
                    wceVar20.w(false);
                } else {
                    wceVar20.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int iIntValue21 = num.intValue();
                wce wceVar21 = (wce) rk5Var;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    gh5Var.invoke(wceVar21, 6);
                } else {
                    wceVar21.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int iIntValue22 = num.intValue();
                wce wceVar22 = (wce) rk5Var;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    gh5Var.invoke(wceVar22, 6);
                } else {
                    wceVar22.w0();
                }
                break;
            default:
                int iIntValue23 = num.intValue();
                wce wceVar23 = (wce) rk5Var;
                if (wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mok mokVarC5 = rj3.c(jy9.c, false);
                    int iHashCode6 = Long.hashCode(wceVar23.T);
                    q2q q2qVarP7 = wceVar23.p();
                    o7l o7lVarF7 = e78.F(wceVar23, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar7 = ik5.b;
                    wceVar23.J0();
                    if (wceVar23.S) {
                        wceVar23.o(vuhVar7);
                    } else {
                        wceVar23.U0();
                    }
                    h7z.f(wceVar23, mokVarC5, ik5.g);
                    h7z.f(wceVar23, q2qVarP7, ik5.f);
                    h7z.b(wceVar23, Integer.valueOf(iHashCode6), ik5.j);
                    h7z.e(wceVar23, ik5.k);
                    h7z.f(wceVar23, o7lVarF7, ik5.d);
                    hza.i(0, gh5Var, wceVar23, true);
                } else {
                    wceVar23.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ux(gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.c = gh5Var;
    }

    public /* synthetic */ ux(gh5 gh5Var, byte b) {
        this.b = b;
        this.c = gh5Var;
    }
}
