package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;
import android.location.Location;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.a;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import com.alltrails.shared.tooltips.domain.Tooltip;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j61 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r6v6, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v40 */
    public static final void A(final dol dolVar, final heo heoVar, final ldo ldoVar, final geo geoVar, final ky1 ky1Var, final cph cphVar, final hph hphVar, final emn emnVar, final htn htnVar, final wpn wpnVar, final jrn jrnVar, final aqu aquVar, final ywn ywnVar, rk5 rk5Var, final int i) {
        ?? r6;
        Object objY;
        Object hrmVar;
        hqw hqwVar;
        vuh vuhVar;
        ?? r7;
        int i2;
        boolean z;
        int i3;
        int i4;
        pdo pdoVar;
        ?? r0;
        ?? r8;
        dolVar.getClass();
        heoVar.getClass();
        pdo pdoVar2 = heoVar.a;
        boolean z2 = heoVar.e;
        ldoVar.getClass();
        geoVar.getClass();
        ky1Var.getClass();
        emnVar.getClass();
        aquVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(960854228);
        int i5 = i | (wceVar.j(dolVar) ? 4 : 2) | (wceVar.h(heoVar) ? 32 : 16) | (wceVar.h(ldoVar) ? 256 : 128) | (wceVar.h(geoVar) ? 2048 : 1024) | (wceVar.j(ky1Var) ? 16384 : 8192) | (wceVar.h(cphVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(hphVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(emnVar) ? 8388608 : 4194304) | (wceVar.j(htnVar) ? 67108864 : 33554432) | (wceVar.j(wpnVar) ? 536870912 : 268435456);
        int i6 = (wceVar.j(ywnVar) ? 256 : 128) | (wceVar.j(jrnVar) ? 4 : 2) | 8 | (wceVar.j(aquVar) ? 32 : 16);
        if (wceVar.t0(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).l, wceVar);
            Object objO0 = wceVar.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar2 = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == obj) {
                owm owmVar = new owm((byte) 28);
                zgl zglVar = (zgl) owmVar.c;
                zglVar.n(dcg.C0, 0);
                oo3.y(75, 1, 100, "jpegQuality");
                zglVar.n(ebg.k, 75);
                objY = owmVar.Y();
                wceVar.R0(objY);
            } else {
                objY = objO1;
            }
            dbg dbgVar = (dbg) objY;
            dbgVar.getClass();
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Object objO2 = wceVar.o0();
            if (objO2 == obj) {
                objO2 = new u4r(context);
                wceVar.R0(objO2);
            }
            h44 h44Var = new h44(dbgVar, (u4r) objO2);
            boolean zJ = wceVar.j(view);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == obj) {
                objO3 = new p9e(view, (byte) 3);
                wceVar.R0(objO3);
            }
            wceVar.l0((Function0) objO3);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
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
            keh.c(h44Var, Boolean.valueOf(z2), null, wceVar, 8, 4);
            y0k y0kVar = heoVar.b;
            int i7 = i5 & 7168;
            boolean z3 = i7 == 2048;
            Object objO4 = wceVar.o0();
            if (z3 || objO4 == obj) {
                hqwVar = hqwVar2;
                vuhVar = vuhVar2;
                r7 = 0;
                i2 = i5;
                z = true;
                hrmVar = new hrm(0, geoVar, geo.class, "clearMapLayerDownloadDialog", "clearMapLayerDownloadDialog()V", 0, (byte) 24);
                wceVar.R0(hrmVar);
            } else {
                hqwVar = hqwVar2;
                i2 = i5;
                vuhVar = vuhVar2;
                z = true;
                hrmVar = objO4;
                r7 = 0;
            }
            c8j.b(y0kVar, (Function0) ((dfh) hrmVar), wceVar, r7);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mok mokVarC2 = rj3.c(ka3Var, r7);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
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
            if (z2) {
                wceVar.F0(-1400474889);
                f6j.g(pdoVar2, hqwVar.g(), wceVar, 0);
                wceVar.w(false);
                pdoVar = pdoVar2;
                r0 = 0;
                r8 = wceVar;
            } else {
                wceVar.F0(-1400226455);
                int iG = hqwVar.g();
                int i8 = i2 & 896;
                boolean z4 = i8 == 256 ? z : false;
                Object objO5 = wceVar.o0();
                if (z4 || objO5 == obj) {
                    i3 = i8;
                    i4 = 256;
                    sxn sxnVar = new sxn(1, ldoVar, ldo.class, "setCameraContext", "setCameraContext(Z)V", 0, (byte) 9);
                    wceVar.R0(sxnVar);
                    objO5 = sxnVar;
                } else {
                    i3 = i8;
                    i4 = 256;
                }
                dfh dfhVar = (dfh) objO5;
                boolean z5 = i3 == i4;
                Object objO6 = wceVar.o0();
                if (z5 || objO6 == obj) {
                    hrm hrmVar2 = new hrm(0, ldoVar, ldo.class, "onClose", "onClose()V", 0, (byte) 25);
                    wceVar.R0(hrmVar2);
                    objO6 = hrmVar2;
                }
                t4x t4xVar = ky1.P;
                int i9 = i2 >> 9;
                int i10 = (i2 & 14) | 64 | (i9 & SyslogConstants.LOG_ALERT) | (i9 & 896) | (i9 & 7168) | (57344 & (i6 << 9)) | 262144;
                int i11 = i2 >> 6;
                int i12 = wpn.y;
                pdoVar = pdoVar2;
                r0 = 0;
                s7j.h(dolVar, ky1Var, cphVar, hphVar, aquVar, emnVar, htnVar, wpnVar, jrnVar, h44Var, (Function0) ((dfh) objO6), (Function1) dfhVar, ywnVar, iG, wceVar, i10 | (458752 & i11) | 2097152 | (3670016 & i11) | 16777216 | (i11 & 29360128) | 134217728 | (234881024 & (i6 << 24)) | Pow2.MAX_POW2);
                wce wceVar2 = wceVar;
                wceVar2.w(false);
                r8 = wceVar2;
            }
            if (heoVar.c && heoVar.d) {
                r8.F0(-1399232719);
                ?? r12 = i7 == 2048 ? 1 : r0;
                Object objO7 = r8.o0();
                if (r12 != 0 || objO7 == obj) {
                    sxn sxnVar2 = new sxn(1, geoVar, geo.class, "onOutdoorLensSelected", "onOutdoorLensSelected(Lcom/alltrails/outdoor/lens/domain/navigation/destination/OutdoorLensDestination;)V", 0, (byte) 10);
                    r8.R0(sxnVar2);
                    objO7 = sxnVar2;
                }
                Function1 function1 = (Function1) ((dfh) objO7);
                o7l o7lVarJ0 = ut3.J0(a930.o(fk3.a.a(l7lVar, jy9.j)), 0.0f, 0.0f, 0.0f, gogVarJ.a() + y29.H, 7);
                Object objO8 = r8.o0();
                if (objO8 == obj) {
                    objO8 = new g32(hqwVar, (byte) 24);
                    r8.R0(objO8);
                }
                z7j.e(pdoVar, function1, eo1.F(o7lVarJ0, (Function1) objO8), r8, r0);
                r8.w(r0);
            } else {
                r8.F0(-1398693598);
                r8.w(r0);
            }
            r8.w(true);
            r8.w(true);
            r6 = r8;
        } else {
            wceVar.w0();
            r6 = wceVar;
        }
        f6s f6sVarE = r6.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(heoVar, ldoVar, geoVar, ky1Var, cphVar, hphVar, emnVar, htnVar, wpnVar, jrnVar, aquVar, ywnVar, i) { // from class: ceo
                public final /* synthetic */ heo c;
                public final /* synthetic */ ldo d;
                public final /* synthetic */ geo e;
                public final /* synthetic */ ky1 f;
                public final /* synthetic */ cph g;
                public final /* synthetic */ hph h;
                public final /* synthetic */ emn i;
                public final /* synthetic */ htn j;
                public final /* synthetic */ wpn k;
                public final /* synthetic */ jrn l;
                public final /* synthetic */ aqu m;
                public final /* synthetic */ ywn n;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(1224769537);
                    j61.A(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj2, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void A0(final bal balVar) {
        balVar.getClass();
        vy2 vy2VarA = balVar.b().a(da30.d);
        final byte b = 0;
        Runnable runnable = new Runnable() { // from class: v0v
            @Override // java.lang.Runnable
            public final void run() {
                List listE;
                Object fctVar;
                Object fctVar2;
                byte b2 = b;
                int size = 0;
                bal balVar2 = balVar;
                switch (b2) {
                    case 0:
                        ov9 ov9Var = ((ktp) balVar2.n()).g;
                        if (ov9Var != null) {
                            CopyOnWriteArrayList<Function0> copyOnWriteArrayList = (CopyOnWriteArrayList) ov9Var.e;
                            ov9 ov9VarL = balVar2.l();
                            if (ov9VarL != null) {
                                copyOnWriteArrayList.add(new fru(0, (hwu) ov9VarL.d, dwu.class, "onResurrectionComplete", "onResurrectionComplete()V", 0, (byte) 18));
                            }
                            u0v u0vVar = new u0v(balVar2, (byte) 3);
                            xxg xxgVar = (xxg) ov9Var.g;
                            try {
                                ect ectVar = gct.c;
                                ov9Var.h0(u0vVar, ((qsv) balVar2.i().d).A);
                                fctVar = Unit.a;
                            } catch (Throwable th) {
                                ect ectVar2 = gct.c;
                                fctVar = new fct(th);
                            }
                            Throwable thB = gct.b(fctVar);
                            if (thB != null) {
                                ((zxg) xxgVar).c(exg.d, thB);
                            }
                            for (Function0 function0 : copyOnWriteArrayList) {
                                try {
                                    ect ectVar3 = gct.c;
                                    function0.invoke();
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    ((zxg) xxgVar).c(exg.d, thB2);
                                }
                                break;
                            }
                        } else {
                            ov9 ov9VarL2 = balVar2.l();
                            if (ov9VarL2 != null && (listE = ((zxm) ov9VarL2.c).E()) != null) {
                                size = listE.size();
                            }
                            ((zxg) ((blg) balVar2.g()).a).c(exg.d, new IllegalStateException(fbu.f(size, "Resurrection service not found. Undelivered payloads not processed: ")));
                            ov9 ov9VarL3 = balVar2.l();
                            if (ov9VarL3 != null) {
                                hwu hwuVar = (hwu) ov9VarL3.d;
                                if (!hwuVar.m.getAndSet(true)) {
                                    hwuVar.d.a.submit(new fwu(hwuVar, (byte) 1)).getClass();
                                }
                            }
                        }
                        break;
                    default:
                        ov9 ov9VarL4 = balVar2.l();
                        if (ov9VarL4 != null) {
                            ((rua) balVar2.h()).c.N((hwu) ov9VarL4.d);
                        }
                        ov9 ov9VarL5 = balVar2.l();
                        if (ov9VarL5 != null) {
                            hwu hwuVar2 = (hwu) ov9VarL5.d;
                            if (hwuVar2.o.compareAndSet(false, true)) {
                                hwuVar2.d.a.submit(new fwu(hwuVar2, (byte) 2)).getClass();
                            }
                        }
                        break;
                }
            }
        };
        ScheduledExecutorService scheduledExecutorService = vy2VarA.a;
        scheduledExecutorService.submit(runnable).getClass();
        final byte b2 = 1;
        scheduledExecutorService.submit(new Runnable() { // from class: v0v
            @Override // java.lang.Runnable
            public final void run() {
                List listE;
                Object fctVar;
                Object fctVar2;
                byte b3 = b2;
                int size = 0;
                bal balVar2 = balVar;
                switch (b3) {
                    case 0:
                        ov9 ov9Var = ((ktp) balVar2.n()).g;
                        if (ov9Var != null) {
                            CopyOnWriteArrayList<Function0> copyOnWriteArrayList = (CopyOnWriteArrayList) ov9Var.e;
                            ov9 ov9VarL = balVar2.l();
                            if (ov9VarL != null) {
                                copyOnWriteArrayList.add(new fru(0, (hwu) ov9VarL.d, dwu.class, "onResurrectionComplete", "onResurrectionComplete()V", 0, (byte) 18));
                            }
                            u0v u0vVar = new u0v(balVar2, (byte) 3);
                            xxg xxgVar = (xxg) ov9Var.g;
                            try {
                                ect ectVar = gct.c;
                                ov9Var.h0(u0vVar, ((qsv) balVar2.i().d).A);
                                fctVar = Unit.a;
                            } catch (Throwable th) {
                                ect ectVar2 = gct.c;
                                fctVar = new fct(th);
                            }
                            Throwable thB = gct.b(fctVar);
                            if (thB != null) {
                                ((zxg) xxgVar).c(exg.d, thB);
                            }
                            for (Function0 function0 : copyOnWriteArrayList) {
                                try {
                                    ect ectVar3 = gct.c;
                                    function0.invoke();
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    ((zxg) xxgVar).c(exg.d, thB2);
                                }
                                break;
                            }
                        } else {
                            ov9 ov9VarL2 = balVar2.l();
                            if (ov9VarL2 != null && (listE = ((zxm) ov9VarL2.c).E()) != null) {
                                size = listE.size();
                            }
                            ((zxg) ((blg) balVar2.g()).a).c(exg.d, new IllegalStateException(fbu.f(size, "Resurrection service not found. Undelivered payloads not processed: ")));
                            ov9 ov9VarL3 = balVar2.l();
                            if (ov9VarL3 != null) {
                                hwu hwuVar = (hwu) ov9VarL3.d;
                                if (!hwuVar.m.getAndSet(true)) {
                                    hwuVar.d.a.submit(new fwu(hwuVar, (byte) 1)).getClass();
                                }
                            }
                        }
                        break;
                    default:
                        ov9 ov9VarL4 = balVar2.l();
                        if (ov9VarL4 != null) {
                            ((rua) balVar2.h()).c.N((hwu) ov9VarL4.d);
                        }
                        ov9 ov9VarL5 = balVar2.l();
                        if (ov9VarL5 != null) {
                            hwu hwuVar2 = (hwu) ov9VarL5.d;
                            if (hwuVar2.o.compareAndSet(false, true)) {
                                hwuVar2.d.a.submit(new fwu(hwuVar2, (byte) 2)).getClass();
                            }
                        }
                        break;
                }
            }
        }).getClass();
    }

    public static final Unit B(View view) {
        Window window;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static final void C(ojl ojlVar, o7l o7lVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2076048900);
        int i2 = (wceVar.h(ojlVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1909905734, wceVar, new bwn(ojlVar, function0, o7lVar)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bwn(ojlVar, o7lVar, function0, i);
        }
    }

    public static final void D(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1811920765);
        byte b = 0;
        byte b2 = 1;
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new p9e(view, b2);
                wceVar.R0(objO0);
            }
            wceVar.l0((Function0) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, b);
        }
    }

    public static final void E(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1086492692);
        byte b = 2;
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new p9e(view, b);
                wceVar.R0(objO0);
            }
            wceVar.l0((Function0) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 3);
        }
    }

    public static final Unit F(View view) {
        Window window;
        qpy l530Var;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(false);
        l530Var.f(false);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static final Unit G(View view) {
        Window window;
        qpy l530Var;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(true);
        l530Var.f(true);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static final void H(int i, rk5 rk5Var, Function0 function0, Function0 function1, Function0 function2, boolean z) {
        Function0 function3 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1686552163);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function3) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            ofj ofjVar = al6.h;
            zfx.b.getClass();
            float f = y29.D;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.H0(ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), y29.G, 0.0f, 2), 1.0f);
            ja3 ja3Var = jy9.l;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 6);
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
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.observation_close_result);
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            boolean z3 = z2;
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = new k6k(function0, (byte) 19);
                wceVar.R0(objO0);
            }
            int i3 = i2 & 14;
            e(z, bx8Var, strD0, strD1, (Function0) objO0, wceVar, i3);
            idu iduVarA2 = hdu.a(new j42(16.0f, true, new b31((byte) 25)), ja3Var, wceVar, 6);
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
            ex8 ex8Var = ex8.h;
            String strD2 = uq50.d0(wceVar, R.string.observation_logbook_entry_content_description);
            String strD3 = uq50.d0(wceVar, R.string.observation_logbook_entry_click_action);
            boolean z4 = (i2 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                function3 = function1;
                objO1 = new k6k(function3, (byte) 20);
                wceVar.R0(objO1);
            } else {
                function3 = function1;
            }
            e(z, ex8Var, strD2, strD3, (Function0) objO1, wceVar, i3);
            e(z, gx8.j, uq50.d0(wceVar, R.string.observation_camera_entry_content_description), uq50.d0(wceVar, R.string.observation_camera_entry_click_action), function2, wceVar, i3 | ((i2 << 3) & 57344));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, function0, function3, (Object) function2, i, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    public static int I(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            lpk.g();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointD = lpk.d(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (vgk.b(supportedPerformancePoints.get(i4)).covers(performancePointD)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && c8j.a == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 37) {
                    z = false;
                } else {
                    int iV = V(true);
                    if (i5 < 35 ? !(V(false) != 2 || iV == 1) : iV != 1) {
                        z = false;
                    }
                }
                c8j.a = Boolean.valueOf(z);
                if (z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static final /* synthetic */ void J() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null || !looperMyLooper.equals(Looper.getMainLooper())) {
            k530.f("This can only be called from the main thread");
        }
    }

    public static void K(NotificationChannel notificationChannel) {
        notificationChannel.canBubble();
    }

    public static final t4w L(Context context, t7a t7aVar) {
        context.getClass();
        t7aVar.getClass();
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-key-value-store-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            defaultSharedPreferences.getClass();
            return new t4w(defaultSharedPreferences, t7aVar);
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "key-value-store-init");
            if (z) {
                Trace.endSection();
            }
        }
    }

    public static void M(Canvas canvas) {
        canvas.disableZ();
    }

    public static void N(Canvas canvas, int i, BlendMode blendMode) {
        canvas.drawColor(i, blendMode);
    }

    public static void O(Canvas canvas, long j) {
        canvas.drawColor(j);
    }

    public static void P(Canvas canvas, long j, BlendMode blendMode) {
        canvas.drawColor(j, blendMode);
    }

    public static void Q(Canvas canvas, RectF rectF, float f, float f2, RectF rectF2, float f3, float f4, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f, f2, rectF2, f3, f4, paint);
    }

    public static void R(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    public static void S(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    public static void T(Canvas canvas, MeasuredText measuredText, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint) {
        canvas.drawTextRun(measuredText, i, i2, i3, i4, f, f2, z, paint);
    }

    public static void U(Canvas canvas) {
        canvas.enableZ();
    }

    public static int V(boolean z) {
        List supportedPerformancePoints;
        try {
            nud nudVar = new nud();
            nudVar.o = b4l.n("video/avc");
            a aVar = new a(nudVar);
            if (aVar.p != null) {
                cqs cqsVarG = rpk.g(aVar, z, false);
                for (int i = 0; i < cqsVarG.e; i++) {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((kpk) cqsVarG.get(i)).d.getVideoCapabilities();
                    if (videoCapabilities != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        lpk.g();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (vgk.b(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (MediaCodecUtil$DecoderQueryException unused) {
        }
        return 0;
    }

    public static cqs W(pc2 pc2Var) {
        nfg nfgVarS = sfg.s();
        oc10 oc10VarQ = tc2.h.keySet().iterator();
        while (oc10VarQ.hasNext()) {
            Integer num = (Integer) oc10VarQ.next();
            int iIntValue = num.intValue();
            if (Build.VERSION.SDK_INT >= va20.r(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), pc2Var.a())) {
                nfgVarS.b(num);
            }
        }
        nfgVarS.b(2);
        return nfgVarS.g();
    }

    public static final /* synthetic */ int X(MediaFormat mediaFormat, String str) {
        mediaFormat.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaFormat.getInteger(str, -1);
        }
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return -1;
    }

    public static final /* synthetic */ long Y(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaFormat.getLong("durationUs", -1L);
        }
        if (mediaFormat.containsKey("durationUs")) {
            return mediaFormat.getLong("durationUs");
        }
        return -1L;
    }

    public static int Z(int i, int i2, pc2 pc2Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int iS = va20.s(i3);
            if (iS != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iS).build(), pc2Var.a())) {
                return i3;
            }
        }
        return 0;
    }

    public static final void a(String str, nqq nqqVar, String str2, zd8 zd8Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1760388165);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(nqqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(zd8Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (str != null) {
                wceVar.F0(-2121611869);
                zfx.b.getClass();
                o7l o7lVarF0 = ut3.F0(l7lVar, y29.E);
                boolean z3 = (i2 & 14) == 4;
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == pk5Var) {
                    objO0 = new zac(str, (byte) 7);
                    wceVar.R0(objO0);
                }
                szr.b((Function1) objO0, o7lVarF0, null, wceVar, 0, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(-2120934457);
                zfx.b.getClass();
                o7l o7lVarG = phw.g(ut3.F0(l7lVar, y29.E), y29.I);
                boolean z4 = (i2 & 57344) == 16384;
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    objO1 = new hua(function0, HttpConstants.CR);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarG, false, null, null, (Function0) objO1, 15);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (nqqVar == null) {
                    wceVar.F0(-1343541864);
                    wceVar.w(false);
                    z = false;
                    z2 = true;
                } else {
                    wceVar.F0(-1343541863);
                    ri1 ri1Var = ri1.a;
                    Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                    ri1Var.getClass();
                    String str3 = new oeg(ri1.a(context), d6e.j(nqqVar.a, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                    str3.getClass();
                    sw2 sw2Var = new sw2(str3);
                    String str4 = nqqVar.b;
                    qw2 qw2Var = qw2.Large;
                    qw2Var.getClass();
                    o7l o7lVarN = phw.n(l7lVar, qw2Var.m634getImageSizeD9Ej5fM());
                    owt owtVar = pwt.a;
                    z = false;
                    z2 = true;
                    cm60.b(sw2Var, str4, qw2Var, uq50.m(yg8.n(hzg.i(o7lVarN, owtVar), ry8.d.d(wceVar), bb20.k), qw2Var.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar), owtVar), null, false, wceVar, 384, 48);
                    String str5 = nqqVar.b;
                    vlfVar.J(yjx.g(str5, str5), ut3.H0(l7lVar, y29.D, 0.0f, 2), null, m29.d, null, 0, 0, null, null, null, wceVar, 0, 1012);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                if (str2 == null) {
                    wceVar.F0(-1342602440);
                    wceVar.w(z);
                } else {
                    wceVar.F0(-1342602439);
                    nop nopVar = nop.YearMonthDay;
                    zd8Var.getClass();
                    wce wceVar2 = wceVar;
                    vlfVar.I(new apy(zd8.a(zd8.b(str2, nopVar), oud.MonthDayYear)), null, null, m29.d, null, 0, 0, null, null, null, wceVar2, 0, 0, 1014);
                    wceVar = wceVar2;
                    wceVar.w(z);
                }
                wceVar.w(z2);
                wceVar.w(z);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(str, nqqVar, str2, zd8Var, function0, i, HttpConstants.CR);
        }
    }

    public static String a0(Context context) {
        return context.getOpPackageName();
    }

    public static final void b(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1191932259);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.permission_prompt_allow_camera_title);
            riy riyVar = riy.Size300;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            zfx.b.getClass();
            float f = y29.C;
            l7l l7lVar = l7l.b;
            vlfVar.I(jwo.g(l7lVar, f, wceVar, R.string.observation_camera_permission_request_description), ut3.H0(l7lVar, y29.D, 0.0f, 2), new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            jy9 jy9Var = jy9.r;
            bpy bpyVar2 = new bpy(R.string.permission_prompt_change_settings);
            w8g w8gVar = new w8g(R.drawable.ic_denali_settings);
            bpy bpyVar3 = new bpy(R.string.permission_prompt_change_settings);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 22);
                wceVar.R0(objO0);
            }
            jy9Var.E(bpyVar2, bpyVar3, (Function0) objO0, null, null, false, false, null, w8gVar, 0, 0, wceVar, 0, 3832);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 16);
        }
    }

    public static int b0(AccessibilityManager accessibilityManager, int i, int i2) {
        return accessibilityManager.getRecommendedTimeoutMillis(i, i2);
    }

    public static final void c(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-382990159);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2;
            vlf vlfVar = vlf.j;
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(l7l.b, y29.E);
            mx8 mx8Var = mx8.a;
            vlfVar.o(true, bx8.D, null, null, l29.d, py8.d, a8g.SMALL, c9g.b, y7g.b, o7lVarF0, function0, wceVar, 920128902, (i3 << 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 6);
        }
    }

    public static final void c0(Paint paint, CharSequence charSequence, int i, int i2, Rect rect) {
        paint.getTextBounds(charSequence, i, i2, rect);
    }

    public static final void d(File file, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1155075668);
        int i2 = (wceVar.j(file) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarC = phw.c(phw.e(l7l.b, 1.0f), 0.8f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = file;
            p45.c(pcgVar.a(), uq50.d0(wceVar, R.string.observation_image_content_description), o7lVarN, null, ofj.g, wceVar, 1572864, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new m14(file, i);
        }
    }

    public static final long d0(a41 a41Var) {
        return a41Var.getUniqueDrawingId();
    }

    public static final void e(final boolean z, final x8g x8gVar, final String str, final String str2, final Function0 function0, rk5 rk5Var, final int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(805676571);
        int i2 = (wceVar2.i(z) ? 4 : 2) | i | (wceVar2.h(x8gVar) ? 32 : 16) | (wceVar2.h(str) ? 256 : 128) | (wceVar2.h(str2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            z7g z7gVar = z ? x7g.b : y7g.b;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            ufx ufxVar = z ? ry8.d : fy8.d;
            boolean z2 = (57344 & i2) == 16384;
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 21);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            vlfVar.o(true, x8gVar, str, str2, l29Var, ufxVar, a8gVar, c9g.b, z7gVar, l7l.b, (Function0) objO0, wceVar, (i2 & 7168) | (i2 & SyslogConstants.LOG_ALERT) | 819462150 | (i2 & 896) | 134217728, 6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: qun
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j61.e(z, x8gVar, str, str2, function0, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean e0(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isHardwareAccelerated();
        }
        return true;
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
    public static final void f(String str, String str2, nqq nqqVar, String str3, zd8 zd8Var, Function0 function0, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        String str4;
        String str5;
        zd8 zd8Var2;
        str.getClass();
        zd8Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1802318226);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i2 |= wceVar.h(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(nqqVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            str5 = str3;
            i2 |= wceVar.h(str5) ? 2048 : 1024;
        } else {
            str5 = str3;
        }
        if ((i & 24576) == 0) {
            zd8Var2 = zd8Var;
            i2 |= wceVar.j(zd8Var2) ? 16384 : 8192;
        } else {
            zd8Var2 = zd8Var;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new x2e(view, b);
                wceVar.R0(objO0);
            }
            isg.f(l8iVar, (Function1) objO0, wceVar);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarT = o41.T(yg8.n(o7lVarD, c19.d.d(wceVar), bb20.k));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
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
            c(function0, wceVar, (i3 >> 15) & 14);
            yh6 yh6Var = ofj.h;
            o7l o7lVarE = phw.e(new uvh(1.0f, true), 1.0f);
            zfx.b.getClass();
            byte b2 = 0;
            p45.c(str, null, sm30.M(ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13), mri.R(new if30(2), wceVar)), null, yh6Var, wceVar, (i3 & 14) | 1572912, 4024);
            boolean zJ2 = wceVar.j(nqqVar) | ((i3 & 3670016) == 1048576);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new y2e(nqqVar, function1, b2);
                wceVar.R0(objO1);
            }
            a(str4, nqqVar, str5, zd8Var2, (Function0) objO1, wceVar, (i3 >> 3) & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) str, (Object) str2, (Object) nqqVar, (Object) str3, (Object) zd8Var, (Object) function0, (Object) function1, i, (byte) 7);
        }
    }

    public static final void f0(bal balVar) {
        balVar.getClass();
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-load-instrumentation");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            stg stgVar = (stg) balVar.d().b;
            ArrayList arrayList = new ArrayList();
            Iterator itM = jwo.m();
            itM.getClass();
            while (itM.hasNext()) {
                rtg rtgVar = (rtg) itM.next();
                rtgVar.getClass();
                arrayList.add(rtgVar);
            }
            stgVar.e(arrayList, (qtg) balVar.d().c);
            ary aryVarQ = balVar.q();
            if (aryVarQ != null) {
                ((bry) aryVarQ).b.b();
            }
            mqh mqhVar = (mqh) balVar.r().f;
            vy2 vy2VarA = balVar.b().a(da30.d);
            if (mqhVar.c == null) {
                Future futureSubmit = vy2VarA.a.submit(new ve(mqhVar, (byte) 7));
                futureSubmit.getClass();
                mqhVar.b = futureSubmit;
            }
            Unit unit = Unit.a;
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "load-instrumentation");
            if (z) {
                Trace.endSection();
            }
        }
    }

    public static final fj9 g(View view, gj9 gj9Var) {
        Window window;
        gj9Var.getClass();
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return new j81((byte) 2);
        }
        n530 n530Var = new n530(window, view);
        boolean zD = n530Var.a.d();
        n530Var.b(false);
        n530Var.a(false);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return new z2e(window, n530Var, zD);
    }

    public static final void g0(bal balVar, Map map) {
        balVar.getClass();
        map.getClass();
        w4x w4xVar = (w4x) balVar.p().c;
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-startup-tracking");
        }
        try {
            y0v y0vVarT = balVar.t();
            y0vVarT.a();
            long jF = balVar.f();
            long jD = ((blg) balVar.g()).b.d();
            lbr lbrVarB = ((rua) balVar.h()).a.c.b();
            String name = Thread.currentThread().getName();
            name.getClass();
            w4xVar.b(jF, jD, lbrVarB, name, new wrr(map, y0vVarT, balVar, (byte) 14));
            Unit unit = Unit.a;
            if (z) {
                Trace.endSection();
            }
            balVar.b().a(da30.f).a.submit(new vke(w4xVar, (byte) 25)).getClass();
            String str = ((zs5) balVar.o()).x;
            String strConcat = "Embrace SDK version 9.2.0 started".concat(str != null ? " for appId = ".concat(str) : " without an app ID");
            xxg xxgVar = ((blg) balVar.g()).a;
            wxg wxgVar = wxg.INFO;
            if (wxgVar.compareTo(wxgVar) >= 0) {
                int i = yxg.a[wxgVar.ordinal()];
                if (i == 1) {
                    Log.d("[Embrace]", strConcat, null);
                    return;
                }
                if (i == 2) {
                    Log.i("[Embrace]", strConcat, null);
                    return;
                }
                if (i == 3) {
                    Log.w("[Embrace]", strConcat, null);
                } else if (i == 4) {
                    Log.e("[Embrace]", strConcat, null);
                } else {
                    k530.a();
                }
            }
        } catch (Throwable th) {
            if (!z) {
                throw th;
            }
            Trace.endSection();
            throw th;
        }
    }

    public static final void h(s9e s9eVar, zbe zbeVar, Function0 function0, aqu aquVar, el20 el20Var, doj dojVar, rk5 rk5Var, int i) {
        wce wceVar;
        uhl uhlVarD0;
        int i2;
        pk5 pk5Var;
        pk5 pk5Var2;
        pk5 pk5Var3;
        Object rudVar;
        zbe zbeVar2;
        boolean z;
        dfh dfhVar;
        Function1 function1;
        Function1 function2;
        s9e s9eVar2;
        s9eVar.getClass();
        function0.getClass();
        el20Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-636191108);
        int i3 = i | (wceVar2.j(s9eVar) ? 4 : 2);
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar2.h(zbeVar) : wceVar2.j(zbeVar) ? 32 : 16;
        }
        int i4 = i3 | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(aquVar) ? 2048 : 1024) | (wceVar2.j(el20Var) ? 16384 : 8192) | (wceVar2.j(dojVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        boolean z2 = true;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            uhl uhlVarD1 = ut3.d0(s9eVar.b(), wceVar2, 0);
            dfh dfhVar2 = null;
            c6x c6xVarB = zbeVar != null ? zbeVar.b() : null;
            if (c6xVarB == null) {
                wceVar2.F0(921812821);
                wceVar2.w(false);
                uhlVarD0 = null;
            } else {
                wceVar2.F0(-1494284756);
                uhlVarD0 = ut3.d0(c6xVarB, wceVar2, 0);
                wceVar2.w(false);
            }
            j8z j8zVar = uhlVarD0 != null ? (j8z) uhlVarD0.getValue() : null;
            pce pceVar = (pce) uhlVarD1.getValue();
            if (j8zVar == null) {
                j8zVar = f8z.a;
            }
            j8z j8zVar2 = j8zVar;
            int i5 = i4 & 14;
            boolean z3 = i5 == 4 || wceVar2.j(s9eVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var4 = qk5.a;
            if (z3 || objO0 == pk5Var4) {
                i2 = i5;
                pk5Var = pk5Var4;
                q2e q2eVar = new q2e(0, s9eVar, s9e.class, "onLayoutToggleClick", "onLayoutToggleClick()V", 0, (byte) 5);
                wceVar2.R0(q2eVar);
                objO0 = q2eVar;
            } else {
                i2 = i5;
                pk5Var = pk5Var4;
            }
            Function0 function3 = (Function0) ((dfh) objO0);
            boolean z4 = i2 == 4 || wceVar2.j(s9eVar);
            Object objO1 = wceVar2.o0();
            pk5 pk5Var5 = pk5Var;
            if (z4 || objO1 == pk5Var5) {
                pk5Var2 = pk5Var5;
                objO1 = new rud(1, s9eVar, s9e.class, "setSelectedSection", "setSelectedSection(I)V", 0, (byte) 6);
                wceVar2.R0(objO1);
            } else {
                pk5Var2 = pk5Var5;
            }
            Function1 function4 = (Function1) ((dfh) objO1);
            boolean z5 = i2 == 4 || wceVar2.j(s9eVar);
            Object objO2 = wceVar2.o0();
            pk5 pk5Var6 = pk5Var2;
            if (z5 || objO2 == pk5Var6) {
                pk5Var3 = pk5Var6;
                objO2 = new rud(1, s9eVar, s9e.class, "getHighlights", "getHighlights(Lcom/alltrails/gallery/ui/model/GallerySectionType$Pageable;)Lkotlinx/coroutines/flow/Flow;", 0, (byte) 7);
                wceVar2.R0(objO2);
            } else {
                pk5Var3 = pk5Var6;
            }
            Function1 function5 = (Function1) ((dfh) objO2);
            if (zbeVar == null) {
                wceVar2.F0(922224842);
                wceVar2.w(false);
                z = false;
                zbeVar2 = zbeVar;
                dfhVar = null;
                s9eVar = s9eVar;
            } else {
                wceVar2.F0(922224843);
                boolean zJ = wceVar2.j(zbeVar);
                Object objO3 = wceVar2.o0();
                if (zJ || objO3 == pk5Var3) {
                    zbeVar2 = zbeVar;
                    z = false;
                    rudVar = new rud(1, zbeVar2, zbe.class, "onPlaybackEvent", "onPlaybackEvent(Lcom/alltrails/gallery/ui/tour/model/PlaybackEvent;)V", 0, (byte) 8);
                    wceVar2.R0(rudVar);
                } else {
                    z = false;
                    rudVar = objO3;
                    zbeVar2 = zbeVar;
                }
                dfhVar = (dfh) rudVar;
                wceVar2.w(z);
            }
            byte b = 5;
            if (dfhVar == null) {
                wceVar2.F0(922254820);
                Object objO4 = wceVar2.o0();
                if (objO4 == pk5Var3) {
                    objO4 = new m1e(b);
                    wceVar2.R0(objO4);
                }
                function1 = (Function1) objO4;
                wceVar2.w(z);
            } else {
                wceVar2.F0(-1494272172);
                wceVar2.w(z);
                function1 = (Function1) dfhVar;
            }
            Function1 function6 = function1;
            if (zbeVar2 == null) {
                wceVar2.F0(922317253);
            } else {
                wceVar2.F0(922317254);
                boolean zJ2 = wceVar2.j(zbeVar2);
                Object objO5 = wceVar2.o0();
                if (zJ2 || objO5 == pk5Var3) {
                    rud rudVar2 = new rud(1, zbeVar2, zbe.class, "setTourControlsShown", "setTourControlsShown(Z)V", 0, (byte) 9);
                    wceVar2.R0(rudVar2);
                    objO5 = rudVar2;
                }
                dfhVar2 = (dfh) objO5;
            }
            wceVar2.w(z);
            if (dfhVar2 == null) {
                wceVar2.F0(922352036);
                Object objO6 = wceVar2.o0();
                if (objO6 == pk5Var3) {
                    objO6 = new m1e((byte) 6);
                    wceVar2.R0(objO6);
                }
                function2 = (Function1) objO6;
                wceVar2.w(z);
            } else {
                wceVar2.F0(-1494269191);
                wceVar2.w(z);
                function2 = (Function1) dfhVar2;
            }
            Function1 function7 = function2;
            boolean z6 = (i2 == 4 || wceVar2.j(s9eVar)) ? true : z;
            Object objO7 = wceVar2.o0();
            if (z6 || objO7 == pk5Var3) {
                s9eVar2 = s9eVar;
                objO7 = new rud(1, s9eVar2, s9e.class, "onGalleryUiEvent", "onGalleryUiEvent(Lcom/alltrails/gallery/ui/galleryevents/GalleryUiEvent;)V", 0, (byte) 10);
                wceVar2.R0(objO7);
            } else {
                s9eVar2 = s9eVar;
            }
            Function1 function8 = (Function1) ((dfh) objO7);
            boolean z7 = (i2 == 4 || wceVar2.j(s9eVar2)) ? true : z;
            Object objO8 = wceVar2.o0();
            if (z7 || objO8 == pk5Var3) {
                objO8 = new rud(1, s9eVar2, s9e.class, "onGalleryToolbarUiEvent", "onGalleryToolbarUiEvent(Lcom/alltrails/gallery/ui/toolbarevents/GalleryToolbarUiEvent;)V", 0, (byte) 11);
                wceVar2.R0(objO8);
            }
            Function1 function9 = (Function1) ((dfh) objO8);
            l18 l18VarR1 = s9eVar2.r1();
            String strG5 = s9eVar2.g5();
            boolean z8 = (i2 == 4 || wceVar2.j(s9eVar2)) ? true : z;
            Object objO9 = wceVar2.o0();
            if (z8 || objO9 == pk5Var3) {
                objO9 = new rud(1, s9eVar2, s9e.class, "updateAddPhotoIconVisibility", "updateAddPhotoIconVisibility(Z)V", 0, (byte) 2);
                wceVar2.R0(objO9);
            }
            Function1 function10 = (Function1) ((dfh) objO9);
            boolean z9 = (i2 == 4 || wceVar2.j(s9eVar2)) ? true : z;
            Object objO10 = wceVar2.o0();
            if (z9 || objO10 == pk5Var3) {
                objO10 = new rud(1, s9eVar2, s9e.class, "updateLayoutIconVisibility", "updateLayoutIconVisibility(Z)V", 0, (byte) 3);
                wceVar2.R0(objO10);
            }
            Function1 function11 = (Function1) ((dfh) objO10);
            boolean z10 = (i2 == 4 || wceVar2.j(s9eVar2)) ? true : z;
            Object objO11 = wceVar2.o0();
            if (z10 || objO11 == pk5Var3) {
                objO11 = new rud(1, s9eVar2, s9e.class, "onAnalyticEvent", "onAnalyticEvent(Lcom/alltrails/gallery/ui/analytics/GalleryAnalyticUiEvent;)V", 0, (byte) 4);
                wceVar2.R0(objO11);
            }
            Function1 function12 = (Function1) ((dfh) objO11);
            boolean z11 = (i2 == 4 || wceVar2.j(s9eVar2)) ? true : z;
            Object objO12 = wceVar2.o0();
            if (z11 || objO12 == pk5Var3) {
                objO12 = new rud(1, s9eVar2, s9e.class, "updateShouldShowAddPhotoSuccessToast", "updateShouldShowAddPhotoSuccessToast(Z)V", 0, (byte) 5);
                wceVar2.R0(objO12);
            }
            Function1 function13 = (Function1) ((dfh) objO12);
            if (i2 != 4 && !wceVar2.j(s9eVar2)) {
                z2 = z;
            }
            Object objO13 = wceVar2.o0();
            if (z2 || objO13 == pk5Var3) {
                objO13 = new ojd(s9eVar2, (byte) 5);
                wceVar2.R0(objO13);
            }
            wceVar = wceVar2;
            i(pceVar, j8zVar2, function0, function3, function4, function5, function6, function7, function8, function9, aquVar, el20Var, dojVar, l18VarR1, strG5, function10, function11, function12, function13, (Function1) objO13, wceVar, i4 & 896, (i4 >> 9) & 1022);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g34((Object) s9eVar, (Object) zbeVar, function0, (Object) aquVar, (Object) el20Var, (Object) dojVar, i, (byte) 1);
        }
    }

    public static Uri h0(Context context, yvp yvpVar, Uri uri) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        String permissionString = yvpVar.b.getPermissionString();
        if (Intrinsics.f(uri.getAuthority(), LinkHeader.Parameters.Media) && szr.n(context, permissionString) == 0) {
            return MediaStore.setRequireOriginal(uri);
        }
        return null;
    }

    public static final void i(final pce pceVar, final j8z j8zVar, final Function0 function0, final Function0 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final Function1 function7, final aqu aquVar, final el20 el20Var, final doj dojVar, final l18 l18Var, final String str, final Function1 function8, final Function1 function9, final Function1 function10, final Function1 function11, final Function1 function12, rk5 rk5Var, final int i, final int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1479223026);
        int i4 = i | (wceVar2.h(pceVar) ? 4 : 2) | (wceVar2.h(j8zVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192);
        boolean zJ = wceVar2.j(function3);
        int i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i6 = i4 | (zJ ? 131072 : 65536) | (wceVar2.j(function4) ? 1048576 : 524288) | (wceVar2.j(function5) ? 8388608 : 4194304) | (wceVar2.j(function6) ? 67108864 : 33554432) | (wceVar2.j(function7) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar2.j(aquVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(el20Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(dojVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar2.h(l18Var) : wceVar2.j(l18Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(str) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (wceVar2.j(function8)) {
                i5 = 131072;
            }
            i3 |= i5;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar2.j(function9) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar2.j(function10) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= wceVar2.j(function11) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar2.j(function12) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i3 & 306783379) == 306783378) ? false : true)) {
            Unit unit = Unit.a;
            boolean z = (i3 & 29360128) == 8388608;
            Object objO0 = wceVar2.o0();
            boolean z2 = z;
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hv1((byte) 6, null, function10);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            boolean z3 = pceVar != null;
            View view = (View) wceVar2.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ2 = wceVar2.j(view);
            Object objO1 = wceVar2.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new p9e(view, (byte) 0);
                wceVar2.R0(objO1);
            }
            wceVar2.l0((Function0) objO1);
            Boolean boolValueOf = Boolean.valueOf(z3);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new m1e((byte) 7);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            oo3.b(boolValueOf, null, (Function1) objO2, null, "gallery-intro", null, szr.K(-473002671, wceVar, new a4e() { // from class: q9e
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ic1) obj).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= ((wce) rk5Var2).i(zBooleanValue) ? 32 : 16;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (!wceVar3.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                        wceVar3.w0();
                    } else if (zBooleanValue) {
                        wceVar3.F0(710969833);
                        pce pceVar2 = pceVar;
                        pceVar2.getClass();
                        j61.k(pceVar2, j8zVar, function0, function1, function2, function3, function4, function5, function6, function7, aquVar, el20Var, dojVar, l18Var, function8, function9, function10, function11, function12, wceVar3, 0);
                        wceVar3.w(false);
                    } else {
                        if (zBooleanValue) {
                            throw yjx.p(wceVar3, 710968624, false);
                        }
                        wceVar3.F0(711007054);
                        j61.l(str, wceVar3, 0);
                        wceVar3.w(false);
                    }
                    return Unit.a;
                }
            }), wceVar, 1597824, 42);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(j8zVar, function0, function1, function2, function3, function4, function5, function6, function7, aquVar, el20Var, dojVar, l18Var, str, function8, function9, function10, function11, function12, i, i2) { // from class: r9e
                public final /* synthetic */ j8z c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ Function1 k;
                public final /* synthetic */ aqu l;
                public final /* synthetic */ el20 m;
                public final /* synthetic */ doj n;
                public final /* synthetic */ l18 o;
                public final /* synthetic */ String p;
                public final /* synthetic */ Function1 q;
                public final /* synthetic */ Function1 r;
                public final /* synthetic */ Function1 s;
                public final /* synthetic */ Function1 t;
                public final /* synthetic */ Function1 u;
                public final /* synthetic */ int v;

                {
                    this.v = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    int iI1 = p45.i0(this.v);
                    j61.i(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i0(bal balVar) {
        balVar.getClass();
        a4a a4aVar = a4a.a;
        boolean z = true;
        byte b = 0;
        boolean z2 = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-post-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            a9o a9oVarM = balVar.m();
            u0v u0vVar = new u0v(balVar, b);
            d9o d9oVar = (d9o) a9oVarM;
            d9oVar.getClass();
            d9oVar.f = u0vVar;
            a9o a9oVarM2 = balVar.m();
            ptr ptrVar = ((zs5) balVar.o()).l;
            String str = ((zs5) balVar.o()).x;
            if (str != null && str.length() != 0) {
                z = false;
            }
            zdk zdkVar = ((zs5) balVar.o()).w;
            al3 al3Var = ((zs5) balVar.o()).k;
            d9o d9oVar2 = (d9o) a9oVarM2;
            d9oVar2.getClass();
            ptrVar.getClass();
            zdkVar.getClass();
            al3Var.getClass();
            d9oVar2.h = ptrVar;
            d9oVar2.k = z;
            d9oVar2.g = zdkVar;
            d9oVar2.i = al3Var;
            ((zxg) ((blg) balVar.g()).a).c = new u0v(balVar, (byte) 4);
            ov9 ov9VarL = balVar.l();
            if (ov9VarL != null) {
                hsp hspVar = (hsp) ov9VarL.h;
                euw euwVar = ((d9o) balVar.m()).l;
                lju ljuVar = new lju(hspVar, (byte) 12);
                euwVar.getClass();
                euwVar.d = ljuVar;
            }
            j7a j7aVar = ((ktp) balVar.n()).f;
            j7aVar.e.a.submit(new ig5((Object) j7aVar, (byte) 22)).getClass();
            skd skdVar = ((d9o) balVar.m()).m;
            u0v u0vVar2 = new u0v(balVar, (byte) 5);
            skdVar.getClass();
            skdVar.d = u0vVar2;
            ((rua) balVar.h()).f.e = new fru(0, (qsv) balVar.i().d, isv.class, "onSessionDataUpdate", "onSessionDataUpdate()V", 0, (byte) 16);
            ufy ufyVar = ((rua) balVar.h()).f;
            Object obj = balVar.d().b;
            ufyVar.getClass();
            a9o a9oVarM3 = balVar.m();
            zrv zrvVarL = balVar.i().l();
            d9o d9oVar3 = (d9o) a9oVarM3;
            d9oVar3.getClass();
            zrvVarL.getClass();
            d9oVar3.d = zrvVarL;
            a9o a9oVarM4 = balVar.m();
            u0v u0vVar3 = new u0v(balVar, (byte) 6);
            d9o d9oVar4 = (d9o) a9oVarM4;
            d9oVar4.getClass();
            d9oVar4.e = u0vVar3;
            ((qsv) balVar.i().d).l();
            Unit unit = Unit.a;
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "post-init");
            if (z2) {
                Trace.endSection();
            }
        }
    }

    public static final Unit j(View view) {
        Window window;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static final void j0(bal balVar) {
        balVar.getClass();
        stg stgVar = (stg) balVar.d().b;
        zbh zbhVar = (zbh) stgVar.b(tos.a.b(zbh.class));
        if (zbhVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = zbhVar.l;
            ary aryVarQ = balVar.q();
            if (aryVarQ != null) {
                copyOnWriteArrayList.add(aryVarQ);
            }
            rej rejVar = (rej) balVar.k().c;
            rejVar.getClass();
            copyOnWriteArrayList.add(rejVar);
            copyOnWriteArrayList.add((qsv) balVar.i().d);
            copyOnWriteArrayList.add((op6) balVar.r().e);
            ov9 ov9VarL = balVar.l();
            if (ov9VarL != null) {
                copyOnWriteArrayList.add((ltp) ov9VarL.g);
            }
        }
        vy2 vy2VarA = balVar.b().a(da30.f);
        vy2VarA.a.submit(new w0v(balVar, stgVar, (byte) 0)).getClass();
    }

    /* JADX WARN: Code duplicated, block: B:116:0x021e  */
    /* JADX WARN: Code duplicated, block: B:119:0x023b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x023d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0245  */
    /* JADX WARN: Code duplicated, block: B:123:0x0247  */
    /* JADX WARN: Code duplicated, block: B:127:0x026c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x026e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:135:0x028f  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:154:0x038a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0396  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:159:0x03af  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:163:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:166:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:176:0x0413  */
    /* JADX WARN: Code duplicated, block: B:179:0x0427  */
    /* JADX WARN: Code duplicated, block: B:180:0x0429  */
    /* JADX WARN: Code duplicated, block: B:183:0x0431 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x0433  */
    /* JADX WARN: Code duplicated, block: B:187:0x0447  */
    /* JADX WARN: Code duplicated, block: B:188:0x0449  */
    /* JADX WARN: Code duplicated, block: B:191:0x0452  */
    /* JADX WARN: Code duplicated, block: B:192:0x0454  */
    /* JADX WARN: Code duplicated, block: B:195:0x045a  */
    /* JADX WARN: Code duplicated, block: B:196:0x045c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0465  */
    /* JADX WARN: Code duplicated, block: B:200:0x0467  */
    /* JADX WARN: Code duplicated, block: B:203:0x0470 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0477  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:210:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:219:0x04de  */
    /* JADX WARN: Code duplicated, block: B:221:0x04e2  */
    public static final void k(final pce pceVar, final j8z j8zVar, final Function0 function0, final Function0 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final Function1 function7, final aqu aquVar, final el20 el20Var, final doj dojVar, final l18 l18Var, final Function1 function8, final Function1 function9, final Function1 function10, Function1 function11, final Function1 function12, rk5 rk5Var, final int i) {
        wce wceVar;
        boolean z;
        boolean z2;
        Object objO0;
        uhl uhlVar;
        boolean zH;
        Object objO1;
        boolean z3;
        final boolean zBooleanValue;
        boolean zI;
        Object objO2;
        byte b;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zI2;
        Object objO3;
        Object objO4;
        Object objO5;
        o7l o7lVarF;
        int i2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean zI3;
        Object objO6;
        final u7e u7eVar;
        o7l o7lVar;
        boolean z11;
        boolean z12;
        Object objO7;
        boolean z13;
        Object objO8;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objO9;
        pce pceVar2;
        boolean z19;
        Object objO10;
        enl enlVar;
        Function1 function13 = function11;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-648671804);
        int i3 = i | (wceVar2.h(pceVar) ? 4 : 2) | (wceVar2.h(j8zVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192);
        boolean zJ = wceVar2.j(function3);
        int i4 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i5 = i3 | (zJ ? 131072 : 65536) | (wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function5) ? 8388608 : 4194304) | (wceVar2.j(function6) ? 67108864 : 33554432) | (wceVar2.j(function7) ? 536870912 : 268435456);
        int i6 = (wceVar2.j(aquVar) ? 4 : 2) | (wceVar2.j(el20Var) ? 32 : 16) | (wceVar2.j(dojVar) ? 256 : 128) | (wceVar2.h(l18Var) ? 2048 : 1024) | (wceVar2.j(function8) ? 16384 : 8192);
        if (wceVar2.j(function9)) {
            i4 = 131072;
        }
        int i7 = i6 | i4 | (wceVar2.j(function10) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function13) ? 8388608 : 4194304) | (wceVar2.j(function12) ? 67108864 : 33554432);
        if (wceVar2.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 38347923) == 38347922) ? false : true)) {
            Object objO11 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO11 == pk5Var) {
                objO11 = b.a(0.0f);
                wceVar2.R0(objO11);
            }
            fqw fqwVar = (fqw) objO11;
            u7e u7eVar2 = (u7e) wceVar2.n(q5j.a);
            Unit unit = Unit.a;
            int i8 = i5 & 14;
            boolean zJ2 = wceVar2.j(u7eVar2) | (i8 == 4);
            Object objO12 = wceVar2.o0();
            Continuation continuation = null;
            if (zJ2 || objO12 == pk5Var) {
                objO12 = new hkd(u7eVar2, pceVar, continuation, (byte) 11);
                wceVar2.R0(objO12);
            }
            isg.k(wceVar2, unit, (Function2) objO12);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarD);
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
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            final dol dolVarP = ghj.P(new vwl[0], wceVar2);
            float fR0 = ln1.r0(fqwVar.g(), wceVar2) + 16.0f;
            uhl uhlVarC = chj.C(dolVarP, wceVar2);
            nml nmlVar = (nml) uhlVarC.getValue();
            String str = (nmlVar == null || (enlVar = nmlVar.c) == null) ? null : (String) enlVar.c.e;
            if (Intrinsics.f(str, "individual_photo_destination?PhotoUrlArg={PhotoUrlArg}&UserProfilePhotoThumbnailUrlArg={UserProfilePhotoThumbnailUrlArg}&UserFirstNameArg={UserFirstNameArg}&UserLastNameArg={UserLastNameArg}&DateArg={DateArg}&DescriptionArg={DescriptionArg}&PhotoIdArg={PhotoIdArg}&UserIdArg={UserIdArg}&TrailSlugArg={TrailSlugArg}&TrailIdArg={TrailIdArg}")) {
                z = false;
            } else {
                if (str != null) {
                    z = false;
                    if (c.t(str, "swipeable_photos_destination", false)) {
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = b.d(Boolean.FALSE, vlf.t);
                        wceVar2.R0(objO0);
                    }
                    uhlVar = (uhl) objO0;
                    zH = wceVar2.h((nml) uhlVarC.getValue());
                    objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        if (dolVarP.b.o() == null) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        objO1 = Boolean.valueOf(z3);
                        wceVar2.R0(objO1);
                    }
                    zBooleanValue = ((Boolean) objO1).booleanValue();
                    zI = wceVar2.i(pceVar.e) | wceVar2.i(pceVar.j);
                    objO2 = wceVar2.o0();
                    b = 14;
                    if (zI || objO2 == pk5Var) {
                        objO2 = pqw.b(new s7c(pceVar, b));
                        wceVar2.R0(objO2);
                    }
                    if (!((Boolean) ((w5x) objO2).getValue()).booleanValue() || pceVar.k) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    Boolean boolValueOf2 = Boolean.valueOf(z4);
                    boolean zI4 = wceVar2.i(z4);
                    z5 = z4;
                    if ((i7 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z20 = zI4 | z6;
                    if ((i7 & 458752) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI2 = z20 | z7 | wceVar2.i(z2);
                    objO3 = wceVar2.o0();
                    if (zI2 || objO3 == pk5Var) {
                        objO3 = new q93(z5, function8, function9, z2, null, (byte) 2);
                        wceVar2.R0(objO3);
                    }
                    isg.m(boolValueOf, boolValueOf2, (Function2) objO3, wceVar2);
                    i8e i8eVar = pceVar.a.a;
                    tfg tfgVar = pceVar.b;
                    int i9 = pceVar.d;
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new edc(uhlVar, (byte) 1);
                        wceVar2.R0(objO4);
                    }
                    int i10 = i7 << 18;
                    int i11 = i7 >> 15;
                    yqk.f(i8eVar, tfgVar, i9, function3, dolVarP, fR0, aquVar, el20Var, l18Var, dojVar, function6, function10, (Function1) objO4, function12, wceVar2, ((i5 >> 6) & 7168) | (i10 & 3670016) | (i10 & 29360128) | ((i7 << 15) & 234881024) | ((i7 << 21) & 1879048192), ((i5 >> 24) & 14) | 384 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 7168));
                    obe obeVar = pceVar.a;
                    WeakHashMap weakHashMap = p530.x;
                    o7l o7lVarE = phw.e(ut3.G0(ut3.J0(l7lVar, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).d(), 0.0f, 0.0f, 13), 24.0f, 8.0f), 1.0f);
                    ka3 ka3Var = jy9.d;
                    fk3 fk3Var = fk3.a;
                    o7l o7lVarA = fk3Var.a(o7lVarE, ka3Var);
                    objO5 = wceVar2.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new rc1(fqwVar, (byte) 3);
                        wceVar2.R0(objO5);
                    }
                    o7lVarF = eo1.F(o7lVarA, (Function1) objO5);
                    boolean zI5 = wceVar2.i(zBooleanValue) | wceVar2.j(u7eVar2);
                    i2 = i7 & 3670016;
                    if (i2 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z21 = zI5 | z8;
                    if (i8 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z22 = z21 | z9;
                    if ((i5 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI3 = z10 | z22 | wceVar2.i(z2) | wceVar2.j(dolVarP);
                    objO6 = wceVar2.o0();
                    if (!zI3 || objO6 == pk5Var) {
                        u7eVar = u7eVar2;
                        o7lVar = o7lVarF;
                        final boolean z23 = z2;
                        Function0 function14 = new Function0() { // from class: m9e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                boolean z24 = zBooleanValue;
                                u7e u7eVar3 = u7eVar;
                                Function1 function15 = function10;
                                if (z24) {
                                    u7eVar3.getClass();
                                    function15.invoke(new j7e(u7eVar3.a, pceVar.a.a));
                                    Unit unit2 = Unit.a;
                                    function0.invoke();
                                } else {
                                    if (z23) {
                                        u7eVar3.getClass();
                                        function15.invoke(new i7e(u7eVar3.a));
                                        Unit unit3 = Unit.a;
                                    }
                                    dolVarP.e();
                                }
                                return Unit.a;
                            }
                        };
                        z11 = zBooleanValue;
                        z12 = z23;
                        wceVar2.R0(function14);
                        objO6 = function14;
                    } else {
                        u7eVar = u7eVar2;
                        o7lVar = o7lVarF;
                        z11 = zBooleanValue;
                        z12 = z2;
                    }
                    Function0 function15 = (Function0) objO6;
                    objO7 = wceVar2.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new bwc((byte) 18);
                        wceVar2.R0(objO7);
                    }
                    Function0 function16 = (Function0) objO7;
                    if ((r17 & 1879048192) == 536870912) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objO8 = wceVar2.o0();
                    if (z13 || objO8 == pk5Var) {
                        objO8 = new kp5(function7, (byte) 23);
                        wceVar2.R0(objO8);
                    }
                    Function0 function17 = (Function0) objO8;
                    if ((r17 & 3670016) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean zJ3 = z14 | wceVar2.j(u7eVar);
                    if (i2 == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    boolean z24 = zJ3 | z15;
                    if (i8 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z25 = z24 | z16;
                    if ((i5 & 7168) == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = z25 | z17;
                    objO9 = wceVar2.o0();
                    if (!z18 || objO9 == pk5Var) {
                        n9e n9eVar = new n9e(function4, u7eVar, function1, function10, pceVar);
                        pceVar2 = pceVar;
                        wceVar2.R0(n9eVar);
                        objO9 = n9eVar;
                    } else {
                        pceVar2 = pceVar;
                    }
                    k4q.g(obeVar, z11, function15, function16, function17, (Function0) objO9, o7lVar, wceVar2, 3072);
                    boolean z26 = pceVar2.f;
                    if ((i7 & 29360128) == 8388608) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    objO10 = wceVar2.o0();
                    if (!z19 || objO10 == pk5Var) {
                        function13 = function11;
                        objO10 = new kp5(function13, (byte) 24);
                        wceVar2.R0(objO10);
                    } else {
                        function13 = function11;
                    }
                    ka3 ka3Var2 = jy9.j;
                    pgj.v(0, wceVar2, ut3.J0(fk3Var.a(l7lVar, ka3Var2), 0.0f, 0.0f, 0.0f, 84.0f, 7), (Function0) objO10, z26);
                    boolean z27 = (z12 && pceVar2.l) || pceVar2.i;
                    o7l o7lVarJ0 = ut3.J0(fk3Var.a(l7lVar, ka3Var2), 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7);
                    wceVar = wceVar2;
                    j740.g(z27, o7lVarJ0, null, null, null, szr.K(1078954786, wceVar, new rsb(pceVar2, j8zVar, dolVarP, function10, u7eVar, function2, function4, function5, function6, uhlVar, (byte) 1)), wceVar, 196608, 28);
                    wceVar.w(true);
                } else {
                    z = false;
                }
                z2 = z;
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                zH = wceVar2.h((nml) uhlVarC.getValue());
                objO1 = wceVar2.o0();
                if (zH) {
                    if (dolVarP.b.o() == null) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    objO1 = Boolean.valueOf(z3);
                    wceVar2.R0(objO1);
                } else {
                    if (dolVarP.b.o() == null) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    objO1 = Boolean.valueOf(z3);
                    wceVar2.R0(objO1);
                }
                zBooleanValue = ((Boolean) objO1).booleanValue();
                zI = wceVar2.i(pceVar.e) | wceVar2.i(pceVar.j);
                objO2 = wceVar2.o0();
                b = 14;
                if (zI) {
                    objO2 = pqw.b(new s7c(pceVar, b));
                    wceVar2.R0(objO2);
                } else {
                    objO2 = pqw.b(new s7c(pceVar, b));
                    wceVar2.R0(objO2);
                }
                if (((Boolean) ((w5x) objO2).getValue()).booleanValue()) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                Boolean boolValueOf3 = Boolean.valueOf(z2);
                Boolean boolValueOf4 = Boolean.valueOf(z4);
                boolean zI6 = wceVar2.i(z4);
                z5 = z4;
                if ((i7 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z28 = zI6 | z6;
                if ((i7 & 458752) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI2 = z28 | z7 | wceVar2.i(z2);
                objO3 = wceVar2.o0();
                if (zI2) {
                    objO3 = new q93(z5, function8, function9, z2, null, (byte) 2);
                    wceVar2.R0(objO3);
                } else {
                    objO3 = new q93(z5, function8, function9, z2, null, (byte) 2);
                    wceVar2.R0(objO3);
                }
                isg.m(boolValueOf3, boolValueOf4, (Function2) objO3, wceVar2);
                i8e i8eVar2 = pceVar.a.a;
                tfg tfgVar2 = pceVar.b;
                int i12 = pceVar.d;
                objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new edc(uhlVar, (byte) 1);
                    wceVar2.R0(objO4);
                }
                int i13 = i7 << 18;
                int i14 = i7 >> 15;
                yqk.f(i8eVar2, tfgVar2, i12, function3, dolVarP, fR0, aquVar, el20Var, l18Var, dojVar, function6, function10, (Function1) objO4, function12, wceVar2, ((i5 >> 6) & 7168) | (i13 & 3670016) | (i13 & 29360128) | ((i7 << 15) & 234881024) | ((i7 << 21) & 1879048192), ((i5 >> 24) & 14) | 384 | (i14 & SyslogConstants.LOG_ALERT) | (i14 & 7168));
                obe obeVar2 = pceVar.a;
                WeakHashMap weakHashMap2 = p530.x;
                o7l o7lVarE2 = phw.e(ut3.G0(ut3.J0(l7lVar, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).d(), 0.0f, 0.0f, 13), 24.0f, 8.0f), 1.0f);
                ka3 ka3Var3 = jy9.d;
                fk3 fk3Var2 = fk3.a;
                o7l o7lVarA2 = fk3Var2.a(o7lVarE2, ka3Var3);
                objO5 = wceVar2.o0();
                if (objO5 == pk5Var) {
                    objO5 = new rc1(fqwVar, (byte) 3);
                    wceVar2.R0(objO5);
                }
                o7lVarF = eo1.F(o7lVarA2, (Function1) objO5);
                boolean zI7 = wceVar2.i(zBooleanValue) | wceVar2.j(u7eVar2);
                i2 = i7 & 3670016;
                if (i2 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z29 = zI7 | z8;
                if (i8 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z210 = z29 | z9;
                if ((i5 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI3 = z10 | z210 | wceVar2.i(z2) | wceVar2.j(dolVarP);
                objO6 = wceVar2.o0();
                if (zI3) {
                    u7eVar = u7eVar2;
                    o7lVar = o7lVarF;
                    final boolean z211 = z2;
                    Function0 function18 = new Function0() { // from class: m9e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            boolean z212 = zBooleanValue;
                            u7e u7eVar3 = u7eVar;
                            Function1 function19 = function10;
                            if (z212) {
                                u7eVar3.getClass();
                                function19.invoke(new j7e(u7eVar3.a, pceVar.a.a));
                                Unit unit2 = Unit.a;
                                function0.invoke();
                            } else {
                                if (z211) {
                                    u7eVar3.getClass();
                                    function19.invoke(new i7e(u7eVar3.a));
                                    Unit unit3 = Unit.a;
                                }
                                dolVarP.e();
                            }
                            return Unit.a;
                        }
                    };
                    z11 = zBooleanValue;
                    z12 = z211;
                    wceVar2.R0(function18);
                    objO6 = function18;
                } else {
                    u7eVar = u7eVar2;
                    o7lVar = o7lVarF;
                    final boolean z212 = z2;
                    Function0 function19 = new Function0() { // from class: m9e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            boolean z213 = zBooleanValue;
                            u7e u7eVar3 = u7eVar;
                            Function1 function110 = function10;
                            if (z213) {
                                u7eVar3.getClass();
                                function110.invoke(new j7e(u7eVar3.a, pceVar.a.a));
                                Unit unit2 = Unit.a;
                                function0.invoke();
                            } else {
                                if (z212) {
                                    u7eVar3.getClass();
                                    function110.invoke(new i7e(u7eVar3.a));
                                    Unit unit3 = Unit.a;
                                }
                                dolVarP.e();
                            }
                            return Unit.a;
                        }
                    };
                    z11 = zBooleanValue;
                    z12 = z212;
                    wceVar2.R0(function19);
                    objO6 = function19;
                }
                Function0 function110 = (Function0) objO6;
                objO7 = wceVar2.o0();
                if (objO7 == pk5Var) {
                    objO7 = new bwc((byte) 18);
                    wceVar2.R0(objO7);
                }
                Function0 function111 = (Function0) objO7;
                if ((r17 & 1879048192) == 536870912) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objO8 = wceVar2.o0();
                if (z13) {
                    objO8 = new kp5(function7, (byte) 23);
                    wceVar2.R0(objO8);
                } else {
                    objO8 = new kp5(function7, (byte) 23);
                    wceVar2.R0(objO8);
                }
                Function0 function112 = (Function0) objO8;
                if ((r17 & 3670016) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zJ4 = z14 | wceVar2.j(u7eVar);
                if (i2 == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                boolean z213 = zJ4 | z15;
                if (i8 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z214 = z213 | z16;
                if ((i5 & 7168) == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = z214 | z17;
                objO9 = wceVar2.o0();
                if (z18) {
                    n9e n9eVar2 = new n9e(function4, u7eVar, function1, function10, pceVar);
                    pceVar2 = pceVar;
                    wceVar2.R0(n9eVar2);
                    objO9 = n9eVar2;
                } else {
                    n9e n9eVar3 = new n9e(function4, u7eVar, function1, function10, pceVar);
                    pceVar2 = pceVar;
                    wceVar2.R0(n9eVar3);
                    objO9 = n9eVar3;
                }
                k4q.g(obeVar2, z11, function110, function111, function112, (Function0) objO9, o7lVar, wceVar2, 3072);
                boolean z215 = pceVar2.f;
                if ((i7 & 29360128) == 8388608) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                objO10 = wceVar2.o0();
                if (z19) {
                    function13 = function11;
                    objO10 = new kp5(function13, (byte) 24);
                    wceVar2.R0(objO10);
                } else {
                    function13 = function11;
                    objO10 = new kp5(function13, (byte) 24);
                    wceVar2.R0(objO10);
                }
                ka3 ka3Var4 = jy9.j;
                pgj.v(0, wceVar2, ut3.J0(fk3Var2.a(l7lVar, ka3Var4), 0.0f, 0.0f, 0.0f, 84.0f, 7), (Function0) objO10, z215);
                if (z12) {
                }
                o7l o7lVarJ1 = ut3.J0(fk3Var2.a(l7lVar, ka3Var4), 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7);
                wceVar = wceVar2;
                j740.g(z27, o7lVarJ1, null, null, null, szr.K(1078954786, wceVar, new rsb(pceVar2, j8zVar, dolVarP, function10, u7eVar, function2, function4, function5, function6, uhlVar, (byte) 1)), wceVar, 196608, 28);
                wceVar.w(true);
            }
            z2 = true;
            objO0 = wceVar2.o0();
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            zH = wceVar2.h((nml) uhlVarC.getValue());
            objO1 = wceVar2.o0();
            if (zH) {
                if (dolVarP.b.o() == null) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                objO1 = Boolean.valueOf(z3);
                wceVar2.R0(objO1);
            } else {
                if (dolVarP.b.o() == null) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                objO1 = Boolean.valueOf(z3);
                wceVar2.R0(objO1);
            }
            zBooleanValue = ((Boolean) objO1).booleanValue();
            zI = wceVar2.i(pceVar.e) | wceVar2.i(pceVar.j);
            objO2 = wceVar2.o0();
            b = 14;
            if (zI) {
                objO2 = pqw.b(new s7c(pceVar, b));
                wceVar2.R0(objO2);
            } else {
                objO2 = pqw.b(new s7c(pceVar, b));
                wceVar2.R0(objO2);
            }
            if (((Boolean) ((w5x) objO2).getValue()).booleanValue()) {
                z4 = true;
            } else {
                z4 = true;
            }
            Boolean boolValueOf5 = Boolean.valueOf(z2);
            Boolean boolValueOf6 = Boolean.valueOf(z4);
            boolean zI8 = wceVar2.i(z4);
            z5 = z4;
            if ((i7 & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z216 = zI8 | z6;
            if ((i7 & 458752) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            zI2 = z216 | z7 | wceVar2.i(z2);
            objO3 = wceVar2.o0();
            if (zI2) {
                objO3 = new q93(z5, function8, function9, z2, null, (byte) 2);
                wceVar2.R0(objO3);
            } else {
                objO3 = new q93(z5, function8, function9, z2, null, (byte) 2);
                wceVar2.R0(objO3);
            }
            isg.m(boolValueOf5, boolValueOf6, (Function2) objO3, wceVar2);
            i8e i8eVar3 = pceVar.a.a;
            tfg tfgVar3 = pceVar.b;
            int i15 = pceVar.d;
            objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = new edc(uhlVar, (byte) 1);
                wceVar2.R0(objO4);
            }
            int i16 = i7 << 18;
            int i17 = i7 >> 15;
            yqk.f(i8eVar3, tfgVar3, i15, function3, dolVarP, fR0, aquVar, el20Var, l18Var, dojVar, function6, function10, (Function1) objO4, function12, wceVar2, ((i5 >> 6) & 7168) | (i16 & 3670016) | (i16 & 29360128) | ((i7 << 15) & 234881024) | ((i7 << 21) & 1879048192), ((i5 >> 24) & 14) | 384 | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 7168));
            obe obeVar3 = pceVar.a;
            WeakHashMap weakHashMap3 = p530.x;
            o7l o7lVarE3 = phw.e(ut3.G0(ut3.J0(l7lVar, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).d(), 0.0f, 0.0f, 13), 24.0f, 8.0f), 1.0f);
            ka3 ka3Var5 = jy9.d;
            fk3 fk3Var3 = fk3.a;
            o7l o7lVarA3 = fk3Var3.a(o7lVarE3, ka3Var5);
            objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new rc1(fqwVar, (byte) 3);
                wceVar2.R0(objO5);
            }
            o7lVarF = eo1.F(o7lVarA3, (Function1) objO5);
            boolean zI9 = wceVar2.i(zBooleanValue) | wceVar2.j(u7eVar2);
            i2 = i7 & 3670016;
            if (i2 == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z217 = zI9 | z8;
            if (i8 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z218 = z217 | z9;
            if ((i5 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            zI3 = z10 | z218 | wceVar2.i(z2) | wceVar2.j(dolVarP);
            objO6 = wceVar2.o0();
            if (zI3) {
                u7eVar = u7eVar2;
                o7lVar = o7lVarF;
                final boolean z219 = z2;
                Function0 function113 = new Function0() { // from class: m9e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z2110 = zBooleanValue;
                        u7e u7eVar3 = u7eVar;
                        Function1 function114 = function10;
                        if (z2110) {
                            u7eVar3.getClass();
                            function114.invoke(new j7e(u7eVar3.a, pceVar.a.a));
                            Unit unit2 = Unit.a;
                            function0.invoke();
                        } else {
                            if (z219) {
                                u7eVar3.getClass();
                                function114.invoke(new i7e(u7eVar3.a));
                                Unit unit3 = Unit.a;
                            }
                            dolVarP.e();
                        }
                        return Unit.a;
                    }
                };
                z11 = zBooleanValue;
                z12 = z219;
                wceVar2.R0(function113);
                objO6 = function113;
            } else {
                u7eVar = u7eVar2;
                o7lVar = o7lVarF;
                final boolean z2110 = z2;
                Function0 function114 = new Function0() { // from class: m9e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z2111 = zBooleanValue;
                        u7e u7eVar3 = u7eVar;
                        Function1 function115 = function10;
                        if (z2111) {
                            u7eVar3.getClass();
                            function115.invoke(new j7e(u7eVar3.a, pceVar.a.a));
                            Unit unit2 = Unit.a;
                            function0.invoke();
                        } else {
                            if (z2110) {
                                u7eVar3.getClass();
                                function115.invoke(new i7e(u7eVar3.a));
                                Unit unit3 = Unit.a;
                            }
                            dolVarP.e();
                        }
                        return Unit.a;
                    }
                };
                z11 = zBooleanValue;
                z12 = z2110;
                wceVar2.R0(function114);
                objO6 = function114;
            }
            Function0 function115 = (Function0) objO6;
            objO7 = wceVar2.o0();
            if (objO7 == pk5Var) {
                objO7 = new bwc((byte) 18);
                wceVar2.R0(objO7);
            }
            Function0 function116 = (Function0) objO7;
            if ((r17 & 1879048192) == 536870912) {
                z13 = true;
            } else {
                z13 = false;
            }
            objO8 = wceVar2.o0();
            if (z13) {
                objO8 = new kp5(function7, (byte) 23);
                wceVar2.R0(objO8);
            } else {
                objO8 = new kp5(function7, (byte) 23);
                wceVar2.R0(objO8);
            }
            Function0 function117 = (Function0) objO8;
            if ((r17 & 3670016) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean zJ5 = z14 | wceVar2.j(u7eVar);
            if (i2 == 1048576) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean z2111 = zJ5 | z15;
            if (i8 == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z2112 = z2111 | z16;
            if ((i5 & 7168) == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = z2112 | z17;
            objO9 = wceVar2.o0();
            if (z18) {
                n9e n9eVar4 = new n9e(function4, u7eVar, function1, function10, pceVar);
                pceVar2 = pceVar;
                wceVar2.R0(n9eVar4);
                objO9 = n9eVar4;
            } else {
                n9e n9eVar5 = new n9e(function4, u7eVar, function1, function10, pceVar);
                pceVar2 = pceVar;
                wceVar2.R0(n9eVar5);
                objO9 = n9eVar5;
            }
            k4q.g(obeVar3, z11, function115, function116, function117, (Function0) objO9, o7lVar, wceVar2, 3072);
            boolean z2113 = pceVar2.f;
            if ((i7 & 29360128) == 8388608) {
                z19 = true;
            } else {
                z19 = false;
            }
            objO10 = wceVar2.o0();
            if (z19) {
                function13 = function11;
                objO10 = new kp5(function13, (byte) 24);
                wceVar2.R0(objO10);
            } else {
                function13 = function11;
                objO10 = new kp5(function13, (byte) 24);
                wceVar2.R0(objO10);
            }
            ka3 ka3Var6 = jy9.j;
            pgj.v(0, wceVar2, ut3.J0(fk3Var3.a(l7lVar, ka3Var6), 0.0f, 0.0f, 0.0f, 84.0f, 7), (Function0) objO10, z2113);
            if (z12) {
            }
            o7l o7lVarJ2 = ut3.J0(fk3Var3.a(l7lVar, ka3Var6), 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7);
            wceVar = wceVar2;
            j740.g(z27, o7lVarJ2, null, null, null, szr.K(1078954786, wceVar, new rsb(pceVar2, j8zVar, dolVarP, function10, u7eVar, function2, function4, function5, function6, uhlVar, (byte) 1)), wceVar, 196608, 28);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function1 function20 = function13;
            f6sVarE.d = new Function2(j8zVar, function0, function1, function2, function3, function4, function5, function6, function7, aquVar, el20Var, dojVar, l18Var, function8, function9, function10, function20, function12, i) { // from class: o9e
                public final /* synthetic */ j8z c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ Function1 k;
                public final /* synthetic */ aqu l;
                public final /* synthetic */ el20 m;
                public final /* synthetic */ doj n;
                public final /* synthetic */ l18 o;
                public final /* synthetic */ Function1 p;
                public final /* synthetic */ Function1 q;
                public final /* synthetic */ Function1 r;
                public final /* synthetic */ Function1 s;
                public final /* synthetic */ Function1 t;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    j61.k(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static void k0(Resources.Theme theme) {
        theme.rebase();
    }

    public static final void l(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1929094625);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (str == null) {
            wceVar.F0(1299504953);
            wceVar.w(false);
        } else {
            wceVar.F0(1299504954);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            float fA = gogVarJ.a();
            float fD = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp + gogVarJ.d() + fA + 48.0f;
            float f = fA + 24.0f;
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            pcgVar.g = str;
            pcgVar.o = eu3.ENABLED;
            rcg rcgVarA = pcgVar.a();
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            p45.c(rcgVarA, null, vbh.S(phw.g(phw.e(szr.V(l7lVar, szr.L(wceVar), 12), 1.0f), fD), mwr.n), null, ofj.g, wceVar, 1572912, 4024);
            coj.i(ut3.J0(fk3.a.a(l7lVar, jy9.j), 0.0f, 0.0f, 0.0f, f, 7), wceVar, 0);
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 6);
        }
    }

    public static final void l0(bal balVar) {
        balVar.getClass();
        a4a a4aVar = a4a.a;
        byte b = 1;
        byte b2 = 29;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-service-registration");
        }
        try {
            Context context = (Context) balVar.e().c;
            context.getClass();
            ((Application) context).registerActivityLifecycleCallbacks((x4x) balVar.p().f);
            euw euwVar = ((d9o) balVar.m()).l;
            cr4 cr4Var = ((blg) balVar.g()).b;
            xxg xxgVar = ((blg) balVar.g()).a;
            balVar.b().a(da30.f).a.scheduleWithFixedDelay(new h1(euwVar, cr4Var, xxgVar, b2), 30000L, 30000L, TimeUnit.MILLISECONDS);
            zsv zsvVar = ((rua) balVar.h()).d;
            obr obrVar = ((rua) balVar.h()).a;
            sll sllVar = new sll(balVar, b);
            zsvVar.getClass();
            zsvVar.c.add(sllVar);
            CopyOnWriteArraySet copyOnWriteArraySet = zsvVar.c;
            obrVar.a((ip1) balVar.p().d);
            ary aryVarQ = balVar.q();
            if (aryVarQ != null) {
                obrVar.a(aryVarQ);
                copyOnWriteArraySet.add(aryVarQ);
            }
            m92 m92Var = (m92) balVar.k().d;
            m92Var.getClass();
            copyOnWriteArraySet.add(m92Var);
            fej fejVar = (fej) balVar.k().b;
            fejVar.getClass();
            copyOnWriteArraySet.add(fejVar);
            Unit unit = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public static final void m(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1023279723);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarK = phw.k(l7lVar, f);
            owt owtVar = pwt.a;
            o7l o7lVarN = yg8.n(hzg.i(o7lVarK, owtVar), py8.d.d(wceVar), owtVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            ofj.p.o(new w8g(R.drawable.ic_denali_repeat), d6e.h(R.string.observation_tap_to_identify, "Resource(res=", ")"), ut3.F0(l7lVar, y29.A), m8g.ExtraSmall, l29.d, wceVar, 3072, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 4);
        }
    }

    public static void m0(MediaCodec mediaCodec) {
        mediaCodec.getClass();
        try {
            mediaCodec.stop();
            mediaCodec.release();
        } catch (Exception unused) {
            vil.a.getClass();
        }
    }

    public static final void n(agj agjVar, boolean z, float f, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        boolean z3;
        agjVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1654404920);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(agjVar) : wceVar.j(agjVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = agjVar.e;
            rcg rcgVarA = pcgVar.a();
            String str = agjVar.c;
            yh6 yh6Var = ofj.g;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            ka3 ka3Var2 = jy9.g;
            fk3 fk3Var = fk3.a;
            p45.c(rcgVarA, str, hzg.i(jq6.n(1.0f, fk3Var.a(o7lVarE2, ka3Var2), false), pwt.b(f)), null, yh6Var, wceVar, 1572864, 4024);
            if (agjVar.a()) {
                wceVar.F0(-1333780821);
                o7l o7lVarF0 = ut3.F0(fk3Var.a(l7lVar, ka3Var), 10.0f);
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
                if (z) {
                    wceVar.F0(-2046133510);
                    z3 = false;
                    m(wceVar, 0);
                    wceVar.w(false);
                } else {
                    z3 = false;
                    wceVar.F0(-2046073060);
                    z(wceVar, 0);
                    wceVar.w(false);
                }
                z2 = true;
                wceVar.w(true);
                wceVar.w(z3);
            } else {
                z2 = true;
                wceVar.F0(-1333468496);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new axn(agjVar, z, f, i);
        }
    }

    public static final String n0(Location location, boolean z) {
        Object fctVar;
        location.getClass();
        String strValueOf = String.valueOf(location.getLatitude());
        String strValueOf2 = String.valueOf(location.getLongitude());
        String strValueOf3 = String.valueOf(location.getAltitude());
        float accuracy = location.getAccuracy();
        Float fValueOf = Float.valueOf(location.getVerticalAccuracyMeters());
        String provider = z ? location.getProvider() : null;
        try {
            ect ectVar = gct.c;
            fctVar = Float.valueOf(location.getSpeed());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        Float f = (Float) fctVar;
        omv omvVar = new omv(strValueOf, strValueOf2, strValueOf3, accuracy, fValueOf, provider, f != null ? f.floatValue() : -1.0f, z ? Float.valueOf(location.getSpeedAccuracyMetersPerSecond()) : null, z ? Long.valueOf(location.getElapsedRealtimeNanos()) : null, (!z || Build.VERSION.SDK_INT < 29) ? null : Long.valueOf(new BigDecimal(location.getElapsedRealtimeUncertaintyNanos()).setScale(0, RoundingMode.HALF_UP).longValue()), location.getTime(), z ? Float.valueOf(location.getBearing()) : null, z ? Float.valueOf(location.getBearingAccuracyDegrees()) : null);
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        return t8hVar.c(omv.Companion.serializer(), omvVar);
    }

    public static final void o(agj agjVar, boolean z, Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1825618192);
        int i2 = i | (wceVar.h(agjVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String str = agjVar.d;
            String str2 = agjVar.c;
            String strConcat = str != null ? ", ".concat(str) : "";
            String strD = null;
            String strB = str2 != null ? d6e.B(str2, ServerSentEventKt.SPACE, strConcat) : null;
            if (strB == null) {
                wceVar.F0(2072433885);
                strB = uq50.d0(wceVar, R.string.observation_result_not_identified_content_description) + ServerSentEventKt.SPACE + strConcat;
                wceVar.w(false);
            } else {
                wceVar.F0(2072432025);
                wceVar.w(false);
            }
            if (str2 == null) {
                wceVar.F0(-178784344);
                wceVar.w(false);
            } else {
                strD = hza.d(wceVar, -178784343, R.string.observation_open_result_click_action, wceVar, false);
            }
            if (strD == null) {
                strD = hza.d(wceVar, -178676494, R.string.observation_identify_button, wceVar, false);
            } else {
                wceVar.F0(2072442504);
                wceVar.w(false);
            }
            String str3 = strD;
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new k6k(function0, (byte) 24);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(l7lVar, false, str3, null, (Function0) objO0, 13);
            boolean zH = wceVar.h(strB);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new nln(strB, (byte) 3);
                wceVar.R0(objO1);
            }
            o7l o7lVarB = yhv.b(o7lVarC, (Function1) objO1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            zfx.b.getClass();
            int i3 = i2 & 126;
            n(agjVar, z, y29.p, wceVar, i3);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            p(agjVar, z, wceVar, i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) agjVar, z, (Object) function0, i, (byte) 24);
        }
    }

    public static void o0(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static final void p(agj agjVar, boolean z, rk5 rk5Var, int i) {
        byte b;
        cpy bpyVar;
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1489053716);
        int i2 = (wceVar.h(agjVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            String str = agjVar.c;
            if (str != null) {
                bpyVar = new apy(str);
            } else {
                bpyVar = (z && agjVar.a()) ? new bpy(R.string.observation_tap_to_identify) : new bpy(R.string.observation_waiting_for_signal);
            }
            cpy cpyVar = bpyVar;
            viy viyVar = viy.Size150;
            if (agjVar.a()) {
                mx8 mx8Var = zfx.a;
                ufxVar = o29.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = l29.d;
            }
            zfx.b.getClass();
            vlfVar.J(cpyVar, ut3.H0(l7lVar, 0.0f, y29.A, 1), null, ufxVar, viyVar, 2, 0, null, null, null, wceVar, 221184, 964);
            String str2 = agjVar.d;
            if (str2 == null) {
                wceVar.F0(-1336098099);
                wceVar.w(false);
            } else {
                vlfVar.t(jg3.d(wceVar, -1336098098, str2), uiy.Size50, null, false, null, null, null, o29.d, null, null, 2, 0, null, 0, wceVar, 48, 48, 30460);
                wceVar = wceVar;
                wceVar.w(false);
            }
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ah8(agjVar, z, i, b);
        }
    }

    public static void p0(AudioAttributes.Builder builder) {
        builder.setAllowedCapturePolicy(1);
    }

    public static final void q(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        bx8 bx8Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(556205884);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.D;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, f, 0.0f, f, 5), y29.G, 0.0f, 2);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            vlf vlfVar = vlf.j;
            String strD0 = uq50.d0(wceVar, R.string.observation_close_logbook_content_description);
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8Var = bx8.l;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.D;
            }
            a8g a8gVar = a8g.SMALL;
            String strD1 = uq50.d0(wceVar, R.string.observation_close_logbook_click_action);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new s2n((byte) 25);
                wceVar.R0(objO0);
            }
            vlfVar.r(bx8Var, strD0, strD1, yhv.c(l7lVar, false, (Function1) objO0), false, a8gVar, null, null, function1, wceVar, ((i2 << 18) & 234881024) | 196608, 208);
            vlf vlfVar2 = vlf.u;
            bpy bpyVar = new bpy(R.string.observation_logbook_button_explore);
            riy riyVar = riy.Size200;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new s2n((byte) 26);
                wceVar.R0(objO1);
            }
            vlfVar2.y(bpyVar, yhv.c(l7lVar, false, (Function1) objO1), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            String strD2 = uq50.d0(wceVar, R.string.observation_upload_content_description);
            w8g w8gVar = new w8g(R.drawable.ic_denali_image_plus);
            String strD3 = uq50.d0(wceVar, R.string.observation_upload_click_action);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new s2n((byte) 27);
                wceVar.R0(objO2);
            }
            vlfVar.r(w8gVar, strD2, strD3, yhv.c(l7lVar, false, (Function1) objO2), false, a8gVar, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 196608, 208);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh8(z, function0, function1, i, (byte) 3);
        }
    }

    public static void q0(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static final void r(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-77034424);
        byte b = 2;
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(90229842, wceVar, new s3n(o7lVar, b2)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, b);
        }
    }

    public static void r0(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v14, types: [wce] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v76, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v31 */
    public static final void s(htn htnVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function2 function4, Function0 function5, Function1 function6, Function1 function7, rk5 rk5Var, int i) {
        ?? r0;
        Object o34Var;
        pk5 pk5Var;
        int i2;
        final ?? r13;
        int i3;
        final Function0 function8;
        Object hrmVar;
        byte b;
        boolean z;
        ?? r14;
        final htn htnVar2 = htnVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1413624397);
        int i4 = i | (wceVar.j(htnVar2) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function6) ? 8388608 : 4194304) | (wceVar.j(function7) ? 67108864 : 33554432);
        if (wceVar.t0(i4 & 1, (i4 & 38347923) != 38347922)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            uhl uhlVarD0 = ut3.d0(htnVar2.x, wceVar, 0);
            int i5 = i4 & 14;
            boolean z2 = ((234881024 & i4) == 67108864) | (i5 == 4 || wceVar.j(htnVar2)) | ((i4 & 29360128) == 8388608) | ((57344 & i4) == 16384) | ((i4 & 458752) == 131072) | ((i4 & 896) == 256) | ((3670016 & i4) == 1048576);
            int i6 = i4 & SyslogConstants.LOG_ALERT;
            boolean zJ = z2 | (i6 == 32) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (zJ || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i2 = i5;
                r13 = 0;
                i3 = i4;
                function8 = function0;
                o34Var = new o34(htnVar2, function6, function7, function3, function4, function1, function5, function8, context, (Continuation) null);
                htnVar2 = htnVar2;
                wceVar.R0(o34Var);
            } else {
                i3 = i4;
                o34Var = objO0;
                i2 = i5;
                function8 = function0;
                pk5Var = pk5Var2;
                r13 = 0;
            }
            isg.k(wceVar, htnVar2, (Function2) o34Var);
            Unit unit = Unit.a;
            int i7 = (wceVar.h(uhlVarD0) ? 1 : 0) | ((i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (i7 != 0 || objO1 == pk5Var) {
                objO1 = new rhm(uhlVarD0, htnVar2, continuation, (byte) 11);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            mok mokVarC = rj3.c(jy9.c, r13);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            ztn ztnVar = (ztn) uhlVarD0.getValue();
            ?? r1 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO2 = wceVar.o0();
            if (r1 != 0 || objO2 == pk5Var) {
                hrm hrmVar2 = new hrm(0, htnVar2, htn.class, "toggleSafetyShowInEnglish", "toggleSafetyShowInEnglish()V", 0, (byte) 5);
                wceVar.R0(hrmVar2);
                objO2 = hrmVar2;
            }
            dfh dfhVar = (dfh) objO2;
            ?? r2 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO3 = wceVar.o0();
            if (r2 != 0 || objO3 == pk5Var) {
                ijm ijmVar = new ijm(1, htnVar2, htn.class, "toggleTranslate", "toggleTranslate(Ljava/lang/Long;)V", 0, (byte) 22);
                wceVar.R0(ijmVar);
                objO3 = ijmVar;
            }
            dfh dfhVar2 = (dfh) objO3;
            ?? r3 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO4 = wceVar.o0();
            if (r3 != 0 || objO4 == pk5Var) {
                hrm hrmVar3 = new hrm(0, htnVar2, htn.class, "onLoadingSaveToLogbook", "onLoadingSaveToLogbook()V", 0, (byte) 10);
                wceVar.R0(hrmVar3);
                objO4 = hrmVar3;
            }
            dfh dfhVar3 = (dfh) objO4;
            ?? r4 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO5 = wceVar.o0();
            if (r4 != 0 || objO5 == pk5Var) {
                jsn jsnVar = new jsn(0, htnVar2, htn.class, "onErrorPrimaryButtonClick", "onErrorPrimaryButtonClick()Lkotlinx/coroutines/Job;", 8, (byte) 0);
                wceVar.R0(jsnVar);
                objO5 = jsnVar;
            }
            Function0 function9 = (Function0) objO5;
            ?? r5 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO6 = wceVar.o0();
            if (r5 != 0 || objO6 == pk5Var) {
                ux4 ux4Var = new ux4(1, htnVar2, htn.class, "onSaveToListClick", "onSaveToListClick-gfrnxcY(J)Lkotlinx/coroutines/Job;", 8, (byte) 11);
                wceVar.R0(ux4Var);
                objO6 = ux4Var;
            }
            Function1 function10 = (Function1) objO6;
            ?? r6 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO7 = wceVar.o0();
            if (r6 != 0 || objO7 == pk5Var) {
                ijm ijmVar2 = new ijm(1, htnVar2, htn.class, "onTrailClick", "onTrailClick-gfrnxcY(J)V", 0, (byte) 23);
                wceVar.R0(ijmVar2);
                objO7 = ijmVar2;
            }
            dfh dfhVar4 = (dfh) objO7;
            ?? r7 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO8 = wceVar.o0();
            if (r7 != 0 || objO8 == pk5Var) {
                jsn jsnVar2 = new jsn(0, htnVar2, htn.class, "onDeleteObservationDismiss", "onDeleteObservationDismiss()Lkotlinx/coroutines/Job;", 8, (byte) 1);
                wceVar.R0(jsnVar2);
                objO8 = jsnVar2;
            }
            Function0 function11 = (Function0) objO8;
            ?? r8 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO9 = wceVar.o0();
            if (r8 != 0 || objO9 == pk5Var) {
                mth mthVar = new mth(2, htnVar2, htn.class, "onDownloadTrailClick", "onDownloadTrailClick-ropQjZ4(JJ)V", 0, (byte) 10);
                wceVar.R0(mthVar);
                objO9 = mthVar;
            }
            dfh dfhVar5 = (dfh) objO9;
            ?? r9 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO10 = wceVar.o0();
            if (r9 != 0 || objO10 == pk5Var) {
                jsn jsnVar3 = new jsn(0, htnVar2, htn.class, "onErrorToastDismiss", "onErrorToastDismiss()Lkotlinx/coroutines/Job;", 8, (byte) 2);
                wceVar.R0(jsnVar3);
                objO10 = jsnVar3;
            }
            Function0 function12 = (Function0) objO10;
            ?? r10 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO11 = wceVar.o0();
            if (r10 != 0 || objO11 == pk5Var) {
                hrm hrmVar4 = new hrm(0, htnVar2, htn.class, "onPreviousAlternateSuggestionClick", "onPreviousAlternateSuggestionClick()V", 0, (byte) 6);
                wceVar.R0(hrmVar4);
                objO11 = hrmVar4;
            }
            dfh dfhVar6 = (dfh) objO11;
            ?? r11 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO12 = wceVar.o0();
            if (r11 != 0 || objO12 == pk5Var) {
                hrm hrmVar5 = new hrm(0, htnVar2, htn.class, "onNextAlternateSuggestionClick", "onNextAlternateSuggestionClick()V", 0, (byte) 7);
                wceVar.R0(hrmVar5);
                objO12 = hrmVar5;
            }
            dfh dfhVar7 = (dfh) objO12;
            ?? r12 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO13 = wceVar.o0();
            if (r12 != 0 || objO13 == pk5Var) {
                hrm hrmVar6 = new hrm(0, htnVar2, htn.class, "onInitialPromptCorrectClick", "onInitialPromptCorrectClick()V", 0, (byte) 8);
                wceVar.R0(hrmVar6);
                objO13 = hrmVar6;
            }
            dfh dfhVar8 = (dfh) objO13;
            ?? r15 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO14 = wceVar.o0();
            if (r15 != 0 || objO14 == pk5Var) {
                hrmVar = new hrm(0, htnVar2, htn.class, "onInitialPromptIncorrectClick", "onInitialPromptIncorrectClick()V", 0, (byte) 9);
                wceVar.R0(hrmVar);
            } else {
                hrmVar = objO14;
            }
            dfh dfhVar9 = (dfh) hrmVar;
            ?? r16 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO15 = wceVar.o0();
            if (r16 != 0 || objO15 == pk5Var) {
                final byte b2 = 2;
                objO15 = new Function1() { // from class: hsn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object value;
                        Object objA;
                        Object value2;
                        Object objA2;
                        byte b3 = b2;
                        htn htnVar3 = htnVar2;
                        Continuation continuation2 = null;
                        switch (b3) {
                            case 0:
                                long jLongValue = ((Long) obj).longValue();
                                id0 id0Var = id0.ResultsPageList;
                                id0Var.getClass();
                                htn htnVar4 = htnVar2;
                                ln1.f0(a930.G(htnVar4), null, null, new dtn(htnVar4, jLongValue, id0Var, null), 3);
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new tqg(htnVar3, (String) obj, continuation2, HttpConstants.CR), 3);
                                break;
                            case 2:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                e6x e6xVar = htnVar3.w;
                                do {
                                    value = e6xVar.getValue();
                                    objA = (ztn) value;
                                    if (objA instanceof ytn) {
                                        ytn ytnVar = (ytn) objA;
                                        List<utn> list = ytnVar.c;
                                        ArrayList arrayList = new ArrayList(jz4.q(10, list));
                                        for (utn ktnVar : list) {
                                            if (ktnVar instanceof ktn) {
                                                knn knnVar = ((ktn) ktnVar).a;
                                                knnVar.getClass();
                                                ktnVar = new ktn(knnVar, zBooleanValue);
                                            }
                                            arrayList.add(ktnVar);
                                        }
                                        objA = ytn.a(ytnVar, arrayList, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar.k(value, objA));
                                if (zBooleanValue) {
                                    htnVar3.i.a.b(new r9w(so0.ObservationIdResultsPage, null));
                                }
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                e6x e6xVar2 = htnVar3.w;
                                do {
                                    value2 = e6xVar2.getValue();
                                    objA2 = (ztn) value2;
                                    if (objA2 instanceof ytn) {
                                        ytn ytnVar2 = (ytn) objA2;
                                        List<utn> list2 = ytnVar2.c;
                                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                        for (utn stnVar : list2) {
                                            if (stnVar instanceof stn) {
                                                stnVar = new stn(fun.a(((stn) stnVar).a, null, zBooleanValue2, 31));
                                            }
                                            arrayList2.add(stnVar);
                                        }
                                        objA2 = ytn.a(ytnVar2, arrayList2, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar2.k(value2, objA2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO15);
            }
            Function1 function13 = (Function1) objO15;
            Function0 function14 = (Function0) dfhVar;
            Function1 function15 = (Function1) dfhVar2;
            ?? r17 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO16 = wceVar.o0();
            if (r17 != 0 || objO16 == pk5Var) {
                final byte b3 = 3;
                objO16 = new Function1() { // from class: hsn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object value;
                        Object objA;
                        Object value2;
                        Object objA2;
                        byte b4 = b3;
                        htn htnVar3 = htnVar2;
                        Continuation continuation2 = null;
                        switch (b4) {
                            case 0:
                                long jLongValue = ((Long) obj).longValue();
                                id0 id0Var = id0.ResultsPageList;
                                id0Var.getClass();
                                htn htnVar4 = htnVar2;
                                ln1.f0(a930.G(htnVar4), null, null, new dtn(htnVar4, jLongValue, id0Var, null), 3);
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new tqg(htnVar3, (String) obj, continuation2, HttpConstants.CR), 3);
                                break;
                            case 2:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                e6x e6xVar = htnVar3.w;
                                do {
                                    value = e6xVar.getValue();
                                    objA = (ztn) value;
                                    if (objA instanceof ytn) {
                                        ytn ytnVar = (ytn) objA;
                                        List<utn> list = ytnVar.c;
                                        ArrayList arrayList = new ArrayList(jz4.q(10, list));
                                        for (utn ktnVar : list) {
                                            if (ktnVar instanceof ktn) {
                                                knn knnVar = ((ktn) ktnVar).a;
                                                knnVar.getClass();
                                                ktnVar = new ktn(knnVar, zBooleanValue);
                                            }
                                            arrayList.add(ktnVar);
                                        }
                                        objA = ytn.a(ytnVar, arrayList, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar.k(value, objA));
                                if (zBooleanValue) {
                                    htnVar3.i.a.b(new r9w(so0.ObservationIdResultsPage, null));
                                }
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                e6x e6xVar2 = htnVar3.w;
                                do {
                                    value2 = e6xVar2.getValue();
                                    objA2 = (ztn) value2;
                                    if (objA2 instanceof ytn) {
                                        ytn ytnVar2 = (ytn) objA2;
                                        List<utn> list2 = ytnVar2.c;
                                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                        for (utn stnVar : list2) {
                                            if (stnVar instanceof stn) {
                                                stnVar = new stn(fun.a(((stn) stnVar).a, null, zBooleanValue2, 31));
                                            }
                                            arrayList2.add(stnVar);
                                        }
                                        objA2 = ytn.a(ytnVar2, arrayList2, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar2.k(value2, objA2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO16);
            }
            Function1 function16 = (Function1) objO16;
            int i8 = ((i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13) | (i6 == 32 ? 1 : r13);
            Object objO17 = wceVar.o0();
            if (i8 != 0 || objO17 == pk5Var) {
                objO17 = new Function0() { // from class: esn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = r13;
                        Continuation continuation2 = null;
                        Function0 function17 = function8;
                        htn htnVar3 = htnVar2;
                        switch (b4) {
                            case 0:
                                htnVar3.E6();
                                function17.invoke();
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new zsn(htnVar3, continuation2, (byte) 1), 3);
                                function17.invoke();
                                break;
                            default:
                                function17.getClass();
                                ln1.f0(a930.G(htnVar3), null, null, new tim((Object) htnVar3, (Object) function17, continuation2, (byte) 20), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO17);
            }
            Function0 function17 = (Function0) objO17;
            Function0 function18 = (Function0) dfhVar3;
            int i9 = ((i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13) | (i6 == 32 ? 1 : r13);
            Object objO18 = wceVar.o0();
            if (i9 != 0 || objO18 == pk5Var) {
                final byte b4 = 1;
                objO18 = new Function0() { // from class: esn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b4;
                        Continuation continuation2 = null;
                        Function0 function19 = function8;
                        htn htnVar3 = htnVar2;
                        switch (b5) {
                            case 0:
                                htnVar3.E6();
                                function19.invoke();
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new zsn(htnVar3, continuation2, (byte) 1), 3);
                                function19.invoke();
                                break;
                            default:
                                function19.getClass();
                                ln1.f0(a930.G(htnVar3), null, null, new tim((Object) htnVar3, (Object) function19, continuation2, (byte) 20), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO18);
            }
            Function0 function19 = (Function0) objO18;
            ?? r18 = (i2 == 4 || wceVar.j(htnVar2)) ? 1 : r13;
            Object objO19 = wceVar.o0();
            if (r18 != 0 || objO19 == pk5Var) {
                final byte b5 = 0;
                objO19 = new Function1() { // from class: hsn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object value;
                        Object objA;
                        Object value2;
                        Object objA2;
                        byte b6 = b5;
                        htn htnVar3 = htnVar2;
                        Continuation continuation2 = null;
                        switch (b6) {
                            case 0:
                                long jLongValue = ((Long) obj).longValue();
                                id0 id0Var = id0.ResultsPageList;
                                id0Var.getClass();
                                htn htnVar4 = htnVar2;
                                ln1.f0(a930.G(htnVar4), null, null, new dtn(htnVar4, jLongValue, id0Var, null), 3);
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new tqg(htnVar3, (String) obj, continuation2, HttpConstants.CR), 3);
                                break;
                            case 2:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                e6x e6xVar = htnVar3.w;
                                do {
                                    value = e6xVar.getValue();
                                    objA = (ztn) value;
                                    if (objA instanceof ytn) {
                                        ytn ytnVar = (ytn) objA;
                                        List<utn> list = ytnVar.c;
                                        ArrayList arrayList = new ArrayList(jz4.q(10, list));
                                        for (utn ktnVar : list) {
                                            if (ktnVar instanceof ktn) {
                                                knn knnVar = ((ktn) ktnVar).a;
                                                knnVar.getClass();
                                                ktnVar = new ktn(knnVar, zBooleanValue);
                                            }
                                            arrayList.add(ktnVar);
                                        }
                                        objA = ytn.a(ytnVar, arrayList, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar.k(value, objA));
                                if (zBooleanValue) {
                                    htnVar3.i.a.b(new r9w(so0.ObservationIdResultsPage, null));
                                }
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                e6x e6xVar2 = htnVar3.w;
                                do {
                                    value2 = e6xVar2.getValue();
                                    objA2 = (ztn) value2;
                                    if (objA2 instanceof ytn) {
                                        ytn ytnVar2 = (ytn) objA2;
                                        List<utn> list2 = ytnVar2.c;
                                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                        for (utn stnVar : list2) {
                                            if (stnVar instanceof stn) {
                                                stnVar = new stn(fun.a(((stn) stnVar).a, null, zBooleanValue2, 31));
                                            }
                                            arrayList2.add(stnVar);
                                        }
                                        objA2 = ytn.a(ytnVar2, arrayList2, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar2.k(value2, objA2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO19);
            }
            Function1 function20 = (Function1) objO19;
            boolean zJ2 = wceVar.j(context);
            Object objO20 = wceVar.o0();
            if (zJ2 || objO20 == pk5Var) {
                b = 4;
                objO20 = new c9(context, b);
                wceVar.R0(objO20);
            } else {
                b = 4;
            }
            Function1 function21 = (Function1) objO20;
            Function1 function22 = (Function1) dfhVar4;
            Function2 function23 = (Function2) dfhVar5;
            boolean z3 = (i2 == b || wceVar.j(htnVar2)) | (i6 == 32);
            Object objO21 = wceVar.o0();
            if (z3 || objO21 == pk5Var) {
                final byte b6 = 2;
                objO21 = new Function0() { // from class: esn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b7 = b6;
                        Continuation continuation2 = null;
                        Function0 function110 = function8;
                        htn htnVar3 = htnVar2;
                        switch (b7) {
                            case 0:
                                htnVar3.E6();
                                function110.invoke();
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new zsn(htnVar3, continuation2, (byte) 1), 3);
                                function110.invoke();
                                break;
                            default:
                                function110.getClass();
                                ln1.f0(a930.G(htnVar3), null, null, new tim((Object) htnVar3, (Object) function110, continuation2, (byte) 20), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO21);
            }
            Function0 function24 = (Function0) objO21;
            Function0 function25 = (Function0) dfhVar6;
            Function0 function26 = (Function0) dfhVar7;
            boolean z4 = i2 == 4 || wceVar.j(htnVar2);
            Object objO22 = wceVar.o0();
            if (z4 || objO22 == pk5Var) {
                final byte b7 = 1;
                objO22 = new Function1() { // from class: hsn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object value;
                        Object objA;
                        Object value2;
                        Object objA2;
                        byte b8 = b7;
                        htn htnVar3 = htnVar2;
                        Continuation continuation2 = null;
                        switch (b8) {
                            case 0:
                                long jLongValue = ((Long) obj).longValue();
                                id0 id0Var = id0.ResultsPageList;
                                id0Var.getClass();
                                htn htnVar4 = htnVar2;
                                ln1.f0(a930.G(htnVar4), null, null, new dtn(htnVar4, jLongValue, id0Var, null), 3);
                                break;
                            case 1:
                                ln1.f0(a930.G(htnVar3), null, null, new tqg(htnVar3, (String) obj, continuation2, HttpConstants.CR), 3);
                                break;
                            case 2:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                e6x e6xVar = htnVar3.w;
                                do {
                                    value = e6xVar.getValue();
                                    objA = (ztn) value;
                                    if (objA instanceof ytn) {
                                        ytn ytnVar = (ytn) objA;
                                        List<utn> list = ytnVar.c;
                                        ArrayList arrayList = new ArrayList(jz4.q(10, list));
                                        for (utn ktnVar : list) {
                                            if (ktnVar instanceof ktn) {
                                                knn knnVar = ((ktn) ktnVar).a;
                                                knnVar.getClass();
                                                ktnVar = new ktn(knnVar, zBooleanValue);
                                            }
                                            arrayList.add(ktnVar);
                                        }
                                        objA = ytn.a(ytnVar, arrayList, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar.k(value, objA));
                                if (zBooleanValue) {
                                    htnVar3.i.a.b(new r9w(so0.ObservationIdResultsPage, null));
                                }
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                e6x e6xVar2 = htnVar3.w;
                                do {
                                    value2 = e6xVar2.getValue();
                                    objA2 = (ztn) value2;
                                    if (objA2 instanceof ytn) {
                                        ytn ytnVar2 = (ytn) objA2;
                                        List<utn> list2 = ytnVar2.c;
                                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                        for (utn stnVar : list2) {
                                            if (stnVar instanceof stn) {
                                                stnVar = new stn(fun.a(((stn) stnVar).a, null, zBooleanValue2, 31));
                                            }
                                            arrayList2.add(stnVar);
                                        }
                                        objA2 = ytn.a(ytnVar2, arrayList2, null, false, false, false, 1019);
                                    }
                                } while (!e6xVar2.k(value2, objA2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO22);
            }
            int i10 = i2;
            pk5 pk5Var3 = pk5Var;
            t(ztnVar, function13, function14, function15, function16, function8, function17, function18, function19, function1, function2, function20, function21, function9, function10, function22, function23, function24, function11, function12, function25, function26, (Function1) objO22, (Function0) dfhVar8, (Function0) dfhVar9, wceVar, ((i3 << 12) & 458752) | ((i3 << 21) & 1879048192), (i3 >> 9) & 14);
            ?? r19 = wceVar;
            ztn ztnVar2 = (ztn) uhlVarD0.getValue();
            ytn ytnVar = ztnVar2 instanceof ytn ? (ytn) ztnVar2 : null;
            if (ytnVar != null) {
                z = true;
                if (ytnVar.j) {
                    r19.F0(-1755803527);
                    htnVar2 = htnVar;
                    boolean z5 = i10 == 4 || r19.j(htnVar2);
                    Object objO23 = r19.o0();
                    if (z5 || objO23 == pk5Var3) {
                        r14 = 0;
                        objO23 = new isn(htnVar2, false ? 1 : 0);
                        r19.R0(objO23);
                    } else {
                        r14 = 0;
                    }
                    shj.D((Function0) objO23, r19, r14);
                    r19.w(r14);
                }
                r19.w(z);
                r0 = r19;
            } else {
                z = true;
            }
            htnVar2 = htnVar;
            r19.F0(-1755617093);
            r19.w(false);
            r19.w(z);
            r0 = r19;
        } else {
            wce wceVar2 = wceVar;
            wceVar2.w0();
            r0 = wceVar2;
        }
        f6s f6sVarE = r0.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(htnVar2, function0, function1, function2, function3, function4, function5, function6, function7, i);
        }
    }

    public static void s0(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static final void t(final ztn ztnVar, final Function1 function1, final Function0 function0, final Function1 function2, final Function1 function3, final Function0 function4, final Function0 function5, final Function0 function6, final Function0 function7, final Function0 function8, final Function0 function9, final Function1 function10, final Function1 function11, final Function0 function12, final Function1 function13, final Function1 function14, final Function2 function15, final Function0 function16, final Function0 function17, final Function0 function18, final Function0 function19, final Function0 function20, final Function1 function21, final Function0 function22, final Function0 function23, rk5 rk5Var, final int i, final int i2) {
        int i3;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1407136448);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(ztnVar) : wceVar.j(ztnVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function3) ? 16384 : 8192;
        }
        int i5 = i & 196608;
        int i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i5 == 0) {
            i3 |= wceVar.j(function4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar.j(function5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= wceVar.j(function6) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= wceVar.j(function7) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= wceVar.j(function8) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.j(function9) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function10) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function11) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function12) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function13) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (wceVar.j(function14)) {
                i6 = 131072;
            }
            i4 |= i6;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar.j(function15) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar.j(function16) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar.j(function17) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar.j(function18) ? 536870912 : 268435456;
        }
        int i7 = i4;
        int i8 = (wceVar.j(function19) ? 4 : 2) | (wceVar.j(function20) ? 32 : 16) | (wceVar.j(function21) ? 256 : 128) | (wceVar.j(function22) ? 2048 : 1024) | (wceVar.j(function23) ? 16384 : 8192);
        int i9 = i3;
        if (wceVar.t0(i9 & 1, ((i9 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 9363) == 9362) ? false : true)) {
            if (ztnVar != null) {
                if (ztnVar instanceof vtn) {
                    wceVar.F0(-1119762426);
                    D(wceVar, 6);
                    vtn vtnVar = (vtn) ztnVar;
                    x9j.h(vtnVar.d, vtnVar.b, function5, function12, wceVar, (i7 & 7168) | ((i9 >> 12) & 896));
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else if (ztnVar instanceof wtn) {
                    wceVar.F0(-1119425456);
                    D(wceVar, 6);
                    wtn wtnVar = (wtn) ztnVar;
                    waj.j(wtnVar.a, wtnVar.b, function6, function4, wceVar, ((i9 >> 15) & 896) | ((i9 >> 6) & 7168));
                    wceVar.w(false);
                    Unit unit2 = Unit.a;
                } else if (ztnVar instanceof ytn) {
                    wceVar.F0(-1119034670);
                    int i10 = i9 << 9;
                    int i11 = (i9 & 14) | 8 | ((i9 >> 21) & SyslogConstants.LOG_ALERT) | ((i7 << 6) & 896) | ((i9 >> 18) & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128) | ((i7 << 18) & 234881024) | ((i7 << 15) & 1879048192);
                    int i12 = ((i7 >> 15) & 126) | ((i7 << 3) & 896) | ((i8 << 3) & 7168);
                    int i13 = i8 << 12;
                    int i14 = i7 >> 3;
                    u((ytn) ztnVar, function7, function9, function8, function1, function0, function2, function3, function11, function13, function14, function15, function10, function21, function19, function20, function16, function17, function18, function22, function23, wceVar, i11, (i14 & 234881024) | i12 | (57344 & i13) | (i13 & 458752) | (i14 & 3670016) | (i14 & 29360128) | ((i8 << 18) & 1879048192), (i8 >> 12) & 14);
                    wceVar = wceVar;
                    wceVar.w(false);
                    Unit unit3 = Unit.a;
                }
            }
            throw yjx.p(wceVar, 656615865, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: fsn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    j61.t(ztnVar, function1, function0, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static void t0(WebSettings webSettings) {
        webSettings.setForceDark(2);
    }

    public static final void u(final ytn ytnVar, Function0 function0, final Function0 function1, Function0 function2, final Function1 function3, final Function0 function4, final Function1 function5, final Function1 function6, final Function1 function7, final Function1 function8, final Function1 function9, final Function2 function10, final Function1 function11, final Function1 function12, final Function0 function13, final Function0 function14, final Function0 function15, final Function0 function16, Function0 function17, final Function0 function18, final Function0 function19, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        Function1 function20;
        int i5;
        int i6;
        Function0 function21;
        Function0 function22;
        wce wceVar;
        Function0 function23;
        l7l l7lVar;
        ka3 ka3Var;
        pk5 pk5Var;
        Object wblVar;
        ka3 ka3Var2 = jy9.j;
        ytnVar.getClass();
        gso gsoVar = ytnVar.d;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        function11.getClass();
        function12.getClass();
        function13.getClass();
        function14.getClass();
        function15.getClass();
        function16.getClass();
        function17.getClass();
        function18.getClass();
        function19.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-435925878);
        if ((i & 6) == 0) {
            i4 = ((i & 8) == 0 ? wceVar2.h(ytnVar) : wceVar2.j(ytnVar) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function20 = function3;
            i4 |= wceVar2.j(function20) ? 16384 : 8192;
        } else {
            function20 = function3;
        }
        int i7 = i & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i4 |= wceVar2.j(function4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar2.j(function5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar2.j(function6) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= wceVar2.j(function7) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= wceVar2.j(function8) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (wceVar2.j(function9) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= wceVar2.j(function10) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar2.j(function11) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar2.j(function12) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.j(function13) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (wceVar2.j(function14)) {
                i8 = 131072;
            }
            i5 |= i8;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= wceVar2.j(function15) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= wceVar2.j(function16) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= wceVar2.j(function17) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= wceVar2.j(function18) ? 536870912 : 268435456;
        }
        int i9 = i5;
        if ((i3 & 6) == 0) {
            i6 = i3 | (wceVar2.j(function19) ? 4 : 2);
        } else {
            i6 = i3;
        }
        int i10 = i9;
        byte b = 1;
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            E(wceVar2, 6);
            final e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Pair pair = new Pair(f7w.Collapsed, new o6w(0.25f));
            f7w f7wVar = f7w.MidExpanded;
            Pair pair2 = new Pair(f7wVar, new o6w(0.5f));
            f7w f7wVar2 = f7w.Expanded;
            Map mapE = sjk.e(pair, pair2, new Pair(f7wVar2, k6w.b));
            WeakHashMap weakHashMap = p530.x;
            float fD = uq50.j(wsy.a(wceVar2).g, wceVar2).d();
            zfx.b.getClass();
            float f = y29.D;
            float f2 = fD + f + f;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar2);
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
            egc egcVar = egc.w;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            Map mapB = rjk.b(new Pair(f7wVar2, Float.valueOf(ln1.G0(f2, wceVar2))));
            gh5 gh5VarK = szr.K(-1538184846, wceVar2, new pqg(ytnVar, HttpConstants.CR));
            final Function1 function24 = function20;
            gh5 gh5VarK2 = szr.K(-1805234637, wceVar2, new y3e() { // from class: run
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((s6w) obj).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Function1 function25 = function24;
                        boolean zH = wceVar3.h(function25);
                        Object objO1 = wceVar3.o0();
                        pk5 pk5Var3 = qk5.a;
                        if (zH || objO1 == pk5Var3) {
                            objO1 = new g5m(function25, (byte) 22);
                            wceVar3.R0(objO1);
                        }
                        Function1 function26 = (Function1) objO1;
                        Function1 function27 = function5;
                        boolean zH2 = wceVar3.h(function27);
                        Object objO2 = wceVar3.o0();
                        if (zH2 || objO2 == pk5Var3) {
                            objO2 = new g5m(function27, (byte) 23);
                            wceVar3.R0(objO2);
                        }
                        Function1 function28 = (Function1) objO2;
                        Function1 function29 = function6;
                        boolean zH3 = wceVar3.h(function29);
                        Object objO3 = wceVar3.o0();
                        if (zH3 || objO3 == pk5Var3) {
                            objO3 = new g5m(function29, (byte) 24);
                            wceVar3.R0(objO3);
                        }
                        wgj.f(ytnVar, e1iVarA, function26, function4, function28, (Function1) objO3, function7, function8, function9, function10, function11, function12, function18, function19, wceVar3, 8, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            function23 = function0;
            function21 = function2;
            egcVar.s(o7lVarE, gh5VarK, gh5VarK2, mapE, szr.K(1955633077, wceVar2, new fa9(function23, function21, function1, b)), null, null, true, true, f7wVar, null, null, mapB, null, wceVar2, 918581686, 11360);
            fk3 fk3Var = fk3.a;
            if (gsoVar != null) {
                wceVar2.F0(-876857654);
                ka3Var = ka3Var2;
                o7l o7lVarA = fk3Var.a(l7lVar2, ka3Var);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarA);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, x05VarA, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                boolean zJ = wceVar2.j(to6Var) | wceVar2.h(e1iVarA) | ((i10 & 57344) == 16384) | ((i10 & 458752) == 131072);
                Object objO1 = wceVar2.o0();
                if (zJ) {
                    pk5Var = pk5Var2;
                } else {
                    pk5Var = pk5Var2;
                    if (objO1 != pk5Var) {
                        wblVar = objO1;
                    }
                    WeakHashMap weakHashMap2 = p530.x;
                    l7lVar = l7lVar2;
                    ghj.h(gsoVar, (Function1) wblVar, ut3.G0(ut3.J0(r10, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7), y29.C, y29.A), wceVar2, r15);
                    e78.d(wceVar2, phw.g(l7lVar, y29.E));
                    wceVar2.w(true);
                    wceVar2.w(false);
                }
                wblVar = new wbl(to6Var, function13, function14, e1iVarA, (byte) 5);
                wceVar2.R0(wblVar);
                WeakHashMap weakHashMap3 = p530.x;
                l7lVar = l7lVar2;
                ghj.h(gsoVar, (Function1) wblVar, ut3.G0(ut3.J0(r10, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7), y29.C, y29.A), wceVar2, r15);
                e78.d(wceVar2, phw.g(l7lVar, y29.E));
                wceVar2.w(true);
                wceVar2.w(false);
            } else {
                i10 = i10;
                l7lVar = l7lVar2;
                ka3Var = ka3Var2;
                pk5Var = pk5Var2;
                wceVar2.F0(-875712142);
                wceVar2.w(false);
            }
            ka3 ka3Var3 = ka3Var;
            int i11 = i10;
            wceVar = wceVar2;
            r9j.g(ytnVar.f, ytnVar.g, ytnVar.b, function15, function16, wceVar, (i11 >> 9) & 64512);
            function22 = function17;
            f9j.f(ytnVar.e, function22, fk3Var.a(l7lVar, ka3Var3), wceVar, (i11 >> 21) & SyslogConstants.LOG_ALERT);
            String str = ytnVar.h;
            if (str == null) {
                wceVar.F0(-875184461);
                wceVar.w(false);
            } else {
                wceVar.F0(-875184460);
                boolean z = (i11 & 7168) == 2048;
                Object objO2 = wceVar.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new qhm(function12, (byte) 25);
                    wceVar.R0(objO2);
                }
                qej.i(str, (Function0) objO2, wceVar, 0);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function21 = function2;
            function22 = function17;
            wceVar = wceVar2;
            function23 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function0 function25 = function23;
            final Function0 function26 = function21;
            final Function0 function27 = function22;
            f6sVarE.d = new Function2() { // from class: sun
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    int iI2 = p45.i0(i3);
                    j61.u(ytnVar, function25, function1, function26, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function27, function18, function19, (rk5) obj, iI0, iI1, iI2);
                    return Unit.a;
                }
            };
        }
    }

    public static void u0(AudioAttributes.Builder builder) {
        builder.setHapticChannelsMuted(true);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:145:0x031f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0336  */
    /* JADX WARN: Code duplicated, block: B:158:0x035a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0366  */
    /* JADX WARN: Code duplicated, block: B:168:0x038c  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:190:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:196:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:198:0x0420  */
    /* JADX WARN: Code duplicated, block: B:201:0x0455  */
    /* JADX WARN: Code duplicated, block: B:202:0x0459  */
    /* JADX WARN: Code duplicated, block: B:205:0x047b  */
    /* JADX WARN: Code duplicated, block: B:211:0x048d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0499  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:222:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:224:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:241:0x0577  */
    /* JADX WARN: Code duplicated, block: B:248:0x0596  */
    /* JADX WARN: Code duplicated, block: B:252:0x059f  */
    /* JADX WARN: Code duplicated, block: B:261:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:265:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:268:0x0646  */
    /* JADX WARN: Code duplicated, block: B:270:0x064b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x064d  */
    /* JADX WARN: Code duplicated, block: B:272:0x0650  */
    /* JADX WARN: Code duplicated, block: B:279:0x0688  */
    /* JADX WARN: Code duplicated, block: B:283:0x0691  */
    /* JADX WARN: Code duplicated, block: B:292:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:296:0x06da  */
    /* JADX WARN: Code duplicated, block: B:303:0x071e  */
    /* JADX WARN: Code duplicated, block: B:307:0x0727  */
    /* JADX WARN: Code duplicated, block: B:316:0x0754  */
    /* JADX WARN: Code duplicated, block: B:320:0x075d  */
    /* JADX WARN: Code duplicated, block: B:327:0x077f  */
    /* JADX WARN: Code duplicated, block: B:333:0x078b  */
    /* JADX WARN: Code duplicated, block: B:336:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:338:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:339:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:342:0x0818  */
    /* JADX WARN: Code duplicated, block: B:349:0x0832  */
    /* JADX WARN: Code duplicated, block: B:353:0x083b  */
    /* JADX WARN: Code duplicated, block: B:360:0x0862  */
    /* JADX WARN: Code duplicated, block: B:364:0x086b  */
    /* JADX WARN: Code duplicated, block: B:371:0x0882  */
    /* JADX WARN: Code duplicated, block: B:375:0x088b  */
    /* JADX WARN: Code duplicated, block: B:379:0x08a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v25, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r3v49, types: [rk5] */
    /* JADX WARN: Type inference failed for: r5v36, types: [wce] */
    /* JADX WARN: Type inference failed for: r5v37, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r5v56, types: [rk5] */
    /* JADX WARN: Type inference failed for: r5v58, types: [rk5] */
    /* JADX WARN: Type inference failed for: r5v65, types: [wce] */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r6v8, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r8v13, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r8v15, types: [wce] */
    /* JADX WARN: Type inference failed for: r8v16, types: [wce] */
    /* JADX WARN: Type inference failed for: r8v18, types: [wce] */
    /* JADX WARN: Type inference failed for: r8v19, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v5, types: [wce] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    public static final void v(emn emnVar, CameraEntryPoint cameraEntryPoint, boolean z, boolean z2, int i, h44 h44Var, Function0 function0, Function2 function2, Function0 function1, Function0 function3, Function0 function4, Function0 function5, rk5 rk5Var, int i2) {
        final emn emnVar2;
        ?? r8;
        Object obj;
        pk5 pk5Var;
        pk5 pk5Var2;
        ?? r9;
        boolean z3;
        boolean z4;
        boolean z5;
        Continuation continuation;
        byte b;
        Object obj2;
        byte b2;
        boolean z6;
        Object objO0;
        fhl fhlVar;
        byte b3;
        ?? r10;
        Object obj3;
        ?? r0;
        boolean zJ;
        Object obj4;
        l7l l7lVar;
        vuh vuhVar;
        ?? r5;
        float f;
        char c;
        ?? r3;
        float f2;
        final byte b4;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO1;
        boolean z10;
        emn emnVar3;
        ?? r11;
        boolean z11;
        Object obj5;
        fk3 fk3Var;
        ?? r6;
        fmn fmnVar;
        boolean zV;
        gaw gawVar;
        ka3 ka3Var;
        boolean z12;
        Object objO2;
        emn emnVar4;
        ?? r12;
        boolean z13;
        boolean z14;
        Object obj6;
        emn emnVar5;
        boolean z15;
        xln xlnVar;
        boolean z16;
        Object objO3;
        xln xlnVar2;
        boolean z17;
        Object obj7;
        boolean z18;
        Object obj8;
        u9w u9wVar;
        String strD0;
        byte b5;
        boolean zH;
        Object obj9;
        boolean z19;
        Object objO4;
        boolean z20;
        Object obj10;
        boolean z21;
        Object obj11;
        ?? r7;
        Object obj12;
        ojl ojlVar;
        ?? r13;
        Object objO5;
        ojl ojlVar2;
        Function1 function6;
        ?? r14;
        Function1 function7;
        Object obj13;
        final emn emnVar6 = emnVar;
        emnVar6.getClass();
        cameraEntryPoint.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1657434921);
        int i3 = i2 | (wceVar.j(emnVar6) ? 4 : 2) | (wceVar.f(cameraEntryPoint.ordinal()) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.f(i) ? 16384 : 8192) | (wceVar.j(h44Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.j(function1) ? 67108864 : 33554432) | (wceVar.j(function3) ? 536870912 : 268435456);
        int i4 = (wceVar.j(function4) ? (char) 4 : (char) 2) | (wceVar.j(function5) ? ' ' : (char) 16);
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && ((i4 == true ? 1 : 0) & 19) == 18) ? false : true)) {
            uhl uhlVarD0 = ut3.d0(emnVar6.D, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(emnVar6.B, wceVar, 0);
            Object objO6 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            Object obj14 = objO6;
            if (objO6 == pk5Var3) {
                to6 to6VarY = isg.y(h.b, wceVar);
                wceVar.R0(to6VarY);
                obj14 = to6VarY;
            }
            to6 to6Var = (to6) obj14;
            fhl fhlVarL = l3j.L("android.permission.CAMERA", null, wceVar, 2);
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
            float f3 = ((Configuration) wceVar.n(bx9Var)).screenWidthDp;
            float f4 = ((Configuration) wceVar.n(bx9Var)).screenHeightDp;
            float fG0 = ln1.G0(f3, wceVar);
            float fG1 = ln1.G0(f4, wceVar);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            zfx.b.getClass();
            float f5 = y29.I;
            float fA = gogVarJ.a() + f5 + 74.0f;
            float fM10getAccessibleSizeD9Ej5fM = a8g.SMALL.m10getAccessibleSizeD9Ej5fM() + 60.0f;
            float f6 = f3 - 32.0f;
            float f7 = ((((f4 - fM10getAccessibleSizeD9Ej5fM) - fA) * 0.5f) + fM10getAccessibleSizeD9Ej5fM) - (f6 / 2.0f);
            float f8 = ((f4 - f6) - f7) + f5;
            float fG2 = ln1.G0(16.0f, wceVar);
            float fG3 = ln1.G0(f7, wceVar);
            float fG4 = ln1.G0(f6, wceVar);
            float fMin = Math.min(fG0, fG1 / 1.3333334f);
            float fMin2 = Math.min(fG1, fG0 * 1.3333334f);
            float fAbs = Math.abs(fG0 - fMin) / 2.0f;
            float fAbs2 = Math.abs(fG1 - fMin2) / 2.0f;
            Unit unit = Unit.a;
            int i5 = i3 & 14;
            boolean z22 = i5 == 4 || wceVar.j(emnVar6);
            int i6 = i3 & SyslogConstants.LOG_ALERT;
            boolean z23 = z22 | (i6 == 32);
            Object objO7 = wceVar.o0();
            if (z23 || objO7 == pk5Var3) {
                fwn fwnVar = new fwn(emnVar6, cameraEntryPoint, null, (byte) 0);
                wceVar.R0(fwnVar);
                obj = fwnVar;
            } else {
                obj = objO7;
            }
            isg.k(wceVar, unit, (Function2) obj);
            boolean zJ2 = (i5 == 4 || wceVar.j(emnVar6)) | wceVar.j(to6Var) | ((i3 & 234881024) == 67108864) | (((i4 == true ? 1 : 0) & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 29360128) == 8388608) | ((i3 & 1879048192) == 536870912) | (((i4 == true ? 1 : 0) & 14) == 4) | ((i3 & 458752) == 131072 || wceVar.j(h44Var)) | wceVar.e(fAbs) | wceVar.e(fAbs2) | wceVar.e(fMin) | wceVar.e(fMin2) | wceVar.e(fG2) | wceVar.e(fG3) | wceVar.e(fG4);
            Object objO8 = wceVar.o0();
            if (zJ2) {
                pk5Var = pk5Var3;
            } else {
                pk5Var = pk5Var3;
                if (objO8 != pk5Var) {
                    pk5Var2 = pk5Var;
                    r9 = wceVar;
                }
                isg.k(r9, emnVar6, (Function2) objO8);
                if (i5 != 4 || r9.j(emnVar6)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i6 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                Object objO9 = r9.o0();
                pk5 pk5Var4 = pk5Var2;
                if (!z5 || objO9 == pk5Var4) {
                    continuation = null;
                    b = 1;
                    fwn fwnVar2 = new fwn(emnVar6, cameraEntryPoint, continuation, b);
                    r9.R0(fwnVar2);
                    obj2 = fwnVar2;
                } else {
                    continuation = null;
                    b = 1;
                    obj2 = objO9;
                }
                isg.k(r9, unit, (Function2) obj2);
                Boolean boolValueOf = Boolean.valueOf(((fmn) uhlVarD0.getValue()).d);
                xln xlnVar3 = ((fmn) uhlVarD0.getValue()).e;
                boolean zH2 = r9.h(uhlVarD0);
                if (i5 != 4 || r9.j(emnVar6)) {
                    b2 = b;
                } else {
                    b2 = 0;
                }
                z6 = (((zH2 ? 1 : 0) | b2) == true ? 1 : 0) | (r9.h(fhlVarL) ? 1 : 0);
                objO0 = r9.o0();
                if (!z6 || objO0 == pk5Var4) {
                    n4l n4lVar = new n4l(emnVar6, fhlVarL, uhlVarD0, continuation, (byte) 5);
                    fhlVar = fhlVarL;
                    emnVar6 = emnVar6;
                    r9.R0(n4lVar);
                    objO0 = n4lVar;
                } else {
                    fhlVar = fhlVarL;
                }
                isg.m(boolValueOf, xlnVar3, (Function2) objO0, r9);
                if (i5 != 4 || r9.j(emnVar6)) {
                    b3 = b;
                } else {
                    b3 = 0;
                }
                Object objO10 = r9.o0();
                if (b3 == 0 || objO10 == pk5Var4) {
                    r10 = 0;
                    dwn dwnVar = new dwn(emnVar6, false ? 1 : 0);
                    r9.R0(dwnVar);
                    obj3 = dwnVar;
                } else {
                    r10 = 0;
                    obj3 = objO10;
                }
                isg.f(unit, (Function1) obj3, r9);
                r0 = (szr.D(r9) ? 1 : 0) ^ b;
                zJ = r9.j(view) | r9.i(r0);
                Object objO11 = r9.o0();
                obj4 = objO11;
                if (zJ || objO11 == pk5Var4) {
                    ewn ewnVar = new ewn(view, r0, r10);
                    r9.R0(ewnVar);
                    obj4 = ewnVar;
                }
                r9.l0((Function0) obj4);
                if (((fmn) r3.getValue()).c) {
                    r9.F0(1706071599);
                    ojlVar = (ojl) uhlVarD1.getValue();
                    if (i5 != 4 || r9.j(emnVar6)) {
                        r13 = b;
                    } else {
                        r13 = r10;
                    }
                    objO5 = r9.o0();
                    if (r13 == 0 || objO5 == pk5Var4) {
                        ojlVar2 = ojlVar;
                        ijm ijmVar = new ijm(1, emnVar6, emn.class, "onEvent", "onEvent(Lcom/alltrails/infra/permissions/android/mvi/MviPermissionEvent;)V", 0, (byte) 26);
                        r9.R0(ijmVar);
                        objO5 = ijmVar;
                    } else {
                        ojlVar2 = ojlVar;
                    }
                    function6 = (Function1) ((dfh) objO5);
                    if (i5 != 4 || r9.j(emnVar6)) {
                        r14 = 1;
                    } else {
                        r14 = r10;
                    }
                    Object objO12 = r9.o0();
                    if (r14 == 0 || objO12 == pk5Var4) {
                        function7 = function6;
                        ijm ijmVar2 = new ijm(1, emnVar6, emn.class, "onPromptPermission", "onPromptPermission(Lcom/alltrails/infra/permissions/android/Permission;)V", 0, (byte) 27);
                        r9.R0(ijmVar2);
                        obj13 = ijmVar2;
                    } else {
                        function7 = function6;
                        obj13 = objO12;
                    }
                    mri.f(ojlVar2, function7, (Function1) ((dfh) obj13), r9, r10);
                    r9.w(r10);
                } else {
                    r9.F0(1706265721);
                    r9.w(r10);
                }
                l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                mok mokVarC = rj3.c(jy9.c, r10);
                int iHashCode = Long.hashCode(r9.N());
                q2q q2qVarP = r9.p();
                o7l o7lVarF = e78.F(r9, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                r9.J0();
                if (r9.S) {
                    r9.o(vuhVar);
                } else {
                    r9.U0();
                }
                h7z.f(r9, mokVarC, ik5.g);
                h7z.f(r9, q2qVarP, ik5.f);
                h7z.b(r9, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(r9, ik5.k);
                h7z.f(r9, o7lVarF, ik5.d);
                if (z) {
                    r9.F0(-165299326);
                    if (i5 != 4 || r9.j(emnVar6)) {
                        r7 = 1;
                    } else {
                        r7 = r10;
                    }
                    Object objO13 = r9.o0();
                    if (r7 == 0 || objO13 == pk5Var4) {
                        ijm ijmVar3 = new ijm(1, emnVar6, emn.class, "onNoCameraAvailable", "onNoCameraAvailable(Ljava/lang/Exception;)V", 0, (byte) 28);
                        r9.R0(ijmVar3);
                        obj12 = ijmVar3;
                    } else {
                        obj12 = objO13;
                    }
                    ?? r4 = r9;
                    keh.c(h44Var, null, (Function1) ((dfh) obj12), r4, 8 | ((i3 >> 15) & 14), 2);
                    ?? r15 = r4;
                    r15.w(r10);
                    r5 = r15;
                } else {
                    emnVar6 = emnVar6;
                    ?? r16 = r9;
                    r16.F0(-165148449);
                    r16.w(r10);
                    r5 = r16;
                }
                if (((fmn) r3.getValue()).l) {
                    f = r34;
                    c = 2;
                    r5.F0(-164843905);
                    r5.w(r10);
                } else {
                    r5.F0(-165096648);
                    f = f5;
                    c = 2;
                    r(ut3.J0(ut3.H0(phw.d(l7lVar, 1.0f), f, 0.0f, 2), 0.0f, f7, 0.0f, f8, 5), r5, r10);
                    r5.w(r10);
                }
                r3 = r5;
                f2 = f;
                uwm.f(f7, f6, null, 0, r3, 6, 24);
                if (!((fmn) r3.getValue()).h || vzd.v(fhlVar.b())) {
                    b4 = 2;
                    z7 = false;
                    r3.F0(-164168353);
                    r3.w(false);
                } else {
                    r3.F0(-164586388);
                    ojl ojlVar3 = (ojl) uhlVarD1.getValue();
                    b4 = 2;
                    o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.d(l7lVar, 1.0f), f2, 0.0f, 2), 0.0f, f7, 0.0f, f8, 5);
                    boolean z24 = i5 == 4 || r3.j(emnVar6);
                    Object objO14 = r3.o0();
                    Object obj15 = objO14;
                    if (z24 || objO14 == pk5Var4) {
                        Function0 function8 = new Function0() { // from class: cwn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                u9w u9wVar2;
                                Object value3;
                                byte b6 = b4;
                                emn emnVar7 = emnVar6;
                                switch (b6) {
                                    case 0:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                        v9w v9wVar = emnVar7.o;
                                        e6x e6xVar = v9wVar.a;
                                        u9w u9wVar3 = (u9w) e6xVar.getValue();
                                        if (u9wVar3 != null) {
                                            int i7 = u9wVar3.c;
                                            int i8 = u9wVar3.a + 1;
                                            if (i7 > i8) {
                                                do {
                                                    value2 = e6xVar.getValue();
                                                    u9w u9wVar4 = (u9w) value2;
                                                    if (u9wVar4 != null) {
                                                        List list = u9wVar4.b;
                                                        list.getClass();
                                                        u9wVar2 = new u9w(i8, list);
                                                    } else {
                                                        u9wVar2 = null;
                                                    }
                                                } while (!e6xVar.k(value2, u9wVar2));
                                            } else {
                                                e6x e6xVar2 = v9wVar.a;
                                                do {
                                                    value = e6xVar2.getValue();
                                                } while (!e6xVar2.k(value, null));
                                            }
                                        }
                                        break;
                                    case 1:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                        e6x e6xVar3 = emnVar7.o.a;
                                        do {
                                            value3 = e6xVar3.getValue();
                                        } while (!e6xVar3.k(value3, null));
                                        break;
                                    default:
                                        emnVar7.C6();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r3.R0(function8);
                        obj15 = function8;
                    }
                    z7 = false;
                    C(ojlVar3, o7lVarJ0, (Function0) obj15, r3, 0);
                    r3.w(false);
                }
                z8 = ((fmn) r3.getValue()).g;
                if (i5 != 4 || r3.j(emnVar6)) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
                objO1 = r3.o0();
                if (!z9 || objO1 == pk5Var4) {
                    z10 = z8;
                    ?? r17 = r3;
                    emnVar3 = emnVar;
                    hrm hrmVar = new hrm(0, emnVar3, emn.class, "onCloseClick", "onCloseClick()V", 0, (byte) 12);
                    r17.R0(hrmVar);
                    objO1 = hrmVar;
                    r11 = r17;
                } else {
                    r11 = r3;
                    z10 = z8;
                    emnVar3 = emnVar6;
                }
                dfh dfhVar = (dfh) objO1;
                if (i5 != 4 || r11.j(emnVar3)) {
                    z11 = true;
                } else {
                    z11 = z7;
                }
                Object objO15 = r11.o0();
                obj5 = objO15;
                if (z11 || objO15 == pk5Var4) {
                    hrm hrmVar2 = new hrm(0, emnVar3, emn.class, "onInfoClick", "onInfoClick()V", 0, HttpConstants.CR);
                    r11.R0(hrmVar2);
                    obj5 = hrmVar2;
                }
                boolean z25 = ((fmn) r3.getValue()).j;
                o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 60.0f, 0.0f, 0.0f, 13);
                ka3 ka3Var2 = jy9.d;
                fk3Var = fk3.a;
                r6 = r11;
                u8o.c(z10, z2, z25, fk3Var.a(o7lVarJ1, ka3Var2), (Function0) dfhVar, (Function0) ((dfh) obj5), r6, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                File file = ((fmn) r3.getValue()).a;
                fmnVar = (fmn) r3.getValue();
                zV = vzd.v(fhlVar.b());
                if (fmnVar.i) {
                    gawVar = gaw.LOADING;
                } else if (zV) {
                    gawVar = gaw.ENABLED;
                } else {
                    gawVar = gaw.DISABLED;
                }
                gaw gawVar2 = gawVar;
                ka3Var = jy9.j;
                o7l o7lVarJ2 = ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, 0.0f, 0.0f, ln1.s0(r6, i), 7);
                Integer num = ((fmn) r3.getValue()).k;
                boolean z26 = ((fmn) r3.getValue()).b;
                if (i5 != 4 || r6.j(emnVar)) {
                    z12 = true;
                } else {
                    z12 = z7;
                }
                objO2 = r6.o0();
                if (!z12 || objO2 == pk5Var4) {
                    ?? r18 = r6;
                    jsn jsnVar = new jsn(0, emnVar, emn.class, "onUploadClick", "onUploadClick()Lkotlinx/coroutines/Job;", 8, (byte) 3);
                    emnVar4 = emnVar;
                    r18.R0(jsnVar);
                    objO2 = jsnVar;
                    r12 = r18;
                } else {
                    emnVar4 = emnVar;
                    r12 = r6;
                }
                Function0 function9 = (Function0) objO2;
                boolean zJ3 = r12.j(to6Var);
                if (i5 != 4 || r12.j(emnVar4)) {
                    z13 = true;
                } else {
                    z13 = z7;
                }
                z14 = zJ3 | z13;
                Object objO16 = r12.o0();
                obj6 = objO16;
                if (z14 || objO16 == pk5Var4) {
                    nam namVar = new nam(to6Var, emnVar4, (byte) 22);
                    r12.R0(namVar);
                    obj6 = namVar;
                }
                emnVar5 = emnVar4;
                z15 = z7;
                oie.g(file, z26, gawVar2, o7lVarJ2, num, function9, function0, (Function0) obj6, r12, i3 & 3670016);
                boolean z27 = ((fmn) r3.getValue()).d;
                xlnVar = ((fmn) r3.getValue()).e;
                if (i5 != 4 || r12.j(emnVar5)) {
                    z16 = true;
                } else {
                    z16 = z15 ? 1 : 0;
                }
                objO3 = r12.o0();
                if (!z16 || objO3 == pk5Var4) {
                    xlnVar2 = xlnVar;
                    emnVar2 = emnVar5;
                    hrm hrmVar3 = new hrm(0, emnVar2, emn.class, "onHideModal", "onHideModal()V", 0, (byte) 14);
                    r12.R0(hrmVar3);
                    objO3 = hrmVar3;
                } else {
                    emnVar2 = emnVar5;
                    xlnVar2 = xlnVar;
                }
                dfh dfhVar2 = (dfh) objO3;
                if (i5 != 4 || r12.j(emnVar2)) {
                    z17 = true;
                } else {
                    z17 = z15 ? 1 : 0;
                }
                Object objO17 = r12.o0();
                obj7 = objO17;
                if (z17 || objO17 == pk5Var4) {
                    hrm hrmVar4 = new hrm(0, emnVar2, emn.class, "onModalPrimaryButtonClick", "onModalPrimaryButtonClick()V", 0, (byte) 15);
                    r12.R0(hrmVar4);
                    obj7 = hrmVar4;
                }
                dfh dfhVar3 = (dfh) obj7;
                if (i5 != 4 || r12.j(emnVar2)) {
                    z18 = true;
                } else {
                    z18 = z15 ? 1 : 0;
                }
                Object objO18 = r12.o0();
                if (!z18 || objO18 == pk5Var4) {
                    hrm hrmVar5 = new hrm(0, emnVar2, emn.class, "onModalSecondaryButtonClick", "onModalSecondaryButtonClick()V", 0, (byte) 16);
                    r12.R0(hrmVar5);
                    obj8 = hrmVar5;
                } else {
                    obj8 = objO18;
                }
                d8j.e(z27, (Function0) dfhVar2, xlnVar2, (Function0) dfhVar3, (Function0) ((dfh) obj8), r12, 0);
                if (vzd.v(fhlVar.b())) {
                    r12.F0(410401292);
                    u9wVar = ((fmn) uhlVarD0.getValue()).f;
                    if (u9wVar == null) {
                        r12.F0(-162461835);
                        r12.w(z15);
                    } else {
                        r12.F0(-162461834);
                        float fA2 = gogVarJ.a() + f2 + y29.J + y29.C;
                        float f9 = y29.G;
                        float f10 = fA2 + f9;
                        strD0 = uq50.d0(r12, R.string.observation_onboarding_popup_content_description);
                        b5 = 2;
                        o7l o7lVarJ3 = ut3.J0(ut3.H0(fk3Var.a(l7lVar, ka3Var), f9, 0.0f, 2), 0.0f, 0.0f, 0.0f, f10, 7);
                        zH = r12.h(strD0);
                        Object objO19 = r12.o0();
                        obj9 = objO19;
                        if (zH || objO19 == pk5Var4) {
                            nln nlnVar = new nln(strD0, b5);
                            r12.R0(nlnVar);
                            obj9 = nlnVar;
                        }
                        o7l o7lVarC = yhv.c(o7lVarJ3, z15, (Function1) obj9);
                        if (i5 != 4 || r12.j(emnVar2)) {
                            z19 = true;
                        } else {
                            z19 = z15 ? 1 : 0;
                        }
                        objO4 = r12.o0();
                        if (z19 || objO4 == pk5Var4) {
                            hrm hrmVar6 = new hrm(0, emnVar, emn.class, "onOnboardingShown", "onOnboardingShown()V", 0, (byte) 11);
                            emnVar2 = emnVar;
                            r12.R0(hrmVar6);
                            objO4 = hrmVar6;
                        }
                        Function0 function10 = (Function0) ((dfh) objO4);
                        if (i5 != 4 || r12.j(emnVar2)) {
                            z20 = true;
                        } else {
                            z20 = z15 ? 1 : 0;
                        }
                        Object objO20 = r12.o0();
                        obj10 = objO20;
                        if (z20 || objO20 == pk5Var4) {
                            final byte b6 = z15 ? (byte) 1 : (byte) 0;
                            Function0 function11 = new Function0() { // from class: cwn
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    u9w u9wVar2;
                                    Object value3;
                                    byte b7 = b6;
                                    emn emnVar7 = emnVar2;
                                    switch (b7) {
                                        case 0:
                                            emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                            v9w v9wVar = emnVar7.o;
                                            e6x e6xVar = v9wVar.a;
                                            u9w u9wVar3 = (u9w) e6xVar.getValue();
                                            if (u9wVar3 != null) {
                                                int i7 = u9wVar3.c;
                                                int i8 = u9wVar3.a + 1;
                                                if (i7 > i8) {
                                                    do {
                                                        value2 = e6xVar.getValue();
                                                        u9w u9wVar4 = (u9w) value2;
                                                        if (u9wVar4 != null) {
                                                            List list = u9wVar4.b;
                                                            list.getClass();
                                                            u9wVar2 = new u9w(i8, list);
                                                        } else {
                                                            u9wVar2 = null;
                                                        }
                                                    } while (!e6xVar.k(value2, u9wVar2));
                                                } else {
                                                    e6x e6xVar2 = v9wVar.a;
                                                    do {
                                                        value = e6xVar2.getValue();
                                                    } while (!e6xVar2.k(value, null));
                                                }
                                            }
                                            break;
                                        case 1:
                                            emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                            e6x e6xVar3 = emnVar7.o.a;
                                            do {
                                                value3 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value3, null));
                                            break;
                                        default:
                                            emnVar7.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            r12.R0(function11);
                            obj10 = function11;
                        }
                        Function0 function12 = (Function0) obj10;
                        if (i5 != 4 || r12.j(emnVar2)) {
                            z21 = true;
                        } else {
                            z21 = z15 ? 1 : 0;
                        }
                        Object objO21 = r12.o0();
                        obj11 = objO21;
                        if (z21 || objO21 == pk5Var4) {
                            final byte b7 = 1;
                            Function0 function13 = new Function0() { // from class: cwn
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    u9w u9wVar2;
                                    Object value3;
                                    byte b8 = b7;
                                    emn emnVar7 = emnVar2;
                                    switch (b8) {
                                        case 0:
                                            emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                            v9w v9wVar = emnVar7.o;
                                            e6x e6xVar = v9wVar.a;
                                            u9w u9wVar3 = (u9w) e6xVar.getValue();
                                            if (u9wVar3 != null) {
                                                int i7 = u9wVar3.c;
                                                int i8 = u9wVar3.a + 1;
                                                if (i7 > i8) {
                                                    do {
                                                        value2 = e6xVar.getValue();
                                                        u9w u9wVar4 = (u9w) value2;
                                                        if (u9wVar4 != null) {
                                                            List list = u9wVar4.b;
                                                            list.getClass();
                                                            u9wVar2 = new u9w(i8, list);
                                                        } else {
                                                            u9wVar2 = null;
                                                        }
                                                    } while (!e6xVar.k(value2, u9wVar2));
                                                } else {
                                                    e6x e6xVar2 = v9wVar.a;
                                                    do {
                                                        value = e6xVar2.getValue();
                                                    } while (!e6xVar2.k(value, null));
                                                }
                                            }
                                            break;
                                        case 1:
                                            emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                            e6x e6xVar3 = emnVar7.o.a;
                                            do {
                                                value3 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value3, null));
                                            break;
                                        default:
                                            emnVar7.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            r12.R0(function13);
                            obj11 = function13;
                        }
                        scj.d(u9wVar, o7lVarC, function10, function12, (Function0) obj11, r12, 8);
                        Unit unit2 = Unit.a;
                        r12.w(z15);
                    }
                    r12.w(z15);
                } else {
                    r12.F0(-161428449);
                    r12.w(z15);
                }
                r12.w(true);
                r8 = r12;
            }
            pk5Var2 = pk5Var;
            iwn iwnVar = new iwn(to6Var, emnVar6, function1, function5, function2, function3, function4, h44Var, fAbs, fAbs2, fMin, fMin2, fG2, fG3, fG4, null);
            to6Var = to6Var;
            wce wceVar2 = wceVar;
            wceVar2.R0(iwnVar);
            objO8 = iwnVar;
            r9 = wceVar2;
            isg.k(r9, emnVar6, (Function2) objO8);
            if (i5 != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i6 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            Object objO22 = r9.o0();
            pk5 pk5Var5 = pk5Var2;
            if (z5) {
                continuation = null;
                b = 1;
                fwn fwnVar3 = new fwn(emnVar6, cameraEntryPoint, continuation, b);
                r9.R0(fwnVar3);
                obj2 = fwnVar3;
            } else {
                continuation = null;
                b = 1;
                fwn fwnVar4 = new fwn(emnVar6, cameraEntryPoint, continuation, b);
                r9.R0(fwnVar4);
                obj2 = fwnVar4;
            }
            isg.k(r9, unit, (Function2) obj2);
            Boolean boolValueOf2 = Boolean.valueOf(((fmn) uhlVarD0.getValue()).d);
            xln xlnVar4 = ((fmn) uhlVarD0.getValue()).e;
            boolean zH3 = r9.h(uhlVarD0);
            if (i5 != 4) {
                b2 = b;
            } else {
                b2 = b;
            }
            z6 = (((zH3 ? 1 : 0) | b2) == true ? 1 : 0) | (r9.h(fhlVarL) ? 1 : 0);
            objO0 = r9.o0();
            if (z6) {
                n4l n4lVar2 = new n4l(emnVar6, fhlVarL, uhlVarD0, continuation, (byte) 5);
                fhlVar = fhlVarL;
                emnVar6 = emnVar6;
                r9.R0(n4lVar2);
                objO0 = n4lVar2;
            } else {
                n4l n4lVar3 = new n4l(emnVar6, fhlVarL, uhlVarD0, continuation, (byte) 5);
                fhlVar = fhlVarL;
                emnVar6 = emnVar6;
                r9.R0(n4lVar3);
                objO0 = n4lVar3;
            }
            isg.m(boolValueOf2, xlnVar4, (Function2) objO0, r9);
            if (i5 != 4) {
                b3 = b;
            } else {
                b3 = b;
            }
            Object objO110 = r9.o0();
            if (b3 == 0) {
                r10 = 0;
                dwn dwnVar2 = new dwn(emnVar6, false ? 1 : 0);
                r9.R0(dwnVar2);
                obj3 = dwnVar2;
            } else {
                r10 = 0;
                dwn dwnVar3 = new dwn(emnVar6, false ? 1 : 0);
                r9.R0(dwnVar3);
                obj3 = dwnVar3;
            }
            isg.f(unit, (Function1) obj3, r9);
            r0 = (szr.D(r9) ? 1 : 0) ^ b;
            zJ = r9.j(view) | r9.i(r0);
            Object objO111 = r9.o0();
            obj4 = objO111;
            if (zJ) {
                ewn ewnVar2 = new ewn(view, r0, r10);
                r9.R0(ewnVar2);
                obj4 = ewnVar2;
            } else {
                ewn ewnVar3 = new ewn(view, r0, r10);
                r9.R0(ewnVar3);
                obj4 = ewnVar3;
            }
            r9.l0((Function0) obj4);
            if (((fmn) r3.getValue()).c) {
                r9.F0(1706071599);
                ojlVar = (ojl) uhlVarD1.getValue();
                if (i5 != 4) {
                    r13 = b;
                } else {
                    r13 = b;
                }
                objO5 = r9.o0();
                if (r13 == 0) {
                    ojlVar2 = ojlVar;
                    ijm ijmVar4 = new ijm(1, emnVar6, emn.class, "onEvent", "onEvent(Lcom/alltrails/infra/permissions/android/mvi/MviPermissionEvent;)V", 0, (byte) 26);
                    r9.R0(ijmVar4);
                    objO5 = ijmVar4;
                } else {
                    ojlVar2 = ojlVar;
                    ijm ijmVar5 = new ijm(1, emnVar6, emn.class, "onEvent", "onEvent(Lcom/alltrails/infra/permissions/android/mvi/MviPermissionEvent;)V", 0, (byte) 26);
                    r9.R0(ijmVar5);
                    objO5 = ijmVar5;
                }
                function6 = (Function1) ((dfh) objO5);
                if (i5 != 4) {
                    r14 = 1;
                } else {
                    r14 = 1;
                }
                Object objO112 = r9.o0();
                if (r14 == 0) {
                    function7 = function6;
                    ijm ijmVar6 = new ijm(1, emnVar6, emn.class, "onPromptPermission", "onPromptPermission(Lcom/alltrails/infra/permissions/android/Permission;)V", 0, (byte) 27);
                    r9.R0(ijmVar6);
                    obj13 = ijmVar6;
                } else {
                    function7 = function6;
                    ijm ijmVar7 = new ijm(1, emnVar6, emn.class, "onPromptPermission", "onPromptPermission(Lcom/alltrails/infra/permissions/android/Permission;)V", 0, (byte) 27);
                    r9.R0(ijmVar7);
                    obj13 = ijmVar7;
                }
                mri.f(ojlVar2, function7, (Function1) ((dfh) obj13), r9, r10);
                r9.w(r10);
            } else {
                r9.F0(1706265721);
                r9.w(r10);
            }
            l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            mok mokVarC2 = rj3.c(jy9.c, r10);
            int iHashCode2 = Long.hashCode(r9.N());
            q2q q2qVarP2 = r9.p();
            o7l o7lVarF2 = e78.F(r9, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            r9.J0();
            if (r9.S) {
                r9.o(vuhVar);
            } else {
                r9.U0();
            }
            h7z.f(r9, mokVarC2, ik5.g);
            h7z.f(r9, q2qVarP2, ik5.f);
            h7z.b(r9, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(r9, ik5.k);
            h7z.f(r9, o7lVarF2, ik5.d);
            if (z) {
                r9.F0(-165299326);
                if (i5 != 4) {
                    r7 = 1;
                } else {
                    r7 = 1;
                }
                Object objO113 = r9.o0();
                if (r7 == 0) {
                    ijm ijmVar8 = new ijm(1, emnVar6, emn.class, "onNoCameraAvailable", "onNoCameraAvailable(Ljava/lang/Exception;)V", 0, (byte) 28);
                    r9.R0(ijmVar8);
                    obj12 = ijmVar8;
                } else {
                    ijm ijmVar9 = new ijm(1, emnVar6, emn.class, "onNoCameraAvailable", "onNoCameraAvailable(Ljava/lang/Exception;)V", 0, (byte) 28);
                    r9.R0(ijmVar9);
                    obj12 = ijmVar9;
                }
                ?? r19 = r9;
                keh.c(h44Var, null, (Function1) ((dfh) obj12), r19, 8 | ((i3 >> 15) & 14), 2);
                ?? r110 = r19;
                r110.w(r10);
                r5 = r110;
            } else {
                emnVar6 = emnVar6;
                ?? r111 = r9;
                r111.F0(-165148449);
                r111.w(r10);
                r5 = r111;
            }
            if (((fmn) r3.getValue()).l) {
                r5.F0(-165096648);
                f = f5;
                c = 2;
                r(ut3.J0(ut3.H0(phw.d(l7lVar, 1.0f), f, 0.0f, 2), 0.0f, f7, 0.0f, f8, 5), r5, r10);
                r5.w(r10);
            } else {
                f = r34;
                c = 2;
                r5.F0(-164843905);
                r5.w(r10);
            }
            r3 = r5;
            f2 = f;
            uwm.f(f7, f6, null, 0, r3, 6, 24);
            if (((fmn) r3.getValue()).h) {
                b4 = 2;
                z7 = false;
                r3.F0(-164168353);
                r3.w(false);
            } else {
                b4 = 2;
                z7 = false;
                r3.F0(-164168353);
                r3.w(false);
            }
            z8 = ((fmn) r3.getValue()).g;
            if (i5 != 4) {
                z9 = true;
            } else {
                z9 = true;
            }
            objO1 = r3.o0();
            if (z9) {
                z10 = z8;
                ?? r112 = r3;
                emnVar3 = emnVar;
                hrm hrmVar7 = new hrm(0, emnVar3, emn.class, "onCloseClick", "onCloseClick()V", 0, (byte) 12);
                r112.R0(hrmVar7);
                objO1 = hrmVar7;
                r11 = r112;
            } else {
                z10 = z8;
                ?? r113 = r3;
                emnVar3 = emnVar;
                hrm hrmVar8 = new hrm(0, emnVar3, emn.class, "onCloseClick", "onCloseClick()V", 0, (byte) 12);
                r113.R0(hrmVar8);
                objO1 = hrmVar8;
                r11 = r113;
            }
            dfh dfhVar4 = (dfh) objO1;
            if (i5 != 4) {
                z11 = true;
            } else {
                z11 = true;
            }
            Object objO114 = r11.o0();
            obj5 = objO114;
            if (z11) {
                hrm hrmVar9 = new hrm(0, emnVar3, emn.class, "onInfoClick", "onInfoClick()V", 0, HttpConstants.CR);
                r11.R0(hrmVar9);
                obj5 = hrmVar9;
            } else {
                hrm hrmVar10 = new hrm(0, emnVar3, emn.class, "onInfoClick", "onInfoClick()V", 0, HttpConstants.CR);
                r11.R0(hrmVar10);
                obj5 = hrmVar10;
            }
            boolean z28 = ((fmn) r3.getValue()).j;
            o7l o7lVarJ4 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 60.0f, 0.0f, 0.0f, 13);
            ka3 ka3Var3 = jy9.d;
            fk3Var = fk3.a;
            r6 = r11;
            u8o.c(z10, z2, z28, fk3Var.a(o7lVarJ4, ka3Var3), (Function0) dfhVar4, (Function0) ((dfh) obj5), r6, (i3 >> 6) & SyslogConstants.LOG_ALERT);
            File file2 = ((fmn) r3.getValue()).a;
            fmnVar = (fmn) r3.getValue();
            zV = vzd.v(fhlVar.b());
            if (fmnVar.i) {
                gawVar = gaw.LOADING;
            } else if (zV) {
                gawVar = gaw.ENABLED;
            } else {
                gawVar = gaw.DISABLED;
            }
            gaw gawVar3 = gawVar;
            ka3Var = jy9.j;
            o7l o7lVarJ5 = ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, 0.0f, 0.0f, ln1.s0(r6, i), 7);
            Integer num2 = ((fmn) r3.getValue()).k;
            boolean z29 = ((fmn) r3.getValue()).b;
            if (i5 != 4) {
                z12 = true;
            } else {
                z12 = true;
            }
            objO2 = r6.o0();
            if (z12) {
                ?? r114 = r6;
                jsn jsnVar2 = new jsn(0, emnVar, emn.class, "onUploadClick", "onUploadClick()Lkotlinx/coroutines/Job;", 8, (byte) 3);
                emnVar4 = emnVar;
                r114.R0(jsnVar2);
                objO2 = jsnVar2;
                r12 = r114;
            } else {
                ?? r115 = r6;
                jsn jsnVar3 = new jsn(0, emnVar, emn.class, "onUploadClick", "onUploadClick()Lkotlinx/coroutines/Job;", 8, (byte) 3);
                emnVar4 = emnVar;
                r115.R0(jsnVar3);
                objO2 = jsnVar3;
                r12 = r115;
            }
            Function0 function14 = (Function0) objO2;
            boolean zJ4 = r12.j(to6Var);
            if (i5 != 4) {
                z13 = true;
            } else {
                z13 = true;
            }
            z14 = zJ4 | z13;
            Object objO115 = r12.o0();
            obj6 = objO115;
            if (z14) {
                nam namVar2 = new nam(to6Var, emnVar4, (byte) 22);
                r12.R0(namVar2);
                obj6 = namVar2;
            } else {
                nam namVar3 = new nam(to6Var, emnVar4, (byte) 22);
                r12.R0(namVar3);
                obj6 = namVar3;
            }
            emnVar5 = emnVar4;
            z15 = z7;
            oie.g(file2, z29, gawVar3, o7lVarJ5, num2, function14, function0, (Function0) obj6, r12, i3 & 3670016);
            boolean z210 = ((fmn) r3.getValue()).d;
            xlnVar = ((fmn) r3.getValue()).e;
            if (i5 != 4) {
                z16 = true;
            } else {
                z16 = true;
            }
            objO3 = r12.o0();
            if (z16) {
                xlnVar2 = xlnVar;
                emnVar2 = emnVar5;
                hrm hrmVar11 = new hrm(0, emnVar2, emn.class, "onHideModal", "onHideModal()V", 0, (byte) 14);
                r12.R0(hrmVar11);
                objO3 = hrmVar11;
            } else {
                xlnVar2 = xlnVar;
                emnVar2 = emnVar5;
                hrm hrmVar12 = new hrm(0, emnVar2, emn.class, "onHideModal", "onHideModal()V", 0, (byte) 14);
                r12.R0(hrmVar12);
                objO3 = hrmVar12;
            }
            dfh dfhVar5 = (dfh) objO3;
            if (i5 != 4) {
                z17 = true;
            } else {
                z17 = true;
            }
            Object objO116 = r12.o0();
            obj7 = objO116;
            if (z17) {
                hrm hrmVar13 = new hrm(0, emnVar2, emn.class, "onModalPrimaryButtonClick", "onModalPrimaryButtonClick()V", 0, (byte) 15);
                r12.R0(hrmVar13);
                obj7 = hrmVar13;
            } else {
                hrm hrmVar14 = new hrm(0, emnVar2, emn.class, "onModalPrimaryButtonClick", "onModalPrimaryButtonClick()V", 0, (byte) 15);
                r12.R0(hrmVar14);
                obj7 = hrmVar14;
            }
            dfh dfhVar6 = (dfh) obj7;
            if (i5 != 4) {
                z18 = true;
            } else {
                z18 = true;
            }
            Object objO117 = r12.o0();
            if (z18) {
                hrm hrmVar15 = new hrm(0, emnVar2, emn.class, "onModalSecondaryButtonClick", "onModalSecondaryButtonClick()V", 0, (byte) 16);
                r12.R0(hrmVar15);
                obj8 = hrmVar15;
            } else {
                hrm hrmVar16 = new hrm(0, emnVar2, emn.class, "onModalSecondaryButtonClick", "onModalSecondaryButtonClick()V", 0, (byte) 16);
                r12.R0(hrmVar16);
                obj8 = hrmVar16;
            }
            d8j.e(z210, (Function0) dfhVar5, xlnVar2, (Function0) dfhVar6, (Function0) ((dfh) obj8), r12, 0);
            if (vzd.v(fhlVar.b())) {
                r12.F0(410401292);
                u9wVar = ((fmn) uhlVarD0.getValue()).f;
                if (u9wVar == null) {
                    r12.F0(-162461835);
                    r12.w(z15);
                } else {
                    r12.F0(-162461834);
                    float fA3 = gogVarJ.a() + f2 + y29.J + y29.C;
                    float f11 = y29.G;
                    float f12 = fA3 + f11;
                    strD0 = uq50.d0(r12, R.string.observation_onboarding_popup_content_description);
                    b5 = 2;
                    o7l o7lVarJ6 = ut3.J0(ut3.H0(fk3Var.a(l7lVar, ka3Var), f11, 0.0f, 2), 0.0f, 0.0f, 0.0f, f12, 7);
                    zH = r12.h(strD0);
                    Object objO118 = r12.o0();
                    obj9 = objO118;
                    if (zH) {
                        nln nlnVar2 = new nln(strD0, b5);
                        r12.R0(nlnVar2);
                        obj9 = nlnVar2;
                    } else {
                        nln nlnVar3 = new nln(strD0, b5);
                        r12.R0(nlnVar3);
                        obj9 = nlnVar3;
                    }
                    o7l o7lVarC2 = yhv.c(o7lVarJ6, z15, (Function1) obj9);
                    if (i5 != 4) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    objO4 = r12.o0();
                    if (z19) {
                        hrm hrmVar17 = new hrm(0, emnVar, emn.class, "onOnboardingShown", "onOnboardingShown()V", 0, (byte) 11);
                        emnVar2 = emnVar;
                        r12.R0(hrmVar17);
                        objO4 = hrmVar17;
                    } else {
                        hrm hrmVar18 = new hrm(0, emnVar, emn.class, "onOnboardingShown", "onOnboardingShown()V", 0, (byte) 11);
                        emnVar2 = emnVar;
                        r12.R0(hrmVar18);
                        objO4 = hrmVar18;
                    }
                    Function0 function15 = (Function0) ((dfh) objO4);
                    if (i5 != 4) {
                        z20 = true;
                    } else {
                        z20 = true;
                    }
                    Object objO23 = r12.o0();
                    obj10 = objO23;
                    if (z20) {
                        final byte b8 = z15 ? (byte) 1 : (byte) 0;
                        Function0 function16 = new Function0() { // from class: cwn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                u9w u9wVar2;
                                Object value3;
                                byte b9 = b8;
                                emn emnVar7 = emnVar2;
                                switch (b9) {
                                    case 0:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                        v9w v9wVar = emnVar7.o;
                                        e6x e6xVar = v9wVar.a;
                                        u9w u9wVar3 = (u9w) e6xVar.getValue();
                                        if (u9wVar3 != null) {
                                            int i7 = u9wVar3.c;
                                            int i8 = u9wVar3.a + 1;
                                            if (i7 > i8) {
                                                do {
                                                    value2 = e6xVar.getValue();
                                                    u9w u9wVar4 = (u9w) value2;
                                                    if (u9wVar4 != null) {
                                                        List list = u9wVar4.b;
                                                        list.getClass();
                                                        u9wVar2 = new u9w(i8, list);
                                                    } else {
                                                        u9wVar2 = null;
                                                    }
                                                } while (!e6xVar.k(value2, u9wVar2));
                                            } else {
                                                e6x e6xVar2 = v9wVar.a;
                                                do {
                                                    value = e6xVar2.getValue();
                                                } while (!e6xVar2.k(value, null));
                                            }
                                        }
                                        break;
                                    case 1:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                        e6x e6xVar3 = emnVar7.o.a;
                                        do {
                                            value3 = e6xVar3.getValue();
                                        } while (!e6xVar3.k(value3, null));
                                        break;
                                    default:
                                        emnVar7.C6();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r12.R0(function16);
                        obj10 = function16;
                    } else {
                        final byte b9 = z15 ? (byte) 1 : (byte) 0;
                        Function0 function17 = new Function0() { // from class: cwn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                u9w u9wVar2;
                                Object value3;
                                byte b10 = b9;
                                emn emnVar7 = emnVar2;
                                switch (b10) {
                                    case 0:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                        v9w v9wVar = emnVar7.o;
                                        e6x e6xVar = v9wVar.a;
                                        u9w u9wVar3 = (u9w) e6xVar.getValue();
                                        if (u9wVar3 != null) {
                                            int i7 = u9wVar3.c;
                                            int i8 = u9wVar3.a + 1;
                                            if (i7 > i8) {
                                                do {
                                                    value2 = e6xVar.getValue();
                                                    u9w u9wVar4 = (u9w) value2;
                                                    if (u9wVar4 != null) {
                                                        List list = u9wVar4.b;
                                                        list.getClass();
                                                        u9wVar2 = new u9w(i8, list);
                                                    } else {
                                                        u9wVar2 = null;
                                                    }
                                                } while (!e6xVar.k(value2, u9wVar2));
                                            } else {
                                                e6x e6xVar2 = v9wVar.a;
                                                do {
                                                    value = e6xVar2.getValue();
                                                } while (!e6xVar2.k(value, null));
                                            }
                                        }
                                        break;
                                    case 1:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                        e6x e6xVar3 = emnVar7.o.a;
                                        do {
                                            value3 = e6xVar3.getValue();
                                        } while (!e6xVar3.k(value3, null));
                                        break;
                                    default:
                                        emnVar7.C6();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r12.R0(function17);
                        obj10 = function17;
                    }
                    Function0 function18 = (Function0) obj10;
                    if (i5 != 4) {
                        z21 = true;
                    } else {
                        z21 = true;
                    }
                    Object objO24 = r12.o0();
                    obj11 = objO24;
                    if (z21) {
                        final byte b10 = 1;
                        Function0 function19 = new Function0() { // from class: cwn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                u9w u9wVar2;
                                Object value3;
                                byte b11 = b10;
                                emn emnVar7 = emnVar2;
                                switch (b11) {
                                    case 0:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                        v9w v9wVar = emnVar7.o;
                                        e6x e6xVar = v9wVar.a;
                                        u9w u9wVar3 = (u9w) e6xVar.getValue();
                                        if (u9wVar3 != null) {
                                            int i7 = u9wVar3.c;
                                            int i8 = u9wVar3.a + 1;
                                            if (i7 > i8) {
                                                do {
                                                    value2 = e6xVar.getValue();
                                                    u9w u9wVar4 = (u9w) value2;
                                                    if (u9wVar4 != null) {
                                                        List list = u9wVar4.b;
                                                        list.getClass();
                                                        u9wVar2 = new u9w(i8, list);
                                                    } else {
                                                        u9wVar2 = null;
                                                    }
                                                } while (!e6xVar.k(value2, u9wVar2));
                                            } else {
                                                e6x e6xVar2 = v9wVar.a;
                                                do {
                                                    value = e6xVar2.getValue();
                                                } while (!e6xVar2.k(value, null));
                                            }
                                        }
                                        break;
                                    case 1:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                        e6x e6xVar3 = emnVar7.o.a;
                                        do {
                                            value3 = e6xVar3.getValue();
                                        } while (!e6xVar3.k(value3, null));
                                        break;
                                    default:
                                        emnVar7.C6();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r12.R0(function19);
                        obj11 = function19;
                    } else {
                        final byte b11 = 1;
                        Function0 function110 = new Function0() { // from class: cwn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                u9w u9wVar2;
                                Object value3;
                                byte b12 = b11;
                                emn emnVar7 = emnVar2;
                                switch (b12) {
                                    case 0:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.CtaClicked);
                                        v9w v9wVar = emnVar7.o;
                                        e6x e6xVar = v9wVar.a;
                                        u9w u9wVar3 = (u9w) e6xVar.getValue();
                                        if (u9wVar3 != null) {
                                            int i7 = u9wVar3.c;
                                            int i8 = u9wVar3.a + 1;
                                            if (i7 > i8) {
                                                do {
                                                    value2 = e6xVar.getValue();
                                                    u9w u9wVar4 = (u9w) value2;
                                                    if (u9wVar4 != null) {
                                                        List list = u9wVar4.b;
                                                        list.getClass();
                                                        u9wVar2 = new u9w(i8, list);
                                                    } else {
                                                        u9wVar2 = null;
                                                    }
                                                } while (!e6xVar.k(value2, u9wVar2));
                                            } else {
                                                e6x e6xVar2 = v9wVar.a;
                                                do {
                                                    value = e6xVar2.getValue();
                                                } while (!e6xVar2.k(value, null));
                                            }
                                        }
                                        break;
                                    case 1:
                                        emnVar7.t.a(Tooltip.ObservationsCamera.INSTANCE, o3z.ClosedTooltip);
                                        e6x e6xVar3 = emnVar7.o.a;
                                        do {
                                            value3 = e6xVar3.getValue();
                                        } while (!e6xVar3.k(value3, null));
                                        break;
                                    default:
                                        emnVar7.C6();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r12.R0(function110);
                        obj11 = function110;
                    }
                    scj.d(u9wVar, o7lVarC2, function15, function18, (Function0) obj11, r12, 8);
                    Unit unit3 = Unit.a;
                    r12.w(z15);
                }
                r12.w(z15);
            } else {
                r12.F0(-161428449);
                r12.w(z15);
            }
            r12.w(true);
            r8 = r12;
        } else {
            emnVar2 = emnVar6;
            wce wceVar3 = wceVar;
            wceVar3.w0();
            r8 = wceVar3;
        }
        f6s f6sVarE = r8.E();
        if (f6sVarE != null) {
            f6sVarE.d = new egm(emnVar2, cameraEntryPoint, z, z2, i, h44Var, function0, function2, function1, function3, function4, function5, i2);
        }
    }

    public static void v0(TrackRecorderService trackRecorderService, Notification notification) {
        trackRecorderService.startForeground(1, notification, 8);
    }

    public static final Unit w(View view, boolean z) {
        Window window;
        qpy l530Var;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(z);
        l530Var.f(z);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static void w0(TrackRecorderService trackRecorderService, Notification notification) {
        trackRecorderService.startForeground(1, notification, 8);
    }

    public static final void x(wpn wpnVar, LogbookEntryPoint logbookEntryPoint, boolean z, y3e y3eVar, Function1 function1, y3e y3eVar2, Function0 function0, Function0 function2, Function0 function3, Function0 function4, rk5 rk5Var, int i) {
        final wpn wpnVar2;
        byte b;
        wpnVar.getClass();
        logbookEntryPoint.getClass();
        y3eVar.getClass();
        function1.getClass();
        y3eVar2.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2021698116);
        int i2 = i | (wceVar.j(wpnVar) ? 4 : 2) | (wceVar.f(logbookEntryPoint.ordinal()) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(y3eVar) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.j(function3) ? 67108864 : 33554432) | (wceVar.j(function4) ? 536870912 : 268435456);
        if (wceVar.t0(i2 & 1, (i2 & 306783379) != 306783378)) {
            uhl uhlVarD0 = ut3.d0(wpnVar.o, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(wpnVar.m, wceVar, 0);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean z2 = (i3 == 4 || wceVar.j(wpnVar)) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new rhm(wpnVar, logbookEntryPoint, null, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            boolean z3 = ((i2 & 29360128) == 8388608) | (i3 == 4 || wceVar.j(wpnVar)) | ((1879048192 & i2) == 536870912) | ((57344 & i2) == 16384) | ((3670016 & i2) == 1048576) | ((458752 & i2) == 131072);
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                fu fuVar = new fu(wpnVar, function4, function1, function0, y3eVar2, function2, (Continuation) null, HttpConstants.CR);
                wceVar.R0(fuVar);
                objO1 = fuVar;
            }
            int i4 = wpn.y;
            isg.k(wceVar, r1, (Function2) objO1);
            uhl uhlVarC0 = ut3.c0(r1.u, Boolean.FALSE, null, wceVar, 48, 2);
            final byte b2 = 0;
            uhl uhlVarD2 = ut3.d0(r1.v, wceVar, 0);
            uhl uhlVarU = hvo.u(r1.l, wceVar, 0);
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean z4 = !szr.D(wceVar);
            boolean zJ = wceVar.j(view) | wceVar.i(z4);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                b = 1;
                objO2 = new ewn(view, z4, b);
                wceVar.R0(objO2);
            } else {
                b = 1;
            }
            wceVar.l0((Function0) objO2);
            o7l o7lVarZ = o41.Z(l7l.b);
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            gh5 gh5VarK = szr.K(318241943, wceVar, new dy((Object) wpnVar, z, (Object) function3, (byte) 25));
            final byte b3 = b;
            gh5 gh5VarK2 = szr.K(-1657599500, wceVar, new yf((Object) wpnVar, (Object) uhlVarD0, (Object) function1, (Object) function2, (Object) uhlVarC0, (Object) uhlVarU, (Object) uhlVarD2, (byte) 10));
            wpnVar2 = wpnVar;
            final byte b4 = 2;
            rtu.a(o7lVarZ, null, gh5VarK, null, null, gh5VarK2, 1, false, null, 0.0f, 0L, 0L, 0L, jD, 0L, szr.K(1327144638, wceVar, new kzh((Object) wpnVar, (Object) y3eVar, (Object) uhlVarD0, (Object) uhlVarD1, (byte) 22)), wceVar, 196992, 98202);
            wceVar = wceVar;
            boolean zBooleanValue = ((Boolean) ut3.d0(wpnVar2.t, wceVar, 0).getValue()).booleanValue();
            byte b5 = (i3 == 4 || wceVar.j(wpnVar2)) ? b3 : (byte) 0;
            Object objO3 = wceVar.o0();
            if (b5 != 0 || objO3 == pk5Var) {
                objO3 = new Function0() { // from class: bxn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b2;
                        Continuation continuation = null;
                        wpn wpnVar3 = wpnVar2;
                        switch (b6) {
                            case 0:
                                e6x e6xVar = wpnVar3.t;
                                Boolean bool = Boolean.FALSE;
                                e6xVar.getClass();
                                e6xVar.m(null, bool);
                                wpnVar3.r.l(null);
                                break;
                            case 1:
                                e6x e6xVar2 = wpnVar3.t;
                                Boolean bool2 = Boolean.FALSE;
                                e6xVar2.getClass();
                                e6xVar2.m(null, bool2);
                                wpnVar3.r.l(null);
                                break;
                            default:
                                wpnVar3.getClass();
                                ln1.f0(a930.G(wpnVar3), null, null, new kpn(wpnVar3, continuation, (byte) 0), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO3);
            }
            Function0 function5 = (Function0) objO3;
            byte b6 = (i3 == 4 || wceVar.j(wpnVar2)) ? b3 : (byte) 0;
            Object objO4 = wceVar.o0();
            if (b6 != 0 || objO4 == pk5Var) {
                objO4 = new Function0() { // from class: bxn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b7 = b3;
                        Continuation continuation = null;
                        wpn wpnVar3 = wpnVar2;
                        switch (b7) {
                            case 0:
                                e6x e6xVar = wpnVar3.t;
                                Boolean bool = Boolean.FALSE;
                                e6xVar.getClass();
                                e6xVar.m(null, bool);
                                wpnVar3.r.l(null);
                                break;
                            case 1:
                                e6x e6xVar2 = wpnVar3.t;
                                Boolean bool2 = Boolean.FALSE;
                                e6xVar2.getClass();
                                e6xVar2.m(null, bool2);
                                wpnVar3.r.l(null);
                                break;
                            default:
                                wpnVar3.getClass();
                                ln1.f0(a930.G(wpnVar3), null, null, new kpn(wpnVar3, continuation, (byte) 0), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO4);
            }
            Function0 function6 = (Function0) objO4;
            byte b7 = (i3 == 4 || wceVar.j(wpnVar2)) ? b3 : (byte) 0;
            Object objO5 = wceVar.o0();
            if (b7 != 0 || objO5 == pk5Var) {
                objO5 = new Function0() { // from class: bxn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b8 = b4;
                        Continuation continuation = null;
                        wpn wpnVar3 = wpnVar2;
                        switch (b8) {
                            case 0:
                                e6x e6xVar = wpnVar3.t;
                                Boolean bool = Boolean.FALSE;
                                e6xVar.getClass();
                                e6xVar.m(null, bool);
                                wpnVar3.r.l(null);
                                break;
                            case 1:
                                e6x e6xVar2 = wpnVar3.t;
                                Boolean bool2 = Boolean.FALSE;
                                e6xVar2.getClass();
                                e6xVar2.m(null, bool2);
                                wpnVar3.r.l(null);
                                break;
                            default:
                                wpnVar3.getClass();
                                ln1.f0(a930.G(wpnVar3), null, null, new kpn(wpnVar3, continuation, (byte) 0), 3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO5);
            }
            d8j.e(zBooleanValue, function5, zon.a, function6, (Function0) objO5, wceVar, 384);
        } else {
            wpnVar2 = wpnVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jjm(wpnVar2, logbookEntryPoint, z, y3eVar, function1, y3eVar2, function0, function2, function3, function4, i);
        }
    }

    public static void x0(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }

    public static final Unit y(View view, boolean z) {
        Window window;
        qpy l530Var;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.a;
        }
        c6j c6jVar = new c6j(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(z);
        l530Var.f(z);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        return Unit.a;
    }

    public static long y0(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        return (((long) Float.floatToRawIntBits(motionEvent.getRawY(i))) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32);
    }

    public static final void z(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1218118121);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarK = phw.k(l7lVar, f);
            owt owtVar = pwt.a;
            o7l o7lVarN = yg8.n(hzg.i(o7lVarK, owtVar), py8.d.d(wceVar), owtVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            ofj.p.o(new w8g(R.drawable.ic_denali_service_offline), d6e.h(R.string.observation_waiting_for_signal, "Resource(res=", ")"), ut3.F0(l7lVar, y29.A), m8g.ExtraSmall, l29.d, wceVar, 3072, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 5);
        }
    }

    public static final void z0(long j, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j);
        }
    }
}
