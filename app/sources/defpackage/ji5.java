package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.compose.runtime.b;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.saved.area.ui.SavedAreasFragment;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ji5 implements a4e {
    public final /* synthetic */ byte b;

    /* JADX WARN: Code duplicated, block: B:107:0x035e  */
    /* JADX WARN: Code duplicated, block: B:108:0x036d  */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ww8 ww8Var;
        byte b = this.b;
        byte b2 = 14;
        Object obj5 = null;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iA & 1, (iA & 129) != 128)) {
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, ta20.s, wceVar, 48, 1);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                pw5 pw5Var = ContentListFragment.i1;
                pzi pziVar = pzi.INSTANCE;
                pw5Var.getClass();
                Bundle bundleC = pw5.c(pziVar, null);
                wce wceVar2 = (wce) ((rk5) obj3);
                wceVar2.G0(1765406104);
                nie.a(ContentListFragment.class, o7lVarD, oy2.V(wceVar2), bundleC, qa0.B, wceVar2, 48, 0);
                wceVar2.w(false);
                return Unit.a;
            case 2:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                wce wceVar3 = (wce) ((rk5) obj3);
                wceVar3.G0(1765406104);
                nie.a(SavedParksFragment.class, o7lVarD2, oy2.V(wceVar3), Bundle.EMPTY, qa0.D, wceVar3, 48, 0);
                wceVar3.w(false);
                return Unit.a;
            case 3:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
                wce wceVar4 = (wce) ((rk5) obj3);
                wceVar4.G0(1765406104);
                nie.a(SavedAreasFragment.class, o7lVarD3, oy2.V(wceVar4), Bundle.EMPTY, qa0.C, wceVar4, 48, 0);
                wceVar4.w(false);
                return Unit.a;
            case 4:
                rk5 rk5Var2 = (rk5) obj3;
                int iA2 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar5 = (wce) rk5Var2;
                if (wceVar5.t0(iA2 & 1, (iA2 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar5, 6);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var3 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar6 = (wce) rk5Var3;
                if (wceVar6.t0(iD & 1, (iD & 129) != 128)) {
                    psg.f(phw.d(l7lVar, 1.0f), wceVar6, 6);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var4 = (rk5) obj3;
                int iA3 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar7 = (wce) rk5Var4;
                if (wceVar7.t0(iA3 & 1, (iA3 & 129) != 128)) {
                    u2j.d(phw.g(phw.e(l7lVar, 1.0f), 300.0f), wceVar7, 6);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var5 = (rk5) obj3;
                int iD2 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar8 = (wce) rk5Var5;
                if (wceVar8.t0(iD2 & 1, (iD2 & 129) != 128)) {
                    psg.f(phw.g(phw.e(l7lVar, 1.0f), 300.0f), wceVar8, 6);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                ((Integer) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar9 = (wce) rk5Var6;
                if (wceVar9.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                    vlf.u.y(new apy("A Row of Content"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar9, 24576, 0, 1006);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                int iIntValue2 = ((Integer) obj2).intValue();
                rk5 rk5Var7 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((wce) rk5Var7).f(iIntValue2) ? 32 : 16;
                }
                wce wceVar10 = (wce) rk5Var7;
                if (wceVar10.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    vlf.u.y(new apy(fbu.f(iIntValue2, "A Row of Content ")), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar10, 24576, 0, 1006);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                rk5 rk5Var8 = (rk5) obj3;
                int iA4 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar11 = (wce) rk5Var8;
                if (wceVar11.t0(iA4 & 1, (iA4 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar11, 6);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                rk5 rk5Var9 = (rk5) obj3;
                int iD3 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar12 = (wce) rk5Var9;
                if (wceVar12.t0(iD3 & 1, (iD3 & 129) != 128)) {
                    psg.f(phw.d(l7lVar, 1.0f), wceVar12, 6);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                adq.a.e((rk5) obj3, 6);
                return Unit.a;
            case 13:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                n93.c.h((rk5) obj3, 6);
                return Unit.a;
            case 14:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                b2z.a.e((rk5) obj3, 6);
                return Unit.a;
            case 15:
                nml nmlVar = (nml) obj2;
                rk5 rk5Var10 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                z1z z1zVar = (z1z) gfj.j0(nmlVar, tos.a.b(z1z.class));
                List list = xw8.a;
                String str = z1zVar.a;
                str.getClass();
                for (Object obj6 : xw8.a) {
                    if (((ww8) obj6).getId().equals(str)) {
                        obj5 = obj6;
                        ww8Var = (ww8) obj5;
                        if (ww8Var != null) {
                            wce wceVar13 = (wce) rk5Var10;
                            wceVar13.F0(-410586239);
                            ww8Var.a(wceVar13, 0);
                            wceVar13.w(false);
                        } else {
                            wce wceVar14 = (wce) rk5Var10;
                            wceVar14.F0(-410525913);
                            szi.e(z1zVar.a, wceVar14, 0);
                            wceVar14.w(false);
                        }
                        return Unit.a;
                    }
                }
                ww8Var = (ww8) obj5;
                if (ww8Var != null) {
                    wce wceVar15 = (wce) rk5Var10;
                    wceVar15.F0(-410586239);
                    ww8Var.a(wceVar15, 0);
                    wceVar15.w(false);
                } else {
                    wce wceVar16 = (wce) rk5Var10;
                    wceVar16.F0(-410525913);
                    szi.e(z1zVar.a, wceVar16, 0);
                    wceVar16.w(false);
                }
                return Unit.a;
            case 16:
                rk5 rk5Var11 = (rk5) obj3;
                int iA5 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar17 = (wce) rk5Var11;
                if (wceVar17.t0(iA5 & 1, (iA5 & 129) != 128)) {
                    bx9 bx9Var2 = biw.a;
                    jy9.G.F(phw.d(l7lVar, 1.0f), y29.m, false, wceVar17, 6, 4);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 17:
                rk5 rk5Var12 = (rk5) obj3;
                int iD4 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar18 = (wce) rk5Var12;
                if (!wceVar18.t0(iD4 & 1, (iD4 & 129) != 128)) {
                    wceVar18.w0();
                }
                return Unit.a;
            case 18:
                rk5 rk5Var13 = (rk5) obj3;
                int iA6 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar19 = (wce) rk5Var13;
                if (wceVar19.t0(iA6 & 1, (iA6 & 129) != 128)) {
                    u2j.d(phw.d(l7lVar, 1.0f), wceVar19, 6);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 19:
                rk5 rk5Var14 = (rk5) obj3;
                int iD5 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar20 = (wce) rk5Var14;
                if (wceVar20.t0(iD5 & 1, (iD5 & 129) != 128)) {
                    psg.f(phw.d(l7lVar, 1.0f), wceVar20, 6);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                qri.o((rk5) obj3, 0);
                return Unit.a;
            case 21:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                a3j.s((rk5) obj3, 0);
                return Unit.a;
            case 22:
                cpy cpyVar = (cpy) obj2;
                rk5 rk5Var15 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                cpyVar.getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((wce) rk5Var15).h(cpyVar) ? 32 : 16;
                }
                wce wceVar21 = (wce) rk5Var15;
                if (wceVar21.t0(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    vlf vlfVar = vlf.u;
                    riy riyVar = riy.Size300;
                    mx8 mx8Var = zfx.a;
                    vlfVar.y(cpyVar, null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar21, ((iIntValue4 >> 3) & 14) | 24576, 0, 994);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
            case 23:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                shj.p((rk5) obj3, 0);
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                rk5 rk5Var16 = (rk5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar22 = (wce) rk5Var16;
                if (wceVar22.t0(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    c8j.t(ut3.H0(o7lVarE, y29.G, 0.0f, 2), wceVar22, 0);
                } else {
                    wceVar22.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Map map = (Map) obj;
                k9p k9pVar = (k9p) obj2;
                List list2 = (List) obj3;
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                map.getClass();
                k9pVar.getClass();
                list2.getClass();
                return new t1d(map, k9pVar, list2, zBooleanValue);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Map map2 = (Map) obj;
                k9p k9pVar2 = (k9p) obj2;
                List list3 = (List) obj3;
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                map2.getClass();
                k9pVar2.getClass();
                list3.getClass();
                return new bsh(map2, k9pVar2, list3, zBooleanValue2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar23 = (wce) ((rk5) obj3);
                wceVar23.F0(-765875307);
                Object objO0 = wceVar23.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = isg.y(h.b, wceVar23);
                    wceVar23.R0(objO0);
                }
                to6 to6Var = (to6) objO0;
                Object objO1 = wceVar23.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(null, vlf.t);
                    wceVar23.R0(objO1);
                }
                uhl uhlVar = (uhl) objO1;
                Object objO2 = wceVar23.o0();
                if (objO2 == pk5Var) {
                    objO2 = vfn.c;
                    wceVar23.R0(objO2);
                }
                List list4 = (List) objO2;
                boolean zJ = wceVar23.j(list4) | wceVar23.j(to6Var);
                Object objO3 = wceVar23.o0();
                if (zJ || objO3 == pk5Var) {
                    objO3 = new lr(list4, to6Var, uhlVar, b2);
                    wceVar23.R0(objO3);
                }
                p45.d(null, null, null, null, null, null, false, null, (Function1) objO3, wceVar23, 0, 511);
                if (uhlVar.getValue() != null) {
                    wceVar23.F0(-1324259690);
                    ss4.q.l(uhlVar, wceVar23, 54);
                    wceVar23.w(false);
                } else {
                    wceVar23.F0(-1324206835);
                    wceVar23.w(false);
                }
                wceVar23.w(false);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new pfq((CoroutineContext) obj, (Context) obj2, (jfv) obj3, (w7j) obj4);
            default:
                ((MotionEvent) obj2).getClass();
                ((sbd) obj4).getClass();
                return Unit.a;
        }
    }

    public /* synthetic */ ji5(byte b) {
        this.b = b;
    }
}
