package defpackage;

import android.view.MotionEvent;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.shared.premium.upsell.ui.embedded.g;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uu1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uu1(sdb sdbVar) {
        this.b = (byte) 20;
        this.c = sdbVar;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x05af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v9, types: [e3o] */
    /* JADX WARN: Type inference failed for: r1v159, types: [a6a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v48, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r4v68, types: [wce] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        final byte b2 = 2;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        boolean z = true;
        Object obj4 = this.c;
        boolean z2 = false;
        switch (b) {
            case 0:
                num numVar = (num) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    tmq tmqVar = numVar.c;
                    String strC = numVar.b.c(wceVar, 0);
                    o7l o7lVarI = hzg.i(phw.n(l7lVar, 40.0f), pwt.a);
                    mx8 mx8Var = zfx.a;
                    j62.f(tmqVar, strC, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                g6d g6dVar = (g6d) obj4;
                ((gcl) obj).getClass();
                ((MotionEvent) obj2).getClass();
                ((nqw) g6dVar.e).setValue(null);
                ((nqw) g6dVar.b).setValue(g6dVar.d.b.getValue());
                return Unit.a;
            case 2:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                return ook.w0(ookVar, jdqVarS.b, gmk.b(((Number) ((b6f) obj4).invoke()).floatValue() * jdqVarS.c), new c53(jdqVarS, (byte) 0));
            case 3:
                OpenSourceAttributionFragment openSourceAttributionFragment = (OpenSourceAttributionFragment) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ss4 ss4Var = ss4.q;
                    apy apyVarF = dpy.f(uq50.d0(wceVar2, R.string.attribution_for_packaged_libraries));
                    boolean zJ = wceVar2.j(openSourceAttributionFragment);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new d64(openSourceAttributionFragment, z2 ? (byte) 1 : (byte) 0);
                        wceVar2.R0(objO0);
                    }
                    ss4Var.p(apyVarF, (Function0) objO0, null, wceVar2, 3072);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 4:
                n030 n030Var = (n030) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    nat.f(n030Var, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 5:
                lcf lcfVar = (lcf) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    o7l o7lVarB = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarB);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    zvz.e(0, wceVar4, null, lcfVar.b);
                    wceVar4.w(true);
                    nvw nvwVar = new nvw(0L, 0L, grd.k, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531);
                    vlf vlfVar = vlf.u;
                    tf1 tf1Var = new tf1();
                    int iH = tf1Var.h(nvwVar);
                    try {
                        tf1Var.e(lcfVar.a);
                        Unit unit = Unit.a;
                        tf1Var.g(iH);
                        tf1Var.e(" in Yosemite National Park");
                        vlfVar.I(new toy(tf1Var.i()), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar4, 24576, 0, 1006);
                        wceVar4.w(true);
                    } catch (Throwable th) {
                        tf1Var.g(iH);
                        throw th;
                    }
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 6:
                mom momVar = (mom) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    g.a.a(momVar, ut3.G0(l7lVar, 16.0f, 8.0f), wceVar5, 432);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 7:
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                ((od1) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP3 = wceVar6.p();
                    o7l o7lVarF3 = e78.F(wceVar6, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, mokVarC2, ik5.g);
                    h7z.f(wceVar6, q2qVarP3, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF3, ik5.d);
                    boolean z3 = !((Boolean) hvo.u(communityFeedPagesFragment.c0().u, wceVar6, 0).getValue()).booleanValue();
                    boolean zJ2 = wceVar6.j(communityFeedPagesFragment);
                    Object objO1 = wceVar6.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new w65(communityFeedPagesFragment, z ? (byte) 1 : (byte) 0);
                        wceVar6.R0(objO1);
                    }
                    zfx.b.getClass();
                    sao.n(z3, (Function0) objO1, y29.G, null, wceVar6, 6, 8);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 8:
                nf5 nf5Var = (nf5) obj4;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    vlf.u.t(new bpy(((lf5) nf5Var).getText()), uiy.Size100, ut3.J0(e78.T(l7lVar, "CompletedBadge.CompletedLabel"), 0.0f, 0.0f, 12.0f, 0.0f, 11), false, Boolean.FALSE, new tbi(0, qbi.b, 0), null, l29.d, null, null, 0, 0, null, 0, wceVar7, 100688304, 0, 32456);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 9:
                na4 na4Var = (na4) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    vlf.u.I(new apy(rr4.l("Freeform · ", na4Var.name())), null, null, null, null, 0, 0, null, null, null, wceVar8, 0, 0, 1022);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 10:
                ip5 ip5Var = (ip5) obj4;
                ebi ebiVar = (ebi) obj;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ebiVar.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((wce) rk5Var9).h(ebiVar) : ((wce) rk5Var9).j(ebiVar) ? 4 : 2;
                }
                ?? r3 = (wce) rk5Var9;
                if (r3.t0(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    ?? r14 = e3o.i;
                    tfg tfgVar = ip5Var.a;
                    hci hciVar = ip5Var.h;
                    boolean zH = r3.h(hciVar);
                    Object objO2 = r3.o0();
                    if (zH || objO2 == pk5Var) {
                        hai haiVar = opo.a;
                        hciVar.getClass();
                        z340 z340Var = new z340(new mth(2, fa3.a, fa3.class, "default", "default(Landroid/graphics/PointF;Landroid/graphics/PointF;)Lkotlin/Pair;", 0, HttpConstants.CR), (byte) 8);
                        cso csoVarN = ut3.N(0.0f, 8.0f, 0.0f, 0.0f, 13);
                        cso csoVar = new cso(4.0f, 4.0f, 4.0f, 4.0f);
                        mx8 mx8Var2 = zfx.a;
                        objO2 = new hai(null, hciVar, z340Var, new tai(6.0f, 3.0f), new rai(e09.d, py8.d, 1.0f), 4.0f, uiy.Size50, csoVarN, csoVar, 385);
                        r3.R0(objO2);
                    }
                    r14.B(tfgVar, (hai) objO2, phw.d(l7lVar, 1.0f), ip5Var.i, ip5Var.j, null, ip5Var.e, new sdt(xww.a), ip5Var.c, ip5Var.d, null, ebiVar.a, r3, 384, 1056);
                } else {
                    r3.w0();
                }
                return Unit.a;
            case 11:
                rn6 rn6Var = (rn6) obj4;
                int iIntValue10 = ((Integer) obj).intValue();
                int iIntValue11 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue10 = rn6Var.w.d(iIntValue10);
                }
                if (!zBooleanValue) {
                    iIntValue11 = rn6Var.w.d(iIntValue11);
                }
                if (rn6Var.u) {
                    long j = rn6Var.s.b;
                    int i = tny.c;
                    if (iIntValue10 == ((int) (j >> 32)) && iIntValue11 == ((int) (j & 4294967295L))) {
                        z = false;
                    } else if (Math.min(iIntValue10, iIntValue11) < 0 || Math.max(iIntValue10, iIntValue11) > rn6Var.s.a.c.length()) {
                        lly llyVar = rn6Var.x;
                        llyVar.u(false);
                        llyVar.r(rhf.None);
                        z = false;
                    } else {
                        if (zBooleanValue || iIntValue10 == iIntValue11) {
                            lly llyVar2 = rn6Var.x;
                            llyVar2.u(false);
                            llyVar2.r(rhf.None);
                        } else {
                            rn6Var.x.e(true);
                        }
                        rn6Var.t.v.invoke(new vly(rn6Var.s.a, uny.a(iIntValue10, iIntValue11), (tny) null));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                bpy bpyVar = (bpy) obj4;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar9 = (wce) rk5Var10;
                if (wceVar9.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    vlf.u.I(bpyVar, null, null, null, null, 0, 0, null, null, null, wceVar9, 0, 0, 1022);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 13:
                re7 re7Var = (re7) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var11;
                if (wceVar10.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    vlf.u.J(re7Var.c.toText(), ut3.R(l7lVar, uq50.o0(350, 0, wx9.b, 2), 2), null, null, null, 0, 0, null, null, null, wceVar10, 0, 1020);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 14:
                ((Integer) obj).getClass();
                ((t77) obj4).s3();
                return Unit.a;
            case 15:
                lf8 lf8Var = (lf8) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar11 = (wce) rk5Var12;
                if (wceVar11.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    String str = (String) ((nqw) lf8Var.a).getValue();
                    boolean zJ3 = wceVar11.j(lf8Var);
                    Object objO3 = wceVar11.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        objO3 = new z64(lf8Var, (byte) 26);
                        wceVar11.R0(objO3);
                    }
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    tsi.s(str, (Function1) objO3, ut3.G0(o7lVarE, y29.E, y29.C), wceVar11, 0, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 16:
                File file = (File) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar12 = (wce) rk5Var13;
                if (wceVar12.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    boolean zJ4 = wceVar12.j(file);
                    Object objO4 = wceVar12.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new ck8(file, z2 ? (byte) 1 : (byte) 0);
                        wceVar12.R0(objO4);
                    }
                    szr.b((Function1) objO4, null, null, wceVar12, 0, 6);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 17:
                v5a v5aVar = (v5a) obj4;
                Function0 function0 = (Function0) obj;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                function0.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= ((wce) rk5Var14).j(function0) ? 4 : 2;
                }
                wce wceVar13 = (wce) rk5Var14;
                if (wceVar13.t0(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    cb60.c(v5aVar, function0, wceVar13, (iIntValue16 << 3) & SyslogConstants.LOG_ALERT);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 18:
                js10 js10Var = (js10) obj4;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar14 = (wce) rk5Var15;
                if (wceVar14.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    v5g.A(js10Var, wceVar14, 0);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 19:
                long jLongValue = ((Long) obj).longValue();
                int iIntValue18 = ((Integer) obj2).intValue();
                dpb dpbVar = (dpb) obj3;
                dgh[] dghVarArr = ExploreFragment.O;
                dpbVar.getClass();
                ((ExploreFragment) obj4).W().P6(jLongValue, iIntValue18, dpbVar);
                return Unit.a;
            case 20:
                sdb sdbVar = (sdb) obj4;
                a6a a6aVar = (a6a) obj;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                a6aVar.getClass();
                if ((iIntValue19 & 6) == 0) {
                    iIntValue19 |= ((wce) rk5Var16).h(a6aVar) ? 4 : 2;
                }
                wce wceVar15 = (wce) rk5Var16;
                if (wceVar15.t0(iIntValue19 & 1, (iIntValue19 & 19) != 18)) {
                    gjk gjkVar = gjk.i;
                    k6a k6aVar = sdbVar.a;
                    int i2 = iIntValue19 & 14;
                    ?? r4 = i2 == 4;
                    Object objO5 = wceVar15.o0();
                    if (r4 != false || objO5 == pk5Var) {
                        objO5 = new ldb(a6aVar, (byte) 0);
                        wceVar15.R0(objO5);
                    }
                    Function0 function1 = (Function0) objO5;
                    ?? r5 = i2 == 4;
                    Object objO6 = wceVar15.o0();
                    if (r5 != false || objO6 == pk5Var) {
                        objO6 = new ldb(a6aVar, (byte) 1);
                        wceVar15.R0(objO6);
                    }
                    Function0 function2 = (Function0) objO6;
                    ?? r12 = i2 != 4 ? 0 : 1;
                    Object objO7 = wceVar15.o0();
                    if (r12 != 0 || objO7 == pk5Var) {
                        objO7 = new ldb(a6aVar, (byte) 2);
                        wceVar15.R0(objO7);
                    }
                    gjkVar.H0(k6aVar, function1, function2, (Function0) objO7, wceVar15, 196608);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 21:
                z7b z7bVar = (z7b) obj4;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar16 = (wce) rk5Var17;
                if (wceVar16.t0(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar2 = new bpy(R.string.explore_offline_see_all_downloads_button);
                    bpy bpyVar3 = new bpy(R.string.explore_offline_see_all_downloads_button);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    jy9Var.y(bpyVar2, bpyVar3, z7bVar, ut3.J0(o7lVarE2, 0.0f, 0.0f, 0.0f, y29.H, 7), null, false, false, null, null, 0, 0, wceVar16, 0, 4080);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 22:
                final pmb pmbVar = (pmb) obj4;
                final ?? r1 = (a6a) obj;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                r1.getClass();
                if ((iIntValue21 & 6) == 0) {
                    iIntValue21 |= ((wce) rk5Var18).h(r1) ? 4 : 2;
                }
                wce wceVar17 = (wce) rk5Var18;
                if (wceVar17.t0(iIntValue21 & 1, (iIntValue21 & 19) != 18)) {
                    int i3 = iIntValue21 & 14;
                    r1.a(wceVar17, i3);
                    ?? r6 = i3 == 4;
                    Object objO8 = wceVar17.o0();
                    if (r6 != false || objO8 == pk5Var) {
                        objO8 = new oq9((Object) r1, (byte) 17);
                        wceVar17.R0(objO8);
                    }
                    r1.b((Function1) objO8, wceVar17, (iIntValue21 << 3) & SyslogConstants.LOG_ALERT);
                    gjk gjkVar2 = gjk.i;
                    k6a k6aVar2 = pmbVar.a;
                    boolean zH2 = (i3 == 4) | wceVar17.h(pmbVar);
                    Object objO9 = wceVar17.o0();
                    if (zH2 || objO9 == pk5Var) {
                        final byte b3 = z2 ? (byte) 1 : (byte) 0;
                        objO9 = new Function0() { // from class: hmb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                pmb pmbVar2 = pmbVar;
                                a6a a6aVar2 = r1;
                                switch (b4) {
                                    case 0:
                                        a6aVar2.d(pmbVar2.b);
                                        break;
                                    case 1:
                                        a6aVar2.d(pmbVar2.c);
                                        break;
                                    default:
                                        a6aVar2.d(pmbVar2.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar17.R0(objO9);
                    }
                    Function0 function3 = (Function0) objO9;
                    boolean zH3 = (i3 == 4) | wceVar17.h(pmbVar);
                    Object objO10 = wceVar17.o0();
                    if (zH3 || objO10 == pk5Var) {
                        final byte b4 = z ? (byte) 1 : (byte) 0;
                        objO10 = new Function0() { // from class: hmb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                pmb pmbVar2 = pmbVar;
                                a6a a6aVar2 = r1;
                                switch (b5) {
                                    case 0:
                                        a6aVar2.d(pmbVar2.b);
                                        break;
                                    case 1:
                                        a6aVar2.d(pmbVar2.c);
                                        break;
                                    default:
                                        a6aVar2.d(pmbVar2.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar17.R0(objO10);
                    }
                    Function0 function4 = (Function0) objO10;
                    boolean zH4 = wceVar17.h(pmbVar) | (i3 == 4);
                    Object objO11 = wceVar17.o0();
                    if (zH4 != 0 || objO11 == pk5Var) {
                        objO11 = new Function0() { // from class: hmb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b2;
                                pmb pmbVar2 = pmbVar;
                                a6a a6aVar2 = r1;
                                switch (b5) {
                                    case 0:
                                        a6aVar2.d(pmbVar2.b);
                                        break;
                                    case 1:
                                        a6aVar2.d(pmbVar2.c);
                                        break;
                                    default:
                                        a6aVar2.d(pmbVar2.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar17.R0(objO11);
                    }
                    gjkVar2.H0(k6aVar2, function3, function4, (Function0) objO11, wceVar17, 196608);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 23:
                gzb gzbVar = (gzb) obj4;
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar18 = (wce) rk5Var19;
                if (wceVar18.t0(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    o2o.k(gzbVar, wceVar18, 8);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 24:
                o0d o0dVar = (o0d) obj4;
                rk5 rk5Var20 = (rk5) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar19 = (wce) rk5Var20;
                if (wceVar19.t0(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    zfx.b.getClass();
                    psg.h(o0dVar.a, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.A, 7), wceVar19, 0);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                p0d p0dVar = (p0d) obj4;
                rk5 rk5Var21 = (rk5) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar20 = (wce) rk5Var21;
                if (wceVar20.t0(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    zfx.b.getClass();
                    psg.h(p0dVar.a, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.A, 7), wceVar20, 0);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pl40 pl40Var = (pl40) obj4;
                rk5 rk5Var22 = (rk5) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((ksd) obj).getClass();
                wce wceVar21 = (wce) rk5Var22;
                if (wceVar21.t0(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    qsd.a.a(pl40Var, null, null, wceVar21, 3080);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                bcf bcfVar = (bcf) obj4;
                rk5 rk5Var23 = (rk5) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar22 = (wce) rk5Var23;
                if (wceVar22.t0(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    p510.s((vbf) bcfVar, wceVar22, 0);
                } else {
                    wceVar22.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                nt20 nt20Var = (nt20) obj4;
                rk5 rk5Var24 = (rk5) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar23 = (wce) rk5Var24;
                if (wceVar23.t0(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    vlf.u.I(new bpy(nt20Var.a()), null, null, null, null, 0, 0, null, null, null, wceVar23, 0, 0, 1022);
                } else {
                    wceVar23.w0();
                }
                return Unit.a;
            default:
                kqg kqgVar = (kqg) obj4;
                rk5 rk5Var25 = (rk5) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar24 = (wce) rk5Var25;
                if (wceVar24.t0(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    cb60.o(kqgVar, wceVar24, 8);
                } else {
                    wceVar24.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ uu1(pmb pmbVar) {
        this.b = (byte) 22;
        this.c = pmbVar;
    }

    public /* synthetic */ uu1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
