package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zf implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zf(lf7 lf7Var) {
        this.b = (byte) 7;
        this.c = lf7Var;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01af  */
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
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        boolean z;
        o7l o7lVarB;
        byte b = this.b;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        o7l o7lVar = l7l.b;
        Object obj5 = this.c;
        boolean z2 = false;
        switch (b) {
            case 0:
                ah ahVar = (ah) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    Object objA = ((zg) ahVar.a.b.get(iIntValue)).a((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                    yh6 yh6Var = ofj.g;
                    o7l o7lVarD = phw.d(o7lVar, 1.0f);
                    mx8 mx8Var = zfx.a;
                    p45.c(objA, null, yg8.n(o7lVarD, ey8.d.d(wceVar), bb20.k), null, yh6Var, wceVar, 1572912, 4024);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                tmq tmqVar = (tmq) obj5;
                rk5 rk5Var2 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iD & 1, (iD & 129) != 128)) {
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    ofj.p.o(tmqVar.b, null, null, m8g.ExtraSmall, null, wceVar2, 3120, 20);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                k4l k4lVar = (k4l) obj5;
                rk5 rk5Var3 = (rk5) obj3;
                int iD2 = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iD2 & 1, (iD2 & 129) != 128)) {
                    zi3.i(k4lVar.f.b, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                hqw hqwVar = (hqw) obj5;
                bs bsVar = (bs) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                bsVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i = ((iIntValue4 & 8) == 0 ? ((wce) rk5Var4).h(bsVar) : ((wce) rk5Var4).j(bsVar) ? 4 : 2) | iIntValue4;
                } else {
                    i = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i |= ((wce) rk5Var4).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (!wceVar4.t0(i & 1, (i & 147) != 146)) {
                    wceVar4.w0();
                } else if (iIntValue3 == 0) {
                    wceVar4.F0(-788544268);
                    bsVar.a(null, null, null, null, szr.K(1810022528, wceVar4, new rk6(hqwVar, z2 ? (byte) 1 : (byte) 0)), wceVar4, 1572864 | ((i << 21) & 29360128), 63);
                    wceVar4.w(false);
                } else {
                    wceVar4.F0(-788526941);
                    bsVar.d(null, null, null, null, szr.K(-415361909, wceVar4, new jr(iIntValue3, hqwVar)), wceVar4, 24576 | ((i << 15) & 458752), 15);
                    wceVar4.w(false);
                }
                return Unit.a;
            case 4:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj5;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                wce wceVar5 = (wce) ((rk5) obj3);
                boolean zJ = wceVar5.j(navigatorComposeFragment);
                Object objO0 = wceVar5.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new n7m(navigatorComposeFragment, (byte) 27);
                    wceVar5.R0(objO0);
                }
                yg8.b(0, 1, wceVar5, (Function0) objO0, false);
                foq foqVar = (foq) ut3.d0(((boq) navigatorComposeFragment.E1.getValue()).n, wceVar5, 0).getValue();
                eoq eoqVar = foqVar instanceof eoq ? (eoq) foqVar : null;
                mnq mnqVarB = eoqVar != null ? eoqVar.b() : null;
                if (mnqVarB == null) {
                    wceVar5.F0(899583379);
                    wceVar5.w(false);
                } else {
                    wceVar5.F0(899583380);
                    String strA = mnqVarB.a(wceVar5);
                    mpq mpqVar = mnqVarB.b;
                    String str = mpqVar != null ? mpqVar.c : null;
                    nqq nqqVar = mpqVar != null ? mpqVar.a : null;
                    String str2 = mpqVar != null ? mpqVar.b : null;
                    zd8 zd8Var = navigatorComposeFragment.D;
                    if (zd8Var == null) {
                        Intrinsics.l("dateFormatUtils");
                        throw null;
                    }
                    boolean zJ2 = wceVar5.j(navigatorComposeFragment);
                    Object objO1 = wceVar5.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        eej eejVar = new eej(0, navigatorComposeFragment, NavigatorComposeFragment.class, "onPoiImageBackClick", "onPoiImageBackClick()V", 0, (byte) 21);
                        wceVar5.R0(eejVar);
                        objO1 = eejVar;
                    }
                    Function0 function0 = (Function0) ((dfh) objO1);
                    boolean zJ3 = wceVar5.j(navigatorComposeFragment);
                    Object objO2 = wceVar5.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        hsk hskVar = new hsk(1, navigatorComposeFragment, NavigatorComposeFragment.class, "onProfileClick", "onProfileClick-WZVOCes(J)V", 0, (byte) 8);
                        wceVar5.R0(hskVar);
                        objO2 = hskVar;
                    }
                    j61.f(strA, str, nqqVar, str2, zd8Var, function0, (Function1) ((dfh) objO2), wceVar5, 0);
                    wceVar5.w(false);
                }
                return Unit.a;
            case 5:
                Function0 function1 = (Function0) obj5;
                f2s f2sVar = (f2s) obj;
                k72 k72Var = (k72) obj2;
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                f2sVar.getClass();
                k72Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    i2 = (((wce) rk5Var5).h(f2sVar) ? 4 : 2) | iIntValue5;
                } else {
                    i2 = iIntValue5;
                }
                if ((iIntValue5 & 48) == 0) {
                    i2 |= (iIntValue5 & 64) == 0 ? ((wce) rk5Var5).h(k72Var) : ((wce) rk5Var5).j(k72Var) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(i2 & 1, (i2 & 147) != 146)) {
                    rox roxVar = k72Var.b;
                    boolean zH = wceVar6.h(function1);
                    Object objO3 = wceVar6.o0();
                    byte b2 = 14;
                    if (zH || objO3 == pk5Var) {
                        objO3 = new mc5(function1, continuation, b2);
                        wceVar6.R0(objO3);
                    }
                    isg.k(wceVar6, roxVar, (Function2) objO3);
                    aij.m(f2sVar, null, null, null, null, null, 0.0f, false, wceVar6, i2 & 14, 255);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                tsi.o((f000) obj5, null, (rk5) obj3, 0);
                return Unit.a;
            case 7:
                lf7 lf7Var = (lf7) obj5;
                qxt qxtVar = (qxt) obj2;
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                qxtVar.getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).h(qxtVar) ? 32 : 16;
                }
                wce wceVar7 = (wce) rk5Var6;
                if (!wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    wceVar7.w0();
                } else if (qxtVar instanceof nxt) {
                    wceVar7.F0(-771422629);
                    wceVar7.w(false);
                } else {
                    if (!(qxtVar instanceof pxt)) {
                        throw yjx.p(wceVar7, -771424019, false);
                    }
                    wceVar7.F0(-771419875);
                    boolean zH2 = wceVar7.h(lf7Var) | ((iIntValue6 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO4 = wceVar7.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new lgt(lf7Var, qxtVar, (byte) 17);
                        wceVar7.R0(objO4);
                    }
                    Function1 function2 = (Function1) objO4;
                    boolean zH3 = wceVar7.h(lf7Var);
                    Object objO5 = wceVar7.o0();
                    if (zH3 || objO5 == pk5Var) {
                        pbs pbsVar = new pbs(0, lf7Var, lf7.class, "onRouteAssistantFeedbackDismiss", "onRouteAssistantFeedbackDismiss()V", 0, (byte) 22);
                        wceVar7.R0(pbsVar);
                        objO5 = pbsVar;
                    }
                    d8j.t(0, wceVar7, ut3.G0(o7lVar, y29.G, y29.D), (Function0) ((dfh) objO5), function2);
                    wceVar7.w(false);
                }
                return Unit.a;
            case 8:
                rgv rgvVar = (rgv) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                guh guhVar = (guh) obj2;
                z1o z1oVar = (z1o) obj3;
                mfv mfvVar = (mfv) obj4;
                long jG = guhVar.g();
                float fIntBitsToFloat = (int) (jG >> 32);
                float fIntBitsToFloat2 = (int) (jG & 4294967295L);
                long j = z1oVar.a;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
                if (0.0f > fIntBitsToFloat3 || fIntBitsToFloat3 > fIntBitsToFloat) {
                    z = false;
                } else {
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
                    if (0.0f > fIntBitsToFloat4 || fIntBitsToFloat4 > fIntBitsToFloat2) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                long jFloatToRawIntBits = z1oVar.a;
                if (!z) {
                    int i3 = (int) (jFloatToRawIntBits >> 32);
                    if (Float.intBitsToFloat(i3) < 0.0f) {
                        fIntBitsToFloat = 0.0f;
                    } else if (Float.intBitsToFloat(i3) <= fIntBitsToFloat) {
                        fIntBitsToFloat = Float.intBitsToFloat(i3);
                    }
                    int i4 = (int) (jFloatToRawIntBits & 4294967295L);
                    if (Float.intBitsToFloat(i4) < 0.0f) {
                        fIntBitsToFloat2 = 0.0f;
                    } else if (Float.intBitsToFloat(i4) <= fIntBitsToFloat2) {
                        fIntBitsToFloat2 = Float.intBitsToFloat(i4);
                    }
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                }
                long jA = rgvVar.a(guhVar, jFloatToRawIntBits);
                if ((9223372034707292159L & jA) != 9205357640488583168L) {
                    rgvVar.m(zBooleanValue);
                    rgvVar.t = null;
                    rgvVar.p(jA, 9205357640488583168L, false, mfvVar);
                    vmd.a(rgvVar.h);
                    rgvVar.x = false;
                    rgvVar.q();
                    rgvVar.u = true;
                }
                return Unit.a;
            case 9:
                dol dolVar = (dol) obj5;
                rk5 rk5Var7 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                ox8 ox8Var = ox8.a;
                boolean zBooleanValue2 = ((Boolean) ut3.d0(ox8.c, rk5Var7, 0).getValue()).booleanValue();
                wce wceVar8 = (wce) rk5Var7;
                Object objO6 = wceVar8.o0();
                if (objO6 == pk5Var) {
                    ylx ylxVar = new ylx(1, ox8Var, ox8.class, "setOverlayVisibility", "setOverlayVisibility(Z)V", 0, (byte) 12);
                    wceVar8.R0(ylxVar);
                    objO6 = ylxVar;
                }
                Function1 function3 = (Function1) ((dfh) objO6);
                List list = xw8.a;
                boolean zJ4 = wceVar8.j(dolVar);
                Object objO7 = wceVar8.o0();
                if (zJ4 || objO7 == pk5Var) {
                    objO7 = new sj2(dolVar, (byte) 8);
                    wceVar8.R0(objO7);
                }
                szi.c(zBooleanValue2, function3, list, (Function1) objO7, wceVar8, 0);
                return Unit.a;
            case 10:
                jvz jvzVar = (jvz) obj5;
                k72 k72Var2 = (k72) obj2;
                rk5 rk5Var8 = (rk5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                k72Var2.getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= (iIntValue7 & 64) == 0 ? ((wce) rk5Var8).h(k72Var2) : ((wce) rk5Var8).j(k72Var2) ? 32 : 16;
                }
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    b2p b2pVar = k72Var2.a;
                    yh6 yh6Var2 = ofj.g;
                    o7l o7lVarD2 = phw.d(o7lVar, 1.0f);
                    if (jvzVar.f != null && (o7lVarB = mwr.B(o7lVar, 6.0f, 6.0f, bb20.k)) != null) {
                        o7lVar = o7lVarB;
                    }
                    oo3.h(b2pVar, null, o7lVarD2.d(o7lVar), null, yh6Var2, 0.0f, null, wceVar9, 24632, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            default:
                uhl uhlVar = (uhl) obj5;
                rk5 rk5Var9 = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iA & 1, (iA & 129) != 128)) {
                    Bitmap bitmap = (Bitmap) uhlVar.getValue();
                    if (bitmap == null) {
                        wceVar10.F0(1237571192);
                        wceVar10.w(false);
                    } else {
                        wceVar10.F0(1237571193);
                        oo3.i(new l61(bitmap), "null", phw.d(o7lVar, 1.0f), ofj.g, wceVar10, 25008);
                        wceVar10.w(false);
                    }
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ zf(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
