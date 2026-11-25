package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kh5 implements a4e {
    public final /* synthetic */ byte b;

    public /* synthetic */ kh5(byte b) {
        this.b = b;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iA & 1, (iA & 129) != 128)) {
                    bx9 bx9Var = biw.a;
                    jy9.G.F(phw.d(l7lVar, 1.0f), y29.m, false, wceVar, 6, 4);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                k72 k72Var = (k72) obj2;
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                k72Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ((wce) rk5Var2).h(k72Var) : ((wce) rk5Var2).j(k72Var) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                    oo3.h(k72Var.a, null, phw.d(l7lVar, 1.0f), null, ofj.g, 0.0f, null, wceVar2, 25016, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj3;
                int iA2 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iA2 & 1, (iA2 & 129) != 128)) {
                    cm60.i(wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                rk5 rk5Var5 = (rk5) obj3;
                int iA3 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iA3 & 1, (iA3 & 129) != 128)) {
                    bx9 bx9Var2 = biw.a;
                    jy9.G.F(phw.d(l7lVar, 1.0f), y29.m, false, wceVar5, 6, 4);
                } else {
                    wceVar5.w0();
                }
                break;
            case 5:
                k72 k72Var2 = (k72) obj2;
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                k72Var2.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= (iIntValue2 & 64) == 0 ? ((wce) rk5Var6).h(k72Var2) : ((wce) rk5Var6).j(k72Var2) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    oo3.h(k72Var2.a, null, phw.d(l7lVar, 1.0f), null, ofj.g, 0.0f, null, wceVar6, 25016, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar6.w0();
                }
                break;
            case 6:
                rk5 rk5Var7 = (rk5) obj3;
                int iD2 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iD2 & 1, (iD2 & 129) != 128)) {
                    wceVar7.w0();
                }
                break;
            case 7:
                rk5 rk5Var8 = (rk5) obj3;
                int iA4 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iA4 & 1, (iA4 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar8, 6);
                } else {
                    wceVar8.w0();
                }
                break;
            case 8:
                rk5 rk5Var9 = (rk5) obj3;
                int iD3 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iD3 & 1, (iD3 & 129) != 128)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar9.T);
                    q2q q2qVarP = wceVar9.p();
                    o7l o7lVarF = e78.F(wceVar9, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, mokVarC, ik5.g);
                    h7z.f(wceVar9, q2qVarP, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF, ik5.d);
                    elv elvVar = elv.i;
                    mx8 mx8Var = mx8.a;
                    ex8 ex8Var = ex8.n;
                    n8g n8gVar = n8g.Small;
                    mx8 mx8Var2 = zfx.a;
                    elvVar.D(ex8Var, "Image not available", null, n8gVar, o29.d, wceVar9, 3120, 4);
                    wceVar9.w(true);
                } else {
                    wceVar9.w0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                rk5 rk5Var10 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((iwh) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    u2j.d(jq6.n(0.8f, phw.e(l7lVar, 1.0f), false), wceVar10, 6);
                } else {
                    wceVar10.w0();
                }
                break;
            case 10:
                ((Integer) obj2).intValue();
                rk5 rk5Var11 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue4 & 1, (iIntValue4 & 129) != 128)) {
                    wq60.j(wceVar11, 0);
                    jy9.t.D(null, null, 0.0f, wceVar11, 0, 7);
                } else {
                    wceVar11.w0();
                }
                break;
            case 11:
                ((Boolean) obj2).booleanValue();
                rk5 rk5Var12 = (rk5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((ek3) obj).getClass();
                wce wceVar12 = (wce) rk5Var12;
                if (!wceVar12.t0(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    wceVar12.w0();
                }
                break;
            case 12:
                rk5 rk5Var13 = (rk5) obj3;
                int iA5 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iA5 & 1, (iA5 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar13, 6);
                } else {
                    wceVar13.w0();
                }
                break;
            case 13:
                rk5 rk5Var14 = (rk5) obj3;
                int iD4 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iD4 & 1, (iD4 & 129) != 128)) {
                    psg.f(phw.d(l7lVar, 1.0f), wceVar14, 6);
                } else {
                    wceVar14.w0();
                }
                break;
            case 14:
                rk5 rk5Var15 = (rk5) obj3;
                int iA6 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iA6 & 1, (iA6 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar15, 6);
                } else {
                    wceVar15.w0();
                }
                break;
            case 15:
                rk5 rk5Var16 = (rk5) obj3;
                int iD5 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iD5 & 1, (iD5 & 129) != 128)) {
                    psg.f(phw.d(l7lVar, 1.0f), wceVar16, 6);
                } else {
                    wceVar16.w0();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                rk5 rk5Var17 = (rk5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((iwh) obj).getClass();
                wce wceVar17 = (wce) rk5Var17;
                if (wceVar17.t0(iIntValue6 & 1, (iIntValue6 & 129) != 128)) {
                    p510.B(null, wceVar17, 0);
                } else {
                    wceVar17.w0();
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                rk5 rk5Var18 = (rk5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((iwh) obj).getClass();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue7 & 1, (iIntValue7 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar18, 6);
                } else {
                    wceVar18.w0();
                }
                break;
            case 18:
                rk5 rk5Var19 = (rk5) obj3;
                int iA7 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iA7 & 1, (iA7 & 129) != 128)) {
                    gfj.u(wceVar19, 0);
                } else {
                    wceVar19.w0();
                }
                break;
            case 19:
                rk5 rk5Var20 = (rk5) obj3;
                int iD6 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iD6 & 1, (iD6 & 129) != 128)) {
                    gfj.c(wceVar20, 0);
                } else {
                    wceVar20.w0();
                }
                break;
            case 20:
                rk5 rk5Var21 = (rk5) obj3;
                int iA8 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iA8 & 1, (iA8 & 129) != 128)) {
                    gfj.u(wceVar21, 0);
                } else {
                    wceVar21.w0();
                }
                break;
            case 21:
                rk5 rk5Var22 = (rk5) obj3;
                int iD7 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar22 = (wce) rk5Var22;
                if (wceVar22.t0(iD7 & 1, (iD7 & 129) != 128)) {
                    gfj.c(wceVar22, 0);
                } else {
                    wceVar22.w0();
                }
                break;
            case 22:
                rk5 rk5Var23 = (rk5) obj3;
                int iA9 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar23 = (wce) rk5Var23;
                if (wceVar23.t0(iA9 & 1, (iA9 & 129) != 128)) {
                    s2j.p(null, wceVar23, 0);
                } else {
                    wceVar23.w0();
                }
                break;
            case 23:
                ((Integer) obj2).intValue();
                rk5 rk5Var24 = (rk5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(iIntValue8 & 1, (iIntValue8 & 129) != 128)) {
                    qej.j(wceVar24, 0);
                } else {
                    wceVar24.w0();
                }
                break;
            case 24:
                rk5 rk5Var25 = (rk5) obj3;
                int iA10 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(iA10 & 1, (iA10 & 129) != 128)) {
                    bx9 bx9Var3 = biw.a;
                    jy9.G.w(6, wceVar25, phw.d(l7lVar, 1.0f), false);
                } else {
                    wceVar25.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                int iIntValue9 = ((Integer) obj2).intValue();
                rk5 rk5Var26 = (rk5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= ((wce) rk5Var26).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(iIntValue10 & 1, (iIntValue10 & 145) != 144)) {
                    ghj.w(dpy.f(String.valueOf(iIntValue9 + 1)), wceVar26, 0);
                } else {
                    wceVar26.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ovs ovsVar = (ovs) obj2;
                rk5 rk5Var27 = (rk5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                ((jdu) obj).getClass();
                ovsVar.getClass();
                if ((iIntValue11 & 48) == 0) {
                    iIntValue11 |= ((wce) rk5Var27).f(ovsVar.ordinal()) ? 32 : 16;
                }
                wce wceVar27 = (wce) rk5Var27;
                if (wceVar27.t0(iIntValue11 & 1, (iIntValue11 & 145) != 144)) {
                    vlf.u.I(dpy.f(ovsVar.getDisplayName()), null, null, null, null, 0, 0, null, null, null, wceVar27, 0, 0, 1022);
                } else {
                    wceVar27.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nnx nnxVar = (nnx) obj2;
                rk5 rk5Var28 = (rk5) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                ((jdu) obj).getClass();
                nnxVar.getClass();
                if ((iIntValue12 & 48) == 0) {
                    iIntValue12 |= (iIntValue12 & 64) == 0 ? ((wce) rk5Var28).h(nnxVar) : ((wce) rk5Var28).j(nnxVar) ? 32 : 16;
                }
                wce wceVar28 = (wce) rk5Var28;
                if (wceVar28.t0(iIntValue12 & 1, (iIntValue12 & 145) != 144)) {
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVarZ = chj.Z(nnxVar);
                    h1rVar.getClass();
                    h1r.a(i1rVarZ).e(k1r.Small, wceVar28, 6);
                } else {
                    wceVar28.w0();
                }
                break;
            default:
                smx smxVar = (smx) obj2;
                rk5 rk5Var29 = (rk5) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                ((jdu) obj).getClass();
                smxVar.getClass();
                if ((iIntValue13 & 48) == 0) {
                    iIntValue13 |= ((wce) rk5Var29).f(smxVar.ordinal()) ? 32 : 16;
                }
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(iIntValue13 & 1, (iIntValue13 & 145) != 144)) {
                    vlf.u.I(dpy.f(smxVar.name()), null, null, null, null, 0, 0, null, null, null, wceVar29, 0, 0, 1022);
                } else {
                    wceVar29.w0();
                }
                break;
        }
        return Unit.a;
    }
}
