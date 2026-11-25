package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fv1 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fv1(foq foqVar, zd8 zd8Var, Function0 function0, Function1 function1) {
        this.b = (byte) 5;
        this.d = foqVar;
        this.e = zd8Var;
        this.f = function0;
        this.c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Class cls;
        ikq ikqVar;
        String string;
        byte b = this.b;
        byte b2 = 15;
        byte b3 = 26;
        l7l l7lVar = l7l.b;
        byte b4 = 2;
        fyv fyvVar = 0;
        fyvVar = 0;
        Object obj5 = qk5.a;
        int i = 0;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        Object obj9 = this.c;
        switch (b) {
            case 0:
                Function1 function1 = (Function1) obj9;
                sxn sxnVar = (sxn) obj8;
                aqu aquVar = (aqu) obj7;
                tj2 tj2Var = (tj2) obj6;
                nml nmlVar = (nml) obj2;
                rk5 rk5Var = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar.getClass();
                ivf ivfVar = nmlVar.i;
                ll20 ll20VarH = ivfVar.h();
                Bundle bundleB = ivfVar.b();
                aquVar.getClass();
                zpu zpuVar = new zpu(nmlVar, bundleB, aquVar);
                fw6 fw6Var = fw6.b;
                boq boqVar = (boq) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(boq.class));
                uhl uhlVarD0 = ut3.d0(boqVar.n, rk5Var, 0);
                Unit unit = Unit.a;
                wce wceVar = (wce) rk5Var;
                boolean zH = wceVar.h(function1);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == obj5) {
                    objO0 = new hv1((byte) 0, null, function1);
                    wceVar.R0(objO0);
                }
                isg.k(wceVar, unit, (Function2) objO0);
                boolean zJ = wceVar.j(boqVar) | wceVar.j(nmlVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == obj5) {
                    objO1 = new iv1(boqVar, nmlVar, null);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, unit, (Function2) objO1);
                eh4 eh4Var = boqVar.p;
                boolean zJ2 = wceVar.j(boqVar) | wceVar.h(sxnVar);
                Object objO2 = wceVar.o0();
                if (zJ2 || objO2 == obj5) {
                    objO2 = new yu1((Object) boqVar, (Object) sxnVar, (Continuation) fyvVar, (byte) 1);
                    wceVar.R0(objO2);
                }
                isg.k(wceVar, eh4Var, (Function2) objO2);
                mx8 mx8Var = zfx.a;
                o7l o7lVarD = phw.d(yg8.n(l7lVar, py8.d.d(wceVar), bb20.k), 1.0f);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                o7l o7lVarZ = o41.Z(l7lVar);
                foq foqVar = (foq) uhlVarD0.getValue();
                boolean zJ3 = wceVar.j(boqVar);
                Object objO3 = wceVar.o0();
                if (zJ3 || objO3 == obj5) {
                    cls = boq.class;
                    objO3 = new ha(0, boqVar, cls, "onShowMoreReviews", "onShowMoreReviews()V", 0, (byte) 18);
                    wceVar.R0(objO3);
                } else {
                    cls = boq.class;
                }
                dfh dfhVar = (dfh) objO3;
                boolean zJ4 = wceVar.j(boqVar);
                Object objO4 = wceVar.o0();
                if (zJ4 || objO4 == obj5) {
                    objO4 = new ha(0, boqVar, cls, "onRetryClick", "onRetryClick()V", 0, (byte) 19);
                    wceVar.R0(objO4);
                }
                dfh dfhVar2 = (dfh) objO4;
                boolean zJ5 = wceVar.j(boqVar);
                Object objO5 = wceVar.o0();
                if (zJ5 || objO5 == obj5) {
                    objO5 = new z0(1, boqVar, cls, "onTrailClick", "onTrailClick-gfrnxcY(J)V", 0, (byte) 11);
                    wceVar.R0(objO5);
                }
                dfh dfhVar3 = (dfh) objO5;
                boolean zJ6 = wceVar.j(boqVar);
                Object objO6 = wceVar.o0();
                if (zJ6 || objO6 == obj5) {
                    objO6 = new z0(1, boqVar, cls, "onShowExtendedNearbyTrails", "onShowExtendedNearbyTrails(Z)V", 0, (byte) 12);
                    wceVar.R0(objO6);
                }
                dfh dfhVar4 = (dfh) objO6;
                boolean zJ7 = wceVar.j(boqVar);
                Object objO7 = wceVar.o0();
                if (zJ7 || objO7 == obj5) {
                    objO7 = new z0(1, boqVar, cls, "onAttributionClick", "onAttributionClick(Ljava/lang/String;)V", 0, HttpConstants.CR);
                    wceVar.R0(objO7);
                }
                dfh dfhVar5 = (dfh) objO7;
                boolean zJ8 = wceVar.j(boqVar);
                Object objO8 = wceVar.o0();
                if (zJ8 || objO8 == obj5) {
                    objO8 = new ha(0, boqVar, cls, "onPhotoClick", "onPhotoClick()V", 0, (byte) 20);
                    wceVar.R0(objO8);
                }
                dfh dfhVar6 = (dfh) objO8;
                boolean zJ9 = wceVar.j(boqVar);
                Object objO9 = wceVar.o0();
                if (zJ9 || objO9 == obj5) {
                    objO9 = new z0(1, boqVar, cls, "onSaveToListClick", "onSaveToListClick-gfrnxcY(J)V", 0, (byte) 14);
                    wceVar.R0(objO9);
                }
                dfh dfhVar7 = (dfh) objO9;
                boolean zJ10 = wceVar.j(boqVar);
                Object objO10 = wceVar.o0();
                if (zJ10 || objO10 == obj5) {
                    objO10 = new jv1(2, boqVar, cls, "onDownloadTrailClick", "onDownloadTrailClick-ropQjZ4(JJ)V", 0, (byte) 0);
                    wceVar.R0(objO10);
                }
                dfh dfhVar8 = (dfh) objO10;
                boolean zJ11 = wceVar.j(boqVar);
                Object objO11 = wceVar.o0();
                if (zJ11 || objO11 == obj5) {
                    objO11 = new gv1(boqVar, (byte) 0);
                    wceVar.R0(objO11);
                }
                Function0 function0 = (Function0) objO11;
                boolean zJ12 = wceVar.j(boqVar);
                Object objO12 = wceVar.o0();
                if (zJ12 || objO12 == obj5) {
                    objO12 = new gv1(boqVar, (byte) 1);
                    wceVar.R0(objO12);
                }
                Function0 function2 = (Function0) objO12;
                Function0 function3 = (Function0) dfhVar;
                Function0 function4 = (Function0) dfhVar2;
                Function0 function5 = (Function0) dfhVar6;
                Function1 function6 = (Function1) dfhVar3;
                Object objO13 = wceVar.o0();
                if (objO13 == obj5) {
                    objO13 = new au1((byte) 2);
                    wceVar.R0(objO13);
                }
                Function0 function7 = (Function0) objO13;
                Object objO14 = wceVar.o0();
                if (objO14 == obj5) {
                    objO14 = new au1((byte) 3);
                    wceVar.R0(objO14);
                }
                qri.k(foqVar, function0, function2, function3, function4, tj2Var, function5, o7lVarZ, function6, function7, (Function0) objO14, (Function1) dfhVar4, (Function1) dfhVar5, (Function1) dfhVar7, (Function2) dfhVar8, null, null, wceVar, 805306368, 6, 229376);
                wceVar.w(true);
                return unit;
            case 1:
                dk2 dk2Var = (dk2) obj8;
                Function1 function8 = (Function1) obj9;
                xsk xskVar = (xsk) obj7;
                o7l o7lVar = (o7l) obj6;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar2 = (wce) ((rk5) obj3);
                boolean zH2 = wceVar2.h(function8) | wceVar2.j(xskVar);
                Object objO15 = wceVar2.o0();
                if (zH2 || objO15 == obj5) {
                    objO15 = new vc(function8, xskVar);
                    wceVar2.R0(objO15);
                }
                j62.k(dk2Var, (Function2) objO15, o7lVar, wceVar2, 0);
                return Unit.a;
            case 2:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wv7.n((dk2) obj8, (o7l) obj7, (Function1) obj9, (Function0) obj6, (rk5) obj3, 0);
                return Unit.a;
            case 3:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                c5q.l((xsk) obj8, (Function1) obj9, (o7l) obj7, (Function1) obj6, (rk5) obj3, 0);
                return Unit.a;
            case 4:
                ArrayList arrayList = (ArrayList) obj8;
                Function1 function9 = (Function1) obj9;
                Function1 function10 = (Function1) obj7;
                hqw hqwVar = (hqw) obj6;
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                }
                byte b5 = 1;
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    nh60.b((wd4) arrayList.get(iIntValue), function9, function10, yg8.Q(l7lVar, hqwVar.g() > 0, new be4(hqwVar, b5), wceVar3, 6), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 5:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                ml6.d((foq) obj8, (zd8) obj7, (Function0) obj6, (Function1) obj9, (rk5) obj3, 0);
                return Unit.a;
            case 6:
                List list = (List) obj8;
                Function0 function11 = (Function0) obj7;
                Function1 function12 = (Function1) obj9;
                Function0 function13 = (Function0) obj6;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar4 = (wce) ((rk5) obj3);
                boolean zH3 = wceVar4.h(function12);
                Object objO16 = wceVar4.o0();
                if (zH3 || objO16 == obj5) {
                    objO16 = new az20(function12, (byte) 1);
                    wceVar4.R0(objO16);
                }
                egj.v(list, function11, (Function1) objO16, function13, wceVar4, 0);
                return Unit.a;
            case 7:
                jsn jsnVar = (jsn) obj8;
                Function0 function14 = (Function0) obj7;
                Function1 function15 = (Function1) obj9;
                Function1 function16 = (Function1) obj6;
                nml nmlVar2 = (nml) obj2;
                rk5 rk5Var3 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar2);
                Bundle bundleB2 = nmlVar2.i.b();
                String str = "Array contains no element matching the predicate.";
                if (bundleB2 == null || (string = bundleB2.getString("topic")) == null) {
                    ikqVar = null;
                } else {
                    ikq[] ikqVarArrValues = ikq.values();
                    int length = ikqVarArrValues.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            wg3.r("Array contains no element matching the predicate.");
                            return null;
                        }
                        ikqVar = ikqVarArrValues[i2];
                        if (!Intrinsics.f(ikqVar.getKey(), string)) {
                            i2++;
                        }
                    }
                }
                ujq[] ujqVarArrValues = ujq.values();
                int length2 = ujqVarArrValues.length;
                while (i < length2) {
                    String str2 = str;
                    ujq ujqVar = ujqVarArrValues[i];
                    if (ujqVar.getEducationTopic() == ikqVar) {
                        qej.p(jsnVar, ujqVar, function14, function15, function16, rk5Var3, 0);
                        return Unit.a;
                    }
                    i++;
                    str = str2;
                }
                wg3.r(str);
                return null;
            case 8:
                tmw tmwVar = (tmw) obj9;
                ekb ekbVar = (ekb) obj8;
                dol dolVar = (dol) obj7;
                gjb gjbVar = (gjb) obj6;
                rk5 rk5Var4 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                zm9 zm9Var = (zm9) hvo.u(tmwVar.j, rk5Var4, 0).getValue();
                wce wceVar5 = (wce) rk5Var4;
                boolean zI = wceVar5.i(zm9Var.c);
                Object objO17 = wceVar5.o0();
                if (zI || objO17 == obj5) {
                    objO17 = new ga(zm9Var, dolVar, gjbVar, b3);
                    wceVar5.R0(objO17);
                }
                Function0 function17 = (Function0) objO17;
                yg8.b(0, 1, wceVar5, function17, false);
                boolean zJ13 = wceVar5.j(tmwVar);
                Object objO18 = wceVar5.o0();
                if (zJ13 || objO18 == obj5) {
                    objO18 = new oq9(tmwVar, b2);
                    wceVar5.R0(objO18);
                }
                Function1 function18 = (Function1) objO18;
                boolean zJ14 = wceVar5.j(ekbVar) | wceVar5.j(tmwVar);
                Object objO19 = wceVar5.o0();
                if (zJ14 || objO19 == obj5) {
                    objO19 = new b6a(ekbVar, tmwVar, HttpConstants.CR);
                    wceVar5.R0(objO19);
                }
                nie.h(zm9Var, function17, function18, (Function1) objO19, null, wceVar5, 0);
                return Unit.a;
            case 9:
                e1i e1iVar = (e1i) obj9;
                ygz ygzVar = (ygz) obj8;
                tki tkiVar = (tki) obj7;
                osy osyVar = (osy) obj6;
                List list2 = (List) obj2;
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((od1) obj).getClass();
                list2.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= (iIntValue3 & 64) == 0 ? ((wce) rk5Var5).h(list2) : ((wce) rk5Var5).j(list2) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    boolean zJ15 = wceVar6.j(ygzVar);
                    Object objO20 = wceVar6.o0();
                    if (zJ15 || objO20 == obj5) {
                        objO20 = new ux4(1, ygzVar, ygz.class, "cardClicked", "cardClicked(Lcom/qazaqtour/infra/trails/model/QazaqTourTrail$Identity;Ljava/lang/Integer;Z)V", 0, (byte) 9);
                        wceVar6.R0(objO20);
                    }
                    Function1 function19 = (Function1) objO20;
                    boolean zJ16 = wceVar6.j(ygzVar);
                    Object objO21 = wceVar6.o0();
                    if (zJ16 || objO21 == obj5) {
                        objO21 = new ux4(1, ygzVar, ygz.class, "favoriteIconClicked", "favoriteIconClicked(Lcom/qazaqtour/infra/trails/model/QazaqTourTrail$Identity;Ljava/lang/Integer;Z)V", 0, (byte) 10);
                        wceVar6.R0(objO21);
                    }
                    Function1 function20 = (Function1) objO21;
                    boolean zJ17 = wceVar6.j(tkiVar);
                    Object objO22 = wceVar6.o0();
                    if (zJ17 || objO22 == obj5) {
                        objO22 = new rog(tkiVar, (byte) 15);
                        wceVar6.R0(objO22);
                    }
                    zfj.x(e1iVar, list2, function19, function20, (Function0) objO22, osyVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7), wceVar6, iIntValue3 & SyslogConstants.LOG_ALERT);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 10:
                String str3 = (String) obj9;
                x8g x8gVar = (x8g) obj8;
                o7l o7lVar2 = (o7l) obj7;
                uhl uhlVar = (uhl) obj6;
                rk5 rk5Var6 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar7 = (wce) rk5Var6;
                if (!wceVar7.t0(iD & 1, (iD & 129) != 128)) {
                    wceVar7.w0();
                } else if (Intrinsics.f((String) uhlVar.getValue(), str3) || str3 == null || StringsKt.T(str3)) {
                    wceVar7.F0(815483116);
                    evg.m.t(x8gVar, o7lVar2, wceVar7, 384);
                    wceVar7.w(false);
                } else {
                    wceVar7.F0(815399912);
                    wceVar7.w(false);
                    uhlVar.setValue(str3);
                }
                return Unit.a;
            case 11:
                pp00 pp00Var = (pp00) obj9;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj8;
                els elsVar = (els) obj7;
                Map map = (Map) obj6;
                Object obj10 = (ic1) obj;
                nuu nuuVar = (nuu) obj2;
                rk5 rk5Var7 = (rk5) obj3;
                ((Integer) obj4).getClass();
                jj5 jj5VarU = shj.U((Intrinsics.f(pp00Var.a.j0(), ((nqw) pp00Var.d).getValue()) && snapshotStateList.isEmpty()) ? k7i.RESUMED : k7i.STARTED, rk5Var7);
                wce wceVar8 = (wce) rk5Var7;
                Object objO23 = wceVar8.o0();
                if (objO23 == obj5) {
                    wceVar8.R0(obj10);
                } else {
                    obj10 = objO23;
                }
                elsVar.b = (ic1) obj10;
                cor corVarA = s5j.a.a(jj5VarU);
                bx9 bx9Var = u5j.a;
                Object obj11 = elsVar.b;
                if (obj11 != null) {
                    isg.c(new cor[]{corVarA, bx9Var.a((ic1) obj11), h4w.a.a(nuuVar), cvu.a.a(sjk.c(new bd1(nuuVar), map))}, szr.K(-1734941436, wceVar8, new w5l(nuuVar, (byte) 3)), wceVar8, 56);
                    return Unit.a;
                }
                Intrinsics.l("animatedContentScope");
                throw null;
            case 12:
                jrn jrnVar = (jrn) obj9;
                Function0 function21 = (Function0) obj8;
                dol dolVar2 = (dol) obj7;
                htn htnVar = (htn) obj6;
                nml nmlVar3 = (nml) obj2;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar3.getClass();
                uwn uwnVar = (uwn) gfj.j0(nmlVar3, tos.a.b(uwn.class));
                Long lValueOf = Long.valueOf(uwnVar.b);
                wce wceVar9 = (wce) ((rk5) obj3);
                boolean zJ18 = wceVar9.j(jrnVar) | wceVar9.j(uwnVar);
                Object objO24 = wceVar9.o0();
                if (zJ18 || objO24 == obj5) {
                    objO24 = new rhm(jrnVar, uwnVar, fyvVar, (byte) 14);
                    wceVar9.R0(objO24);
                }
                isg.k(wceVar9, lValueOf, (Function2) objO24);
                boolean zJ19 = wceVar9.j(dolVar2) | wceVar9.j(htnVar);
                Object objO25 = wceVar9.o0();
                if (zJ19 || objO25 == obj5) {
                    objO25 = new nam(dolVar2, htnVar, b3);
                    wceVar9.R0(objO25);
                }
                pgj.l(jrnVar, function21, (Function0) objO25, wceVar9, 8);
                return Unit.a;
            case 13:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                hq5.a((i5t) obj8, (Function1) obj9, (Function0) obj7, (Function0) obj6, (rk5) obj3, 0, 0);
                return Unit.a;
            case 14:
                rk5 rk5Var8 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                ywh ywhVarA = axh.a(rk5Var8);
                mcj.n((j4y) obj9, ywhVarA, rk5Var8, 0);
                zfx.b.getClass();
                uf30.q((imi) obj8, (Function0) obj7, ut3.H0(l7lVar, y29.G, 0.0f, 2), (Function0) obj6, ywhVarA, rk5Var8, 8);
                return Unit.a;
            case 15:
                k3w k3wVar = (k3w) obj8;
                Function1 function22 = (Function1) obj9;
                Function1 function23 = (Function1) obj7;
                gh5 gh5Var = (gh5) obj6;
                int iIntValue4 = ((Integer) obj2).intValue();
                rk5 rk5Var9 = (rk5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((ek3) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ((wce) rk5Var9).f(iIntValue4) ? 32 : 16;
                }
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    fyv fyvVar2 = k3wVar.f;
                    if (fyvVar2 != null && fyvVar2.a == iIntValue4) {
                        fyvVar = fyvVar2;
                    }
                    o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                    boolean zH4 = wceVar10.h(fyvVar) | wceVar10.h(function22);
                    Object objO26 = wceVar10.o0();
                    Object obj12 = objO26;
                    if (zH4 || objO26 == obj5) {
                        Object r2wVar = new r2w(fyvVar, function22, (byte) 0);
                        wceVar10.R0(r2wVar);
                        obj12 = r2wVar;
                    }
                    e9j.v(o7lVarD2, fyvVar, (Function1) obj12, szr.K(-1389118820, wceVar10, new wdc(function23, iIntValue4, gh5Var)), szr.K(-1542891875, wceVar10, new byp(gh5Var, iIntValue4, b4)), wceVar10, 27654);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 16:
                List list3 = (List) obj8;
                Function2 function24 = (Function2) obj7;
                Function1 function25 = (Function1) obj9;
                Function1 function26 = (Function1) obj6;
                int iIntValue6 = ((Integer) obj2).intValue();
                rk5 rk5Var10 = (rk5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= ((wce) rk5Var10).f(iIntValue6) ? 32 : 16;
                }
                wce wceVar11 = (wce) rk5Var10;
                if (wceVar11.t0(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    w9v w9vVar = (w9v) CollectionsKt.W(iIntValue6, list3);
                    if (w9vVar == null) {
                        wceVar11.F0(-1421808325);
                        wceVar11.w(false);
                    } else {
                        wceVar11.F0(-1421808324);
                        c9e c9eVarB = w9vVar.b();
                        boolean zH5 = wceVar11.h(function24) | wceVar11.h(w9vVar);
                        Object objO27 = wceVar11.o0();
                        Object obj13 = objO27;
                        if (zH5 || objO27 == obj5) {
                            Object ycvVar = new ycv((Object) function24, (Object) w9vVar, (byte) 21);
                            wceVar11.R0(ycvVar);
                            obj13 = ycvVar;
                        }
                        Function0 function27 = (Function0) obj13;
                        boolean zH6 = wceVar11.h(function25) | wceVar11.h(w9vVar);
                        Object objO28 = wceVar11.o0();
                        Object obj14 = objO28;
                        if (zH6 || objO28 == obj5) {
                            Object g9vVar = new g9v(function25, w9vVar, (byte) 2);
                            wceVar11.R0(g9vVar);
                            obj14 = g9vVar;
                        }
                        iym.p(c9eVarB, function27, (Function0) obj14, function26, wceVar11, 0);
                        wceVar11.w(false);
                    }
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            default:
                kp10 kp10Var = (kp10) obj9;
                b7b b7bVar = (b7b) obj8;
                to6 to6Var = (to6) obj7;
                dol dolVar3 = (dol) obj6;
                rk5 rk5Var11 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                uhl uhlVarD1 = ut3.d0(kp10Var.r, rk5Var11, 0);
                uhl uhlVarD2 = ut3.d0(kp10Var.s, rk5Var11, 0);
                uhl uhlVarD3 = ut3.d0(kp10Var.z, rk5Var11, 0);
                uhl uhlVarD4 = ut3.d0(b7bVar.c, rk5Var11, 0);
                uhl uhlVarD5 = ut3.d0(kp10Var.y, rk5Var11, 0);
                uhl uhlVarD6 = ut3.d0(kp10Var.u, rk5Var11, 0);
                uhl uhlVarD7 = ut3.d0(kp10Var.w, rk5Var11, 0);
                List list4 = ((c7b) uhlVarD4.getValue()).a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj15 : list4) {
                    uhl uhlVar2 = uhlVarD1;
                    uhl uhlVar3 = uhlVarD2;
                    if (StringsKt.L(((t5b) obj15).c, "upsell", true)) {
                        arrayList2.add(obj15);
                    }
                    uhlVarD1 = uhlVar2;
                    uhlVarD2 = uhlVar3;
                }
                i1r i1rVar = (i1r) uhlVarD1.getValue();
                ujx ujxVar = (ujx) uhlVarD2.getValue();
                List list5 = (List) uhlVarD3.getValue();
                vhi vhiVar = b7bVar.d;
                List list6 = (List) uhlVarD5.getValue();
                Set set = (Set) uhlVarD6.getValue();
                Set set2 = (Set) uhlVarD7.getValue();
                wce wceVar12 = (wce) rk5Var11;
                boolean zJ20 = wceVar12.j(to6Var) | wceVar12.j(kp10Var);
                Object objO29 = wceVar12.o0();
                if (zJ20 || objO29 == obj5) {
                    objO29 = new zd00(to6Var, kp10Var, (byte) 22);
                    wceVar12.R0(objO29);
                }
                Function1 function28 = (Function1) objO29;
                boolean zJ21 = wceVar12.j(dolVar3);
                Object objO30 = wceVar12.o0();
                if (zJ21 || objO30 == obj5) {
                    objO30 = new sj2(dolVar3, (byte) 9);
                    wceVar12.R0(objO30);
                }
                go10.i(i1rVar, ujxVar, list5, arrayList2, vhiVar, list6, set, set2, function28, (Function1) objO30, wceVar12, 32768);
                return Unit.a;
        }
    }

    public /* synthetic */ fv1(byte b, Object obj, Object obj2, Object obj3, Function1 function1) {
        this.b = b;
        this.d = obj;
        this.c = function1;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ fv1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fv1(Object obj, Object obj2, Function1 function1, b4e b4eVar, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = function1;
        this.f = b4eVar;
    }
}
