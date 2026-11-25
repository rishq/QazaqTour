package defpackage;

import androidx.compose.foundation.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xhw implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ xhw(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                qri.o((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                isi.F((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                fti.E((rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                pgj.r((rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                pgj.s((rk5) obj, p45.i0(7));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                lwi.F((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                t2j.d((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                t2j.c((rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                lwi.A((rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj).getClass();
                mrx mrxVar = (mrx) obj2;
                mrxVar.getClass();
                return mrxVar.getKey();
            case 10:
                ((Integer) obj2).getClass();
                l3j.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                x9j.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                egj.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, y29.H, 0.0f, 0.0f, 13), y29.G, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                    bx9 bx9Var = biw.a;
                    jy9.G.F(phw.o(l7lVar, 342.0f, 120.0f), y29.m, false, wceVar, 6, 4);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 14:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.H, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar2, 0);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, x05VarA2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                    x05 x05VarA3 = v05.a(new j42(y29.E, true, new b31((byte) 25)), ia3Var, wceVar2, 0);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarH1);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA3, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    wceVar2.F0(-690106857);
                    for (int i = 0; i < 3; i++) {
                        if (i != 0) {
                            wceVar2.F0(-2083321482);
                            o7l o7lVarH = phw.h(phw.e(l7lVar, 1.0f), 1.0f, 1.0f);
                            mx8 mx8Var = zfx.a;
                            rj3.a(yg8.n(o7lVarH, hz8.d.d(wceVar2), bb20.k), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(-2083008196);
                            wceVar2.w(false);
                        }
                        r2j.s(null, wceVar2, 0);
                    }
                    wceVar2.w(false);
                    wceVar2.w(true);
                    jy9.t.D(null, null, 0.0f, wceVar2, 0, 7);
                    wceVar2.F0(-1874605986);
                    for (int i2 = 0; i2 < 2; i2++) {
                        zfx.b.getClass();
                        r2j.c(ut3.H0(l7lVar, y29.G, 0.0f, 2), wceVar2, 0);
                    }
                    wceVar2.w(false);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                t2j.e((rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                return Integer.valueOf(((znk) obj).M(((Integer) obj2).intValue()));
            case 17:
                return Integer.valueOf(((znk) obj).B(((Integer) obj2).intValue()));
            case 18:
                return Integer.valueOf(((znk) obj).c(((Integer) obj2).intValue()));
            case 19:
                return Integer.valueOf(((znk) obj).G(((Integer) obj2).intValue()));
            case 20:
                ((Integer) obj2).getClass();
                mbj.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                kez kezVar = (kez) obj;
                d7s d7sVar = (d7s) obj2;
                kezVar.getClass();
                d7sVar.getClass();
                if (kezVar instanceof iez) {
                    return new jez(true, d7sVar, true);
                }
                if (kezVar instanceof jez) {
                    d7s d7sVar2 = ((jez) kezVar).b;
                    return (d7sVar2.a == d7sVar.a && d7sVar2.b == d7sVar.b) ? new jez(false, d7sVar, false) : new jez(true, d7sVar, false);
                }
                k530.a();
                return null;
            case 22:
                return Boolean.valueOf(Intrinsics.f(((ggz) obj).getUid(), ((ggz) obj2).getUid()));
            case 23:
                ((Integer) obj2).getClass();
                shz.d((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                egj.G((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj).intValue();
                cu00 cu00Var = (cu00) obj2;
                cu00Var.getClass();
                return cu00Var.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj).intValue();
                gv00 gv00Var = (gv00) obj2;
                gv00Var.getClass();
                return Integer.valueOf(gv00Var.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                o7l o7lVar = (o7l) obj;
                Function0 function0 = (Function0) obj2;
                o7lVar.getClass();
                function0.getClass();
                return b.c(o7lVar, false, null, null, function0, 15);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    j42 j42Var2 = new j42(y29.D, true, new b31((byte) 25));
                    ia3 ia3Var2 = jy9.p;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    x05 x05VarA4 = v05.a(j42Var2, ia3Var2, wceVar3, 48);
                    int iHashCode4 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP4 = wceVar3.p();
                    o7l o7lVarF4 = e78.F(wceVar3, o7lVarE2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar3);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA4, ik5.g);
                    h7z.f(wceVar3, q2qVarP4, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF4, ik5.d);
                    isi.F(wceVar3, 0);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            default:
                ((bvh) obj).F = true;
                Unit unit = Unit.a;
                return Unit.a;
        }
    }

    public /* synthetic */ xhw(int i, byte b) {
        this.b = b;
    }
}
