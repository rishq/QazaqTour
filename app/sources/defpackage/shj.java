package defpackage;

import android.app.Activity;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.mapbox.geojson.Feature;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class shj {
    public static final void A(m1x m1xVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1800776764);
        int i2 = (wceVar.h(m1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarC = phw.c(phw.e(l7l.b, 1.0f), 0.55f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            if (m1xVar instanceof l1x) {
                wceVar.F0(796169060);
                isi.H((l1x) m1xVar, wceVar, i2 & 14);
                wceVar.w(false);
            } else if (m1xVar instanceof j1x) {
                wceVar.F0(796172100);
                bti.v((j1x) m1xVar, wceVar, (i2 & 14) | 8);
                wceVar.w(false);
            } else if (m1xVar instanceof i1x) {
                wceVar.F0(796175206);
                tsi.w((i1x) m1xVar, wceVar, (i2 & 14) | 8);
                wceVar.w(false);
            } else if (m1xVar instanceof g1x) {
                wceVar.F0(796178341);
                mri.q((g1x) m1xVar, wceVar, (i2 & 14) | 8);
                wceVar.w(false);
            } else if (m1xVar instanceof f1x) {
                wceVar.F0(796181577);
                aij.k((f1x) m1xVar, wceVar, (i2 & 14) | 8);
                wceVar.w(false);
            } else {
                if (!(m1xVar instanceof h1x)) {
                    throw yjx.p(wceVar, 796167213, false);
                }
                wceVar.F0(796184904);
                qri.q((h1x) m1xVar, wceVar, (i2 & 14) | 8);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(m1xVar, i, (byte) 26);
        }
    }

    public static final void B(String str, Function2 function2, rk5 rk5Var, int i) {
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(609848635);
        b1 b1Var = wceVar.a;
        byte b = 2;
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(function2) ? 32 : 16);
        byte b2 = 18;
        if ((i2 & 91) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            boolean z = b1Var instanceof toj;
            Unit unit = null;
            if ((z ? (toj) b1Var : null) != null) {
                wceVar.G0(1157296644);
                boolean zH = wceVar.h(str);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new he1(str, b);
                    wceVar.R0(objO0);
                }
                wceVar.w(false);
                Function0 function0 = (Function0) objO0;
                wceVar.G0(-548224868);
                if (!z) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.S) {
                    wceVar.o(function0);
                } else {
                    wceVar.U0();
                }
                wceVar.G0(1874591115);
                if (function2 != null) {
                    function2.invoke(wceVar, Integer.valueOf((i2 >> 3) & 14));
                }
                jwo.r(wceVar, false, true, false);
                unit = Unit.a;
            }
            if (unit == null) {
                k530.f("Illegal use of StyleSlot composable outside of MapboxMapComposable");
                return;
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(str, function2, i, b2);
    }

    public static final void C(pev pevVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1474878162);
        int i2 = (wceVar.h(pevVar) ? 4 : 2) | i;
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (pevVar == null) {
            wceVar.F0(579979466);
            wceVar.w(false);
        } else {
            vie vieVar = pevVar.a;
            wceVar.F0(579979467);
            a0t.c.F(vieVar, true, wceVar, 48);
            v(vieVar, "tap-anywhere-center-dot", wceVar, 48);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(pevVar, i, HttpConstants.CR);
        }
    }

    public static final void D(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1 = function0;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2068157923);
        int i2 = i | (wceVar.j(function1) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            rj3.a(yg8.n(phw.d(l7lVar, 1.0f), vz4.c(vz4.b, 0.5f), bb20.k), wceVar, 6);
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.g);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarF0 = ut3.F0(yg8.n(ut3.H0(o7lVarA, f, 0.0f, 2), py8.d.d(wceVar), pwt.b(f)), f);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            oo3.h(cn3.o0(R.drawable.illustration_denali_flower, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.observation_result_popup_thanks_for_reporting), null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            vlfVar.I(jwo.g(l7lVar, y29.D, wceVar, R.string.observation_result_popup_subtitle), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            e78.d(wceVar, phw.g(l7lVar, f));
            function1 = function0;
            jy9.r.E(new bpy(R.string.observation_result_popup_close), null, function1, null, null, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 48, 4088);
            wceVar = wceVar;
            jwo.r(wceVar, true, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function1, i, (byte) 28);
        }
    }

    public static final void E(String str, boolean z, m1r m1rVar, rk5 rk5Var, int i) {
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1671129278);
        int i2 = i | (wceVar.h(m1rVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            str2 = str;
            vlf.u.J(new apy(str2), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), z, null, szr.K(-1962808376, wceVar, new cgj(m1rVar, (byte) 2)), wceVar, 3120, 4);
        } else {
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r((Object) str2, z, (Object) m1rVar, i, (byte) 0);
        }
    }

    public static final void F(i1r i1rVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1179026052);
        int i2 = i | (wceVar.f(i1rVar.ordinal()) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            cbt cbtVarR = chj.R(i1rVar);
            xfx xfxVarY = chj.Y(i1rVar);
            ja3 ja3Var = jy9.m;
            byte b = 25;
            j42 j42Var = new j42(12.0f, true, new b31(b));
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(phw.e(l7lVar, 1.0f), pwt.b(16.0f)), ((tfx) cbtVarR).a(wceVar, 0).a, bb20.k), 16.0f);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            j42 j42Var2 = new j42(4.0f, true, new b31(b));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(j42Var2, jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            idu iduVarA2 = hdu.a(new j42(6.0f, true, new b31(b)), ja3Var, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            i1r.Companion.getClass();
            h1r.a(i1rVar).a(phw.n(l7lVar, 20.0f), wceVar, 6);
            vlf vlfVar = vlf.u;
            vlfVar.J(dpy.f(i1rVar.name()), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            vlfVar.I(new apy("New member deals"), null, null, xfxVarY, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            vlfVar.I(new apy("Save up to 50% on gear and travel"), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.D, "Dismiss", null, m8g.Small, null, wceVar, 3120, 20);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nce(i1rVar, i, (byte) 3);
        }
    }

    public static final void G(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        int i4;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1315643509);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            int i6 = i4;
            p2j.B(new bpy(R.string.backpacking_card_cta_title), new bpy(R.string.backpacking_card_cta_subtitle), o7lVar3, new bpy(R.string.backpacking_card_cta_chevron_content_description), null, fos.e, function0, wceVar, ((i6 << 3) & 896) | 196608 | ((i6 << 18) & 3670016), 16);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omz((byte) 0, i, i2, function0, o7lVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0235  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x02e3  */
    public static final void H(lf00 lf00Var, float f, boolean z, xje xjeVar, mf00 mf00Var, ofy ofyVar, rk5 rk5Var, int i) {
        int i2;
        float f2;
        ofy ofyVar2;
        boolean z2;
        boolean z3;
        uex uexVar;
        Object hh00Var;
        wce wceVar;
        uex uexVar2;
        uex uexVar3;
        uex uexVar4;
        uex uexVar5;
        uex uexVar6;
        uex uexVar7;
        uex uexVar8;
        uex uexVar9;
        boolean zH;
        Object objO0;
        lf00Var.getClass();
        ofyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(955930280);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(lf00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f2 = f;
            i2 |= wceVar2.e(f2) ? 32 : 16;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(xjeVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(mf00Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(ofyVar) : wceVar2.j(ofyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            mx8 mx8Var = zfx.a;
            b29 b29Var = b29.d;
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            String strU = cb60.u(g05.b(b29Var.c((Context) wceVar2.n(bx9Var))));
            String strU2 = cb60.u(g05.b(x09.d.c((Context) wceVar2.n(bx9Var))));
            kf00 kf00Var = lf00Var.a;
            vg00 vg00Var = kf00Var.a;
            int i3 = (i2 << 3) & 896;
            int i4 = i2;
            uex uexVarR = wgj.R("trail_route_default_image_id", vg00Var.a, Float.valueOf(f2), vg00Var.b, vg00Var.c, vg00Var.d, wceVar2, i3, 8);
            ng00 ng00Var = kf00Var.d;
            uex uexVarR2 = wgj.R("trail_pin_closed_default", ng00Var.a, Float.valueOf(f), ng00Var.b, ng00Var.c, ng00Var.d, wceVar2, i3, 8);
            rg00 rg00Var = kf00Var.f;
            uex uexVarR3 = wgj.R("trail_route_completed_image_id", rg00Var.a, Float.valueOf(f), rg00Var.b, rg00Var.c, rg00Var.d, wceVar2, i3, 8);
            yg00 yg00Var = kf00Var.h;
            uex uexVarR4 = wgj.R("trail_route_saved_image_id", yg00Var.a, Float.valueOf(f), yg00Var.b, yg00Var.c, yg00Var.d, wceVar2, i3, 8);
            xg00 xg00Var = kf00Var.b;
            uex uexVarR5 = wgj.R("trail_route_default_viewed_image_id", xg00Var.a, Float.valueOf(f), xg00Var.b, xg00Var.c, xg00Var.d, wceVar2, i3, 8);
            qg00 qg00Var = kf00Var.j;
            uex uexVarR6 = wgj.R("trail_route_closed_viewed_image_id", qg00Var.a, Float.valueOf(f), qg00Var.b, qg00Var.c, qg00Var.d, wceVar2, i3, 8);
            ug00 ug00Var = kf00Var.k;
            uex uexVarR7 = wgj.R("trail_route_completed_viewed_image_id", ug00Var.a, Float.valueOf(f), ug00Var.b, ug00Var.c, ug00Var.d, wceVar2, i3, 8);
            bh00 bh00Var = kf00Var.l;
            uex uexVarR8 = wgj.R("trail_route_saved_viewed_image_id", bh00Var.a, Float.valueOf(f), bh00Var.b, bh00Var.c, bh00Var.d, wceVar2, i3, 8);
            uex uexVarR9 = wgj.R("custom_route_default_image_id", R.drawable.map_pin_custom_route_default, Float.valueOf(f), null, null, null, wceVar2, i3, SyslogConstants.LOG_CLOCK);
            Float fValueOf = Float.valueOf(f);
            boolean zH2 = wceVar2.h(uexVarR) | wceVar2.h(uexVarR2) | wceVar2.h(uexVarR3) | wceVar2.h(uexVarR4) | wceVar2.h(uexVarR5) | wceVar2.h(uexVarR6) | wceVar2.h(uexVarR7) | wceVar2.h(uexVarR8) | wceVar2.h(uexVarR9);
            if ((i4 & 458752) != 131072) {
                if ((i4 & 262144) != 0) {
                    ofyVar2 = ofyVar;
                    if (wceVar2.j(ofyVar2)) {
                    }
                    z3 = zH2 | z2;
                    Object objO1 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (!z3 || objO1 == pk5Var) {
                        uexVar = uexVarR6;
                        wceVar = wceVar2;
                        uexVar2 = uexVarR3;
                        uexVar3 = uexVarR4;
                        hh00Var = new hh00(uexVarR, uexVarR2, uexVar2, uexVar3, uexVarR5, uexVar, uexVarR7, uexVarR8, uexVarR9, ofyVar2, null);
                        uexVar4 = uexVarR8;
                        uexVar5 = uexVarR;
                        uexVar6 = uexVarR5;
                        uexVar7 = uexVarR2;
                        uexVar8 = uexVarR7;
                        wceVar.R0(hh00Var);
                    } else {
                        uexVar = uexVarR6;
                        hh00Var = objO1;
                        uexVar5 = uexVarR;
                        uexVar7 = uexVarR2;
                        uexVar2 = uexVarR3;
                        wceVar = wceVar2;
                        uexVar4 = uexVarR8;
                        uexVar6 = uexVarR5;
                        uexVar3 = uexVarR4;
                        uexVar8 = uexVarR7;
                    }
                    f6j.c(lf00Var, fValueOf, (y3e) hh00Var, wceVar, i4 & 126);
                    s2l s2lVar = s2l.t;
                    String id = tsh.Default.getId();
                    x6d x6dVarR = R(kf00Var.a, z, mf00Var);
                    mad madVarS = S(z);
                    Set setA0 = w52.a0(new c9k[]{c9k.TrailRoutePin, c9k.CustomRoutePin});
                    uexVar9 = uexVar4;
                    zH = wceVar.h(uexVarR9) | wceVar.h(uexVar) | wceVar.h(uexVar8) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(uexVar7) | wceVar.h(uexVar2) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(strU2) | wceVar.h(strU) | ((i4 & 57344) == 16384);
                    objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        hit hitVar = new hit(mf00Var, uexVarR9, uexVar, uexVar8, uexVar9, uexVar6, uexVar7, uexVar2, uexVar3, uexVar5, strU2, strU);
                        wceVar.R0(hitVar);
                        objO0 = hitVar;
                    }
                    wce wceVar3 = wceVar;
                    s2lVar.w(xjeVar, id, x6dVarR, madVarS, setA0, (Function1) objO0, wceVar3, ((i4 >> 9) & 14) | 24576);
                    wceVar2 = wceVar3;
                } else {
                    ofyVar2 = ofyVar;
                }
                z2 = false;
                z3 = zH2 | z2;
                Object objO2 = wceVar2.o0();
                pk5 pk5Var2 = qk5.a;
                if (z3) {
                    uexVar = uexVarR6;
                    wceVar = wceVar2;
                    uexVar2 = uexVarR3;
                    uexVar3 = uexVarR4;
                    hh00Var = new hh00(uexVarR, uexVarR2, uexVar2, uexVar3, uexVarR5, uexVar, uexVarR7, uexVarR8, uexVarR9, ofyVar2, null);
                    uexVar4 = uexVarR8;
                    uexVar5 = uexVarR;
                    uexVar6 = uexVarR5;
                    uexVar7 = uexVarR2;
                    uexVar8 = uexVarR7;
                    wceVar.R0(hh00Var);
                } else {
                    uexVar = uexVarR6;
                    wceVar = wceVar2;
                    uexVar2 = uexVarR3;
                    uexVar3 = uexVarR4;
                    hh00Var = new hh00(uexVarR, uexVarR2, uexVar2, uexVar3, uexVarR5, uexVar, uexVarR7, uexVarR8, uexVarR9, ofyVar2, null);
                    uexVar4 = uexVarR8;
                    uexVar5 = uexVarR;
                    uexVar6 = uexVarR5;
                    uexVar7 = uexVarR2;
                    uexVar8 = uexVarR7;
                    wceVar.R0(hh00Var);
                }
                f6j.c(lf00Var, fValueOf, (y3e) hh00Var, wceVar, i4 & 126);
                s2l s2lVar2 = s2l.t;
                String id2 = tsh.Default.getId();
                x6d x6dVarR2 = R(kf00Var.a, z, mf00Var);
                mad madVarS2 = S(z);
                Set setA1 = w52.a0(new c9k[]{c9k.TrailRoutePin, c9k.CustomRoutePin});
                uexVar9 = uexVar4;
                zH = wceVar.h(uexVarR9) | wceVar.h(uexVar) | wceVar.h(uexVar8) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(uexVar7) | wceVar.h(uexVar2) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(strU2) | wceVar.h(strU) | ((i4 & 57344) == 16384);
                objO0 = wceVar.o0();
                if (zH) {
                    hit hitVar2 = new hit(mf00Var, uexVarR9, uexVar, uexVar8, uexVar9, uexVar6, uexVar7, uexVar2, uexVar3, uexVar5, strU2, strU);
                    wceVar.R0(hitVar2);
                    objO0 = hitVar2;
                } else {
                    hit hitVar3 = new hit(mf00Var, uexVarR9, uexVar, uexVar8, uexVar9, uexVar6, uexVar7, uexVar2, uexVar3, uexVar5, strU2, strU);
                    wceVar.R0(hitVar3);
                    objO0 = hitVar3;
                }
                wce wceVar4 = wceVar;
                s2lVar2.w(xjeVar, id2, x6dVarR2, madVarS2, setA1, (Function1) objO0, wceVar4, ((i4 >> 9) & 14) | 24576);
                wceVar2 = wceVar4;
            } else {
                ofyVar2 = ofyVar;
            }
            z2 = true;
            z3 = zH2 | z2;
            Object objO3 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (z3) {
                uexVar = uexVarR6;
                wceVar = wceVar2;
                uexVar2 = uexVarR3;
                uexVar3 = uexVarR4;
                hh00Var = new hh00(uexVarR, uexVarR2, uexVar2, uexVar3, uexVarR5, uexVar, uexVarR7, uexVarR8, uexVarR9, ofyVar2, null);
                uexVar4 = uexVarR8;
                uexVar5 = uexVarR;
                uexVar6 = uexVarR5;
                uexVar7 = uexVarR2;
                uexVar8 = uexVarR7;
                wceVar.R0(hh00Var);
            } else {
                uexVar = uexVarR6;
                wceVar = wceVar2;
                uexVar2 = uexVarR3;
                uexVar3 = uexVarR4;
                hh00Var = new hh00(uexVarR, uexVarR2, uexVar2, uexVar3, uexVarR5, uexVar, uexVarR7, uexVarR8, uexVarR9, ofyVar2, null);
                uexVar4 = uexVarR8;
                uexVar5 = uexVarR;
                uexVar6 = uexVarR5;
                uexVar7 = uexVarR2;
                uexVar8 = uexVarR7;
                wceVar.R0(hh00Var);
            }
            f6j.c(lf00Var, fValueOf, (y3e) hh00Var, wceVar, i4 & 126);
            s2l s2lVar3 = s2l.t;
            String id3 = tsh.Default.getId();
            x6d x6dVarR3 = R(kf00Var.a, z, mf00Var);
            mad madVarS3 = S(z);
            Set setA2 = w52.a0(new c9k[]{c9k.TrailRoutePin, c9k.CustomRoutePin});
            uexVar9 = uexVar4;
            zH = wceVar.h(uexVarR9) | wceVar.h(uexVar) | wceVar.h(uexVar8) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(uexVar7) | wceVar.h(uexVar2) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(strU2) | wceVar.h(strU) | ((i4 & 57344) == 16384);
            objO0 = wceVar.o0();
            if (zH) {
                hit hitVar4 = new hit(mf00Var, uexVarR9, uexVar, uexVar8, uexVar9, uexVar6, uexVar7, uexVar2, uexVar3, uexVar5, strU2, strU);
                wceVar.R0(hitVar4);
                objO0 = hitVar4;
            } else {
                hit hitVar5 = new hit(mf00Var, uexVarR9, uexVar, uexVar8, uexVar9, uexVar6, uexVar7, uexVar2, uexVar3, uexVar5, strU2, strU);
                wceVar.R0(hitVar5);
                objO0 = hitVar5;
            }
            wce wceVar5 = wceVar;
            s2lVar3.w(xjeVar, id3, x6dVarR3, madVarS3, setA2, (Function1) objO0, wceVar5, ((i4 >> 9) & 14) | 24576);
            wceVar2 = wceVar5;
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i900(lf00Var, f, z, xjeVar, mf00Var, ofyVar, i, (byte) 2);
        }
    }

    public static final void I(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        List list = tfgVar.b;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1790792370);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (list.isEmpty()) {
            wceVar.F0(1708067120);
            wceVar.w(false);
        } else {
            wceVar.F0(1706883168);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            byte b = 25;
            j42 j42Var = new j42(f, true, new b31(b));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            bpy bpyVarF = cy3.f(wceVar, o7lVarF, wa1Var4, R.string.trip_assistant_result_tips_title);
            viy viyVar = viy.Size200;
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            vlfVar.J(bpyVarF, ut3.J0(l7lVar, f2, 0.0f, 0.0f, 0.0f, 14), null, null, viyVar, 0, 0, null, null, null, wceVar, 24576, 1004);
            j42 j42Var2 = new j42(y29.F, true, new b31(b));
            o7l o7lVarF0 = ut3.F0(yg8.n(l7lVar, ry8.d.d(wceVar), pwt.b(y29.n)), f);
            x05 x05VarA2 = v05.a(j42Var2, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar.F0(1916538765);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                String str = (String) obj;
                if (i3 > 0) {
                    wceVar.F0(1136193485);
                    jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1136270365);
                    wceVar.w(false);
                }
                vlfVar.I(dpy.f(str), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                i3 = i4;
            }
            wceVar.w(false);
            wceVar.w(true);
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vep(tfgVar, o7lVar, i, (byte) 4);
        }
    }

    public static final void J(String str, String str2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-936771706);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(str2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            float fW = yg8.w(wceVar, R.dimen.space_200);
            float fW2 = yg8.w(wceVar, R.dimen.space_300);
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(l7lVar, fW2, fW);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new apy(str), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar, yg8.w(wceVar, R.dimen.space_50)));
            vlfVar.I(new apy(str2), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uoh((byte) 3, i, str, str2);
        }
    }

    public static final void K(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1699853640);
        int i2 = i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(uvhVar, y29.G, 0.0f, 2);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            float f = y29.E;
            l7l l7lVar = l7l.b;
            iaj.E(0, 2, wceVar, phw.g(l7lVar, f), false);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 5);
        }
    }

    public static final void L(de30 de30Var, o7l o7lVar, Function0 function0, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1621062286);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(de30Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new wx10((byte) 24);
                    wceVar.R0(objO0);
                }
                function0 = (Function0) objO0;
            }
            boolean z = de30Var instanceof pd30;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-1232264267);
                nw4.f((pd30) de30Var, function0, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            } else if (de30Var instanceof ae30) {
                wceVar.F0(-1232260776);
                swi.k((ae30) de30Var, function0, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            } else if (de30Var instanceof td30) {
                wceVar.F0(-1232257159);
                swi.f((td30) de30Var, function0, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            } else if (de30Var instanceof be30) {
                wceVar.F0(-1232253511);
                iyi.i((be30) de30Var, function0, l7lVar, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            } else if (de30Var instanceof rd30) {
                wceVar.F0(-1232249797);
                nn1.m((rd30) de30Var, function0, l7lVar, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            } else {
                if (!(de30Var instanceof yd30)) {
                    throw yjx.p(wceVar, -1232266324, false);
                }
                wceVar.F0(-1232246087);
                ghj.v((yd30) de30Var, function0, wceVar, ((i4 << 6) & 7168) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896));
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        Function0 function1 = function0;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 12, i, i2, (Object) de30Var, (Object) o7lVar2, (Object) function1);
        }
    }

    public static void M(float f, float f2, float f3) {
        if (f >= f2) {
            k530.l("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else {
            if (f2 < f3) {
                return;
            }
            k530.l("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static tsy N(y50 y50Var) {
        int i;
        int i2;
        int i3;
        y50Var.getClass();
        String uid = y50Var.getUid();
        y50Var.getRequireAuthentication();
        y50Var.is3dAvailable();
        int[] iArr = ssy.a;
        switch (iArr[y50Var.ordinal()]) {
            case 1:
                i = R.string.tile_type_qazaqtour_title;
                break;
            case 2:
                i = R.string.tile_type_satellite_title;
                break;
            case 3:
                i = R.string.tile_type_map_title;
                break;
            case 4:
                i = R.string.tile_type_world_parks;
                break;
            case 5:
                i = R.string.tile_type_world_topo_title;
                break;
            case 6:
                i = R.string.tile_type_topo_title;
                break;
            case 7:
                i = R.string.tile_type_osm_title;
                break;
            case 8:
                i = R.string.tile_type_ocm_title;
                break;
            case 9:
                i = R.string.tile_type_ign_plan_title;
                break;
            case 10:
                i = R.string.tile_type_ign_scan25_title;
                break;
            case 11:
                i = R.string.tile_type_os_gb_title;
                break;
            default:
                k530.a();
                return null;
        }
        switch (iArr[y50Var.ordinal()]) {
            case 1:
                i2 = R.string.map_layer_menu_option_base_layer_qazaqtour_subtitle;
                break;
            case 2:
                i2 = R.string.map_layer_menu_option_base_layer_satellite_subtitle;
                break;
            case 3:
                i2 = R.string.map_layer_menu_option_base_layer_road_subtitle;
                break;
            case 4:
                i2 = R.string.map_layer_menu_option_base_layer_terrain_subtitle;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                i2 = R.string.nav_unsupported_maptype_title;
                break;
            case 9:
                i2 = R.string.map_layer_menu_option_base_layer_ign_plan_subtitle;
                break;
            case 10:
                i2 = R.string.map_layer_menu_option_base_layer_ign_scan25_subtitle;
                break;
            case 11:
                i2 = R.string.map_layer_menu_option_base_layer_os_gb_subtitle;
                break;
            default:
                k530.a();
                return null;
        }
        switch (iArr[y50Var.ordinal()]) {
            case 1:
                i3 = 2131232339;
                break;
            case 2:
                i3 = 2131232346;
                break;
            case 3:
                i3 = 2131232345;
                break;
            case 4:
                i3 = 2131232348;
                break;
            case 5:
                i3 = 2131232349;
                break;
            case 6:
                i3 = 2131232347;
                break;
            case 7:
                i3 = 2131232344;
                break;
            case 8:
                i3 = 2131232342;
                break;
            case 9:
                i3 = 2131232340;
                break;
            case 10:
                i3 = 2131232341;
                break;
            case 11:
                i3 = 2131232343;
                break;
            default:
                k530.a();
                return null;
        }
        y50.Companion.getClass();
        k50.a().contains(y50Var);
        return new tsy(i, i3, Integer.valueOf(i2), uid);
    }

    public static cc10 O(boolean z) {
        return z ? q3l.a : ggg.a;
    }

    public static final egw P(eny enyVar, int i, int i2, int i3, long j, boolean z, boolean z2) {
        lfv lfvVar;
        if (z) {
            lfvVar = null;
        } else {
            int i4 = tny.c;
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            lfvVar = new lfv(new kfv(ghj.K(enyVar, i5), i5, 1L), new kfv(ghj.K(enyVar, i6), i6, 1L), tny.g(j));
        }
        return new egw(z2, 1, 1, lfvVar, new bev(1L, 1, i, i2, i3, enyVar));
    }

    public static final int Q() {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        locale.getClass();
        return Intrinsics.f(locale.getCountry(), "US") ? R.plurals.parks_passport_stamp_share_parks_visited_sticker_layout_us_locale : R.plurals.parks_passport_stamp_share_parks_visited_sticker_layout_non_us_locale;
    }

    public static final x6d R(eh00 eh00Var, boolean z, mf00 mf00Var) {
        return new x6d(eh00Var.a(), eh00Var.b(), s7g.CENTER, Boolean.TRUE, mf00Var != null ? mf00Var.c : mf00.e.c, z ? f9g.BOTH : f9g.NONE, 384);
    }

    public static final mad S(boolean z) {
        return new mad(z ? new gpy(p9d.TrailDistance) : new hpy(), null, mf00.e.c, Boolean.TRUE, xhy.CENTER, 842);
    }

    public static final List T(swo swoVar) {
        List<nd> list;
        ArrayList arrayList = null;
        if (swoVar != null && (list = swoVar.b) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (nd ndVar : list) {
                String str = ndVar.a;
                String str2 = ndVar.b;
                tso tsoVar = (str == null || str2 == null) ? null : new tso(str, str2);
                if (tsoVar != null) {
                    arrayList2.add(tsoVar);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? y9a.b : arrayList;
    }

    public static final jj5 U(k7i k7iVar, rk5 rk5Var) {
        l8i l8iVar = (l8i) ((wce) rk5Var).n(s5j.a);
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(l8iVar);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new jj5();
            wceVar.R0(objO0);
        }
        jj5 jj5Var = (jj5) objO0;
        boolean zJ = wceVar.j(jj5Var) | wceVar.j(l8iVar);
        Object objO1 = wceVar.o0();
        if (zJ || objO1 == pk5Var) {
            objO1 = new yyq(l8iVar, jj5Var, (byte) 26);
            wceVar.R0(objO1);
        }
        isg.e(jj5Var, l8iVar, (Function1) objO1, wceVar);
        boolean zJ2 = wceVar.j(jj5Var) | wceVar.f(k7iVar.ordinal());
        Object objO2 = wceVar.o0();
        if (zJ2 || objO2 == pk5Var) {
            objO2 = new cbq(jj5Var, k7iVar, null, (byte) 21);
            wceVar.R0(objO2);
        }
        isg.m(jj5Var, k7iVar, (Function2) objO2, wceVar);
        return jj5Var;
    }

    public static final elj V(int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        if (!((Boolean) wceVar.n(jog.a)).booleanValue()) {
            wceVar.F0(-425800871);
            elj eljVar = (elj) ((nqw) ut3.M0(new nlj(i), wceVar).c).getValue();
            wceVar.w(false);
            return eljVar;
        }
        wceVar.F0(-425952616);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        boolean zH = ((((i2 & 14) ^ 6) > 4 && wceVar.f(i)) || (i2 & 6) == 4) | wceVar.h(context);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = jlj.g(context, i, jlj.l(i, context)).a;
            wceVar.R0(objO0);
        }
        elj eljVar2 = (elj) objO0;
        wceVar.w(false);
        return eljVar2;
    }

    public static final ug9 W(ug9 ug9Var, ug9 ug9Var2) {
        int[] iArr = jgv.a;
        int i = iArr[ug9Var2.ordinal()];
        if (i == 1) {
            return ug9.BEFORE;
        }
        if (i != 2) {
            if (i == 3) {
                return ug9.AFTER;
            }
            k530.a();
            return null;
        }
        int i2 = iArr[ug9Var.ordinal()];
        if (i2 == 1) {
            return ug9.BEFORE;
        }
        if (i2 == 2) {
            return ug9.ON;
        }
        if (i2 == 3) {
            return ug9.AFTER;
        }
        k530.a();
        return null;
    }

    public static final Unit X(aum aumVar, Activity activity, yj yjVar, UpsellTrigger upsellTrigger) {
        aumVar.getClass();
        upsellTrigger.getClass();
        if (activity == null) {
            return null;
        }
        ((car) aumVar.l.m).c(activity, upsellTrigger, yjVar);
        return Unit.a;
    }

    public static final up0 Y(lqq lqqVar) {
        switch (lqqVar == null ? -1 : nlq.a[lqqVar.ordinal()]) {
            case -1:
            case SyslogConstants.LOG_NEWS /* 56 */:
                return up0.Unknown;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                return up0.AlpineHut;
            case 2:
                return up0.ArchaeologicalSite;
            case 3:
                return up0.Attraction;
            case 4:
                return up0.Bathroom;
            case 5:
                return up0.Bay;
            case 6:
                return up0.Beach;
            case 7:
                return up0.BeachHut;
            case 8:
                return up0.BirdHide;
            case 9:
                return up0.Building;
            case 10:
                return up0.Campsite;
            case 11:
                return up0.Canal;
            case 12:
                return up0.Cape;
            case 13:
                return up0.CaravanSite;
            case 14:
                return up0.Castle;
            case 15:
                return up0.Cave;
            case 16:
                return up0.Church;
            case 17:
                return up0.Cliff;
            case 18:
                return up0.Coastline;
            case 19:
                return up0.Dam;
            case 20:
                return up0.Dune;
            case 21:
                return up0.Fort;
            case 22:
                return up0.Garden;
            case 23:
                return up0.Geyser;
            case 24:
                return up0.Glacier;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return up0.Gorge;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return up0.HotSpring;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return up0.Hut;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return up0.Lagoon;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return up0.Lake;
            case 30:
                return up0.Lock;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return up0.Manor;
            case 32:
                return up0.Monastery;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return up0.Monument;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return up0.Peak;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return up0.PhotoSpot;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return up0.PicnicArea;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return up0.Pond;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return up0.Rapids;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return up0.Reservoir;
            case 40:
                return up0.Ridge;
            case 41:
                return up0.River;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return up0.RockShelter;
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return up0.Ruins;
            case 44:
                return up0.Spring;
            case 45:
                return up0.Stream;
            case 46:
                return up0.SunShelter;
            case 47:
                return up0.Tower;
            case 48:
                return up0.Trail;
            case 49:
                return up0.Valley;
            case 50:
                return up0.Viewpoint;
            case 51:
                return up0.Volcano;
            case 52:
                return up0.Water;
            case 53:
                return up0.Waterfall;
            case 54:
                return up0.WeatherShelter;
            case 55:
                return up0.WildlifeHide;
        }
    }

    public static Person Z(j3q j3qVar) {
        return new Person.Builder().setName(j3qVar.a).setIcon(null).setUri(j3qVar.b).setKey(j3qVar.c).setBot(j3qVar.d).setImportant(j3qVar.e).build();
    }

    public static final void a(i1r i1rVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(501658602);
        int i2 = i | (wceVar.f(i1rVar.ordinal()) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.y(dpy.f(i1rVar.name()), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            F(i1rVar, wceVar, i2 & 14);
            i1r.Companion.getClass();
            E("Light", false, h1r.a(i1rVar), wceVar, 54);
            E("Dark", true, h1r.a(i1rVar), wceVar, 54);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nce(i1rVar, i, (byte) 2);
        }
    }

    public static final void a0(civ civVar, int i, ux4 ux4Var) {
        cil cilVar = new cil(new civ[16]);
        List listI = civVar.i(false, false);
        while (true) {
            cilVar.e(cilVar.d, listI);
            while (true) {
                int i2 = cilVar.d;
                if (i2 == 0) {
                    return;
                }
                civ civVar2 = (civ) cilVar.n(i2 - 1);
                boolean zX = b0f.x(civVar2);
                whv whvVar = civVar2.d;
                nhl nhlVar = whvVar.b;
                if (!zX && !nhlVar.c(hiv.j)) {
                    w4n w4nVarD = civVar2.d();
                    if (w4nVarD == null) {
                        throw u.y("Expected semantics node to have a coordinator.");
                    }
                    qug qugVarT = gn1.T(szr.k(w4nVarD, true));
                    if (qugVarT.a < qugVarT.c && qugVarT.b < qugVarT.d) {
                        Object objG = whvVar.b.g(vhv.e);
                        if (objG == null) {
                            objG = null;
                        }
                        Function2 function2 = (Function2) objG;
                        Object objG2 = nhlVar.g(hiv.w);
                        byu byuVar = (byu) (objG2 != null ? objG2 : null);
                        if (function2 == null || byuVar == null || ((Number) byuVar.b.invoke()).floatValue() <= 0.0f) {
                            listI = civVar2.i(false, false);
                        } else {
                            int i3 = 1 + i;
                            ux4Var.invoke(new cyu(civVar2, i3, qugVarT, w4nVarD));
                            a0(civVar2, i3, ux4Var);
                        }
                    }
                }
            }
        }
    }

    public static final void b(m1r m1rVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1092901456);
        byte b = 4;
        int i2 = (wceVar.h(m1rVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            e("IconBadge", szr.K(-1051253298, wceVar, new cgj(m1rVar, (byte) 3)), wceVar, 54);
            e("IconBadgeBorder", szr.K(-767498811, wceVar, new cgj(m1rVar, b)), wceVar, 54);
            e("LogoBadge S / M / L", szr.K(-1241524794, wceVar, new cgj(m1rVar, (byte) 5)), wceVar, 54);
            e("ContainerBadge S / M", szr.K(-1715550777, wceVar, new cgj(m1rVar, (byte) 6)), wceVar, 54);
            e("LogoIconContainer M / L", szr.K(2105390536, wceVar, new cgj(m1rVar, (byte) 7)), wceVar, 54);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cgj(m1rVar, i, b2);
        }
    }

    public static void b0(cb40 cb40Var, za40 za40Var, String... strArr) {
        if (za40Var == null) {
            return;
        }
        g470.A.getClass();
        cb40Var.c(za40Var, SystemClock.elapsedRealtime(), strArr);
    }

    public static final void c(w5x w5xVar, Function0 function0, Function0 function1, String str, uad uadVar, Function0 function2, Function0 function3, Function1 function4, o7l o7lVar, Function2 function5, h5k h5kVar, q9d q9dVar, Function1 function6, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        String str2;
        Function0 function7;
        o7l o7lVar2;
        wce wceVar;
        Function2 function8;
        q9d q9dVar2;
        Function1 function9;
        Function1 function10;
        q9d q9dVar3;
        int i3;
        gh5 gh5Var2 = zvz.a;
        w5xVar.getClass();
        function0.getClass();
        function1.getClass();
        str.getClass();
        uadVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1398930016);
        if ((i & 48) == 0) {
            i2 = (wceVar2.h(w5xVar) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            str2 = str;
            i2 |= wceVar2.h(str2) ? 16384 : 8192;
        } else {
            str2 = str;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? wceVar2.h(uadVar) : wceVar2.j(uadVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function7 = function3;
            i2 |= wceVar2.j(function7) ? 8388608 : 4194304;
        } else {
            function7 = function3;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar2.j(function4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 536870912 : 268435456;
        } else {
            o7lVar2 = o7lVar;
        }
        int i4 = (wceVar2.h(h5kVar) ? 32 : 16) | 224390;
        byte b = 0;
        if (wceVar2.t0(i2 & 1, ((306783377 & i2) == 306783376 && (74899 & i4) == 74898) ? false : true)) {
            wceVar2.y0();
            int i5 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i5 == 0 || wceVar2.R()) {
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new gsj((byte) 7);
                    wceVar2.R0(objO0);
                }
                Function2 function11 = (Function2) objO0;
                q9d q9dVar4 = q9d.b;
                int i6 = i4 & (-897);
                function5 = function11;
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new bek((byte) 3);
                    wceVar2.R0(objO1);
                }
                function10 = (Function1) objO1;
                q9dVar3 = q9dVar4;
                i3 = i6;
            } else {
                wceVar2.w0();
                i3 = i4 & (-897);
                q9dVar3 = q9dVar;
                function10 = function6;
            }
            Function2 function12 = function5;
            wceVar2.x();
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = b.b(0);
                wceVar2.R0(objO2);
            }
            hqw hqwVar = (hqw) objO2;
            List list = igk.a;
            mek mekVar = (mek) w5xVar.getValue();
            int i7 = i3;
            jhk jhkVar = uadVar.n;
            luq luqVar = new luq(new j3h((Object) szr.K(-25473803, wceVar2, new hqc(function1, function0)), (byte) 11), b);
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new bek((byte) 4);
                wceVar2.R0(objO3);
            }
            Function1 function13 = (Function1) objO3;
            gh5 gh5VarK = szr.K(-1731959292, wceVar2, new jgk(function2, hqwVar, (byte) 0));
            gh5 gh5VarK2 = szr.K(984271531, wceVar2, new jgk(function2, hqwVar, (byte) 1));
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = new mq9(function12, (byte) 2);
                wceVar2.R0(objO4);
            }
            Function1 function14 = (Function1) objO4;
            boolean z = (234881024 & i2) == 67108864;
            Object objO5 = wceVar2.o0();
            if (z || objO5 == pk5Var) {
                objO5 = new de(function4, (byte) 18);
                wceVar2.R0(objO5);
            }
            wceVar = wceVar2;
            ftj.a.a(o7lVar2, mekVar, jhkVar, str2, function7, h5kVar, null, function13, null, null, gh5Var2, gh5Var, gh5VarK, gh5VarK2, function14, (Function2) objO5, null, null, null, null, luqVar, q9dVar3, function10, wceVar, ((i2 >> 27) & 14) | 12583424 | ((i2 >> 3) & 7168) | ((i2 >> 9) & 57344) | ((i7 << 12) & 458752), 3510, 384, 983872);
            function8 = function12;
            q9dVar2 = q9dVar3;
            function9 = function10;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function8 = function5;
            q9dVar2 = q9dVar;
            function9 = function6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kgk(w5xVar, function0, function1, str, uadVar, function2, function3, function4, o7lVar, function8, h5kVar, q9dVar2, function9, gh5Var, i);
        }
    }

    public static final void d(String str, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1284091028);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            woy woyVar = new woy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new s5p(function1, (byte) 3);
                wceVar.R0(objO0);
            }
            vlfVar.z(woyVar, uiyVar, null, l29Var, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1908);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sgk(str, function1, i, (byte) 2);
        }
    }

    public static final void e(String str, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(338653854);
        if (wceVar.t0(i & 1, (i & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf.u.I(new apy(str), phw.r(l7lVar, 180.0f), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
            idu iduVarA2 = hdu.a(new j42(12.0f, true, new b31((byte) 25)), ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            gh5Var2 = gh5Var;
            gh5Var2.invoke(wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dfp(str, gh5Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:86:0x0178  */
    /* JADX WARN: Code duplicated, block: B:88:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0187  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void f(nm2 nm2Var, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function1;
        o7l o7lVar2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        o7l o7lVar3;
        boolean z4;
        f6s f6sVarE;
        o7l o7lVar4;
        boolean z5;
        boolean z6;
        Integer numValueOf;
        long jD;
        bpy bpyVar;
        nm2Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-286362123);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(nm2Var) : wceVar.j(nm2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            function1 = function0;
            i3 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i3 & 1, z3)) {
                    if (i6 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    z6 = nm2Var instanceof lm2;
                    if (z6) {
                        numValueOf = Integer.valueOf(R.drawable.ic_denali_google);
                    } else if (nm2Var instanceof km2) {
                        numValueOf = Integer.valueOf(R.drawable.ic_denali_facebook);
                    } else {
                        if (nm2Var instanceof jm2) {
                            k530.a();
                            return;
                        }
                        numValueOf = null;
                    }
                    if (z6) {
                        wceVar.F0(-316075899);
                        mx8 mx8Var = zfx.a;
                        jD = t29.d.d(wceVar);
                        wceVar.w(false);
                    } else if (nm2Var instanceof km2) {
                        wceVar.F0(-316072507);
                        mx8 mx8Var2 = zfx.a;
                        jD = s29.d.d(wceVar);
                        wceVar.w(false);
                    } else {
                        if (nm2Var instanceof jm2) {
                            throw yjx.p(wceVar, -316078946, false);
                        }
                        wceVar.F0(-316069435);
                        mx8 mx8Var3 = zfx.a;
                        jD = c09.d.d(wceVar);
                        wceVar.w(false);
                    }
                    if (z6) {
                        bpyVar = new bpy(R.string.button_google_sign_in);
                    } else if (nm2Var instanceof km2) {
                        bpyVar = new bpy(R.string.button_facebook_login);
                    } else {
                        if (nm2Var instanceof jm2) {
                            k530.a();
                            return;
                        }
                        bpyVar = new bpy(R.string.auth_button_title_email);
                    }
                    o7l o7lVarE = phw.e(o7lVar4, 1.0f);
                    float f = bq3.a;
                    int i7 = i3 >> 3;
                    z2 = z5;
                    al6.I(function1, o7lVarE, z2, null, pwt.a, bq3.a(jD, 0L, ey8.d.d(wceVar), 0L, wceVar, 10), new cso(16.0f, 12.0f, 16.0f, 12.0f), szr.K(285711365, wceVar, new sbe(numValueOf, bpyVar, b)), wceVar, (i7 & 14) | 905969664 | (i7 & 896), 88);
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                }
                z4 = z2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new gk3((Object) nm2Var, function0, o7lVar3, z4, i, i2, (byte) 3);
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i6 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                z6 = nm2Var instanceof lm2;
                if (z6) {
                    numValueOf = Integer.valueOf(R.drawable.ic_denali_google);
                } else if (nm2Var instanceof km2) {
                    numValueOf = Integer.valueOf(R.drawable.ic_denali_facebook);
                } else {
                    if (nm2Var instanceof jm2) {
                        k530.a();
                        return;
                    }
                    numValueOf = null;
                }
                if (z6) {
                    wceVar.F0(-316075899);
                    mx8 mx8Var4 = zfx.a;
                    jD = t29.d.d(wceVar);
                    wceVar.w(false);
                } else if (nm2Var instanceof km2) {
                    wceVar.F0(-316072507);
                    mx8 mx8Var5 = zfx.a;
                    jD = s29.d.d(wceVar);
                    wceVar.w(false);
                } else {
                    if (nm2Var instanceof jm2) {
                        throw yjx.p(wceVar, -316078946, false);
                    }
                    wceVar.F0(-316069435);
                    mx8 mx8Var6 = zfx.a;
                    jD = c09.d.d(wceVar);
                    wceVar.w(false);
                }
                if (z6) {
                    bpyVar = new bpy(R.string.button_google_sign_in);
                } else if (nm2Var instanceof km2) {
                    bpyVar = new bpy(R.string.button_facebook_login);
                } else {
                    if (nm2Var instanceof jm2) {
                        k530.a();
                        return;
                    }
                    bpyVar = new bpy(R.string.auth_button_title_email);
                }
                o7l o7lVarE2 = phw.e(o7lVar4, 1.0f);
                float f2 = bq3.a;
                int i8 = i3 >> 3;
                z2 = z5;
                al6.I(function1, o7lVarE2, z2, null, pwt.a, bq3.a(jD, 0L, ey8.d.d(wceVar), 0L, wceVar, 10), new cso(16.0f, 12.0f, 16.0f, 12.0f), szr.K(285711365, wceVar, new sbe(numValueOf, bpyVar, b)), wceVar, (i8 & 14) | 905969664 | (i8 & 896), 88);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((Object) nm2Var, function0, o7lVar3, z4, i, i2, (byte) 3);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i6 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                z6 = nm2Var instanceof lm2;
                if (z6) {
                    numValueOf = Integer.valueOf(R.drawable.ic_denali_google);
                } else if (nm2Var instanceof km2) {
                    numValueOf = Integer.valueOf(R.drawable.ic_denali_facebook);
                } else {
                    if (nm2Var instanceof jm2) {
                        k530.a();
                        return;
                    }
                    numValueOf = null;
                }
                if (z6) {
                    wceVar.F0(-316075899);
                    mx8 mx8Var7 = zfx.a;
                    jD = t29.d.d(wceVar);
                    wceVar.w(false);
                } else if (nm2Var instanceof km2) {
                    wceVar.F0(-316072507);
                    mx8 mx8Var8 = zfx.a;
                    jD = s29.d.d(wceVar);
                    wceVar.w(false);
                } else {
                    if (nm2Var instanceof jm2) {
                        throw yjx.p(wceVar, -316078946, false);
                    }
                    wceVar.F0(-316069435);
                    mx8 mx8Var9 = zfx.a;
                    jD = c09.d.d(wceVar);
                    wceVar.w(false);
                }
                if (z6) {
                    bpyVar = new bpy(R.string.button_google_sign_in);
                } else if (nm2Var instanceof km2) {
                    bpyVar = new bpy(R.string.button_facebook_login);
                } else {
                    if (nm2Var instanceof jm2) {
                        k530.a();
                        return;
                    }
                    bpyVar = new bpy(R.string.auth_button_title_email);
                }
                o7l o7lVarE3 = phw.e(o7lVar4, 1.0f);
                float f3 = bq3.a;
                int i9 = i3 >> 3;
                z2 = z5;
                al6.I(function1, o7lVarE3, z2, null, pwt.a, bq3.a(jD, 0L, ey8.d.d(wceVar), 0L, wceVar, 10), new cso(16.0f, 12.0f, 16.0f, 12.0f), szr.K(285711365, wceVar, new sbe(numValueOf, bpyVar, b)), wceVar, (i9 & 14) | 905969664 | (i9 & 896), 88);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((Object) nm2Var, function0, o7lVar3, z4, i, i2, (byte) 3);
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i6 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            z6 = nm2Var instanceof lm2;
            if (z6) {
                numValueOf = Integer.valueOf(R.drawable.ic_denali_google);
            } else if (nm2Var instanceof km2) {
                numValueOf = Integer.valueOf(R.drawable.ic_denali_facebook);
            } else {
                if (nm2Var instanceof jm2) {
                    k530.a();
                    return;
                }
                numValueOf = null;
            }
            if (z6) {
                wceVar.F0(-316075899);
                mx8 mx8Var10 = zfx.a;
                jD = t29.d.d(wceVar);
                wceVar.w(false);
            } else if (nm2Var instanceof km2) {
                wceVar.F0(-316072507);
                mx8 mx8Var11 = zfx.a;
                jD = s29.d.d(wceVar);
                wceVar.w(false);
            } else {
                if (nm2Var instanceof jm2) {
                    throw yjx.p(wceVar, -316078946, false);
                }
                wceVar.F0(-316069435);
                mx8 mx8Var12 = zfx.a;
                jD = c09.d.d(wceVar);
                wceVar.w(false);
            }
            if (z6) {
                bpyVar = new bpy(R.string.button_google_sign_in);
            } else if (nm2Var instanceof km2) {
                bpyVar = new bpy(R.string.button_facebook_login);
            } else {
                if (nm2Var instanceof jm2) {
                    k530.a();
                    return;
                }
                bpyVar = new bpy(R.string.auth_button_title_email);
            }
            o7l o7lVarE4 = phw.e(o7lVar4, 1.0f);
            float f4 = bq3.a;
            int i10 = i3 >> 3;
            z2 = z5;
            al6.I(function1, o7lVarE4, z2, null, pwt.a, bq3.a(jD, 0L, ey8.d.d(wceVar), 0L, wceVar, 10), new cso(16.0f, 12.0f, 16.0f, 12.0f), szr.K(285711365, wceVar, new sbe(numValueOf, bpyVar, b)), wceVar, (i10 & 14) | 905969664 | (i10 & 896), 88);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) nm2Var, function0, o7lVar3, z4, i, i2, (byte) 3);
        }
    }

    public static final void g(r1w r1wVar, int i, Function1 function1, Function2 function2, Function1 function3, Function1 function4, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3 = i;
        r1wVar.getClass();
        tfg tfgVar = r1wVar.a;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-520667213);
        int i4 = i2 | (wceVar.h(r1wVar) ? 4 : 2) | (wceVar.f(i3) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            float f = y29.E;
            float f2 = y29.C;
            long jB = ((i2i) ((e430) wceVar.n(lm5.u))).b();
            j39 j39Var = (j39) wceVar.n(lm5.h);
            tfg tfgVar2 = tfgVar;
            long jI = isg.i(j39Var.p0((int) (jB >> 32)), j39Var.p0((int) (jB & 4294967295L)));
            float fA = rr4.a(f2, 2.0f, ip9.b(jI) - (f * 2.0f), 3.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(szr.V(phw.e(l7lVar, 1.0f), szr.L(wceVar), 14), f, 0.0f, 2);
            x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar.F0(205306671);
            boolean z = true;
            for (List list : CollectionsKt.R0(iz4.h(tfgVar2), 3, 3, true)) {
                byte b = 25;
                boolean z2 = false;
                idu iduVarA = hdu.a(new j42(f2, z, new b31(b)), jy9.l, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                wceVar.F0(-883663162);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    tfg tfgVar3 = tfgVar2;
                    gb4 gb4Var = (gb4) tfgVar3.b.get(iIntValue);
                    float f3 = f2;
                    boolean z3 = iIntValue == i3 ? true : z2;
                    boolean zF = ((i4 & 896) == 256 ? true : z2) | wceVar.f(iIntValue);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zF || objO0 == pk5Var) {
                        objO0 = new wth(function1, iIntValue, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    boolean zF2 = wceVar.f(iIntValue);
                    Object objO1 = wceVar.o0();
                    if (zF2 || objO1 == pk5Var) {
                        objO1 = new uwk(function2, iIntValue, (byte) 1);
                        wceVar.R0(objO1);
                    }
                    tfgVar2 = tfgVar3;
                    h(gb4Var, r1wVar, z3, fA, jI, function0, (Function1) objO1, function3, function4, wceVar, ((i4 << 3) & SyslogConstants.LOG_ALERT) | 12582912 | ((i4 << 9) & 234881024));
                    i4 = i4;
                    f2 = f3;
                    b = 25;
                    z2 = z2;
                    i3 = i;
                }
                wceVar.w(z2);
                wceVar.w(true);
                i3 = i;
                z = true;
            }
            boolean z4 = z;
            jwo.r(wceVar, false, z4, z4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr(r1wVar, i, function1, function2, function3, function4, o7lVar, i2);
        }
    }

    public static final void h(gb4 gb4Var, final r1w r1wVar, final boolean z, final float f, final long j, final Function0 function0, final Function1 function1, final Function1 function2, final Function1 function3, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        gb4 gb4Var2;
        boolean z2;
        o7l o7lVarM;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-731723777);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(gb4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(r1wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.e(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.g(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar2.j(function3) ? 67108864 : 33554432;
        }
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            owt owtVarB = pwt.b(y29.E);
            float fB = fp9.a(ip9.b(j), 0.0f) > 0 ? f / ip9.b(j) : 0.0f;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ll3();
                wceVar2.R0(objO0);
            }
            ll3 ll3Var = (ll3) objO0;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2;
            boolean zJ = ((i2 & 896) == 256) | wceVar2.j(ll3Var);
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new a10(z, (Object) ll3Var, (Continuation) null, (byte) 8);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO1);
            float fA = ip9.a(j) * fB;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(ml6.w(phw.o(l7lVar, f, fA), ll3Var), owtVarB);
            if (z) {
                wceVar2.F0(-1823126402);
                mx8 mx8Var = zfx.a;
                o7lVarM = uq50.m(l7lVar, 2.0f, cz8.d.d(wceVar2), owtVarB);
                z2 = false;
                wceVar2.w(false);
            } else {
                z2 = false;
                wceVar2.F0(-1822991149);
                wceVar2.w(false);
                o7lVarM = l7lVar;
            }
            o7l o7lVarD = o7lVarI.d(o7lVarM);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, z2);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            ka3 ka3Var2 = jy9.g;
            fk3 fk3Var = fk3.a;
            o7l o7lVarB0 = ln1.b0(phw.l(fk3Var.a(l7lVar, ka3Var2), ip9.b(j), ip9.a(j)), fB, fB, 0.0f, 0.0f, 0L, null, 524284);
            mok mokVarC2 = rj3.c(ka3Var2, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarB0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            int i4 = i3 << 3;
            int i5 = i3 >> 9;
            qri.e(gb4Var, r1wVar, function1, function2, function3, false, wceVar2, (i4 & 896) | (i4 & SyslogConstants.LOG_ALERT) | 1572870 | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
            wceVar = wceVar2;
            gb4Var2 = gb4Var;
            wceVar.w(true);
            rj3.a(oie.G(fk3Var.b(l7lVar), z, false, new put(0), function0, 10), wceVar, 0);
            if (gb4Var2 instanceof xa4) {
                wceVar.F0(1623210958);
                iym.m(((xa4) gb4Var2).b.a, ut3.F0(fk3Var.a(l7lVar, ka3Var), y29.C), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1623452169);
                wceVar.w(false);
            }
            if (z) {
                wceVar.F0(1623485711);
                iym.n(ut3.F0(fk3Var.a(l7lVar, jy9.e), y29.C), wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(1623725961);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            gb4Var2 = gb4Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final gb4 gb4Var3 = gb4Var2;
            f6sVarE.d = new Function2() { // from class: gxk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    shj.h(gb4Var3, r1wVar, z, f, j, function0, function1, function2, function3, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(514039590);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            function1 = function0;
            vlfVar.x(bx8.l, "Navigate", "Navigate", null, false, null, null, null, function1, wceVar, ((i2 << 24) & 234881024) | 432, 248);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function1, i, (byte) 25);
        }
    }

    public static final void j(Function0 function0, ufx ufxVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function0.getClass();
        ufxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2078991303);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(ufxVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            int i3 = 6 | ((i2 << 3) & SyslogConstants.LOG_ALERT);
            c9g c9gVar = c9g.b;
            o7lVar2 = l7l.b;
            vlfVar.o(true, bx8.l, null, null, ufxVar, d19.d, a8g.MEDIUM, c9gVar, x7g.b, o7lVar2, function0, wceVar, ((i2 << 9) & 57344) | 920128902, i3);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi(function0, ufxVar, o7lVar2, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void k(wkg wkgVar, boolean z, boolean z2, Function1 function1, rk5 rk5Var, int i) {
        egc egcVar = egc.h;
        wkgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2056323589);
        byte b = 4;
        int i2 = i | (wceVar.h(wkgVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z3 = wkgVar instanceof rkg;
            o7l o7lVarH0 = l7l.b;
            if (z3) {
                wceVar.F0(817735846);
                vlf.u.y(new apy(((rkg) wkgVar).a), ut3.I0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_150)), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                float fW = 0.0f;
                if (wkgVar instanceof qkg) {
                    wceVar.F0(818166715);
                    qkg qkgVar = (qkg) wkgVar;
                    apy apyVar = new apy(qkgVar.a);
                    gh5 gh5VarK = szr.K(-1789238000, wceVar, new b4p(wkgVar, function1, (byte) 3));
                    boolean z4 = qkgVar.c;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    egcVar.q(apyVar, null, gh5VarK, z4, new p9(), z2, ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2), wceVar, ((i2 << 9) & 458752) | 432);
                    wceVar.w(false);
                } else if (wkgVar instanceof ukg) {
                    wceVar.F0(818781197);
                    ukg ukgVar = (ukg) wkgVar;
                    apy apyVar2 = new apy(ukgVar.a);
                    apy apyVar3 = new apy(ukgVar.c);
                    gh5 gh5VarK2 = szr.K(-1087303407, wceVar, new b4p(wkgVar, function1, b));
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    egcVar.q(apyVar2, apyVar3, gh5VarK2, false, new p9(), z2, ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2), wceVar, ((i2 << 9) & 458752) | 3456);
                    wceVar.w(false);
                } else if (wkgVar instanceof pkg) {
                    wceVar.F0(442074323);
                    boolean z5 = ((pkg) wkgVar).a;
                    if (z5) {
                        wceVar.F0(-909899264);
                        wceVar.F0(-759085109);
                        o7lVarH0 = ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2);
                        wceVar.w(false);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-909878525);
                        wceVar.w(false);
                    }
                    if (z5) {
                        wceVar.F0(-909878525);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-909899264);
                        wceVar.F0(-1762214750);
                        o7lVarH0 = ut3.H0(o7lVarH0, 0.0f, yg8.w(wceVar, R.dimen.space_200), 1);
                        wceVar.w(false);
                        wceVar.w(false);
                    }
                    aij.h(6, 0, wceVar, o7lVarH0, false);
                    wceVar.w(false);
                } else if (wkgVar instanceof vkg) {
                    wceVar.F0(819812102);
                    tiy tiyVar = z ? tiy.Size200 : tiy.Size100;
                    if (z) {
                        wceVar.F0(442093865);
                        fW = yg8.w(wceVar, R.dimen.space_200);
                    } else {
                        wceVar.F0(442095239);
                    }
                    wceVar.w(false);
                    vkg vkgVar = (vkg) wkgVar;
                    zti.r(vkgVar.a, tiyVar, (fdi) CollectionsKt.firstOrNull(vkgVar.b), function1, new fp9(fW), wceVar, i2 & 7168);
                    wceVar.w(false);
                } else {
                    if (!(wkgVar instanceof okg) && !(wkgVar instanceof skg) && !(wkgVar instanceof tkg)) {
                        throw yjx.p(wceVar, 442020665, false);
                    }
                    wceVar.F0(442107401);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rnf(wkgVar, z, z2, function1, i, (byte) 2);
        }
    }

    public static final void l(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(684335910);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.f(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(String.valueOf(i)), null, null, null, riy.Size700, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.y(new yoy(Q(), i), new uvh(1.0f, true), null, null, riy.Size200, null, null, 0, 2, null, wceVar, 100687872, 0, 748);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a1e((byte) 3, i, i2, o7lVar);
        }
    }

    public static final void m(int i, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(685962776);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.f(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(String.valueOf(i)), null, null, null, riy.Size700, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.y(new yoy(Q(), i), null, null, null, riy.Size200, null, null, 0, 1, null, wceVar, 100687872, 0, 750);
            K(null, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdf(i, i2);
        }
    }

    public static final void n(int i, v1x v1xVar, rk5 rk5Var, int i2) {
        v1x v1xVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-285279084);
        int i3 = (wceVar.f(i) ? 32 : 16) | i2 | (wceVar.h(v1xVar) ? 256 : 128);
        byte b = 1;
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            v1xVar2 = v1xVar;
            wceVar.w0();
        } else if (v1xVar != null) {
            wceVar.F0(991210350);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            l(i, (i3 >> 3) & 14, wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            v1xVar2 = v1xVar;
            fti.z(v1xVar2, true, null, wceVar, ((i3 >> 6) & 14) | 48, 4);
            K(null, wceVar, 6);
            wceVar.w(false);
        } else {
            v1xVar2 = v1xVar;
            wceVar.F0(991463992);
            m(i, wceVar, (i3 >> 3) & 14);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b1x(i, v1xVar2, i2, b);
        }
    }

    public static final void o(String str, Function1 function1, fdi fdiVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-832085947);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(fdiVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ml6.n(szr.K(-1035385368, wceVar, new qhp(str, function1, fdiVar)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qhp(str, function1, fdiVar, i);
        }
    }

    public static final void p(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2005017031);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.y.C(new apy("Premium Badge Showcase"), null, 0.0f, 0.0f, null, null, false, null, tb20.c, wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void q(ykt yktVar, Function1 function1, int i, boolean z, y3e y3eVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        y3e y3eVar2;
        int i9;
        boolean z3;
        boolean z4;
        y3e y3eVar3;
        f6s f6sVarE;
        int i10;
        boolean z5;
        y3e y3eVar4;
        yktVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1314967516);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(yktVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= wceVar.f(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        y3eVar2 = y3eVar;
                        if (wceVar.j(y3eVar2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) != 9362) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar.t0(i4 & 1, z3)) {
                        if (i11 != 0) {
                            i10 = -1;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if (i8 != 0) {
                            y3eVar4 = null;
                        } else {
                            y3eVar4 = y3eVar2;
                        }
                        b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                        y3eVar3 = y3eVar4;
                        z4 = z5;
                        i5 = i10;
                    } else {
                        wceVar.w0();
                        z4 = z2;
                        y3eVar3 = y3eVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
                    }
                }
                i4 |= 24576;
                y3eVar2 = y3eVar;
                if ((i4 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i11 != 0) {
                        i10 = -1;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i8 != 0) {
                        y3eVar4 = null;
                    } else {
                        y3eVar4 = y3eVar2;
                    }
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                    y3eVar3 = y3eVar4;
                    z4 = z5;
                    i5 = i10;
                } else {
                    wceVar.w0();
                    z4 = z2;
                    y3eVar3 = y3eVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
                }
            }
            i4 |= 3072;
            z2 = z;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i11 != 0) {
                        i10 = -1;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i8 != 0) {
                        y3eVar4 = null;
                    } else {
                        y3eVar4 = y3eVar2;
                    }
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                    y3eVar3 = y3eVar4;
                    z4 = z5;
                    i5 = i10;
                } else {
                    wceVar.w0();
                    z4 = z2;
                    y3eVar3 = y3eVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
                }
            }
            i4 |= 24576;
            y3eVar2 = y3eVar;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i11 != 0) {
                    i10 = -1;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i8 != 0) {
                    y3eVar4 = null;
                } else {
                    y3eVar4 = y3eVar2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                y3eVar3 = y3eVar4;
                z4 = z5;
                i5 = i10;
            } else {
                wceVar.w0();
                z4 = z2;
                y3eVar3 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i11 != 0) {
                        i10 = -1;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i8 != 0) {
                        y3eVar4 = null;
                    } else {
                        y3eVar4 = y3eVar2;
                    }
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                    y3eVar3 = y3eVar4;
                    z4 = z5;
                    i5 = i10;
                } else {
                    wceVar.w0();
                    z4 = z2;
                    y3eVar3 = y3eVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
                }
            }
            i4 |= 24576;
            y3eVar2 = y3eVar;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i11 != 0) {
                    i10 = -1;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i8 != 0) {
                    y3eVar4 = null;
                } else {
                    y3eVar4 = y3eVar2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                y3eVar3 = y3eVar4;
                z4 = z5;
                i5 = i10;
            } else {
                wceVar.w0();
                z4 = z2;
                y3eVar3 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
            }
        }
        i4 |= 3072;
        z2 = z;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar.j(y3eVar2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i11 != 0) {
                    i10 = -1;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i8 != 0) {
                    y3eVar4 = null;
                } else {
                    y3eVar4 = y3eVar2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
                y3eVar3 = y3eVar4;
                z4 = z5;
                i5 = i10;
            } else {
                wceVar.w0();
                z4 = z2;
                y3eVar3 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
            }
        }
        i4 |= 24576;
        y3eVar2 = y3eVar;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i11 != 0) {
                i10 = -1;
            } else {
                i10 = i5;
            }
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i8 != 0) {
                y3eVar4 = null;
            } else {
                y3eVar4 = y3eVar2;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(332049938, wceVar, new ae1(yktVar, y3eVar4, z5, function1, i10)), wceVar, 3072, 6);
            y3eVar3 = y3eVar4;
            z4 = z5;
            i5 = i10;
        } else {
            wceVar.w0();
            z4 = z2;
            y3eVar3 = y3eVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zlt(yktVar, function1, i5, z4, y3eVar3, i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void r(lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar;
        boolean z;
        pk5 pk5Var;
        boolean z2;
        float f;
        l7l l7lVar;
        lf7 lf7Var2 = lf7Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1638761796);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(lf7Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9.t.D(null, null, 0.0f, wceVar2, 0, 7);
            float f2 = y29.E;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(jwo.e(l7lVar2, f2, wceVar2, l7lVar2, 1.0f), y29.G, 0.0f, 2);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.cancel);
            bpy bpyVar2 = new bpy(R.string.cancel);
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                z = true;
                pk5Var = pk5Var2;
                z2 = false;
                pbs pbsVar = new pbs(0, lf7Var2, lf7.class, "onRoutingOptionsCancelClick", "onRoutingOptionsCancelClick()V", 0, (byte) 29);
                wceVar2.R0(pbsVar);
                objO0 = pbsVar;
            } else {
                pk5Var = pk5Var2;
                z2 = false;
                z = true;
            }
            dfh dfhVar = (dfh) objO0;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            boolean z4 = z;
            jy9Var.y(bpyVar2, bpyVar, (Function0) dfhVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z), null, false, false, null, null, 0, 0, wceVar2, 0, 4080);
            bpy bpyVar3 = new bpy(R.string.apply);
            boolean z5 = i3 == 4 ? z4 : z2;
            Object objO1 = wceVar2.o0();
            if (z5 || objO1 == pk5Var) {
                f = 1.0f;
                l7lVar = l7lVar2;
                lf7Var2 = lf7Var;
                vau vauVar = new vau(0, lf7Var2, lf7.class, "onRoutingOptionsApplyClick", "onRoutingOptionsApplyClick()V", 0, (byte) 0);
                wceVar2.R0(vauVar);
                objO1 = vauVar;
            } else {
                f = 1.0f;
                l7lVar = l7lVar2;
                lf7Var2 = lf7Var;
            }
            dfh dfhVar2 = (dfh) objO1;
            if (f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            if (f > Float.MAX_VALUE) {
                f = Float.MAX_VALUE;
            }
            uvh uvhVar = new uvh(f, r2);
            Function0 function0 = (Function0) dfhVar2;
            boolean z6 = z4;
            jy9Var.t(bpyVar3, null, function0, uvhVar, null, false, false, null, null, 0, 0, wceVar2, 48, 0, 4080);
            wce wceVar3 = wceVar2;
            wceVar3.w(z6);
            e78.d(wceVar3, phw.g(l7lVar, y29.C));
            b = z6;
            wceVar = wceVar3;
        } else {
            b = 1;
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uau(lf7Var2, i, b);
        }
    }

    public static final void s(lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        byte b;
        byte b2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2021357130);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(lf7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarG0 = ut3.G0(phw.e(l7l.b, 1.0f), y29.G, y29.E);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.custom_routes_routing_options_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar2, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar2, R.string.close_button_content_description);
            a8g a8gVar = a8g.SMALL;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                b2 = 0;
                vau vauVar = new vau(0, lf7Var, lf7.class, "onRoutingOptionsCancelClick", "onRoutingOptionsCancelClick()V", 0, (byte) 1);
                wceVar2.R0(vauVar);
                objO0 = vauVar;
            } else {
                b2 = 0;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            b = b2;
            vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, function0, wceVar2, 196608, 216);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            b = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uau(lf7Var, i, b);
        }
    }

    public static final void t(final cbu cbuVar, final lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1036481524);
        int i2 = i | (wceVar.h(cbuVar) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            int i3 = (i2 >> 3) & 14;
            s(lf7Var, wceVar, i3);
            o7l o7lVarV = szr.V(new uvh(1.0f, false), szr.L(wceVar), 14);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f, 0.0f, 2);
            x05 x05VarA2 = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (cbuVar.a.b.size() >= 2) {
                wceVar.F0(-247877538);
                final byte b = 0;
                u(R.string.custom_routes_routing_options_optimize_for_title, szr.K(1075962028, wceVar, new y3e() { // from class: tau
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b2 = b;
                        pk5 pk5Var = qk5.a;
                        cbu cbuVar2 = cbuVar;
                        switch (b2) {
                            case 0:
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    for (bbu bbuVar : cbuVar2.a.b) {
                                        lf7 lf7Var2 = lf7Var;
                                        boolean zH = wceVar2.h(lf7Var2);
                                        Object objO0 = wceVar2.o0();
                                        if (zH || objO0 == pk5Var) {
                                            sfs sfsVar = new sfs(1, lf7Var2, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 22);
                                            wceVar2.R0(sfsVar);
                                            objO0 = sfsVar;
                                        }
                                        ghj.p(bbuVar, (Function1) ((dfh) objO0), null, wceVar2, 0);
                                    }
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 1:
                                rk5 rk5Var3 = (rk5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    for (bbu bbuVar2 : cbuVar2.b.b) {
                                        lf7 lf7Var3 = lf7Var;
                                        boolean zH2 = wceVar3.h(lf7Var3);
                                        Object objO1 = wceVar3.o0();
                                        if (zH2 || objO1 == pk5Var) {
                                            sfs sfsVar2 = new sfs(1, lf7Var3, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 23);
                                            wceVar3.R0(sfsVar2);
                                            objO1 = sfsVar2;
                                        }
                                        ghj.p(bbuVar2, (Function1) ((dfh) objO1), null, wceVar3, 0);
                                    }
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var4 = (rk5) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar4 = (wce) rk5Var4;
                                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    for (bbu bbuVar3 : cbuVar2.c.b) {
                                        lf7 lf7Var4 = lf7Var;
                                        boolean zH3 = wceVar4.h(lf7Var4);
                                        Object objO2 = wceVar4.o0();
                                        if (zH3 || objO2 == pk5Var) {
                                            sfs sfsVar3 = new sfs(1, lf7Var4, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 24);
                                            wceVar4.R0(sfsVar3);
                                            objO2 = sfsVar3;
                                        }
                                        ghj.o(bbuVar3, (Function1) ((dfh) objO2), null, null, wceVar4, 0);
                                    }
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), wceVar, 48);
                wceVar.w(false);
            } else {
                wceVar.F0(-247473918);
                wceVar.w(false);
            }
            if (cbuVar.b.b.size() >= 2) {
                wceVar.F0(-247415142);
                final byte b2 = 1;
                u(R.string.custom_routes_routing_options_elevation_gain_title, szr.K(1539782563, wceVar, new y3e() { // from class: tau
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b3 = b2;
                        pk5 pk5Var = qk5.a;
                        cbu cbuVar2 = cbuVar;
                        switch (b3) {
                            case 0:
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    for (bbu bbuVar : cbuVar2.a.b) {
                                        lf7 lf7Var2 = lf7Var;
                                        boolean zH = wceVar2.h(lf7Var2);
                                        Object objO0 = wceVar2.o0();
                                        if (zH || objO0 == pk5Var) {
                                            sfs sfsVar = new sfs(1, lf7Var2, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 22);
                                            wceVar2.R0(sfsVar);
                                            objO0 = sfsVar;
                                        }
                                        ghj.p(bbuVar, (Function1) ((dfh) objO0), null, wceVar2, 0);
                                    }
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 1:
                                rk5 rk5Var3 = (rk5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    for (bbu bbuVar2 : cbuVar2.b.b) {
                                        lf7 lf7Var3 = lf7Var;
                                        boolean zH2 = wceVar3.h(lf7Var3);
                                        Object objO1 = wceVar3.o0();
                                        if (zH2 || objO1 == pk5Var) {
                                            sfs sfsVar2 = new sfs(1, lf7Var3, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 23);
                                            wceVar3.R0(sfsVar2);
                                            objO1 = sfsVar2;
                                        }
                                        ghj.p(bbuVar2, (Function1) ((dfh) objO1), null, wceVar3, 0);
                                    }
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var4 = (rk5) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar4 = (wce) rk5Var4;
                                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    for (bbu bbuVar3 : cbuVar2.c.b) {
                                        lf7 lf7Var4 = lf7Var;
                                        boolean zH3 = wceVar4.h(lf7Var4);
                                        Object objO2 = wceVar4.o0();
                                        if (zH3 || objO2 == pk5Var) {
                                            sfs sfsVar3 = new sfs(1, lf7Var4, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 24);
                                            wceVar4.R0(sfsVar3);
                                            objO2 = sfsVar3;
                                        }
                                        ghj.o(bbuVar3, (Function1) ((dfh) objO2), null, null, wceVar4, 0);
                                    }
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), wceVar, 48);
                wceVar.w(false);
            } else {
                wceVar.F0(-247007678);
                wceVar.w(false);
            }
            if (cbuVar.c.b.isEmpty()) {
                wceVar.F0(-246545406);
                wceVar.w(false);
            } else {
                wceVar.F0(-246949987);
                final byte b3 = 2;
                u(R.string.custom_routes_routing_options_surface_type_title, szr.K(538726692, wceVar, new y3e() { // from class: tau
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b4 = b3;
                        pk5 pk5Var = qk5.a;
                        cbu cbuVar2 = cbuVar;
                        switch (b4) {
                            case 0:
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    for (bbu bbuVar : cbuVar2.a.b) {
                                        lf7 lf7Var2 = lf7Var;
                                        boolean zH = wceVar2.h(lf7Var2);
                                        Object objO0 = wceVar2.o0();
                                        if (zH || objO0 == pk5Var) {
                                            sfs sfsVar = new sfs(1, lf7Var2, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 22);
                                            wceVar2.R0(sfsVar);
                                            objO0 = sfsVar;
                                        }
                                        ghj.p(bbuVar, (Function1) ((dfh) objO0), null, wceVar2, 0);
                                    }
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 1:
                                rk5 rk5Var3 = (rk5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    for (bbu bbuVar2 : cbuVar2.b.b) {
                                        lf7 lf7Var3 = lf7Var;
                                        boolean zH2 = wceVar3.h(lf7Var3);
                                        Object objO1 = wceVar3.o0();
                                        if (zH2 || objO1 == pk5Var) {
                                            sfs sfsVar2 = new sfs(1, lf7Var3, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 23);
                                            wceVar3.R0(sfsVar2);
                                            objO1 = sfsVar2;
                                        }
                                        ghj.p(bbuVar2, (Function1) ((dfh) objO1), null, wceVar3, 0);
                                    }
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var4 = (rk5) obj2;
                                int iIntValue3 = ((Integer) obj3).intValue();
                                ((y05) obj).getClass();
                                wce wceVar4 = (wce) rk5Var4;
                                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    for (bbu bbuVar3 : cbuVar2.c.b) {
                                        lf7 lf7Var4 = lf7Var;
                                        boolean zH3 = wceVar4.h(lf7Var4);
                                        Object objO2 = wceVar4.o0();
                                        if (zH3 || objO2 == pk5Var) {
                                            sfs sfsVar3 = new sfs(1, lf7Var4, lf7.class, "onRoutingOptionSelected", "onRoutingOptionSelected(Lcom/qazaqtour/byot/ui/model/RoutingOption;)V", 0, (byte) 24);
                                            wceVar4.R0(sfsVar3);
                                            objO2 = sfsVar3;
                                        }
                                        ghj.o(bbuVar3, (Function1) ((dfh) objO2), null, null, wceVar4, 0);
                                    }
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), wceVar, 48);
                wceVar.w(false);
            }
            ghj.q(cbuVar.d, lf7Var, null, wceVar, i2 & SyslogConstants.LOG_ALERT);
            jwo.t(l7l.b, y29.E, wceVar, true);
            r(lf7Var, wceVar, i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) cbuVar, (Object) lf7Var, (Object) o7lVar, i, (byte) 29);
        }
    }

    public static final void u(int i, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-35306691);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            vlf.u.y(new bpy(i), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            gh5Var.invoke(y05.a, wceVar, 54);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new byp(i, gh5Var, i2);
        }
    }

    public static final void v(vie vieVar, String str, rk5 rk5Var, int i) {
        vieVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2052765918);
        int i2 = (wceVar.h(vieVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str2 = (String) objO0;
            boolean zH = wceVar.h(null);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new xje(str2);
                wceVar.R0(objO1);
            }
            xje xjeVar = (xje) objO1;
            Feature featureFromGeometry = Feature.fromGeometry(tsi.R(vieVar));
            featureFromGeometry.getClass();
            xjeVar.j(new lje(featureFromGeometry));
            mx8 mx8Var = zfx.a;
            long jD = c19.d.d(wceVar);
            long jD2 = e19.d.d(wceVar);
            wceVar.G0(305520276);
            wceVar.G0(-492369756);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new mm4();
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            mm4 mm4Var = (mm4) objO2;
            ((nqw) mm4Var.f).setValue(new s05(jD));
            ((nqw) mm4Var.o).setValue(new rl9(6.0d));
            ((nqw) mm4Var.q).setValue(new s05(jD2));
            ((nqw) mm4Var.v).setValue(new rl9(3.0d));
            Unit unit = Unit.a;
            nie.e(xjeVar, str, mm4Var, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(vieVar, str, i, (byte) 23);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void w(lf00 lf00Var, float f, boolean z, xje xjeVar, mf00 mf00Var, ofy ofyVar, rk5 rk5Var, int i) {
        int i2;
        float f2;
        wce wceVar;
        Object ry4Var;
        uex uexVar;
        uex uexVar2;
        pk5 pk5Var;
        uex uexVar3;
        ofyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(258610698);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(lf00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f2 = f;
            i2 |= wceVar2.e(f2) ? 32 : 16;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(xjeVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(mf00Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(ofyVar) : wceVar2.j(ofyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            kf00 kf00Var = lf00Var.a;
            ch00 ch00Var = kf00Var.c;
            int i3 = (i2 << 3) & 896;
            uex uexVarR = wgj.R("trail_route_selected_image_id", ch00Var.a, Float.valueOf(f2), ch00Var.b, ch00Var.c, ch00Var.d, wceVar2, i3, 8);
            pg00 pg00Var = kf00Var.e;
            uex uexVarR2 = wgj.R("trail_pin_closed_selected", pg00Var.a, Float.valueOf(f2), pg00Var.b, pg00Var.c, pg00Var.d, wceVar2, i3, 8);
            tg00 tg00Var = kf00Var.g;
            uex uexVarR3 = wgj.R("trail_route_completed_selected_image_id", tg00Var.a, Float.valueOf(f2), tg00Var.b, tg00Var.c, tg00Var.d, wceVar2, i3, 8);
            ah00 ah00Var = kf00Var.i;
            uex uexVarR4 = wgj.R("trail_route_saved_selected_image_id", ah00Var.a, Float.valueOf(f2), ah00Var.b, ah00Var.c, ah00Var.d, wceVar2, i3, 8);
            uex uexVarR5 = wgj.R("custom_route_selected_image_id", R.drawable.map_pin_custom_route_selected, Float.valueOf(f2), null, null, null, wceVar2, i3, SyslogConstants.LOG_CLOCK);
            mx8 mx8Var = zfx.a;
            String strU = cb60.u(g05.b(e19.d.c((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b))));
            Float fValueOf = Float.valueOf(f2);
            int i4 = i2;
            boolean zH = wceVar2.h(uexVarR) | wceVar2.h(uexVarR2) | wceVar2.h(uexVarR3) | wceVar2.h(uexVarR4) | wceVar2.h(uexVarR5) | ((i4 & 458752) == 131072 || ((i4 & 262144) != 0 && wceVar2.j(ofyVar)));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH || objO0 == pk5Var2) {
                uexVar = uexVarR4;
                uexVar2 = uexVarR3;
                pk5Var = pk5Var2;
                ry4Var = new ry4(uexVarR, uexVarR2, uexVar2, uexVar, uexVarR5, ofyVar, null, (byte) 1);
                uexVarR = uexVarR;
                uexVar3 = uexVarR5;
                wceVar2.R0(ry4Var);
            } else {
                uexVar = uexVarR4;
                uexVar2 = uexVarR3;
                ry4Var = objO0;
                pk5Var = pk5Var2;
                uexVar3 = uexVarR5;
            }
            f6j.c(lf00Var, fValueOf, (y3e) ry4Var, wceVar2, i4 & 126);
            s2l s2lVar = s2l.t;
            String id = tsh.Selected.getId();
            x6d x6dVarR = R(kf00Var.c, z, mf00Var);
            mad madVarS = S(z);
            Set setA0 = w52.a0(new c9k[]{c9k.TrailRoutePin, c9k.CustomRoutePin});
            boolean zH2 = wceVar2.h(uexVar3) | wceVar2.h(uexVarR2) | wceVar2.h(uexVar2) | wceVar2.h(uexVar) | wceVar2.h(uexVarR) | wceVar2.h(strU) | ((i4 & 57344) == 16384);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == pk5Var) {
                tx4 tx4Var = new tx4(strU, mf00Var, uexVar3, uexVarR2, uexVar2, uexVar, uexVarR, (byte) 10);
                wceVar2.R0(tx4Var);
                objO1 = tx4Var;
            }
            s2lVar.w(xjeVar, id, x6dVarR, madVarS, setA0, (Function1) objO1, wceVar2, ((i4 >> 9) & 14) | 24576);
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i900(lf00Var, f, z, xjeVar, mf00Var, ofyVar, i, (byte) 3);
        }
    }

    public static final void x(int i, v1x v1xVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1660003792);
        int i3 = (wceVar.f(i) ? 32 : 16) | i2 | (wceVar.h(v1xVar) ? 256 : 128);
        byte b = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarD2 = o7lVarD.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD2);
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
            n(i, v1xVar, wceVar, (i3 & 896) | (i3 & SyslogConstants.LOG_ALERT) | 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b1x(i, v1xVar, i2, b);
        }
    }

    public static final void y(tfg tfgVar, Object obj, final qbo qboVar, final gh5 gh5Var, final gh5 gh5Var2, final o7l o7lVar, hgw hgwVar, rk5 rk5Var, final int i) {
        int i2;
        gh5 gh5Var3;
        gh5 gh5Var4;
        qbo qboVar2;
        hgw hgwVar2;
        hgw hgwVar3;
        int i3;
        final tfg tfgVar2 = tfgVar;
        final Object obj2 = obj;
        qboVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1762716007);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(obj2) : wceVar.j(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(qboVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(gh5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            wceVar.y0();
            int i4 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i4 == 0 || wceVar.R()) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new hgw(obj2, tfgVar2);
                    wceVar.R0(objO0);
                }
                hgwVar3 = (hgw) objO0;
                i3 = i2 & (-3670017);
            } else {
                wceVar.w0();
                i3 = i2 & (-3670017);
                hgwVar3 = hgwVar;
            }
            int i5 = i3;
            wceVar.x();
            if (tfgVar2.b.isEmpty()) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b2 = 0;
                    final hgw hgwVar4 = hgwVar3;
                    f6sVarE.d = new Function2() { // from class: igw
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            byte b3 = b2;
                            int i6 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    shj.y(tfgVar2, obj2, qboVar, gh5Var, gh5Var2, o7lVar, hgwVar4, (rk5) obj3, p45.i0(i6 | 1));
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    shj.y(tfgVar2, obj2, qboVar, gh5Var, gh5Var2, o7lVar, hgwVar4, (rk5) obj3, p45.i0(i6 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            hgwVar2 = hgwVar3;
            gh5Var4 = gh5Var;
            gh5Var3 = gh5Var2;
            int i6 = i5 & 14;
            boolean zH = wceVar.h(hgwVar2) | (i6 == 4) | ((i5 & SyslogConstants.LOG_ALERT) == 32 || ((i5 & 64) != 0 && wceVar.j(obj2)));
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                zx5 zx5Var = new zx5((Object) hgwVar2, (Object) tfgVar, obj2, (Continuation) null, (byte) 29);
                tfgVar2 = tfgVar;
                obj2 = obj2;
                wceVar.R0(zx5Var);
                objO1 = zx5Var;
            } else {
                tfgVar2 = tfgVar;
            }
            isg.m(tfgVar2, obj2, (Function2) objO1, wceVar);
            o7l o7lVarI = hzg.i(phw.v(o7lVar, 3), pwt.b(8.0f));
            boolean zH2 = ((i5 & 896) == 256) | (i6 == 4) | wceVar.h(hgwVar2);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                qboVar2 = qboVar;
                objO2 = new xc1(qboVar2, tfgVar2, hgwVar2, b);
                wceVar.R0(objO2);
            } else {
                qboVar2 = qboVar;
            }
            mok mokVar = (mok) objO2;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var3.invoke(wceVar, Integer.valueOf((i5 >> 12) & 14));
            hza.i((i5 >> 9) & 14, gh5Var4, wceVar, true);
        } else {
            gh5Var3 = gh5Var2;
            o7lVar = o7lVar;
            gh5Var4 = gh5Var;
            qboVar2 = qboVar;
            wceVar.w0();
            hgwVar2 = hgwVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b3 = 1;
            final hgw hgwVar5 = hgwVar2;
            final qbo qboVar3 = qboVar2;
            final gh5 gh5Var5 = gh5Var4;
            final gh5 gh5Var6 = gh5Var3;
            final o7l o7lVar2 = o7lVar;
            f6sVarE2.d = new Function2() { // from class: igw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    byte b4 = b3;
                    int i7 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj4).getClass();
                            shj.y(tfgVar2, obj2, qboVar3, gh5Var5, gh5Var6, o7lVar2, hgwVar5, (rk5) obj3, p45.i0(i7 | 1));
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            shj.y(tfgVar2, obj2, qboVar3, gh5Var5, gh5Var6, o7lVar2, hgwVar5, (rk5) obj3, p45.i0(i7 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void z(e1x e1xVar, o7l o7lVar, rk5 rk5Var, int i) {
        e1xVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(774176045);
        int i2 = (wceVar.h(e1xVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(831165751, wceVar, new sau(e1xVar)), wceVar, 3120, 4);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(e1xVar, o7lVar, i, (byte) 9);
        }
    }
}
