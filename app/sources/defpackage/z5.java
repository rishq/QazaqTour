package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: loaded from: classes4.dex */
public final class z5 implements Function1 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ z5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c7h c7hVar;
        z210 z210VarU0;
        sw swVar;
        xty xtyVar;
        sw swVar2;
        long j;
        un8 un8VarA;
        String str;
        Class clsN;
        jos josVarF;
        String str2;
        Class clsN2;
        jos josVarF2;
        byte b = 2;
        switch (this.b) {
            case 0:
                f310 f310Var = (f310) this.c;
                c7h[] c7hVarArr = (c7h[]) this.d;
                int iIntValue = ((Number) obj).intValue();
                if (f310Var == null || (c7hVar = (c7h) f310Var.a.get(Integer.valueOf(iIntValue))) == null) {
                    return (iIntValue < 0 || iIntValue >= c7hVarArr.length) ? c7h.f : c7hVarArr[iIntValue];
                }
                return c7hVar;
            case 1:
                keh kehVar = (keh) this.c;
                n410 n410Var = (n410) this.d;
                a6 a6Var = (a6) obj;
                a6Var.getClass();
                zmh zmhVar = a6Var.a;
                if ((kehVar.b0() && zmhVar != null && n410Var.a0(zmhVar)) || zmhVar == null || (z210VarU0 = n410Var.u0(zmhVar)) == null) {
                    return null;
                }
                int iD = n410Var.D(z210VarU0);
                ArrayList arrayList = new ArrayList(iD);
                for (int i = 0; i < iD; i++) {
                    v310 v310VarJ = n410Var.J(z210VarU0, i);
                    zmh zmhVarK = n410Var.k(n410Var.R(zmhVar, i));
                    d7h d7hVar = a6Var.b;
                    arrayList.add(zmhVarK == null ? new a6(null, d7hVar, v310VarJ) : new a6(zmhVarK, a1.b(kehVar.K(), d7hVar, kehVar.L(zmhVarK)), v310VarJ));
                }
                return arrayList;
            case 2:
                return ((z9) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 3:
                jx2 jx2Var = (jx2) this.c;
                bix bixVar = (bix) this.d;
                synchronized (jx2Var) {
                    bixVar.cancel();
                    Unit unit = Unit.a;
                }
                return Unit.a;
            case 4:
                return ((ys6) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 5:
                return ((xb8) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 6:
                q3y q3yVar = (q3y) this.c;
                n79 n79Var = (n79) this.d;
                iu iuVar = n79Var.m;
                ckl cklVar = (ckl) obj;
                cklVar.getClass();
                slr slrVar = (slr) ((LinkedHashMap) q3yVar.b).get(cklVar);
                if (slrVar != null) {
                    return dsa.r0(((b79) iuVar.a).a, n79Var, cklVar, (bcj) q3yVar.d, new c79(((b79) iuVar.a).a, new x5(n79Var, slrVar, (byte) 20)), ysw.P0);
                }
                return null;
            case 7:
                return ((y89) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 8:
                ((hw6) obj).getClass();
                ix7 ix7Var = (ix7) this.c;
                o6b o6bVar = (o6b) this.d;
                switch (ix7Var.a) {
                    case 0:
                        p28 p28Var = ((kx7) ix7Var.b).b;
                        return new v4b(o6bVar, (thc) p28Var.p3.get(), (bic) p28Var.n3.get(), (osp) p28Var.Uc.get(), (io6) p28Var.M2.get());
                    default:
                        p28 p28Var2 = ((k28) ix7Var.b).b;
                        return new v4b(o6bVar, (thc) p28Var2.p3.get(), (bic) p28Var2.n3.get(), (osp) p28Var2.Uc.get(), (io6) p28Var2.M2.get());
                }
            case 9:
                ((hw6) obj).getClass();
                jx7 jx7Var = (jx7) this.c;
                r6b r6bVar = (r6b) this.d;
                switch (jx7Var.a) {
                    case 0:
                        p28 p28Var3 = ((kx7) jx7Var.b).b;
                        return new ty9(r6bVar, (osp) p28Var3.Uc.get(), (thc) p28Var3.p3.get(), (io6) p28Var3.M2.get());
                    default:
                        p28 p28Var4 = ((k28) jx7Var.b).b;
                        return new ty9(r6bVar, (osp) p28Var4.Uc.get(), (thc) p28Var4.p3.get(), (io6) p28Var4.M2.get());
                }
            case 10:
                int iIntValue2 = ((Number) obj).intValue();
                return ((l07) this.c).invoke(Integer.valueOf(iIntValue2), ((List) this.d).get(iIntValue2));
            case 11:
                lp60 lp60Var = (lp60) obj;
                d74 d74Var = (d74) this.d;
                ksc kscVar = (ksc) this.c;
                String str3 = lp60Var.e;
                Integer num = lp60Var.b;
                Integer num2 = lp60Var.c;
                Integer num3 = lp60Var.a;
                if (num3 != null) {
                    int iIntValue3 = num3.intValue();
                    if (iIntValue3 == 0) {
                        swVar2 = sw.Verified;
                    } else if (iIntValue3 == 1) {
                        swVar2 = sw.Supervised;
                    } else if (iIntValue3 == 2) {
                        swVar2 = sw.SupervisedApprovalPending;
                    } else if (iIntValue3 != 3) {
                        swVar2 = (iIntValue3 == 4 || iIntValue3 != 5) ? sw.Unknown : sw.Declared;
                    } else {
                        swVar2 = sw.SupervisedApprovalDenied;
                    }
                    swVar = swVar2;
                } else {
                    swVar = null;
                }
                Date date = lp60Var.d;
                if (date != null) {
                    int i2 = xty.b;
                    vu9 vu9Var = wu9.c;
                    xtyVar = new xty(bb20.H0(date.getTime(), cv9.MILLISECONDS));
                } else {
                    xtyVar = null;
                }
                tw twVar = new tw(str3, num, num2, swVar, xtyVar);
                tfj.i(kscVar.a, "GetPlayStoreAgeRestrictionInfo", "Received age restriction info: " + twVar, null, 12);
                if (d74Var.p() instanceof q6n) {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(twVar);
                }
                return Unit.a;
            case 12:
                bqw bqwVar = (bqw) obj;
                synchronized (cqw.c) {
                    j = cqw.e;
                    cqw.e = 1 + j;
                }
                return new shl(j, bqwVar, (Function1) this.c, (Function1) this.d);
            case 13:
                int iIntValue4 = ((Number) obj).intValue();
                return ((iqc) this.c).invoke(Integer.valueOf(iIntValue4), ((List) this.d).get(iIntValue4));
            case 14:
                return ((bxe) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 15:
                f6h f6hVar = (f6h) this.c;
                ieh iehVar = (ieh) this.d;
                String str4 = (String) obj;
                str4.getClass();
                if (Intrinsics.f(f6hVar.getName(), str4)) {
                    return a.c(f6hVar);
                }
                List listS = keh.S(iehVar);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listS) {
                    if (Intrinsics.f(((f6h) obj2).getName(), str4)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            case 16:
                oh9 oh9Var = (oh9) this.c;
                Object obj3 = oh9Var.c;
                d74 d74Var2 = (d74) this.d;
                synchronized (obj3) {
                    ((ArrayList) oh9Var.b).remove(d74Var2);
                }
                return Unit.a;
            case 17:
                oxh oxhVar = (oxh) this.c;
                opv opvVar = (opv) this.d;
                ckl cklVar2 = (ckl) obj;
                cklVar2.getClass();
                bcj bcjVar = oxhVar.r;
                x9l x9lVar = oxhVar.n;
                if (!((Set) bcjVar.invoke()).contains(cklVar2)) {
                    if (!((Set) oxhVar.s.invoke()).contains(cklVar2)) {
                        rns rnsVar = (rns) ((Map) oxhVar.t.invoke()).get(cklVar2);
                        if (rnsVar == null) {
                            return null;
                        }
                        fcj fcjVar = (fcj) ((b00) opvVar.b).a;
                        return dsa.r0(fcjVar, oxhVar.n, cklVar2, new bcj(fcjVar, new mxh(oxhVar, b)), o41.R(opvVar, rnsVar), jy9.J(rnsVar));
                    }
                    vei veiVarB = a.b();
                    ((pl5) ((y2y) ((b00) opvVar.b).o)).c(x9lVar, cklVar2, veiVarB, opvVar);
                    vei veiVarA = a.a(veiVarB);
                    int iD2 = veiVarA.d();
                    if (iD2 == 0) {
                        return null;
                    }
                    if (iD2 == 1) {
                        return (x9l) CollectionsKt.x0(veiVarA);
                    }
                    bwm.m(veiVarA, "Multiple classes with same name are generated: ");
                    return null;
                }
                lns lnsVar = (lns) ((b00) opvVar.b).b;
                jn4 jn4VarF = y69.f(x9lVar);
                jn4VarF.getClass();
                jn4 jn4VarD = jn4VarF.d(cklVar2);
                evd evdVar = jn4VarD.a;
                String strR = c.r(jn4VarD.b.a.a, CoreConstants.DOT, CoreConstants.DOLLAR);
                if (!evdVar.a.c()) {
                    strR = evdVar.a.a + CoreConstants.DOT + strR;
                }
                Class clsN3 = eo1.N(lnsVar.a, strR);
                kns knsVar = clsN3 != null ? new kns(clsN3) : null;
                if (knsVar != null) {
                    return new kxh(opvVar, x9lVar, knsVar, null);
                }
                return null;
            case 18:
                gcw gcwVar = (gcw) this.c;
                oxh oxhVar2 = (oxh) this.d;
                ckl cklVar3 = (ckl) obj;
                cklVar3.getClass();
                return Intrinsics.f(gcwVar.getName(), cklVar3) ? a.c(gcwVar) : CollectionsKt.s0(oxhVar2.N(cklVar3), oxhVar2.O(cklVar3));
            case 19:
                wxh wxhVar = (wxh) this.c;
                opv opvVar2 = (opv) this.d;
                sxh sxhVar = (sxh) obj;
                sxhVar.getClass();
                qxh qxhVar = wxhVar.o;
                evd evdVar2 = qxhVar.g;
                jn4 jn4Var = new jn4(evdVar2, sxhVar.a);
                fvd fvdVar = evdVar2.a;
                f5h knsVar2 = sxhVar.b;
                b00 b00Var = (b00) opvVar2.b;
                byte b2 = 27;
                if (knsVar2 != null) {
                    lns lnsVar2 = (lns) b00Var.c;
                    wxhVar.w().getClass();
                    evd evdVarD = ((kns) knsVar2).d();
                    un8VarA = (evdVarD == null || (str2 = evdVarD.a.a) == null || (clsN2 = eo1.N(lnsVar2.a, str2)) == null || (josVarF2 = cn3.F(clsN2)) == null) ? null : new un8(josVarF2, b2);
                } else {
                    un8VarA = ((lns) b00Var.c).a(jn4Var, wxhVar.w());
                }
                jos josVar = un8VarA != null ? (jos) un8VarA.c : null;
                jn4 jn4VarA = josVar != null ? zms.a(josVar.a) : null;
                if (jn4VarA != null && (jn4VarA.g() || jn4VarA.c)) {
                    return null;
                }
                cn1 txhVar = uxh.n;
                if (josVar != null) {
                    if (((blh) josVar.b.d) == blh.CLASS) {
                        r79 r79Var = (r79) ((b00) wxhVar.b.b).d;
                        an4 an4VarG = r79Var.g(josVar);
                        x9l x9lVarA = an4VarG == null ? null : r79Var.c().t.a(zms.a(josVar.a), an4VarG);
                        if (x9lVarA != null) {
                            txhVar = new txh(x9lVarA);
                        }
                    } else {
                        txhVar = vxh.n;
                    }
                }
                if (txhVar instanceof txh) {
                    return ((txh) txhVar).n;
                }
                if (txhVar instanceof vxh) {
                    return null;
                }
                if (!(txhVar instanceof uxh)) {
                    k530.a();
                    return null;
                }
                if (knsVar2 == null) {
                    lns lnsVar3 = (lns) b00Var.b;
                    String strR2 = c.r(jn4Var.b.a.a, CoreConstants.DOT, CoreConstants.DOLLAR);
                    if (!fvdVar.c()) {
                        strR2 = fvdVar.a + CoreConstants.DOT + strR2;
                    }
                    Class clsN4 = eo1.N(lnsVar3.a, strR2);
                    knsVar2 = clsN4 != null ? new kns(clsN4) : null;
                }
                if (f9i.BINARY != null) {
                    evd evdVarD2 = knsVar2 != null ? ((kns) knsVar2).d() : null;
                    if (evdVarD2 == null || evdVarD2.a.c() || !evdVarD2.b().equals(qxhVar.g)) {
                        return null;
                    }
                    return new kxh(opvVar2, qxhVar, knsVar2, null);
                }
                StringBuilder sb = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                sb.append(knsVar2);
                sb.append("\nClassId: ");
                sb.append(jn4Var);
                sb.append("\nfindKotlinClass(JavaClass) = ");
                lns lnsVar4 = (lns) b00Var.c;
                b3l b3lVarW = wxhVar.w();
                knsVar2.getClass();
                b3lVarW.getClass();
                evd evdVarD3 = ((kns) knsVar2).d();
                un8 un8Var = (evdVarD3 == null || (str = evdVarD3.a.a) == null || (clsN = eo1.N(lnsVar4.a, str)) == null || (josVarF = cn3.F(clsN)) == null) ? null : new un8(josVarF, b2);
                sb.append(un8Var != null ? (jos) un8Var.c : null);
                sb.append("\nfindKotlinClass(ClassId) = ");
                sb.append(dl5.A((lns) b00Var.c, jn4Var, wxhVar.w()));
                sb.append('\n');
                throw new IllegalStateException(sb.toString());
            case 20:
                return ((y5i) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case 21:
                bum bumVar = (bum) obj;
                bumVar.getClass();
                return ((eum) this.c).a(bumVar, this.d);
            case 22:
                fw3 fw3Var = (fw3) obj;
                iyi iyiVar = (iyi) this.c;
                fw3 fw3Var2 = (fw3) this.d;
                fw3Var.getClass();
                iyiVar.p(fw3Var2, fw3Var);
                return Unit.a;
            case 23:
                int iIntValue5 = ((Number) obj).intValue();
                return ((w5l) this.c).invoke(Integer.valueOf(iIntValue5), ((List) this.d).get(iIntValue5));
            case 24:
                return ((c4p) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((v3q) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((v3q) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((v3q) this.c).invoke(((List) this.d).get(((Number) obj).intValue()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int iIntValue6 = ((Number) obj).intValue();
                return ((wwp) this.c).invoke(Integer.valueOf(iIntValue6), ((List) this.d).get(iIntValue6));
            default:
                int iIntValue7 = ((Number) obj).intValue();
                return ((lus) this.c).invoke(Integer.valueOf(iIntValue7), ((List) this.d).get(iIntValue7));
        }
    }
}
