package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.i;
import io.ktor.http.cio.ConnectionOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qi5 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qi5(int i) {
        this.b = (byte) 29;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9.t.H(null, null, 0.0f, wceVar, 0, 7);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    jy9 jy9Var = jy9.G;
                    o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 134.0f);
                    float f = y29.l;
                    jy9Var.F(o7lVarG, f, false, wceVar2, 6, 4);
                    jy9Var.F(phw.g(jwo.e(l7lVar, y29.G, wceVar2, l7lVar, 1.0f), 358.0f), f, false, wceVar2, 6, 4);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var = mx8.a;
                    dx8 dx8Var = dx8.o;
                    mx8 mx8Var2 = zfx.a;
                    ofjVar.o(dx8Var, null, null, m8g.Large, l29.d, wceVar3, 3120, 4);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    oo3.h(cn3.o0(2131230940, wceVar4, 0), uq50.d0(wceVar4, R.string.backpacking_card_illustration_content_description), phw.n(l7lVar, 48.0f), null, null, 0.0f, null, wceVar4, 392, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    oo3.h(cn3.o0(2131232354, wceVar5, 0), null, phw.n(l7lVar, 52.0f), null, null, 0.0f, null, wceVar5, 440, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_tent, wceVar6, 0), uq50.d0(wceVar6, R.string.network_connection_required_title), null, null, null, 0.0f, null, wceVar6, 8, 124);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (!wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    zfx.b.getClass();
                    e78.d(wceVar9, o41.Z(phw.g(l7lVar, y29.H)));
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (!wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_live_share, wceVar11, 0), null, null, null, null, 0.0f, null, wceVar11, 56, 124);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    ofj ofjVar2 = ofj.p;
                    mx8 mx8Var3 = mx8.a;
                    dx8 dx8Var2 = dx8.n;
                    mx8 mx8Var4 = zfx.a;
                    ofjVar2.o(dx8Var2, null, null, m8g.Large, l29.d, wceVar12, 3120, 4);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    zti.c(wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 13:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    s2l s2lVar = s2l.d;
                    mx8 mx8Var5 = zfx.a;
                    s2lVar.y(384, 0, wceVar14, u2j.C(l7lVar, "modular_upsell_mini_sheet_outside", wceVar14), x19.d);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 14:
                rk5 rk5Var15 = (rk5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    i.a.a(null, wceVar15, 48);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 15:
                rk5 rk5Var16 = (rk5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                wce wceVar16 = (wce) rk5Var16;
                if (!wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    wceVar16.w0();
                }
                return Unit.a;
            case 16:
                rk5 rk5Var17 = (rk5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                wce wceVar17 = (wce) rk5Var17;
                if (wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    zti.g(null, wceVar17, 0, 1);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 17:
                rk5 rk5Var18 = (rk5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    zti.f(wceVar18, 0);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 18:
                rk5 rk5Var19 = (rk5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar19, 0);
                    int iHashCode = Long.hashCode(wceVar19.T);
                    q2q q2qVarP = wceVar19.p();
                    o7l o7lVarF = e78.F(wceVar19, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar19.J0();
                    if (wceVar19.S) {
                        wceVar19.o(vuhVar);
                    } else {
                        wceVar19.U0();
                    }
                    h7z.f(wceVar19, x05VarA, ik5.g);
                    h7z.f(wceVar19, q2qVarP, ik5.f);
                    h7z.b(wceVar19, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar19, ik5.k);
                    h7z.f(wceVar19, o7lVarF, ik5.d);
                    p2j.e(120.0f, 96.0f, wceVar19, 54);
                    jy9 jy9Var2 = jy9.t;
                    jy9Var2.C(null, null, 0.0f, wceVar19, 0, 7);
                    p2j.e(104.0f, 72.0f, wceVar19, 54);
                    jy9Var2.C(null, null, 0.0f, wceVar19, 0, 7);
                    p2j.e(144.0f, 180.0f, wceVar19, 54);
                    wceVar19.w(true);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 19:
                rk5 rk5Var20 = (rk5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar20, 0);
                    int iHashCode2 = Long.hashCode(wceVar20.T);
                    q2q q2qVarP2 = wceVar20.p();
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarF2 = e78.F(wceVar20, l7lVar2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar20.J0();
                    if (wceVar20.S) {
                        wceVar20.o(vuhVar2);
                    } else {
                        wceVar20.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar20, x05VarA2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar20, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar20, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar20, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar20, o7lVarF2, wa1Var4);
                    bx9 bx9Var2 = biw.a;
                    jy9 jy9Var3 = jy9.G;
                    o7l o7lVarG2 = phw.g(phw.e(l7lVar2, 1.0f), 24.0f);
                    float f2 = y29.k;
                    jy9Var3.F(o7lVarG2, f2, false, wceVar20, 6, 4);
                    x05 x05VarA3 = v05.a(new j42(y29.C, true, new b31((byte) 25)), ia3Var, wceVar20, 0);
                    int iHashCode3 = Long.hashCode(wceVar20.T);
                    q2q q2qVarP3 = wceVar20.p();
                    o7l o7lVarF3 = e78.F(wceVar20, l7lVar2);
                    wceVar20.J0();
                    if (wceVar20.S) {
                        wceVar20.o(vuhVar2);
                    } else {
                        wceVar20.U0();
                    }
                    h7z.f(wceVar20, x05VarA3, wa1Var);
                    h7z.f(wceVar20, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar20, wa1Var3, wceVar20, qa0Var);
                    h7z.f(wceVar20, o7lVarF3, wa1Var4);
                    jy9Var3.F(phw.g(phw.e(l7lVar2, 1.0f), 14.0f), f2, false, wceVar20, 6, 4);
                    jy9Var3.F(phw.g(phw.e(l7lVar2, 1.0f), 14.0f), f2, false, wceVar20, 6, 4);
                    jy9Var3.F(phw.g(phw.r(l7lVar2, 180.0f), 14.0f), f2, false, wceVar20, 6, 4);
                    jy9Var3.F(phw.g(phw.r(ut3.J0(l7lVar2, 0.0f, y29.A, 0.0f, 0.0f, 13), 120.0f), 12.0f), f2, false, wceVar20, 0, 4);
                    wceVar20.w(true);
                    wceVar20.w(true);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case 20:
                return Character.valueOf(ConnectionOptions.knownTypes$lambda$2((Pair) obj, ((Integer) obj2).intValue()));
            case 21:
                return Boolean.valueOf(ConnectionOptions.Companion.parseSlow$lambda$1(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 22:
                return Boolean.valueOf(ConnectionOptions.Companion.parse$lambda$0(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case 23:
                Map map = (Map) obj;
                f36 f36Var = (f36) obj2;
                map.getClass();
                f36Var.getClass();
                List arrayList = (List) map.get(Long.valueOf(f36Var.getUserRemoteId()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(f36Var);
                map.put(Long.valueOf(f36Var.getUserRemoteId()), arrayList);
                return map;
            case 24:
                Map map2 = (Map) obj;
                f36 f36Var2 = (f36) obj2;
                map2.getClass();
                f36Var2.getClass();
                Long lValueOf = Long.valueOf(f36Var2.getUserRemoteId());
                Object obj3 = map2.get(lValueOf);
                if (obj3 != null) {
                    map2.replace(lValueOf, ((d26) obj3).copyWithUpdate(f36Var2));
                }
                return map2;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                d26 d26Var = (d26) obj;
                fv5 fv5Var = ConnectionsListFragment.o;
                d26Var.getClass();
                ((d26) obj2).getClass();
                return Long.valueOf(d26Var.getUserRemoteId());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                kg6 kg6Var = (kg6) obj;
                kg6Var.getClass();
                ((kg6) obj2).getClass();
                return Long.valueOf(kg6Var.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return uq50.a0();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return nk6.d;
            default:
                ((Integer) obj2).getClass();
                sk6.c((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ qi5(byte b) {
        this.b = b;
    }
}
