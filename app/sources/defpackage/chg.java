package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class chg implements jj3, x300, si9, bfq, tl6, nfy, p620, nup, tgu, qcg {
    public static tab l;
    public final /* synthetic */ byte b;
    public static final chg c = new chg(0);
    public static final chg d = new chg(1);
    public static final chg e = new chg(2);
    public static final chg f = new chg(3);
    public static final chg g = new chg(4);
    public static final chg h = new chg(5);
    public static final chg i = new chg(6);
    public static final /* synthetic */ chg j = new chg(7);
    public static final chg k = new chg(8);
    public static final chg m = new chg(9);
    public static final chg n = new chg(10);
    public static final chg o = new chg(11);
    public static final chg p = new chg(12);
    public static final chg q = new chg(HttpConstants.CR);
    public static final bpy r = new bpy(R.string.rei_status_active_badge);
    public static final bpy s = new bpy(R.string.rei_status_claim_discount_cta);
    public static final bpy t = new bpy(R.string.rei_status_flair_text);
    public static final chg u = new chg(15);
    public static final chg v = new chg(16);
    public static final chg w = new chg(17);
    public static final chg x = new chg(18);
    public static final chg y = new chg(19);
    public static final chg z = new chg(20);
    public static final chg A = new chg(21);
    public static final /* synthetic */ chg B = new chg(22);

    public /* synthetic */ chg(byte b) {
        this.b = b;
    }

    public static kvs A(cus cusVar, Map map) {
        cusVar.getClass();
        map.getClass();
        vei veiVarB = a.b();
        boolean z2 = cusVar instanceof wts;
        veiVarB.add(new zvs(dpy.f(cusVar.b()), z2));
        if (z2) {
            List list = ((wts) cusVar).c;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(mcj.h0((wrs) it.next(), map));
            }
            w(veiVarB, arrayList);
        } else if (cusVar instanceof aus) {
            aus ausVar = (aus) cusVar;
            pvs pvsVarH0 = mcj.h0(ausVar.c, map);
            u(veiVarB, pvsVarH0, null);
            ZonedDateTime zonedDateTime = ausVar.b.a;
            ZonedDateTime zonedDateTimeMinus = zonedDateTime.minus((TemporalAmount) Duration.ofDays(30L));
            ZonedDateTime zonedDateTimeMinus2 = zonedDateTime.minus((TemporalAmount) Duration.ofDays(1L));
            if (!zonedDateTimeMinus.isAfter(ZonedDateTime.now())) {
                zonedDateTimeMinus = zonedDateTimeMinus2.isAfter(ZonedDateTime.now()) ? zonedDateTimeMinus2 : zonedDateTime;
            }
            apy apyVar = pvsVarH0.b;
            String str = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
            str.getClass();
            veiVarB.add(new fws(dpy.g(R.string.rei_status_pending_discount_subtitle, apyVar, new apy(str), pvsVarH0.c, new apy("3"), new bpy(R.string.rei_status_add_to_calendar_substring)), new ews(new bpy(R.string.rei_status_calendar_event_title), new bpy(R.string.rei_status_calendar_event_description), zonedDateTimeMinus)));
            wrs wrsVar = ausVar.d;
            if (wrsVar != null) {
                x(veiVarB, mcj.h0(wrsVar, map));
            }
        } else if (cusVar instanceof sts) {
            sts stsVar = (sts) cusVar;
            pvs pvsVarH1 = mcj.h0(stsVar.c, map);
            u(veiVarB, pvsVarH1, null);
            String str2 = stsVar.b.a.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
            str2.getClass();
            veiVarB.add(new dws(dpy.g(R.string.rei_status_active_discount_claim_eligible_subtitle, new apy(str2), pvsVarH1.c)));
            wrs wrsVar2 = stsVar.d;
            if (wrsVar2 != null) {
                x(veiVarB, mcj.h0(wrsVar2, map));
            }
        } else if (cusVar instanceof pts) {
            pts ptsVar = (pts) cusVar;
            wrs wrsVar3 = ptsVar.d;
            wrs wrsVar4 = ptsVar.c;
            pvs pvsVarH2 = mcj.h0(wrsVar4, map);
            u(veiVarB, pvsVarH2, new yvs(new bpy(R.string.rei_status_claim_next_year_discount_cta), new gss(a.c(wrsVar4)), wrsVar3 != null ? xvs.Default : xvs.Primary));
            String str3 = ptsVar.b.a.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
            str3.getClass();
            veiVarB.add(new dws(dpy.g(R.string.rei_status_active_discount_claim_eligible_subtitle, new apy(str3), pvsVarH2.c)));
            if (wrsVar3 != null) {
                x(veiVarB, mcj.h0(wrsVar3, map));
            }
        } else {
            if (!(cusVar instanceof mts)) {
                k530.a();
                return null;
            }
            mts mtsVar = (mts) cusVar;
            u(veiVarB, mcj.h0(mtsVar.c, map), null);
            wrs wrsVar5 = mtsVar.d;
            if (wrsVar5 != null) {
                x(veiVarB, mcj.h0(wrsVar5, map));
            }
        }
        return new kvs(cusVar, a.a(veiVarB));
    }

    public static of G(wg wgVar, prj prjVar, asj asjVar, l8i l8iVar, ktg ktgVar, lqw lqwVar, ea4 ea4Var, pks pksVar, boolean z2, eyv eyvVar, int i2) {
        int i3 = of.t;
        lqw lqwVar2 = (i2 & 32) != 0 ? null : lqwVar;
        wgVar.getClass();
        prjVar.getClass();
        l8iVar.getClass();
        eyvVar.getClass();
        return new of(wgVar, prjVar, asjVar, l8iVar, lqwVar2, ea4Var, pksVar, z2, eyvVar);
    }

    public static String H(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return c.q(c.q(lowerCase, ServerSentEventKt.SPACE, "_", false), "-", "_", false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0032 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #3 {, blocks: (B:10:0x0019, B:18:0x002c, B:20:0x0032, B:25:0x003a, B:32:0x004f, B:31:0x004c, B:17:0x0028, B:14:0x0024, B:28:0x0048), top: B:59:0x0019, outer: #1, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x003a A[Catch: all -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:10:0x0019, B:18:0x002c, B:20:0x0032, B:25:0x003a, B:32:0x004f, B:31:0x004c, B:17:0x0028, B:14:0x0024, B:28:0x0048), top: B:59:0x0019, outer: #1, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void I(Context context) {
        AtomicBoolean atomicBoolean;
        fhg fhgVarA;
        Set set = qp6.a;
        if (set.contains(chg.class)) {
            return;
        }
        try {
            if (khg.k0("com.android.billingclient.api.Purchase") == null) {
                return;
            }
            synchronized (fhg.s) {
                AtomicBoolean atomicBoolean2 = null;
                if (set.contains(fhg.class)) {
                    atomicBoolean = null;
                    if (atomicBoolean.get()) {
                        fhgVarA = fhg.a();
                    } else {
                        vo5.b(context);
                        if (!qp6.a.contains(fhg.class)) {
                            try {
                                atomicBoolean2 = fhg.t;
                            } catch (Throwable th) {
                                qp6.a(fhg.class, th);
                            }
                        }
                        atomicBoolean2.set(true);
                        fhgVarA = fhg.a();
                    }
                } else {
                    try {
                        atomicBoolean = fhg.t;
                    } catch (Throwable th2) {
                        qp6.a(fhg.class, th2);
                        atomicBoolean = null;
                    }
                    if (atomicBoolean.get()) {
                        fhgVarA = fhg.a();
                    } else {
                        vo5.b(context);
                        if (!qp6.a.contains(fhg.class)) {
                            atomicBoolean2 = fhg.t;
                        }
                        atomicBoolean2.set(true);
                        fhgVarA = fhg.a();
                    }
                }
                throw th;
            }
            if (fhgVarA != null && fhg.c().get()) {
                if (!hhg.d()) {
                    fhgVarA.d(new n(HttpConstants.CR));
                    return;
                }
                n nVar = new n((byte) 12);
                if (set.contains(fhgVarA)) {
                    return;
                }
                try {
                    fhgVarA.e(new om8(fhgVarA, nVar, (byte) 27));
                } catch (Throwable th3) {
                    qp6.a(fhgVarA, th3);
                }
            }
        } catch (Throwable th4) {
            qp6.a(chg.class, th4);
        }
    }

    public static f45 J(f45 f45Var, boolean z2) {
        f45Var.getClass();
        return f45.c(f45Var, false, z2, false, false, 13);
    }

    public static void u(vei veiVar, pvs pvsVar, yvs yvsVar) {
        xfx xfxVar;
        wrs wrsVar = pvsVar.a;
        i1r i1rVarZ = chj.Z(wrsVar.a());
        nnx nnxVarA = wrsVar.a();
        if (Intrinsics.f(nnxVarA, mnx.INSTANCE)) {
            mx8 mx8Var = zfx.a;
            xfxVar = k29.d;
        } else if (!Intrinsics.f(nnxVarA, lnx.INSTANCE)) {
            k530.a();
            return;
        } else {
            mx8 mx8Var2 = zfx.a;
            xfxVar = i29.d;
        }
        veiVar.add(new wvs(i1rVarZ, xfxVar, pvsVar.e, yvsVar));
    }

    public static void w(vei veiVar, ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            bpy bpyVar = s;
            if (size == 1) {
                pvs pvsVar = (pvs) CollectionsKt.x0(arrayList);
                i1r i1rVarZ = chj.Z(pvsVar.a.a());
                apy apyVar = pvsVar.d;
                wrs wrsVar = pvsVar.a;
                veiVar.add(new cws(i1rVarZ, dpy.e(R.string.rei_status_single_tier_title, apyVar, bti.S(wrsVar.a())), new bpy(R.string.rei_status_single_tier_subtitle), new yvs(bpyVar, new gss(a.c(wrsVar))), false));
                return;
            }
            bpy bpyVar2 = new bpy(R.string.rei_status_multi_tier_title);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                pvs pvsVar2 = (pvs) it.next();
                arrayList2.add(new aws(chj.Z(pvsVar2.a.a()), pvsVar2.f));
            }
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((pvs) it2.next()).a);
            }
            veiVar.add(new bws(bpyVar2, arrayList2, new yvs(bpyVar, new gss(arrayList3))));
        }
    }

    public static void x(vei veiVar, pvs pvsVar) {
        wrs wrsVar = pvsVar.a;
        veiVar.add(new cws(chj.Z(wrsVar.a()), dpy.e(R.string.rei_status_upgrade_offer_title, pvsVar.d, bti.S(wrsVar.a())), dpy.g(R.string.rei_status_upgrade_offer_subtitle, bti.S(wrsVar.a()), pvsVar.c, pvsVar.b), new yvs(dpy.e(R.string.rei_status_claim_upgrade_discount_cta, bti.S(wrsVar.a())), new gss(a.c(wrsVar))), true));
    }

    public static kvs y(dts dtsVar, Map map) {
        dtsVar.getClass();
        map.getClass();
        vei veiVarB = a.b();
        veiVarB.add(new zvs(dpy.f(dtsVar.a), true));
        List list = dtsVar.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mcj.h0((wrs) it.next(), map));
        }
        w(veiVarB, arrayList);
        return new kvs(dtsVar, a.a(veiVarB));
    }

    public static gvs z() {
        return new gvs(new bpy(R.string.manage_subscription_loading_error_title), new bpy(R.string.manage_subscription_loading_error_description), new bpy(R.string.retry));
    }

    public void B(mfc mfcVar, Function1 function1, rk5 rk5Var, int i2) {
        uhl uhlVar;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2109666953);
        int i3 = i2 | (wceVar.j(mfcVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) wceVar.n(bx9Var);
            uhl uhlVarU = hvo.u(mfcVar.c.d, wceVar, 0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            eh4 eh4Var = mfcVar.o;
            boolean zJ = wceVar.j(context) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                uhlVar = uhlVar2;
                zx5 zx5Var = new zx5((Object) function1, (Object) context, (Object) uhlVar, (Continuation) null, (byte) 7);
                wceVar.R0(zx5Var);
                objO1 = zx5Var;
            } else {
                uhlVar = uhlVar2;
            }
            v5g.i(eh4Var, (Function2) objO1, wceVar, 0);
            b39.a(sao.z((Context) wceVar.n(bx9Var)), false, null, szr.K(-1658907969, wceVar, new x87(mfcVar, uhlVarU, uhlVar, (byte) 27)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(this, mfcVar, function1, i2, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:40:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:45:0x014f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0195  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public void C(final apy apyVar, riy riyVar, float f2, float f3, yy yyVar, zyu zyuVar, boolean z2, v1z v1zVar, gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        boolean z3;
        int i4;
        boolean z4;
        gh5 gh5Var2;
        final riy riyVar2;
        final float f4;
        final float f5;
        final yy yyVar2;
        final zyu zyuVar2;
        final v1z v1zVar2;
        final boolean z5;
        f6s f6sVarE;
        int i5;
        float f6;
        riy riyVar3;
        zyu zyuVar3;
        v1z v1zVar3;
        yy yyVar3;
        boolean z6;
        float f7;
        l7l l7lVar;
        boolean z7;
        vuh vuhVar;
        v1z v1zVar4;
        boolean z8;
        v1z v1zVar5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(560082012);
        int i6 = i2 | (wceVar.h(apyVar) ? 4 : 2);
        int i7 = 93616 | i6;
        int i8 = i3 & 64;
        if (i8 == 0) {
            if ((i2 & 1572864) == 0) {
                z3 = z2;
                i7 |= wceVar.i(z3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            i4 = i7 | 12582912;
            if ((38347923 & i4) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    riy riyVar4 = riy.Size400;
                    ia3 ia3Var = jy9.o;
                    zyu zyuVarL = szr.L(wceVar);
                    int i9 = i4 & (-458753);
                    if (i8 != 0) {
                        z3 = true;
                    }
                    i5 = i9;
                    f6 = 16.0f;
                    riyVar3 = riyVar4;
                    zyuVar3 = zyuVarL;
                    v1zVar3 = v1z.ScrollBehind;
                    yyVar3 = ia3Var;
                    z6 = z3;
                    f7 = 16.0f;
                } else {
                    wceVar.w0();
                    riyVar3 = riyVar;
                    yyVar3 = yyVar;
                    zyuVar3 = zyuVar;
                    v1zVar3 = v1zVar;
                    z6 = z3;
                    i5 = i4 & (-458753);
                    f7 = f2;
                    f6 = f3;
                }
                wceVar.x();
                l7lVar = l7l.b;
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                mx8 mx8Var = zfx.a;
                boolean z9 = z6;
                o7l o7lVarH0 = ut3.H0(yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k), f7, 0.0f, 2);
                if (v1zVar3 == v1z.ColumnIsPadded) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                o7l o7lVarQ = yg8.Q(yg8.Q(o7lVarH0, z7, new o1r((byte) 23), wceVar, 0), z9, new x5u(zyuVar3, (byte) 3), wceVar, (i5 >> 15) & SyslogConstants.LOG_ALERT);
                x05 x05VarA = v05.a(new j42(f6, true, new b31((byte) 25)), yyVar3, wceVar, 48);
                float f8 = f6;
                yy yyVar4 = yyVar3;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarQ);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                float f9 = f7;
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
                v1zVar4 = v1z.ScrollBehind;
                if (v1zVar3 == v1zVar4) {
                    wceVar.F0(1815850319);
                    WeakHashMap weakHashMap = p530.x;
                    e78.d(wceVar, phw.g(l7lVar, uq50.j(wsy.a(wceVar).p, wceVar).d()));
                    z8 = false;
                    wceVar.w(false);
                } else {
                    z8 = false;
                    wceVar.F0(1816047324);
                    wceVar.w(false);
                }
                zyu zyuVar4 = zyuVar3;
                v1zVar5 = v1zVar3;
                vlf.u.y(apyVar, null, null, null, riyVar3, null, null, 0, 0, null, wceVar, (i5 & 14) | 24576, 0, 1006);
                gh5Var2 = gh5Var;
                gh5Var2.invoke(y05.a, wceVar, 54);
                if (v1zVar5 == v1zVar4) {
                    wceVar.F0(1816277530);
                    WeakHashMap weakHashMap2 = p530.x;
                    e78.d(wceVar, phw.g(l7lVar, uq50.j(wsy.a(wceVar).o, wceVar).a()));
                    wceVar.w(false);
                } else {
                    wceVar.F0(1816494716);
                    wceVar.w(false);
                }
                wceVar.w(true);
                v1zVar2 = v1zVar5;
                riyVar2 = riyVar3;
                f4 = f9;
                zyuVar2 = zyuVar4;
                f5 = f8;
                yyVar2 = yyVar4;
                z5 = z9;
            } else {
                gh5Var2 = gh5Var;
                wceVar.w0();
                riyVar2 = riyVar;
                f4 = f2;
                f5 = f3;
                yyVar2 = yyVar;
                zyuVar2 = zyuVar;
                v1zVar2 = v1zVar;
                z5 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final gh5 gh5Var3 = gh5Var2;
                f6sVarE.d = new Function2() { // from class: u1z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.C(apyVar, riyVar2, f4, f5, yyVar2, zyuVar2, z5, v1zVar2, gh5Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i7 = 1666480 | i6;
        z3 = z2;
        i4 = i7 | 12582912;
        if ((38347923 & i4) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i4 & 1, z4)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                riy riyVar5 = riy.Size400;
                ia3 ia3Var2 = jy9.o;
                zyu zyuVarL2 = szr.L(wceVar);
                int i10 = i4 & (-458753);
                if (i8 != 0) {
                    z3 = true;
                }
                i5 = i10;
                f6 = 16.0f;
                riyVar3 = riyVar5;
                zyuVar3 = zyuVarL2;
                v1zVar3 = v1z.ScrollBehind;
                yyVar3 = ia3Var2;
                z6 = z3;
                f7 = 16.0f;
            } else {
                riy riyVar6 = riy.Size400;
                ia3 ia3Var3 = jy9.o;
                zyu zyuVarL3 = szr.L(wceVar);
                int i11 = i4 & (-458753);
                if (i8 != 0) {
                    z3 = true;
                }
                i5 = i11;
                f6 = 16.0f;
                riyVar3 = riyVar6;
                zyuVar3 = zyuVarL3;
                v1zVar3 = v1z.ScrollBehind;
                yyVar3 = ia3Var3;
                z6 = z3;
                f7 = 16.0f;
            }
            wceVar.x();
            l7lVar = l7l.b;
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mx8 mx8Var2 = zfx.a;
            boolean z10 = z6;
            o7l o7lVarH1 = ut3.H0(yg8.n(o7lVarD2, py8.d.d(wceVar), bb20.k), f7, 0.0f, 2);
            if (v1zVar3 == v1z.ColumnIsPadded) {
                z7 = true;
            } else {
                z7 = false;
            }
            o7l o7lVarQ2 = yg8.Q(yg8.Q(o7lVarH1, z7, new o1r((byte) 23), wceVar, 0), z10, new x5u(zyuVar3, (byte) 3), wceVar, (i5 >> 15) & SyslogConstants.LOG_ALERT);
            x05 x05VarA2 = v05.a(new j42(f6, true, new b31((byte) 25)), yyVar3, wceVar, 48);
            float f10 = f6;
            yy yyVar5 = yyVar3;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarQ2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            float f11 = f7;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            v1zVar4 = v1z.ScrollBehind;
            if (v1zVar3 == v1zVar4) {
                wceVar.F0(1815850319);
                WeakHashMap weakHashMap3 = p530.x;
                e78.d(wceVar, phw.g(l7lVar, uq50.j(wsy.a(wceVar).p, wceVar).d()));
                z8 = false;
                wceVar.w(false);
            } else {
                z8 = false;
                wceVar.F0(1816047324);
                wceVar.w(false);
            }
            zyu zyuVar5 = zyuVar3;
            v1zVar5 = v1zVar3;
            vlf.u.y(apyVar, null, null, null, riyVar3, null, null, 0, 0, null, wceVar, (i5 & 14) | 24576, 0, 1006);
            gh5Var2 = gh5Var;
            gh5Var2.invoke(y05.a, wceVar, 54);
            if (v1zVar5 == v1zVar4) {
                wceVar.F0(1816277530);
                WeakHashMap weakHashMap4 = p530.x;
                e78.d(wceVar, phw.g(l7lVar, uq50.j(wsy.a(wceVar).o, wceVar).a()));
                wceVar.w(false);
            } else {
                wceVar.F0(1816494716);
                wceVar.w(false);
            }
            wceVar.w(true);
            v1zVar2 = v1zVar5;
            riyVar2 = riyVar3;
            f4 = f11;
            zyuVar2 = zyuVar5;
            f5 = f10;
            yyVar2 = yyVar5;
            z5 = z10;
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
            riyVar2 = riyVar;
            f4 = f2;
            f5 = f3;
            yyVar2 = yyVar;
            zyuVar2 = zyuVar;
            v1zVar2 = v1zVar;
            z5 = z3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final gh5 gh5Var4 = gh5Var2;
            f6sVarE.d = new Function2() { // from class: u1z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.C(apyVar, riyVar2, f4, f5, yyVar2, zyuVar2, z5, v1zVar2, gh5Var4, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public ArrayList D(Member member) {
        Method method;
        tab tabVar;
        member.getClass();
        tab tabVar2 = l;
        Object obj = null;
        if (tabVar2 == null) {
            synchronized (this) {
                tabVar2 = l;
                if (tabVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        tabVar = new tab(cls.getMethod("getParameters", null), zms.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        tabVar = new tab(obj, obj);
                    }
                    l = tabVar;
                    tabVar2 = tabVar;
                }
            }
        }
        Method method2 = (Method) tabVar2.b;
        if (method2 == null || (method = (Method) tabVar2.c) == null) {
            return null;
        }
        Object objInvoke = method2.invoke(member, null);
        objInvoke.getClass();
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            Object objInvoke2 = method.invoke(obj2, null);
            objInvoke2.getClass();
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }

    public void E() {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            hhg hhgVar = hhg.a;
            ConcurrentHashMap concurrentHashMapB = fhg.b();
            ConcurrentHashMap concurrentHashMap = null;
            if (!set.contains(fhg.class)) {
                try {
                    concurrentHashMap = fhg.x;
                } catch (Throwable th) {
                    qp6.a(fhg.class, th);
                }
            }
            hhg.e(concurrentHashMapB, concurrentHashMap);
            fhg.b().clear();
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    @Override // defpackage.x300
    public tfg F(w100 w100Var) {
        vei veiVarB = a.b();
        boolean z2 = w100Var.a;
        hel helVar = w100Var.c;
        boolean z3 = w100Var.d;
        boolean z4 = w100Var.b;
        if (z2) {
            veiVarB.add(y000.a);
        } else {
            veiVarB.add(z000.a);
        }
        zfx.b.getClass();
        float f2 = y29.G;
        ArrayList arrayListL = iz4.l(g100.a, new o100(f2), q100.a);
        arrayListL.add(b100.a);
        boolean z5 = w100Var.g;
        a100 a100Var = a100.a;
        if (z3) {
            arrayListL.add(a100Var);
        } else {
            if (z5) {
                arrayListL.add(a100Var);
            }
            arrayListL.add(u100.a);
        }
        if (helVar instanceof ydl) {
            arrayListL.add(u000.a);
        }
        if (w100Var.e && !z4) {
            arrayListL.add(j000.a);
        }
        veiVarB.addAll(arrayListL);
        veiVarB.add(p100.a);
        if (!z4) {
            veiVarB.add(l100.a);
        }
        r2j.z(veiVarB, !z4, y29.D, y29.E, f2, n000.a);
        boolean z6 = helVar instanceof gel;
        x000 x000Var = x000.a;
        if (z6) {
            veiVarB.addAll(iz4.l(x000Var, f100.a));
        }
        ArrayList arrayListL2 = iz4.l(x000Var, j100.a);
        arrayListL2.add(x000Var);
        veiVarB.addAll(arrayListL2);
        v30 v30Var = w100Var.f;
        if (v30Var != null) {
            veiVarB.add(new i100(v30Var.a));
            veiVarB.add(x000Var);
        }
        if (z3) {
            veiVarB.add(s100.a);
        }
        veiVarB.addAll(iz4.j(c100.a, new i000(0), e100.a));
        veiVarB.add(t100.a);
        if (!z4) {
            veiVarB.addAll(iz4.l(x000Var, v000.a));
        }
        veiVarB.addAll(iz4.l(x000Var, r100.a));
        veiVarB.add(new i000(1));
        veiVarB.addAll(iz4.l(x000Var, n100.a));
        return isg.c0(a.a(veiVarB));
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return Long.valueOf(((pbt) obj).string());
    }

    @Override // defpackage.jj3
    public Rect a(Activity activity) throws Exception {
        ij3 ij3Var = jj3.c0;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e2) {
            if (!(e2 instanceof NoSuchFieldException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException)) {
                throw e2;
            }
            ij3Var.getClass();
            Log.w(ij3.b, e2);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i2 = rect.bottom + dimensionPixelSize;
            if (i2 == point.y) {
                rect.bottom = i2;
            } else {
                int i3 = rect.right + dimensionPixelSize;
                if (i3 == point.x) {
                    rect.right = i3;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (Exception e3) {
                if (!(e3 instanceof ClassNotFoundException) && !(e3 instanceof NoSuchMethodException) && !(e3 instanceof NoSuchFieldException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InvocationTargetException) && !(e3 instanceof InstantiationException)) {
                    throw e3;
                }
                ij3Var.getClass();
                Log.w(ij3.b, e3);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    @Override // defpackage.bfq
    public boolean b(x9l x9lVar, a89 a89Var) {
        x9lVar.getClass();
        return !a89Var.getAnnotations().u0(cfq.a);
    }

    public void c(o7l o7lVar, r7w r7wVar, ufx ufxVar, rk5 rk5Var, int i2) {
        int i3;
        ufx ufxVar2;
        ufx ufxVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(251378505);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(r7wVar == null ? -1 : r7wVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                ufxVar3 = ry8.d;
            } else {
                wceVar.w0();
                ufxVar3 = ufxVar;
            }
            wceVar.x();
            o7lVar.getClass();
            r7wVar.getClass();
            ufxVar3.getClass();
            rj3.a(e78.p(o7lVar, new xun(ufxVar3, r7wVar, (byte) 29)), wceVar, 0);
            ufxVar2 = ufxVar3;
        } else {
            wceVar.w0();
            ufxVar2 = ufxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) this, o7lVar, (Object) r7wVar, (Object) ufxVar2, i2, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0143  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0157  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    public void d(boolean z2, ks ksVar, Function0 function0, o7l o7lVar, Function2 function2, y3e y3eVar, ufx ufxVar, Function1 function1, Function1 function3, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        Function2 function4;
        int i6;
        int i7;
        ufx ufxVar2;
        int i8;
        Function1 function5;
        int i9;
        Function1 function6;
        chg chgVar;
        int i10;
        boolean z3;
        wce wceVar;
        o7l o7lVar3;
        ufx ufxVar3;
        Function1 function7;
        y3e y3eVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        y3e y3eVarK;
        int i11;
        ufx ufxVar4;
        o7l o7lVar5;
        int i12;
        ufx ufxVar5;
        Object objO0;
        Function2 function8;
        int i13;
        int i14;
        ksVar.getClass();
        function0.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1847113886);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.i(z2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(ksVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i15 = i3 & 8;
        if (i15 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    function4 = function2;
                    if (wceVar2.j(function4)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        ufxVar2 = ufxVar;
                        int i16 = wceVar2.h(ufxVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        i7 |= i16;
                    } else {
                        ufxVar2 = ufxVar;
                    }
                    i7 |= i16;
                } else {
                    ufxVar2 = ufxVar;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    if ((12582912 & i2) == 0) {
                        function5 = function1;
                        if (wceVar2.j(function5)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i7 |= i9;
                    }
                    if ((100663296 & i2) == 0) {
                        function6 = function3;
                        if (wceVar2.j(function6)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i7 |= i14;
                    } else {
                        function6 = function3;
                    }
                    if ((805306368 & i2) == 0) {
                        chgVar = this;
                        if (wceVar2.h(chgVar)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i7 |= i13;
                    } else {
                        chgVar = this;
                    }
                    i10 = i7;
                    if ((i10 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar2.t0(i10 & 1, z3)) {
                        wceVar2.y0();
                        if ((i2 & 1) != 0 || wceVar2.R()) {
                            if (i15 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                function4 = d0f.a;
                            }
                            y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                            if ((i3 & 64) != 0) {
                                mx8 mx8Var = zfx.a;
                                ufxVar4 = py8.d;
                                i11 = i10 & (-3670017);
                            } else {
                                i11 = i10;
                                ufxVar4 = ufxVar2;
                            }
                            if (i8 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == qk5.a) {
                                    objO0 = new z9((byte) 14);
                                    wceVar2.R0(objO0);
                                }
                                o7lVar5 = o7lVar4;
                                i12 = i11;
                                ufxVar5 = ufxVar4;
                                function8 = function4;
                                function5 = (Function1) objO0;
                            } else {
                                o7lVar5 = o7lVar4;
                                i12 = i11;
                                ufxVar5 = ufxVar4;
                            }
                            wceVar2.x();
                            int i17 = i12;
                            ufx ufxVar6 = ufxVar5;
                            Function1 function9 = function5;
                            o7l o7lVar6 = o7lVar5;
                            Function2 function10 = function8;
                            chgVar.g(z2, ksVar, function10, o7lVar6, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i17 & 14) | 24576 | (i17 & SyslogConstants.LOG_ALERT) | ((i17 >> 6) & 896) | (i17 & 7168) | ((i17 >> 12) & 458752));
                            wceVar = wceVar2;
                            function4 = function10;
                            o7lVar3 = o7lVar6;
                            y3eVar2 = y3eVarK;
                            ufxVar3 = ufxVar6;
                            function7 = function9;
                        } else {
                            wceVar2.w0();
                            i12 = (i3 & 64) != 0 ? i10 & (-3670017) : i10;
                            o7lVar5 = o7lVar2;
                            ufxVar5 = ufxVar2;
                            y3eVarK = y3eVar;
                        }
                        function8 = function4;
                        wceVar2.x();
                        int i18 = i12;
                        ufx ufxVar7 = ufxVar5;
                        Function1 function11 = function5;
                        o7l o7lVar7 = o7lVar5;
                        Function2 function12 = function8;
                        chgVar.g(z2, ksVar, function12, o7lVar7, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i18 & 14) | 24576 | (i18 & SyslogConstants.LOG_ALERT) | ((i18 >> 6) & 896) | (i18 & 7168) | ((i18 >> 12) & 458752));
                        wceVar = wceVar2;
                        function4 = function12;
                        o7lVar3 = o7lVar7;
                        y3eVar2 = y3eVarK;
                        ufxVar3 = ufxVar7;
                        function7 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        ufxVar3 = ufxVar2;
                        function7 = function5;
                        y3eVar2 = y3eVar;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
                    }
                }
                i7 |= 12582912;
                function5 = function1;
                if ((100663296 & i2) == 0) {
                    function6 = function3;
                    if (wceVar2.j(function6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i7 |= i14;
                } else {
                    function6 = function3;
                }
                if ((805306368 & i2) == 0) {
                    chgVar = this;
                    if (wceVar2.h(chgVar)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i7 |= i13;
                } else {
                    chgVar = this;
                }
                i10 = i7;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i10 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var2 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var3 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    }
                    wceVar2.x();
                    int i19 = i12;
                    ufx ufxVar8 = ufxVar5;
                    Function1 function13 = function5;
                    o7l o7lVar8 = o7lVar5;
                    Function2 function14 = function8;
                    chgVar.g(z2, ksVar, function14, o7lVar8, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i19 & 14) | 24576 | (i19 & SyslogConstants.LOG_ALERT) | ((i19 >> 6) & 896) | (i19 & 7168) | ((i19 >> 12) & 458752));
                    wceVar = wceVar2;
                    function4 = function14;
                    o7lVar3 = o7lVar8;
                    y3eVar2 = y3eVarK;
                    ufxVar3 = ufxVar8;
                    function7 = function13;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    function7 = function5;
                    y3eVar2 = y3eVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
                }
            }
            i4 |= 24576;
            function4 = function2;
            i7 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar2.h(ufxVar2)) {
                    }
                    i7 |= i16;
                } else {
                    ufxVar2 = ufxVar;
                }
                i7 |= i16;
            } else {
                ufxVar2 = ufxVar;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    function5 = function1;
                    if (wceVar2.j(function5)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                if ((100663296 & i2) == 0) {
                    function6 = function3;
                    if (wceVar2.j(function6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i7 |= i14;
                } else {
                    function6 = function3;
                }
                if ((805306368 & i2) == 0) {
                    chgVar = this;
                    if (wceVar2.h(chgVar)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i7 |= i13;
                } else {
                    chgVar = this;
                }
                i10 = i7;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i10 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var4 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var5 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    }
                    wceVar2.x();
                    int i110 = i12;
                    ufx ufxVar9 = ufxVar5;
                    Function1 function15 = function5;
                    o7l o7lVar9 = o7lVar5;
                    Function2 function16 = function8;
                    chgVar.g(z2, ksVar, function16, o7lVar9, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i110 & 14) | 24576 | (i110 & SyslogConstants.LOG_ALERT) | ((i110 >> 6) & 896) | (i110 & 7168) | ((i110 >> 12) & 458752));
                    wceVar = wceVar2;
                    function4 = function16;
                    o7lVar3 = o7lVar9;
                    y3eVar2 = y3eVarK;
                    ufxVar3 = ufxVar9;
                    function7 = function15;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    function7 = function5;
                    y3eVar2 = y3eVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
                }
            }
            i7 |= 12582912;
            function5 = function1;
            if ((100663296 & i2) == 0) {
                function6 = function3;
                if (wceVar2.j(function6)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i7 |= i14;
            } else {
                function6 = function3;
            }
            if ((805306368 & i2) == 0) {
                chgVar = this;
                if (wceVar2.h(chgVar)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i7 |= i13;
            } else {
                chgVar = this;
            }
            i10 = i7;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i10 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var6 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var7 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                }
                wceVar2.x();
                int i111 = i12;
                ufx ufxVar10 = ufxVar5;
                Function1 function17 = function5;
                o7l o7lVar10 = o7lVar5;
                Function2 function18 = function8;
                chgVar.g(z2, ksVar, function18, o7lVar10, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i111 & 14) | 24576 | (i111 & SyslogConstants.LOG_ALERT) | ((i111 >> 6) & 896) | (i111 & 7168) | ((i111 >> 12) & 458752));
                wceVar = wceVar2;
                function4 = function18;
                o7lVar3 = o7lVar10;
                y3eVar2 = y3eVarK;
                ufxVar3 = ufxVar10;
                function7 = function17;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                function7 = function5;
                y3eVar2 = y3eVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                function4 = function2;
                if (wceVar2.j(function4)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar2.h(ufxVar2)) {
                    }
                    i7 |= i16;
                } else {
                    ufxVar2 = ufxVar;
                }
                i7 |= i16;
            } else {
                ufxVar2 = ufxVar;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    function5 = function1;
                    if (wceVar2.j(function5)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                if ((100663296 & i2) == 0) {
                    function6 = function3;
                    if (wceVar2.j(function6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i7 |= i14;
                } else {
                    function6 = function3;
                }
                if ((805306368 & i2) == 0) {
                    chgVar = this;
                    if (wceVar2.h(chgVar)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i7 |= i13;
                } else {
                    chgVar = this;
                }
                i10 = i7;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i10 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var8 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function4 = d0f.a;
                        }
                        y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                        if ((i3 & 64) != 0) {
                            mx8 mx8Var9 = zfx.a;
                            ufxVar4 = py8.d;
                            i11 = i10 & (-3670017);
                        } else {
                            i11 = i10;
                            ufxVar4 = ufxVar2;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new z9((byte) 14);
                                wceVar2.R0(objO0);
                            }
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                            function5 = (Function1) objO0;
                        } else {
                            o7lVar5 = o7lVar4;
                            i12 = i11;
                            ufxVar5 = ufxVar4;
                            function8 = function4;
                        }
                    }
                    wceVar2.x();
                    int i112 = i12;
                    ufx ufxVar11 = ufxVar5;
                    Function1 function19 = function5;
                    o7l o7lVar11 = o7lVar5;
                    Function2 function110 = function8;
                    chgVar.g(z2, ksVar, function110, o7lVar11, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i112 & 14) | 24576 | (i112 & SyslogConstants.LOG_ALERT) | ((i112 >> 6) & 896) | (i112 & 7168) | ((i112 >> 12) & 458752));
                    wceVar = wceVar2;
                    function4 = function110;
                    o7lVar3 = o7lVar11;
                    y3eVar2 = y3eVarK;
                    ufxVar3 = ufxVar11;
                    function7 = function19;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    function7 = function5;
                    y3eVar2 = y3eVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
                }
            }
            i7 |= 12582912;
            function5 = function1;
            if ((100663296 & i2) == 0) {
                function6 = function3;
                if (wceVar2.j(function6)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i7 |= i14;
            } else {
                function6 = function3;
            }
            if ((805306368 & i2) == 0) {
                chgVar = this;
                if (wceVar2.h(chgVar)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i7 |= i13;
            } else {
                chgVar = this;
            }
            i10 = i7;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i10 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var10 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var11 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                }
                wceVar2.x();
                int i113 = i12;
                ufx ufxVar12 = ufxVar5;
                Function1 function111 = function5;
                o7l o7lVar12 = o7lVar5;
                Function2 function112 = function8;
                chgVar.g(z2, ksVar, function112, o7lVar12, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i113 & 14) | 24576 | (i113 & SyslogConstants.LOG_ALERT) | ((i113 >> 6) & 896) | (i113 & 7168) | ((i113 >> 12) & 458752));
                wceVar = wceVar2;
                function4 = function112;
                o7lVar3 = o7lVar12;
                y3eVar2 = y3eVarK;
                ufxVar3 = ufxVar12;
                function7 = function111;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                function7 = function5;
                y3eVar2 = y3eVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
            }
        }
        i4 |= 24576;
        function4 = function2;
        i7 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar2.h(ufxVar2)) {
                }
                i7 |= i16;
            } else {
                ufxVar2 = ufxVar;
            }
            i7 |= i16;
        } else {
            ufxVar2 = ufxVar;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            if ((12582912 & i2) == 0) {
                function5 = function1;
                if (wceVar2.j(function5)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i7 |= i9;
            }
            if ((100663296 & i2) == 0) {
                function6 = function3;
                if (wceVar2.j(function6)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i7 |= i14;
            } else {
                function6 = function3;
            }
            if ((805306368 & i2) == 0) {
                chgVar = this;
                if (wceVar2.h(chgVar)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i7 |= i13;
            } else {
                chgVar = this;
            }
            i10 = i7;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i10 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var12 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function4 = d0f.a;
                    }
                    y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                    if ((i3 & 64) != 0) {
                        mx8 mx8Var13 = zfx.a;
                        ufxVar4 = py8.d;
                        i11 = i10 & (-3670017);
                    } else {
                        i11 = i10;
                        ufxVar4 = ufxVar2;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new z9((byte) 14);
                            wceVar2.R0(objO0);
                        }
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                        function5 = (Function1) objO0;
                    } else {
                        o7lVar5 = o7lVar4;
                        i12 = i11;
                        ufxVar5 = ufxVar4;
                        function8 = function4;
                    }
                }
                wceVar2.x();
                int i114 = i12;
                ufx ufxVar13 = ufxVar5;
                Function1 function113 = function5;
                o7l o7lVar13 = o7lVar5;
                Function2 function114 = function8;
                chgVar.g(z2, ksVar, function114, o7lVar13, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i114 & 14) | 24576 | (i114 & SyslogConstants.LOG_ALERT) | ((i114 >> 6) & 896) | (i114 & 7168) | ((i114 >> 12) & 458752));
                wceVar = wceVar2;
                function4 = function114;
                o7lVar3 = o7lVar13;
                y3eVar2 = y3eVarK;
                ufxVar3 = ufxVar13;
                function7 = function113;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                function7 = function5;
                y3eVar2 = y3eVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
            }
        }
        i7 |= 12582912;
        function5 = function1;
        if ((100663296 & i2) == 0) {
            function6 = function3;
            if (wceVar2.j(function6)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i7 |= i14;
        } else {
            function6 = function3;
        }
        if ((805306368 & i2) == 0) {
            chgVar = this;
            if (wceVar2.h(chgVar)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i7 |= i13;
        } else {
            chgVar = this;
        }
        i10 = i7;
        if ((i10 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i10 & 1, z3)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    function4 = d0f.a;
                }
                y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                if ((i3 & 64) != 0) {
                    mx8 mx8Var14 = zfx.a;
                    ufxVar4 = py8.d;
                    i11 = i10 & (-3670017);
                } else {
                    i11 = i10;
                    ufxVar4 = ufxVar2;
                }
                if (i8 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new z9((byte) 14);
                        wceVar2.R0(objO0);
                    }
                    o7lVar5 = o7lVar4;
                    i12 = i11;
                    ufxVar5 = ufxVar4;
                    function8 = function4;
                    function5 = (Function1) objO0;
                } else {
                    o7lVar5 = o7lVar4;
                    i12 = i11;
                    ufxVar5 = ufxVar4;
                    function8 = function4;
                }
            } else {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    function4 = d0f.a;
                }
                y3eVarK = szr.K(-1694501766, wceVar2, new jq(ksVar, (byte) 3));
                if ((i3 & 64) != 0) {
                    mx8 mx8Var15 = zfx.a;
                    ufxVar4 = py8.d;
                    i11 = i10 & (-3670017);
                } else {
                    i11 = i10;
                    ufxVar4 = ufxVar2;
                }
                if (i8 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new z9((byte) 14);
                        wceVar2.R0(objO0);
                    }
                    o7lVar5 = o7lVar4;
                    i12 = i11;
                    ufxVar5 = ufxVar4;
                    function8 = function4;
                    function5 = (Function1) objO0;
                } else {
                    o7lVar5 = o7lVar4;
                    i12 = i11;
                    ufxVar5 = ufxVar4;
                    function8 = function4;
                }
            }
            wceVar2.x();
            int i115 = i12;
            ufx ufxVar14 = ufxVar5;
            Function1 function115 = function5;
            o7l o7lVar14 = o7lVar5;
            Function2 function116 = function8;
            chgVar.g(z2, ksVar, function116, o7lVar14, szr.K(-1693802499, wceVar2, new fm(ksVar, y3eVarK, ufxVar5, function5, function0, function6, (byte) 1)), wceVar2, (i115 & 14) | 24576 | (i115 & SyslogConstants.LOG_ALERT) | ((i115 >> 6) & 896) | (i115 & 7168) | ((i115 >> 12) & 458752));
            wceVar = wceVar2;
            function4 = function116;
            o7lVar3 = o7lVar14;
            y3eVar2 = y3eVarK;
            ufxVar3 = ufxVar14;
            function7 = function115;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            function7 = function5;
            y3eVar2 = y3eVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tq(this, z2, ksVar, function0, o7lVar3, function4, y3eVar2, ufxVar3, function7, function3, i2, i3);
        }
    }

    @Override // defpackage.tgu
    public mxt e(qi6 qi6Var, String str, String str2, suw suwVar, ub2 ub2Var, List list) {
        qi6Var.getClass();
        suwVar.getClass();
        list.getClass();
        return new mxt(vgu.DROP, new ub2(0, (LinkedHashMap) null, 7), qi6Var.d().a().b());
    }

    public void f(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        chg chgVar;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1801051374);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (wceVar.h(this) ? 32 : 16);
        byte b = 0;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            chgVar = this;
            o7lVar2 = o7lVar;
            chgVar.c(o7lVar2, r7w.Circular, null, wceVar, (i4 & 14) | 48 | ((i4 << 6) & 7168));
        } else {
            chgVar = this;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q7w(chgVar, o7lVar2, i2, b);
        }
    }

    public void g(boolean z2, ks ksVar, Function2 function2, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        pk5 pk5Var;
        int i4;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1190096656);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(ksVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i5 = i3 & 14;
            boolean z3 = i5 == 4;
            int i6 = i3 & SyslogConstants.LOG_ALERT;
            boolean z4 = z3 | (i6 == 32);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (z4 || objO1 == pk5Var2) {
                objO1 = new wq(z2, ksVar, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.m(boolValueOf, ksVar, (Function2) objO1, wceVar);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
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
            if (function2 == null) {
                wceVar.F0(1695084461);
                wceVar.w(false);
                pk5Var = pk5Var2;
                i4 = i5;
            } else {
                wceVar.F0(1695084462);
                pk5Var = pk5Var2;
                i4 = i5;
                j740.g(z2, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1318615700, wceVar, new pk(to6Var, ksVar, function2, (byte) 1)), wceVar, i5 | 200064, 18);
                wceVar.w(false);
            }
            boolean z5 = i6 == 32;
            Object objO2 = wceVar.o0();
            if (z5 || objO2 == pk5Var) {
                b = 0;
                objO2 = new uq(ksVar, b);
                wceVar.R0(objO2);
            } else {
                b = 0;
            }
            byte b3 = 1;
            ipa ipaVarP = bpa.p(1, (Function1) objO2);
            if (i6 == 32) {
                b = 1;
            }
            Object objO3 = wceVar.o0();
            if (b != 0 || objO3 == pk5Var) {
                objO3 = new uq(ksVar, b3);
                wceVar.R0(objO3);
            }
            j740.g(z2, null, ipaVarP, bpa.t(1, (Function1) objO3), null, szr.K(552405970, wceVar, new l9(gh5Var, b3)), wceVar, i4 | 196608, 18);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(this, z2, ksVar, function2, o7lVar, gh5Var, i2);
        }
    }

    @Override // defpackage.tgu
    public String getDescription() {
        return "AlwaysOffSampler";
    }

    @Override // defpackage.nfy
    public String getName() {
        return "FileLoggingPerformanceLoggerNavigator";
    }

    public void h(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        float f3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1885788094);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            e78.b((elj) ut3.M0(new nlj(R.raw.denali_coachmark_green_dot), wceVar).getValue(), e78.w(phw.n(o7lVar, 24.0f)), false, Integer.MAX_VALUE, null, wceVar, 1572864, 0, 4194236);
            f3 = 24.0f;
        } else {
            wceVar.w0();
            f3 = f2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Object) this, (Object) o7lVar, f3, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    /* JADX WARN: Code duplicated, block: B:107:0x0263  */
    /* JADX WARN: Code duplicated, block: B:111:0x026d A[PHI: r17
  0x026d: PHI (r17v13 uhl) = (r17v6 uhl), (r17v15 uhl) binds: [B:110:0x026b, B:108:0x0266] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0270  */
    /* JADX WARN: Code duplicated, block: B:115:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x027d  */
    /* JADX WARN: Code duplicated, block: B:119:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02db  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:143:0x0322  */
    /* JADX WARN: Code duplicated, block: B:145:0x0328  */
    /* JADX WARN: Code duplicated, block: B:151:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0339  */
    /* JADX WARN: Code duplicated, block: B:155:0x034e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0354  */
    /* JADX WARN: Code duplicated, block: B:163:0x0361  */
    /* JADX WARN: Code duplicated, block: B:165:0x0367  */
    /* JADX WARN: Code duplicated, block: B:171:0x0376 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x0378  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:189:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0411  */
    /* JADX WARN: Code duplicated, block: B:193:0x0423  */
    /* JADX WARN: Code duplicated, block: B:195:0x0429  */
    /* JADX WARN: Code duplicated, block: B:202:0x0446 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0448  */
    /* JADX WARN: Code duplicated, block: B:206:0x0460 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x0462  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:212:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:218:0x04f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:223:0x0524  */
    /* JADX WARN: Code duplicated, block: B:225:0x0528  */
    /* JADX WARN: Code duplicated, block: B:228:0x0537  */
    /* JADX WARN: Code duplicated, block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0122  */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0226  */
    /* JADX WARN: Multi-variable type inference failed */
    public void i(Bundle bundle, i60 i60Var, Function1 function1, Function0 function0, o7l o7lVar, g0k g0kVar, uad uadVar, tki tkiVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z2;
        o7l o7lVar2;
        g0k g0kVar2;
        tki tkiVar2;
        wce wceVar;
        f6s f6sVarE;
        o7l o7lVar3;
        el20 el20Var;
        ol20 ol20VarA;
        hw6 defaultViewModelCreationExtras;
        uos uosVar;
        g0k g0kVar3;
        int i7;
        g0k g0kVar4;
        tki tkiVar3;
        o7l o7lVar4;
        zpu zpuVarA;
        ol20 ol20VarA2;
        hw6 defaultViewModelCreationExtras2;
        uhl uhlVarT;
        uhl uhlVarT2;
        int i8;
        Object objO0;
        boolean z3;
        Object obj;
        Function1 function2;
        l8i l8iVar;
        Activity activity;
        Object objO1;
        to6 to6Var;
        Object objO2;
        int i9;
        uhl uhlVar;
        boolean z4;
        Object objO3;
        byte b;
        boolean zJ;
        Object objO4;
        boolean z5;
        boolean z6;
        Object objO5;
        uhl uhlVar2;
        Object obj2;
        int i10;
        boolean zJ2;
        Object objO6;
        boolean z7;
        Object objO7;
        boolean z8;
        Object xefVar;
        tki tkiVar4;
        wce wceVar2;
        boolean zH;
        Object objO8;
        Object obj3;
        boolean zH2;
        Object objO9;
        boolean zH3;
        Object objO10;
        tki tkiVar5;
        wce wceVar3;
        boolean z9;
        Object objO11;
        tki tkiVar6;
        ahb ahbVar;
        boolean zJ3;
        i60 i60Var2 = i60Var;
        uad uadVar2 = uadVar;
        function0.getClass();
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(1422090964);
        int i11 = (wceVar4.j(bundle) ? 4 : 2) | i2 | (wceVar4.j(i60Var2) ? 32 : 16) | (wceVar4.j(function1) ? 256 : 128) | (wceVar4.j(function0) ? 2048 : 1024);
        int i12 = i3 & 16;
        if (i12 == 0) {
            if ((i2 & 24576) == 0) {
                i11 |= wceVar4.h(o7lVar) ? 16384 : 8192;
            }
            int i13 = i11 | AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            if (wceVar4.j(uadVar2)) {
                i4 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i4 = 524288;
            }
            int i14 = i13 | i4;
            if ((i3 & 128) != 0) {
                i5 = 4194304;
            } else {
                if ((16777216 & i2) == 0) {
                    zJ3 = wceVar4.h(tkiVar);
                } else {
                    zJ3 = wceVar4.j(tkiVar);
                }
                if (zJ3) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
            }
            i6 = i14 | i5;
            if ((4793491 & i6) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar4.t0(i6 & 1, z2)) {
                wceVar4.y0();
                if ((i2 & 1) != 0 || wceVar4.R()) {
                    if (i12 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    el20Var = (el20) i60Var2.g;
                    ol20VarA = r7j.a(wceVar4);
                    if (ol20VarA == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    if (ol20VarA instanceof ijf) {
                        defaultViewModelCreationExtras = ((ijf) ol20VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fw6.b;
                    }
                    uosVar = tos.a;
                    g0kVar3 = (g0k) s9j.A(ol20VarA, uosVar.b(g0k.class), null, el20Var, defaultViewModelCreationExtras);
                    i7 = i6 & (-458753);
                    if ((i3 & 128) != 0) {
                        zpuVarA = ((aqu) i60Var2.f).a((iqu) wceVar4.n(n7j.a), bundle);
                        ol20VarA2 = r7j.a(wceVar4);
                        if (ol20VarA2 == null) {
                            k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        if (ol20VarA2 instanceof ijf) {
                            defaultViewModelCreationExtras2 = ((ijf) ol20VarA2).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras2 = fw6.b;
                        }
                        tki tkiVar7 = (tki) s9j.A(ol20VarA2, uosVar.b(tki.class), null, zpuVarA, defaultViewModelCreationExtras2);
                        g0kVar4 = g0kVar3;
                        tkiVar3 = tkiVar7;
                        i7 = i6 & (-29818881);
                    } else {
                        g0kVar4 = g0kVar3;
                        tkiVar3 = tkiVar;
                    }
                    o7lVar4 = o7lVar3;
                } else {
                    wceVar4.w0();
                    int i15 = i6 & (-458753);
                    if ((i3 & 128) != 0) {
                        i15 = i6 & (-29818881);
                    }
                    g0kVar4 = g0kVar;
                    tkiVar3 = tkiVar;
                    i7 = i15;
                    o7lVar4 = o7lVar;
                }
                wceVar4.x();
                v9d v9dVar = uadVar2.c;
                bad badVar = uadVar2.h;
                uhl uhlVarU = hvo.u(v9dVar.a, wceVar4, 0);
                uhl uhlVarU2 = hvo.u(tkiVar3.n, wceVar4, 0);
                uhl uhlVarU3 = hvo.u(oo3.s(tkiVar3.g.k), wceVar4, 0);
                uhlVarT = hvo.t(badVar.h, puq.e, null, null, null, wceVar4, 0, 14);
                uhlVarT2 = hvo.t(badVar.g, "", null, null, null, wceVar4, 48, 14);
                i8 = (i7 & 29360128) ^ 12582912;
                boolean z10 = (i8 <= 8388608 && wceVar4.j(tkiVar3)) || (i7 & 12582912) == 8388608;
                objO0 = wceVar4.o0();
                z3 = z10;
                obj = qk5.a;
                if (z3 || objO0 == obj) {
                    objO0 = new gzh(tkiVar3, (byte) 10);
                    wceVar4.R0(objO0);
                }
                function2 = (Function1) objO0;
                l8iVar = (l8i) wceVar4.n(s5j.a);
                activity = (Activity) wceVar4.n(s3j.a);
                objO1 = wceVar4.o0();
                if (objO1 == obj) {
                    objO1 = isg.y(h.b, wceVar4);
                    wceVar4.R0(objO1);
                }
                to6Var = (to6) objO1;
                objO2 = wceVar4.o0();
                if (objO2 == obj) {
                    ali aliVar = new ali(activity, (byte) 0);
                    jiu jiuVar = (jiu) i60Var2.h;
                    r7s r7sVar = (r7s) i60Var2.c;
                    if (activity instanceof ahb) {
                        ahbVar = (ahb) activity;
                    } else {
                        ahbVar = null;
                    }
                    objO2 = new zgz(activity, aliVar, to6Var, l8iVar, "ListMapViewComposeFragment", null, jiuVar, null, r7sVar, ahbVar, null, null);
                    wceVar4.R0(objO2);
                }
                zgz zgzVar = (zgz) objO2;
                Unit unit = Unit.a;
                i9 = (i7 & 3670016) ^ 1572864;
                if (i9 > 1048576 || !wceVar4.j(uadVar2)) {
                    uhlVar = uhlVarT2;
                    if ((i7 & 1572864) != 1048576) {
                        z4 = false;
                    }
                    objO3 = wceVar4.o0();
                    b = 9;
                    if (z4 || objO3 == obj) {
                        objO3 = new nad(uadVar2, b);
                        wceVar4.R0(objO3);
                    }
                    d0f.i(unit, null, (Function1) objO3, wceVar4, 6);
                    zJ = wceVar4.j(l8iVar) | wceVar4.j(i60Var2);
                    objO4 = wceVar4.o0();
                    if (zJ || objO4 == obj) {
                        objO4 = new tzf(l8iVar, i60Var2, null, HttpConstants.CR);
                        wceVar4.R0(objO4);
                    }
                    isg.k(wceVar4, unit, (Function2) objO4);
                    e1s e1sVar = (e1s) uadVar2.i.d;
                    boolean zJ4 = wceVar4.j(activity) | wceVar4.j(i60Var2) | ((i9 <= 1048576 && wceVar4.j(uadVar2)) || (i7 & 1572864) == 1048576);
                    if ((i7 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = zJ4 | z5;
                    objO5 = wceVar4.o0();
                    if (!z6 || objO5 == obj) {
                        uhlVar2 = uhlVarT;
                        obj2 = l8iVar;
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        Object cliVar = new cli(activity, uadVar2, function1, i60Var2, null);
                        uadVar2 = uadVar2;
                        i60Var2 = i60Var2;
                        wceVar4.R0(cliVar);
                        objO5 = cliVar;
                    } else {
                        uhlVar2 = uhlVarT;
                        obj2 = l8iVar;
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    }
                    v5g.i(e1sVar, (Function2) objO5, wceVar4, 0);
                    nw3 nw3VarI = cn1.i(g0kVar4.e);
                    zJ2 = wceVar4.j(i60Var2) | ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10);
                    objO6 = wceVar4.o0();
                    if (zJ2 || objO6 == obj) {
                        objO6 = new z1c(i60Var2, uadVar2, null, (byte) 27);
                        wceVar4.R0(objO6);
                    }
                    v5g.i(nw3VarI, (Function2) objO6, wceVar4, 0);
                    g1s g1sVar = tkiVar3.p;
                    z7 = ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10) | ((i8 <= 8388608 && wceVar4.j(tkiVar3)) || (i7 & 12582912) == 8388608);
                    objO7 = wceVar4.o0();
                    if (z7 || objO7 == obj) {
                        objO7 = new snc((Object) uadVar2, (Object) tkiVar3, (Continuation) null, (byte) 16);
                        wceVar4.R0(objO7);
                    }
                    v5g.i(g1sVar, (Function2) objO7, wceVar4, 0);
                    o7l o7lVarE = phw.e(o7lVar4, 1.0f);
                    mek mekVar = (mek) uhlVarU.getValue();
                    String str = (String) uhlVar.getValue();
                    z8 = (i8 <= 8388608 && wceVar4.j(tkiVar3)) || (i7 & 12582912) == 8388608;
                    Object objO12 = wceVar4.o0();
                    if (!z8 || objO12 == obj) {
                        wce wceVar5 = wceVar4;
                        tkiVar4 = tkiVar3;
                        xefVar = new xef(1, tkiVar4, tki.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 25);
                        wceVar5.R0(xefVar);
                        wceVar2 = wceVar5;
                    } else {
                        xefVar = objO12;
                        tkiVar4 = tkiVar3;
                        wceVar2 = wceVar4;
                    }
                    dfh dfhVar = (dfh) xefVar;
                    cik cikVar = uadVar2.p;
                    o7l o7lVar5 = o7lVar4;
                    luq luqVar = new luq(new j3h((Object) szr.K(-346428100, wceVar2, new zfc(r49, uhlVarU, uhlVar2, (byte) 24)), (byte) 11), (byte) 0);
                    zH = wceVar2.h(uhlVar2);
                    objO8 = wceVar2.o0();
                    if (zH || objO8 == obj) {
                        objO8 = new rd1(uhlVar2, (byte) 21);
                        wceVar2.R0(objO8);
                    }
                    Function0 function3 = (Function0) objO8;
                    obj3 = obj2;
                    zH2 = ((i9 <= 1048576 && wceVar2.j(uadVar2)) || (i7 & 1572864) == 1048576) | wceVar2.h(function2) | wceVar2.j(obj3);
                    objO9 = wceVar2.o0();
                    if (zH2 || objO9 == obj) {
                        objO9 = new ijd(uadVar2, function2, obj3, (byte) 9);
                        wceVar2.R0(objO9);
                    }
                    Function0 function4 = (Function0) objO9;
                    zH3 = wceVar2.h(function2);
                    objO10 = wceVar2.o0();
                    if (zH3 || objO10 == obj) {
                        objO10 = new fsf(function2, (byte) 10);
                        wceVar2.R0(objO10);
                    }
                    wce wceVar6 = wceVar2;
                    int i16 = i7;
                    g0k g0kVar5 = g0kVar4;
                    gh5 gh5VarK = szr.K(-748889394, wceVar6, new ff(uadVar2, function0, uhlVarU, tkiVar4, zgzVar, i60Var2, uhlVarU2, uhlVarU3, (byte) 4));
                    gh5 gh5VarK2 = szr.K(-1091773203, wceVar6, new bli((Object) tkiVar4, (Object) i60Var, (Object) uadVar, (Object) uhlVarU3, (Object) uhlVarU2, (byte) 0));
                    int i17 = uad.t;
                    tkiVar5 = tkiVar4;
                    aij.a(mekVar, function3, str, uadVar, function4, (Function0) objO10, (Function1) dfhVar, o7lVarE, cikVar, luqVar, null, null, gh5VarK, gh5VarK2, wceVar6, ((i16 >> 6) & 57344) | 32768);
                    wceVar3 = wceVar6;
                    y0k y0kVar = ((eli) uhlVarU2.getValue()).h;
                    z9 = (i8 <= 8388608 && wceVar3.j(tkiVar5)) || (i16 & 12582912) == 8388608;
                    objO11 = wceVar3.o0();
                    if (!z9 || objO11 == obj) {
                        Object sogVar = new sog(0, tkiVar5, tki.class, "clearMapDialog", "clearMapDialog()V", 0, (byte) 23);
                        tkiVar6 = tkiVar5;
                        wceVar3.R0(sogVar);
                        objO11 = sogVar;
                    } else {
                        tkiVar6 = tkiVar5;
                    }
                    c8j.b(y0kVar, (Function0) ((dfh) objO11), wceVar3, 0);
                    tkiVar2 = tkiVar6;
                    o7lVar2 = o7lVar5;
                    g0kVar2 = g0kVar5;
                    wceVar = wceVar3;
                } else {
                    uhlVar = uhlVarT2;
                }
                z4 = true;
                objO3 = wceVar4.o0();
                b = 9;
                if (z4) {
                    objO3 = new nad(uadVar2, b);
                    wceVar4.R0(objO3);
                } else {
                    objO3 = new nad(uadVar2, b);
                    wceVar4.R0(objO3);
                }
                d0f.i(unit, null, (Function1) objO3, wceVar4, 6);
                zJ = wceVar4.j(l8iVar) | wceVar4.j(i60Var2);
                objO4 = wceVar4.o0();
                if (zJ) {
                    objO4 = new tzf(l8iVar, i60Var2, null, HttpConstants.CR);
                    wceVar4.R0(objO4);
                } else {
                    objO4 = new tzf(l8iVar, i60Var2, null, HttpConstants.CR);
                    wceVar4.R0(objO4);
                }
                isg.k(wceVar4, unit, (Function2) objO4);
                e1s e1sVar2 = (e1s) uadVar2.i.d;
                boolean zJ5 = wceVar4.j(activity) | wceVar4.j(i60Var2) | ((i9 <= 1048576 && wceVar4.j(uadVar2)) || (i7 & 1572864) == 1048576);
                if ((i7 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zJ5 | z5;
                objO5 = wceVar4.o0();
                if (z6) {
                    uhlVar2 = uhlVarT;
                    obj2 = l8iVar;
                    i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    Object cliVar2 = new cli(activity, uadVar2, function1, i60Var2, null);
                    uadVar2 = uadVar2;
                    i60Var2 = i60Var2;
                    wceVar4.R0(cliVar2);
                    objO5 = cliVar2;
                } else {
                    uhlVar2 = uhlVarT;
                    obj2 = l8iVar;
                    i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    Object cliVar3 = new cli(activity, uadVar2, function1, i60Var2, null);
                    uadVar2 = uadVar2;
                    i60Var2 = i60Var2;
                    wceVar4.R0(cliVar3);
                    objO5 = cliVar3;
                }
                v5g.i(e1sVar2, (Function2) objO5, wceVar4, 0);
                nw3 nw3VarI2 = cn1.i(g0kVar4.e);
                zJ2 = wceVar4.j(i60Var2) | ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10);
                objO6 = wceVar4.o0();
                if (zJ2) {
                    objO6 = new z1c(i60Var2, uadVar2, null, (byte) 27);
                    wceVar4.R0(objO6);
                } else {
                    objO6 = new z1c(i60Var2, uadVar2, null, (byte) 27);
                    wceVar4.R0(objO6);
                }
                v5g.i(nw3VarI2, (Function2) objO6, wceVar4, 0);
                g1s g1sVar2 = tkiVar3.p;
                z7 = ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10) | ((i8 <= 8388608 && wceVar4.j(tkiVar3)) || (i7 & 12582912) == 8388608);
                objO7 = wceVar4.o0();
                if (z7) {
                    objO7 = new snc((Object) uadVar2, (Object) tkiVar3, (Continuation) null, (byte) 16);
                    wceVar4.R0(objO7);
                } else {
                    objO7 = new snc((Object) uadVar2, (Object) tkiVar3, (Continuation) null, (byte) 16);
                    wceVar4.R0(objO7);
                }
                v5g.i(g1sVar2, (Function2) objO7, wceVar4, 0);
                o7l o7lVarE2 = phw.e(o7lVar4, 1.0f);
                mek mekVar2 = (mek) uhlVarU.getValue();
                String str2 = (String) uhlVar.getValue();
                if (i8 <= 8388608) {
                }
                Object objO13 = wceVar4.o0();
                if (z8) {
                    wce wceVar7 = wceVar4;
                    tkiVar4 = tkiVar3;
                    xefVar = new xef(1, tkiVar4, tki.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 25);
                    wceVar7.R0(xefVar);
                    wceVar2 = wceVar7;
                } else {
                    wce wceVar8 = wceVar4;
                    tkiVar4 = tkiVar3;
                    xefVar = new xef(1, tkiVar4, tki.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 25);
                    wceVar8.R0(xefVar);
                    wceVar2 = wceVar8;
                }
                dfh dfhVar2 = (dfh) xefVar;
                cik cikVar2 = uadVar2.p;
                o7l o7lVar6 = o7lVar4;
                luq luqVar2 = new luq(new j3h((Object) szr.K(-346428100, wceVar2, new zfc(r49, uhlVarU, uhlVar2, (byte) 24)), (byte) 11), (byte) 0);
                zH = wceVar2.h(uhlVar2);
                objO8 = wceVar2.o0();
                if (zH) {
                    objO8 = new rd1(uhlVar2, (byte) 21);
                    wceVar2.R0(objO8);
                } else {
                    objO8 = new rd1(uhlVar2, (byte) 21);
                    wceVar2.R0(objO8);
                }
                Function0 function5 = (Function0) objO8;
                obj3 = obj2;
                zH2 = ((i9 <= 1048576 && wceVar2.j(uadVar2)) || (i7 & 1572864) == 1048576) | wceVar2.h(function2) | wceVar2.j(obj3);
                objO9 = wceVar2.o0();
                if (zH2) {
                    objO9 = new ijd(uadVar2, function2, obj3, (byte) 9);
                    wceVar2.R0(objO9);
                } else {
                    objO9 = new ijd(uadVar2, function2, obj3, (byte) 9);
                    wceVar2.R0(objO9);
                }
                Function0 function6 = (Function0) objO9;
                zH3 = wceVar2.h(function2);
                objO10 = wceVar2.o0();
                if (zH3) {
                    objO10 = new fsf(function2, (byte) 10);
                    wceVar2.R0(objO10);
                } else {
                    objO10 = new fsf(function2, (byte) 10);
                    wceVar2.R0(objO10);
                }
                wce wceVar9 = wceVar2;
                int i18 = i7;
                g0k g0kVar6 = g0kVar4;
                gh5 gh5VarK3 = szr.K(-748889394, wceVar9, new ff(uadVar2, function0, uhlVarU, tkiVar4, zgzVar, i60Var2, uhlVarU2, uhlVarU3, (byte) 4));
                gh5 gh5VarK4 = szr.K(-1091773203, wceVar9, new bli((Object) tkiVar4, (Object) i60Var, (Object) uadVar, (Object) uhlVarU3, (Object) uhlVarU2, (byte) 0));
                int i19 = uad.t;
                tkiVar5 = tkiVar4;
                aij.a(mekVar2, function5, str2, uadVar, function6, (Function0) objO10, (Function1) dfhVar2, o7lVarE2, cikVar2, luqVar2, null, null, gh5VarK3, gh5VarK4, wceVar9, ((i18 >> 6) & 57344) | 32768);
                wceVar3 = wceVar9;
                y0k y0kVar2 = ((eli) uhlVarU2.getValue()).h;
                if (i8 <= 8388608) {
                }
                objO11 = wceVar3.o0();
                if (z9) {
                    Object sogVar2 = new sog(0, tkiVar5, tki.class, "clearMapDialog", "clearMapDialog()V", 0, (byte) 23);
                    tkiVar6 = tkiVar5;
                    wceVar3.R0(sogVar2);
                    objO11 = sogVar2;
                } else {
                    Object sogVar3 = new sog(0, tkiVar5, tki.class, "clearMapDialog", "clearMapDialog()V", 0, (byte) 23);
                    tkiVar6 = tkiVar5;
                    wceVar3.R0(sogVar3);
                    objO11 = sogVar3;
                }
                c8j.b(y0kVar2, (Function0) ((dfh) objO11), wceVar3, 0);
                tkiVar2 = tkiVar6;
                o7lVar2 = o7lVar6;
                g0kVar2 = g0kVar6;
                wceVar = wceVar3;
            } else {
                wceVar4.w0();
                o7lVar2 = o7lVar;
                g0kVar2 = g0kVar;
                tkiVar2 = tkiVar;
                wceVar = wceVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(this, bundle, i60Var, function1, function0, o7lVar2, g0kVar2, uadVar, tkiVar2, i2, i3);
            }
        }
        i11 |= 24576;
        int i110 = i11 | AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (wceVar4.j(uadVar2)) {
            i4 = ByteChannelKt.CHANNEL_MAX_SIZE;
        } else {
            i4 = 524288;
        }
        int i111 = i110 | i4;
        if ((i3 & 128) != 0) {
            i5 = 4194304;
        } else {
            if ((16777216 & i2) == 0) {
                zJ3 = wceVar4.h(tkiVar);
            } else {
                zJ3 = wceVar4.j(tkiVar);
            }
            if (zJ3) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
        }
        i6 = i111 | i5;
        if ((4793491 & i6) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar4.t0(i6 & 1, z2)) {
            wceVar4.y0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                el20Var = (el20) i60Var2.g;
                ol20VarA = r7j.a(wceVar4);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                if (ol20VarA instanceof ijf) {
                    defaultViewModelCreationExtras = ((ijf) ol20VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fw6.b;
                }
                uosVar = tos.a;
                g0kVar3 = (g0k) s9j.A(ol20VarA, uosVar.b(g0k.class), null, el20Var, defaultViewModelCreationExtras);
                i7 = i6 & (-458753);
                if ((i3 & 128) != 0) {
                    zpuVarA = ((aqu) i60Var2.f).a((iqu) wceVar4.n(n7j.a), bundle);
                    ol20VarA2 = r7j.a(wceVar4);
                    if (ol20VarA2 == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    if (ol20VarA2 instanceof ijf) {
                        defaultViewModelCreationExtras2 = ((ijf) ol20VarA2).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras2 = fw6.b;
                    }
                    tki tkiVar8 = (tki) s9j.A(ol20VarA2, uosVar.b(tki.class), null, zpuVarA, defaultViewModelCreationExtras2);
                    g0kVar4 = g0kVar3;
                    tkiVar3 = tkiVar8;
                    i7 = i6 & (-29818881);
                } else {
                    g0kVar4 = g0kVar3;
                    tkiVar3 = tkiVar;
                }
                o7lVar4 = o7lVar3;
            } else {
                if (i12 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                el20Var = (el20) i60Var2.g;
                ol20VarA = r7j.a(wceVar4);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                if (ol20VarA instanceof ijf) {
                    defaultViewModelCreationExtras = ((ijf) ol20VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fw6.b;
                }
                uosVar = tos.a;
                g0kVar3 = (g0k) s9j.A(ol20VarA, uosVar.b(g0k.class), null, el20Var, defaultViewModelCreationExtras);
                i7 = i6 & (-458753);
                if ((i3 & 128) != 0) {
                    zpuVarA = ((aqu) i60Var2.f).a((iqu) wceVar4.n(n7j.a), bundle);
                    ol20VarA2 = r7j.a(wceVar4);
                    if (ol20VarA2 == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    if (ol20VarA2 instanceof ijf) {
                        defaultViewModelCreationExtras2 = ((ijf) ol20VarA2).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras2 = fw6.b;
                    }
                    tki tkiVar9 = (tki) s9j.A(ol20VarA2, uosVar.b(tki.class), null, zpuVarA, defaultViewModelCreationExtras2);
                    g0kVar4 = g0kVar3;
                    tkiVar3 = tkiVar9;
                    i7 = i6 & (-29818881);
                } else {
                    g0kVar4 = g0kVar3;
                    tkiVar3 = tkiVar;
                }
                o7lVar4 = o7lVar3;
            }
            wceVar4.x();
            v9d v9dVar2 = uadVar2.c;
            bad badVar2 = uadVar2.h;
            uhl uhlVarU4 = hvo.u(v9dVar2.a, wceVar4, 0);
            uhl uhlVarU5 = hvo.u(tkiVar3.n, wceVar4, 0);
            uhl uhlVarU6 = hvo.u(oo3.s(tkiVar3.g.k), wceVar4, 0);
            uhlVarT = hvo.t(badVar2.h, puq.e, null, null, null, wceVar4, 0, 14);
            uhlVarT2 = hvo.t(badVar2.g, "", null, null, null, wceVar4, 48, 14);
            i8 = (i7 & 29360128) ^ 12582912;
            if (i8 <= 8388608) {
            }
            objO0 = wceVar4.o0();
            z3 = z10;
            obj = qk5.a;
            if (z3) {
                objO0 = new gzh(tkiVar3, (byte) 10);
                wceVar4.R0(objO0);
            } else {
                objO0 = new gzh(tkiVar3, (byte) 10);
                wceVar4.R0(objO0);
            }
            function2 = (Function1) objO0;
            l8iVar = (l8i) wceVar4.n(s5j.a);
            activity = (Activity) wceVar4.n(s3j.a);
            objO1 = wceVar4.o0();
            if (objO1 == obj) {
                objO1 = isg.y(h.b, wceVar4);
                wceVar4.R0(objO1);
            }
            to6Var = (to6) objO1;
            objO2 = wceVar4.o0();
            if (objO2 == obj) {
                ali aliVar2 = new ali(activity, (byte) 0);
                jiu jiuVar2 = (jiu) i60Var2.h;
                r7s r7sVar2 = (r7s) i60Var2.c;
                if (activity instanceof ahb) {
                    ahbVar = (ahb) activity;
                } else {
                    ahbVar = null;
                }
                objO2 = new zgz(activity, aliVar2, to6Var, l8iVar, "ListMapViewComposeFragment", null, jiuVar2, null, r7sVar2, ahbVar, null, null);
                wceVar4.R0(objO2);
            }
            zgz zgzVar2 = (zgz) objO2;
            Unit unit2 = Unit.a;
            i9 = (i7 & 3670016) ^ 1572864;
            if (i9 > 1048576) {
                uhlVar = uhlVarT2;
                if ((i7 & 1572864) != 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                uhlVar = uhlVarT2;
                if ((i7 & 1572864) != 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            objO3 = wceVar4.o0();
            b = 9;
            if (z4) {
                objO3 = new nad(uadVar2, b);
                wceVar4.R0(objO3);
            } else {
                objO3 = new nad(uadVar2, b);
                wceVar4.R0(objO3);
            }
            d0f.i(unit2, null, (Function1) objO3, wceVar4, 6);
            zJ = wceVar4.j(l8iVar) | wceVar4.j(i60Var2);
            objO4 = wceVar4.o0();
            if (zJ) {
                objO4 = new tzf(l8iVar, i60Var2, null, HttpConstants.CR);
                wceVar4.R0(objO4);
            } else {
                objO4 = new tzf(l8iVar, i60Var2, null, HttpConstants.CR);
                wceVar4.R0(objO4);
            }
            isg.k(wceVar4, unit2, (Function2) objO4);
            e1s e1sVar3 = (e1s) uadVar2.i.d;
            boolean zJ6 = wceVar4.j(activity) | wceVar4.j(i60Var2) | ((i9 <= 1048576 && wceVar4.j(uadVar2)) || (i7 & 1572864) == 1048576);
            if ((i7 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zJ6 | z5;
            objO5 = wceVar4.o0();
            if (z6) {
                uhlVar2 = uhlVarT;
                obj2 = l8iVar;
                i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                Object cliVar4 = new cli(activity, uadVar2, function1, i60Var2, null);
                uadVar2 = uadVar2;
                i60Var2 = i60Var2;
                wceVar4.R0(cliVar4);
                objO5 = cliVar4;
            } else {
                uhlVar2 = uhlVarT;
                obj2 = l8iVar;
                i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                Object cliVar5 = new cli(activity, uadVar2, function1, i60Var2, null);
                uadVar2 = uadVar2;
                i60Var2 = i60Var2;
                wceVar4.R0(cliVar5);
                objO5 = cliVar5;
            }
            v5g.i(e1sVar3, (Function2) objO5, wceVar4, 0);
            nw3 nw3VarI3 = cn1.i(g0kVar4.e);
            zJ2 = wceVar4.j(i60Var2) | ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10);
            objO6 = wceVar4.o0();
            if (zJ2) {
                objO6 = new z1c(i60Var2, uadVar2, null, (byte) 27);
                wceVar4.R0(objO6);
            } else {
                objO6 = new z1c(i60Var2, uadVar2, null, (byte) 27);
                wceVar4.R0(objO6);
            }
            v5g.i(nw3VarI3, (Function2) objO6, wceVar4, 0);
            g1s g1sVar3 = tkiVar3.p;
            z7 = ((i9 <= i10 && wceVar4.j(uadVar2)) || (i7 & 1572864) == i10) | ((i8 <= 8388608 && wceVar4.j(tkiVar3)) || (i7 & 12582912) == 8388608);
            objO7 = wceVar4.o0();
            if (z7) {
                objO7 = new snc((Object) uadVar2, (Object) tkiVar3, (Continuation) null, (byte) 16);
                wceVar4.R0(objO7);
            } else {
                objO7 = new snc((Object) uadVar2, (Object) tkiVar3, (Continuation) null, (byte) 16);
                wceVar4.R0(objO7);
            }
            v5g.i(g1sVar3, (Function2) objO7, wceVar4, 0);
            o7l o7lVarE3 = phw.e(o7lVar4, 1.0f);
            mek mekVar3 = (mek) uhlVarU4.getValue();
            String str3 = (String) uhlVar.getValue();
            if (i8 <= 8388608) {
            }
            Object objO14 = wceVar4.o0();
            if (z8) {
                wce wceVar10 = wceVar4;
                tkiVar4 = tkiVar3;
                xefVar = new xef(1, tkiVar4, tki.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 25);
                wceVar10.R0(xefVar);
                wceVar2 = wceVar10;
            } else {
                wce wceVar11 = wceVar4;
                tkiVar4 = tkiVar3;
                xefVar = new xef(1, tkiVar4, tki.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 25);
                wceVar11.R0(xefVar);
                wceVar2 = wceVar11;
            }
            dfh dfhVar3 = (dfh) xefVar;
            cik cikVar3 = uadVar2.p;
            o7l o7lVar7 = o7lVar4;
            luq luqVar3 = new luq(new j3h((Object) szr.K(-346428100, wceVar2, new zfc(r49, uhlVarU4, uhlVar2, (byte) 24)), (byte) 11), (byte) 0);
            zH = wceVar2.h(uhlVar2);
            objO8 = wceVar2.o0();
            if (zH) {
                objO8 = new rd1(uhlVar2, (byte) 21);
                wceVar2.R0(objO8);
            } else {
                objO8 = new rd1(uhlVar2, (byte) 21);
                wceVar2.R0(objO8);
            }
            Function0 function7 = (Function0) objO8;
            obj3 = obj2;
            zH2 = ((i9 <= 1048576 && wceVar2.j(uadVar2)) || (i7 & 1572864) == 1048576) | wceVar2.h(function2) | wceVar2.j(obj3);
            objO9 = wceVar2.o0();
            if (zH2) {
                objO9 = new ijd(uadVar2, function2, obj3, (byte) 9);
                wceVar2.R0(objO9);
            } else {
                objO9 = new ijd(uadVar2, function2, obj3, (byte) 9);
                wceVar2.R0(objO9);
            }
            Function0 function8 = (Function0) objO9;
            zH3 = wceVar2.h(function2);
            objO10 = wceVar2.o0();
            if (zH3) {
                objO10 = new fsf(function2, (byte) 10);
                wceVar2.R0(objO10);
            } else {
                objO10 = new fsf(function2, (byte) 10);
                wceVar2.R0(objO10);
            }
            wce wceVar12 = wceVar2;
            int i112 = i7;
            g0k g0kVar7 = g0kVar4;
            gh5 gh5VarK5 = szr.K(-748889394, wceVar12, new ff(uadVar2, function0, uhlVarU4, tkiVar4, zgzVar2, i60Var2, uhlVarU5, uhlVarU6, (byte) 4));
            gh5 gh5VarK6 = szr.K(-1091773203, wceVar12, new bli((Object) tkiVar4, (Object) i60Var, (Object) uadVar, (Object) uhlVarU6, (Object) uhlVarU5, (byte) 0));
            int i113 = uad.t;
            tkiVar5 = tkiVar4;
            aij.a(mekVar3, function7, str3, uadVar, function8, (Function0) objO10, (Function1) dfhVar3, o7lVarE3, cikVar3, luqVar3, null, null, gh5VarK5, gh5VarK6, wceVar12, ((i112 >> 6) & 57344) | 32768);
            wceVar3 = wceVar12;
            y0k y0kVar3 = ((eli) uhlVarU5.getValue()).h;
            if (i8 <= 8388608) {
            }
            objO11 = wceVar3.o0();
            if (z9) {
                Object sogVar4 = new sog(0, tkiVar5, tki.class, "clearMapDialog", "clearMapDialog()V", 0, (byte) 23);
                tkiVar6 = tkiVar5;
                wceVar3.R0(sogVar4);
                objO11 = sogVar4;
            } else {
                Object sogVar5 = new sog(0, tkiVar5, tki.class, "clearMapDialog", "clearMapDialog()V", 0, (byte) 23);
                tkiVar6 = tkiVar5;
                wceVar3.R0(sogVar5);
                objO11 = sogVar5;
            }
            c8j.b(y0kVar3, (Function0) ((dfh) objO11), wceVar3, 0);
            tkiVar2 = tkiVar6;
            o7lVar2 = o7lVar7;
            g0kVar2 = g0kVar7;
            wceVar = wceVar3;
        } else {
            wceVar4.w0();
            o7lVar2 = o7lVar;
            g0kVar2 = g0kVar;
            tkiVar2 = tkiVar;
            wceVar = wceVar4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uc9(this, bundle, i60Var, function1, function0, o7lVar2, g0kVar2, uadVar, tkiVar2, i2, i3);
        }
    }

    public void j(bws bwsVar, Function1 function1, rk5 rk5Var, int i2) {
        Function1 function2 = function1;
        bwsVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(807074069);
        int i3 = i2 | (wceVar.h(bwsVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ArrayList<aws> arrayList = bwsVar.b;
            mx8 mx8Var = zfx.a;
            long j2 = ry8.d.a(wceVar, 0).a;
            owt owtVarB = pwt.b(12.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.F0(yg8.n(l7lVar, j2, owtVarB), 24.0f), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            vlf.u.J(bwsVar.a, null, new uhy(3), null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1002);
            zfx.b.getClass();
            o7l o7lVarE2 = jwo.e(l7lVar, y29.G, wceVar, l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
            wceVar.F0(2139976889);
            for (aws awsVar : arrayList) {
                p.n(awsVar, wceVar, 48);
                if (Intrinsics.f(awsVar, CollectionsKt.d0(arrayList))) {
                    wceVar.F0(648519681);
                    wceVar.w(false);
                } else {
                    wceVar.F0(648438957);
                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            wceVar.w(true);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            jy9 jy9Var = jy9.r;
            o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
            cpy cpyVar = bwsVar.c.a;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                function2 = function1;
                objO0 = new o0o(function2, bwsVar, (byte) 0);
                wceVar.R0(objO0);
            } else {
                function2 = function1;
            }
            jy9Var.E(cpyVar, cpyVar, (Function0) objO0, o7lVarE3, null, false, false, null, null, 0, 0, wceVar, 3072, 4080);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) this, (Object) bwsVar, (Object) function2, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x0107  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public void k(final boolean z2, final ks ksVar, final Object obj, final Function0 function0, o7l o7lVar, Function2 function2, ipa ipaVar, w1b w1bVar, y3e y3eVar, ufx ufxVar, Function1 function1, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z3;
        wce wceVar;
        final ipa ipaVar2;
        final w1b w1bVar2;
        final y3e y3eVar2;
        final ufx ufxVar2;
        final Function1 function3;
        o7l o7lVar3;
        final Function2 function4;
        f6s f6sVarE;
        o7l o7lVar4;
        Function2 function5;
        y3e y3eVarK;
        Object objO0;
        Function2 function6;
        w1b w1bVar3;
        ipa ipaVar3;
        int i11;
        o7l o7lVar5;
        Function1 function7;
        ufx ufxVar3;
        y3e y3eVar3;
        ksVar.getClass();
        obj.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(613592885);
        int i12 = (wceVar2.i(z2) ? 4 : 2) | i2 | (wceVar2.h(ksVar) ? 32 : 16) | (wceVar2.h(obj) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        int i13 = i3 & 16;
        if (i13 == 0) {
            if ((i2 & 24576) == 0) {
                o7lVar2 = o7lVar;
                i12 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar2.j(function2)) {
                        i5 = 131072;
                    } else {
                        i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i12 |= i5;
                }
                i6 = 14155776 | i12;
                i7 = i3 & 256;
                if (i7 != 0) {
                    if ((100663296 & i2) == 0) {
                        if (wceVar2.j(y3eVar)) {
                            i8 = 67108864;
                        } else {
                            i8 = 33554432;
                        }
                        i6 |= i8;
                    }
                    i9 = i6 | 268435456;
                    i10 = 54 | (wceVar2.h(this) ? 256 : 128);
                    if ((i9 & 306783379) == 306783378 || (i10 & 147) != 146) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar2.t0(i9 & 1, z3)) {
                        wceVar2.y0();
                        if ((i2 & 1) != 0 || wceVar2.R()) {
                            if (i13 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                function5 = d0f.c;
                            } else {
                                function5 = function2;
                            }
                            ipa ipaVarF = bpa.f(null, 3);
                            w1b w1bVarG = bpa.g(null, 3);
                            if (i7 != 0) {
                                y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                            } else {
                                y3eVarK = y3eVar;
                            }
                            mx8 mx8Var = zfx.a;
                            py8 py8Var = py8.d;
                            int i14 = i9 & (-1879048193);
                            objO0 = wceVar2.o0();
                            o7l o7lVar6 = o7lVar4;
                            if (objO0 == qk5.a) {
                                objO0 = new z9(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function6 = function5;
                            w1bVar3 = w1bVarG;
                            ipaVar3 = ipaVarF;
                            i11 = i14;
                            o7lVar5 = o7lVar6;
                            function7 = (Function1) objO0;
                            ufxVar3 = py8Var;
                            y3eVar3 = y3eVarK;
                        } else {
                            wceVar2.w0();
                            function6 = function2;
                            ipaVar3 = ipaVar;
                            w1bVar3 = w1bVar;
                            y3eVar3 = y3eVar;
                            i11 = i9 & (-1879048193);
                            o7lVar5 = o7lVar2;
                            ufxVar3 = ufxVar;
                            function7 = function1;
                        }
                        wceVar2.x();
                        ipa ipaVar4 = ipaVar3;
                        w1b w1bVar4 = w1bVar3;
                        y3eVar2 = y3eVar3;
                        ufx ufxVar4 = ufxVar3;
                        Function1 function8 = function7;
                        gh5 gh5VarK = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                        int i15 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar5;
                        Function2 function9 = function6;
                        g(z2, ksVar, function9, o7lVar3, gh5VarK, wceVar, i15);
                        w1bVar2 = w1bVar4;
                        ipaVar2 = ipaVar4;
                        function4 = function9;
                        ufxVar2 = ufxVar4;
                        function3 = function8;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        ipaVar2 = ipaVar;
                        w1bVar2 = w1bVar;
                        y3eVar2 = y3eVar;
                        ufxVar2 = ufxVar;
                        function3 = function1;
                        o7lVar3 = o7lVar2;
                        function4 = function2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        final o7l o7lVar7 = o7lVar3;
                        f6sVarE.d = new Function2() { // from class: sq
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                this.b.k(z2, ksVar, obj, function0, o7lVar7, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 = 114819072 | i12;
                i9 = i6 | 268435456;
                i10 = 54 | (wceVar2.h(this) ? 256 : 128);
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF2 = bpa.f(null, 3);
                        w1b w1bVarG2 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var2 = zfx.a;
                        py8 py8Var2 = py8.d;
                        int i16 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar8 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG2;
                        ipaVar3 = ipaVarF2;
                        i11 = i16;
                        o7lVar5 = o7lVar8;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var2;
                        y3eVar3 = y3eVarK;
                    } else {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF3 = bpa.f(null, 3);
                        w1b w1bVarG3 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var3 = zfx.a;
                        py8 py8Var3 = py8.d;
                        int i17 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar9 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG3;
                        ipaVar3 = ipaVarF3;
                        i11 = i17;
                        o7lVar5 = o7lVar9;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var3;
                        y3eVar3 = y3eVarK;
                    }
                    wceVar2.x();
                    ipa ipaVar5 = ipaVar3;
                    w1b w1bVar5 = w1bVar3;
                    y3eVar2 = y3eVar3;
                    ufx ufxVar5 = ufxVar3;
                    Function1 function10 = function7;
                    gh5 gh5VarK2 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                    int i18 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    Function2 function11 = function6;
                    g(z2, ksVar, function11, o7lVar3, gh5VarK2, wceVar, i18);
                    w1bVar2 = w1bVar5;
                    ipaVar2 = ipaVar5;
                    function4 = function11;
                    ufxVar2 = ufxVar5;
                    function3 = function10;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    ipaVar2 = ipaVar;
                    w1bVar2 = w1bVar;
                    y3eVar2 = y3eVar;
                    ufxVar2 = ufxVar;
                    function3 = function1;
                    o7lVar3 = o7lVar2;
                    function4 = function2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final o7l o7lVar10 = o7lVar3;
                    f6sVarE.d = new Function2() { // from class: sq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            this.b.k(z2, ksVar, obj, function0, o7lVar10, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i12 |= 196608;
            i6 = 14155776 | i12;
            i7 = i3 & 256;
            if (i7 != 0) {
                if ((100663296 & i2) == 0) {
                    if (wceVar2.j(y3eVar)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i6 |= i8;
                }
                i9 = i6 | 268435456;
                i10 = 54 | (wceVar2.h(this) ? 256 : 128);
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF4 = bpa.f(null, 3);
                        w1b w1bVarG4 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var4 = zfx.a;
                        py8 py8Var4 = py8.d;
                        int i19 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar11 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG4;
                        ipaVar3 = ipaVarF4;
                        i11 = i19;
                        o7lVar5 = o7lVar11;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var4;
                        y3eVar3 = y3eVarK;
                    } else {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF5 = bpa.f(null, 3);
                        w1b w1bVarG5 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var5 = zfx.a;
                        py8 py8Var5 = py8.d;
                        int i110 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar12 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG5;
                        ipaVar3 = ipaVarF5;
                        i11 = i110;
                        o7lVar5 = o7lVar12;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var5;
                        y3eVar3 = y3eVarK;
                    }
                    wceVar2.x();
                    ipa ipaVar6 = ipaVar3;
                    w1b w1bVar6 = w1bVar3;
                    y3eVar2 = y3eVar3;
                    ufx ufxVar6 = ufxVar3;
                    Function1 function12 = function7;
                    gh5 gh5VarK3 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                    int i111 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    Function2 function13 = function6;
                    g(z2, ksVar, function13, o7lVar3, gh5VarK3, wceVar, i111);
                    w1bVar2 = w1bVar6;
                    ipaVar2 = ipaVar6;
                    function4 = function13;
                    ufxVar2 = ufxVar6;
                    function3 = function12;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    ipaVar2 = ipaVar;
                    w1bVar2 = w1bVar;
                    y3eVar2 = y3eVar;
                    ufxVar2 = ufxVar;
                    function3 = function1;
                    o7lVar3 = o7lVar2;
                    function4 = function2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final o7l o7lVar13 = o7lVar3;
                    f6sVarE.d = new Function2() { // from class: sq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            this.b.k(z2, ksVar, obj, function0, o7lVar13, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 = 114819072 | i12;
            i9 = i6 | 268435456;
            i10 = 54 | (wceVar2.h(this) ? 256 : 128);
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF6 = bpa.f(null, 3);
                    w1b w1bVarG6 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var6 = zfx.a;
                    py8 py8Var6 = py8.d;
                    int i112 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar14 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG6;
                    ipaVar3 = ipaVarF6;
                    i11 = i112;
                    o7lVar5 = o7lVar14;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var6;
                    y3eVar3 = y3eVarK;
                } else {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF7 = bpa.f(null, 3);
                    w1b w1bVarG7 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var7 = zfx.a;
                    py8 py8Var7 = py8.d;
                    int i113 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar15 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG7;
                    ipaVar3 = ipaVarF7;
                    i11 = i113;
                    o7lVar5 = o7lVar15;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var7;
                    y3eVar3 = y3eVarK;
                }
                wceVar2.x();
                ipa ipaVar7 = ipaVar3;
                w1b w1bVar7 = w1bVar3;
                y3eVar2 = y3eVar3;
                ufx ufxVar7 = ufxVar3;
                Function1 function14 = function7;
                gh5 gh5VarK4 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                int i114 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                Function2 function15 = function6;
                g(z2, ksVar, function15, o7lVar3, gh5VarK4, wceVar, i114);
                w1bVar2 = w1bVar7;
                ipaVar2 = ipaVar7;
                function4 = function15;
                ufxVar2 = ufxVar7;
                function3 = function14;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                ipaVar2 = ipaVar;
                w1bVar2 = w1bVar;
                y3eVar2 = y3eVar;
                ufxVar2 = ufxVar;
                function3 = function1;
                o7lVar3 = o7lVar2;
                function4 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final o7l o7lVar16 = o7lVar3;
                f6sVarE.d = new Function2() { // from class: sq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.k(z2, ksVar, obj, function0, o7lVar16, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i12 |= 24576;
        o7lVar2 = o7lVar;
        i4 = i3 & 32;
        if (i4 != 0) {
            if ((196608 & i2) == 0) {
                if (wceVar2.j(function2)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i12 |= i5;
            }
            i6 = 14155776 | i12;
            i7 = i3 & 256;
            if (i7 != 0) {
                if ((100663296 & i2) == 0) {
                    if (wceVar2.j(y3eVar)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i6 |= i8;
                }
                i9 = i6 | 268435456;
                i10 = 54 | (wceVar2.h(this) ? 256 : 128);
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF8 = bpa.f(null, 3);
                        w1b w1bVarG8 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var8 = zfx.a;
                        py8 py8Var8 = py8.d;
                        int i115 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar17 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG8;
                        ipaVar3 = ipaVarF8;
                        i11 = i115;
                        o7lVar5 = o7lVar17;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var8;
                        y3eVar3 = y3eVarK;
                    } else {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            function5 = d0f.c;
                        } else {
                            function5 = function2;
                        }
                        ipa ipaVarF9 = bpa.f(null, 3);
                        w1b w1bVarG9 = bpa.g(null, 3);
                        if (i7 != 0) {
                            y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                        } else {
                            y3eVarK = y3eVar;
                        }
                        mx8 mx8Var9 = zfx.a;
                        py8 py8Var9 = py8.d;
                        int i116 = i9 & (-1879048193);
                        objO0 = wceVar2.o0();
                        o7l o7lVar18 = o7lVar4;
                        if (objO0 == qk5.a) {
                            objO0 = new z9(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function6 = function5;
                        w1bVar3 = w1bVarG9;
                        ipaVar3 = ipaVarF9;
                        i11 = i116;
                        o7lVar5 = o7lVar18;
                        function7 = (Function1) objO0;
                        ufxVar3 = py8Var9;
                        y3eVar3 = y3eVarK;
                    }
                    wceVar2.x();
                    ipa ipaVar8 = ipaVar3;
                    w1b w1bVar8 = w1bVar3;
                    y3eVar2 = y3eVar3;
                    ufx ufxVar8 = ufxVar3;
                    Function1 function16 = function7;
                    gh5 gh5VarK5 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                    int i117 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar5;
                    Function2 function17 = function6;
                    g(z2, ksVar, function17, o7lVar3, gh5VarK5, wceVar, i117);
                    w1bVar2 = w1bVar8;
                    ipaVar2 = ipaVar8;
                    function4 = function17;
                    ufxVar2 = ufxVar8;
                    function3 = function16;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    ipaVar2 = ipaVar;
                    w1bVar2 = w1bVar;
                    y3eVar2 = y3eVar;
                    ufxVar2 = ufxVar;
                    function3 = function1;
                    o7lVar3 = o7lVar2;
                    function4 = function2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final o7l o7lVar19 = o7lVar3;
                    f6sVarE.d = new Function2() { // from class: sq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            this.b.k(z2, ksVar, obj, function0, o7lVar19, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 = 114819072 | i12;
            i9 = i6 | 268435456;
            i10 = 54 | (wceVar2.h(this) ? 256 : 128);
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF10 = bpa.f(null, 3);
                    w1b w1bVarG10 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var10 = zfx.a;
                    py8 py8Var10 = py8.d;
                    int i118 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar110 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG10;
                    ipaVar3 = ipaVarF10;
                    i11 = i118;
                    o7lVar5 = o7lVar110;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var10;
                    y3eVar3 = y3eVarK;
                } else {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF11 = bpa.f(null, 3);
                    w1b w1bVarG11 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var11 = zfx.a;
                    py8 py8Var11 = py8.d;
                    int i119 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar111 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG11;
                    ipaVar3 = ipaVarF11;
                    i11 = i119;
                    o7lVar5 = o7lVar111;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var11;
                    y3eVar3 = y3eVarK;
                }
                wceVar2.x();
                ipa ipaVar9 = ipaVar3;
                w1b w1bVar9 = w1bVar3;
                y3eVar2 = y3eVar3;
                ufx ufxVar9 = ufxVar3;
                Function1 function18 = function7;
                gh5 gh5VarK6 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                int i1110 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                Function2 function19 = function6;
                g(z2, ksVar, function19, o7lVar3, gh5VarK6, wceVar, i1110);
                w1bVar2 = w1bVar9;
                ipaVar2 = ipaVar9;
                function4 = function19;
                ufxVar2 = ufxVar9;
                function3 = function18;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                ipaVar2 = ipaVar;
                w1bVar2 = w1bVar;
                y3eVar2 = y3eVar;
                ufxVar2 = ufxVar;
                function3 = function1;
                o7lVar3 = o7lVar2;
                function4 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final o7l o7lVar112 = o7lVar3;
                f6sVarE.d = new Function2() { // from class: sq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.k(z2, ksVar, obj, function0, o7lVar112, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i12 |= 196608;
        i6 = 14155776 | i12;
        i7 = i3 & 256;
        if (i7 != 0) {
            if ((100663296 & i2) == 0) {
                if (wceVar2.j(y3eVar)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i6 |= i8;
            }
            i9 = i6 | 268435456;
            i10 = 54 | (wceVar2.h(this) ? 256 : 128);
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF12 = bpa.f(null, 3);
                    w1b w1bVarG12 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var12 = zfx.a;
                    py8 py8Var12 = py8.d;
                    int i1111 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar113 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG12;
                    ipaVar3 = ipaVarF12;
                    i11 = i1111;
                    o7lVar5 = o7lVar113;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var12;
                    y3eVar3 = y3eVarK;
                } else {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        function5 = d0f.c;
                    } else {
                        function5 = function2;
                    }
                    ipa ipaVarF13 = bpa.f(null, 3);
                    w1b w1bVarG13 = bpa.g(null, 3);
                    if (i7 != 0) {
                        y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                    } else {
                        y3eVarK = y3eVar;
                    }
                    mx8 mx8Var13 = zfx.a;
                    py8 py8Var13 = py8.d;
                    int i1112 = i9 & (-1879048193);
                    objO0 = wceVar2.o0();
                    o7l o7lVar114 = o7lVar4;
                    if (objO0 == qk5.a) {
                        objO0 = new z9(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function6 = function5;
                    w1bVar3 = w1bVarG13;
                    ipaVar3 = ipaVarF13;
                    i11 = i1112;
                    o7lVar5 = o7lVar114;
                    function7 = (Function1) objO0;
                    ufxVar3 = py8Var13;
                    y3eVar3 = y3eVarK;
                }
                wceVar2.x();
                ipa ipaVar10 = ipaVar3;
                w1b w1bVar10 = w1bVar3;
                y3eVar2 = y3eVar3;
                ufx ufxVar10 = ufxVar3;
                Function1 function110 = function7;
                gh5 gh5VarK7 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
                int i1113 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
                wceVar = wceVar2;
                o7lVar3 = o7lVar5;
                Function2 function111 = function6;
                g(z2, ksVar, function111, o7lVar3, gh5VarK7, wceVar, i1113);
                w1bVar2 = w1bVar10;
                ipaVar2 = ipaVar10;
                function4 = function111;
                ufxVar2 = ufxVar10;
                function3 = function110;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                ipaVar2 = ipaVar;
                w1bVar2 = w1bVar;
                y3eVar2 = y3eVar;
                ufxVar2 = ufxVar;
                function3 = function1;
                o7lVar3 = o7lVar2;
                function4 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final o7l o7lVar115 = o7lVar3;
                f6sVarE.d = new Function2() { // from class: sq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.k(z2, ksVar, obj, function0, o7lVar115, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i6 = 114819072 | i12;
        i9 = i6 | 268435456;
        i10 = 54 | (wceVar2.h(this) ? 256 : 128);
        if ((i9 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar2.t0(i9 & 1, z3)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    function5 = d0f.c;
                } else {
                    function5 = function2;
                }
                ipa ipaVarF14 = bpa.f(null, 3);
                w1b w1bVarG14 = bpa.g(null, 3);
                if (i7 != 0) {
                    y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                } else {
                    y3eVarK = y3eVar;
                }
                mx8 mx8Var14 = zfx.a;
                py8 py8Var14 = py8.d;
                int i1114 = i9 & (-1879048193);
                objO0 = wceVar2.o0();
                o7l o7lVar116 = o7lVar4;
                if (objO0 == qk5.a) {
                    objO0 = new z9(HttpConstants.CR);
                    wceVar2.R0(objO0);
                }
                function6 = function5;
                w1bVar3 = w1bVarG14;
                ipaVar3 = ipaVarF14;
                i11 = i1114;
                o7lVar5 = o7lVar116;
                function7 = (Function1) objO0;
                ufxVar3 = py8Var14;
                y3eVar3 = y3eVarK;
            } else {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    function5 = d0f.c;
                } else {
                    function5 = function2;
                }
                ipa ipaVarF15 = bpa.f(null, 3);
                w1b w1bVarG15 = bpa.g(null, 3);
                if (i7 != 0) {
                    y3eVarK = szr.K(1632826641, wceVar2, new jq(ksVar, (byte) 2));
                } else {
                    y3eVarK = y3eVar;
                }
                mx8 mx8Var15 = zfx.a;
                py8 py8Var15 = py8.d;
                int i1115 = i9 & (-1879048193);
                objO0 = wceVar2.o0();
                o7l o7lVar117 = o7lVar4;
                if (objO0 == qk5.a) {
                    objO0 = new z9(HttpConstants.CR);
                    wceVar2.R0(objO0);
                }
                function6 = function5;
                w1bVar3 = w1bVarG15;
                ipaVar3 = ipaVarF15;
                i11 = i1115;
                o7lVar5 = o7lVar117;
                function7 = (Function1) objO0;
                ufxVar3 = py8Var15;
                y3eVar3 = y3eVarK;
            }
            wceVar2.x();
            ipa ipaVar11 = ipaVar3;
            w1b w1bVar11 = w1bVar3;
            y3eVar2 = y3eVar3;
            ufx ufxVar11 = ufxVar3;
            Function1 function112 = function7;
            gh5 gh5VarK8 = szr.K(-906562284, wceVar2, new rq((Object) ksVar, obj, (Object) ipaVar3, (Object) w1bVar3, (Object) y3eVar3, (Object) ufxVar3, (Object) function7, (Object) function0, (Object) gh5Var, (byte) 0));
            int i1116 = (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | ((i11 >> 9) & 896) | ((i11 >> 3) & 7168) | (458752 & (i10 << 9));
            wceVar = wceVar2;
            o7lVar3 = o7lVar5;
            Function2 function113 = function6;
            g(z2, ksVar, function113, o7lVar3, gh5VarK8, wceVar, i1116);
            w1bVar2 = w1bVar11;
            ipaVar2 = ipaVar11;
            function4 = function113;
            ufxVar2 = ufxVar11;
            function3 = function112;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            ipaVar2 = ipaVar;
            w1bVar2 = w1bVar;
            y3eVar2 = y3eVar;
            ufxVar2 = ufxVar;
            function3 = function1;
            o7lVar3 = o7lVar2;
            function4 = function2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final o7l o7lVar118 = o7lVar3;
            f6sVarE.d = new Function2() { // from class: sq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.k(z2, ksVar, obj, function0, o7lVar118, function4, ipaVar2, w1bVar2, y3eVar2, ufxVar2, function3, gh5Var, (rk5) obj2, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    public void l(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1284732928);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2 | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            h(0.0f, ((i3 << 3) & 896) | (i3 & 14), wceVar, o7lVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, o7lVar, i2, (byte) 10);
        }
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        y.a("PoiMiniCard", "Error loading image for request: " + rcgVar + ", result: " + euaVar);
    }

    public void n(aws awsVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-362833727);
        int i3 = (wceVar.h(awsVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = awsVar.a;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
            vlf.u.z(awsVar.b, uiy.Size150, null, null, null, 0, 0, null, null, null, wceVar, 48, 2044);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(this, awsVar, i2, (byte) 23);
        }
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        y.a("PoiMiniCard", "Success loading image for request: " + rcgVar + ", result: " + roxVar);
    }

    public void p(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        chg chgVar;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1479065724);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (wceVar.h(this) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            chgVar = this;
            o7lVar2 = o7lVar;
            chgVar.c(o7lVar2, r7w.Rounded, null, wceVar, (i4 & 14) | 48 | ((i4 << 6) & 7168));
        } else {
            chgVar = this;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q7w(chgVar, o7lVar2, i2, b);
        }
    }

    public void q(xji xjiVar, fj fjVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(762521700);
        int i3 = (wceVar.j(xjiVar) ? 4 : 2) | i2 | (wceVar.h(fjVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            a3j.i(fjVar, fjVar != null, null, null, null, szr.K(-743878682, wceVar, new nb(wceVar.n(s3j.a), (Object) xjiVar, (Object) ((to6) objO0), (byte) 10)), wceVar, ((i3 >> 3) & 14) | 196608);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(this, xjiVar, fjVar, i2, (byte) 23);
        }
    }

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
    public void r(cws cwsVar, Function1 function1, rk5 rk5Var, int i2) {
        boolean z2;
        Function1 function2 = function1;
        cwsVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-958678353);
        int i3 = i2 | (wceVar.h(cwsVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long j2 = ry8.d.a(wceVar, 0).a;
            owt owtVarB = pwt.b(12.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, j2, owtVarB);
            zfx.b.getClass();
            o7l o7lVarE = phw.e(ut3.F0(o7lVarN, y29.G), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = cwsVar.a;
            h1rVar.getClass();
            h1r.a(i1rVar).a(phw.n(l7lVar, 24.0f), wceVar, 6);
            float f2 = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            boolean z3 = false;
            vlfVar.J(cwsVar.b, null, new uhy(3), null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1002);
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlfVar.I(cwsVar.c, null, new uhy(3), o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            jy9 jy9Var = jy9.r;
            o7l o7lVarE2 = cwsVar.e ? phw.e(l7lVar, 1.0f) : l7lVar;
            cpy cpyVar = cwsVar.d.a;
            boolean z4 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            if ((i3 & 14) == 4) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            Object objO0 = wceVar.o0();
            if (z5 || objO0 == qk5.a) {
                function2 = function1;
                z2 = true;
                objO0 = new o0o(function2, cwsVar, 1 == true ? 1 : 0);
                wceVar.R0(objO0);
            } else {
                function2 = function1;
                z2 = true;
            }
            jy9Var.E(cpyVar, cpyVar, (Function0) objO0, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 0, 4080);
            wceVar = wceVar;
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) this, (Object) cwsVar, (Object) function2, i2, (byte) 1);
        }
    }

    public void s(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        chg chgVar;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1961434512);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(this) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            chgVar = this;
            o7lVar2 = o7lVar;
            chgVar.c(o7lVar2, r7w.Square, null, wceVar, (i3 & 14) | 48 | ((i3 << 6) & 7168));
        } else {
            chgVar = this;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(chgVar, o7lVar2, i2, (byte) 25);
        }
    }

    public void t(tki tkiVar, ygz ygzVar, ehb ehbVar, osy osyVar, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-83433189);
        int i3 = i2 | (wceVar2.j(tkiVar) ? 4 : 2) | (wceVar2.j(ygzVar) ? 32 : 16) | (wceVar2.h(ehbVar) ? 256 : 128) | (wceVar2.h(osyVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            wceVar = wceVar2;
            uhl uhlVarT = hvo.t(cn1.i(ehbVar.a()), null, null, null, null, wceVar, 48, 14);
            uhl uhlVarU = hvo.u(tkiVar.n, wceVar, 0);
            boolean zH = wceVar.h(((eli) uhlVarU.getValue()).d);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = pqw.b(new dmf(uhlVarU, (byte) 11));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            boolean zH2 = wceVar.h(((eli) uhlVarU.getValue()).d);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = pqw.b(new dmf(uhlVarU, (byte) 12));
                wceVar.R0(objO1);
            }
            w5x w5xVar2 = (w5x) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new f32(uhlVarU, context, uhlVarT, w5xVar2));
                wceVar.R0(objO2);
            }
            w5x w5xVar3 = (w5x) objO2;
            boolean z2 = ((Boolean) w5xVar.getValue()).booleanValue() && !((List) w5xVar3.getValue()).isEmpty();
            List list = (List) w5xVar3.getValue();
            if (list.isEmpty()) {
                list = null;
            }
            a3j.i(list, z2, null, null, null, szr.K(1305961025, wceVar, new fv1((Object) e1iVarA, (Object) ygzVar, (Object) tkiVar, (Object) osyVar, (byte) 9)), wceVar, 196608);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(this, tkiVar, ygzVar, ehbVar, osyVar, i2, (byte) 29);
        }
    }

    public String toString() {
        switch (this.b) {
            case 11:
                return "NoopAttributesProcessor{}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.nup
    public Object v(ict ictVar) {
        return ((bg60) ictVar).c;
    }

    public void K() {
    }

    public void L() {
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }
}
