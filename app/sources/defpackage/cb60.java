package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Layout;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.facebook.FacebookException;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.tasks.Task;
import com.mapbox.maps.ScreenCoordinate;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cb60 {
    public static cf7 a;
    public static Task p;
    public static AppSetIdClient q;
    public static final gh5 b = new gh5(false, -211370176, new kh5(3));
    public static final gh5 c = new gh5(false, -823289573, new qh5(4));
    public static final gh5 d = new gh5(false, 1331666409, new zh5(5));
    public static final gh5 e = new gh5(false, 547623876, new kh5(25));
    public static final gh5 f = new gh5(false, 1125112753, new ti5(2));
    public static final String[] g = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] h = {44100, 48000, 32000};
    public static final int[] i = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] j = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] l = {32000, Level.ERROR_INT, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] m = {8000, 16000, 24000, 32000, Level.ERROR_INT, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final int[] n = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] o = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final Object r = new Object();

    public static PendingIntent A(TrackRecorderService trackRecorderService) {
        Intent intent = new Intent(trackRecorderService, (Class<?>) TrackRecorderService.class);
        intent.setAction("ACTION_CONTROL");
        intent.putExtra("CONTROL_TYPE", 10);
        PendingIntent service = PendingIntent.getService(trackRecorderService, 413, intent, 201326592);
        service.getClass();
        return service;
    }

    public static int B(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = h[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? i[i5 - 1] : j[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? k[i5 - 1] : l[i5 - 1];
        } else {
            i7 = m[i5 - 1];
        }
        int i10 = SyslogConstants.LOG_LOCAL2;
        if (i3 == 3) {
            return d6e.D(i7, SyslogConstants.LOG_LOCAL2, i8, i9);
        }
        if (i4 == 1) {
            i10 = 72;
        }
        return d6e.D(i10, i7, i8, i9);
    }

    public static final int C(Layout layout, int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        if (i2 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i2 || lineEnd == i2) {
            if (lineStart == i2) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final float D(long j2) {
        return Math.max(fuu.a(j2), fuu.b(j2));
    }

    public static final boolean E(fgh fghVar, fgh fghVar2) {
        fghVar.getClass();
        fghVar2.getClass();
        if (e4y.a) {
            return z7j.O(((b69) fghVar).c, ((b69) fghVar2).c);
        }
        gjk gjkVar = gjk.o;
        vz3 vz3Var = new vz3(false, false, false, gjkVar, l6.d, m6.k);
        p3 p3Var = (p3) fghVar;
        p3 p3Var2 = (p3) fghVar2;
        if (p3Var == p3Var2) {
            return true;
        }
        Function2 function2K0 = gjkVar.k0();
        Boolean bool = function2K0 != null ? (Boolean) function2K0.invoke(p3Var, p3Var2) : null;
        return bool != null ? bool.booleanValue() : ss4.d.z(vz3Var, gjkVar, p3Var, p3Var2);
    }

    public static String F(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            bArrDigest.getClass();
            return ln1.o(bArrDigest);
        } catch (UnsupportedEncodingException unused) {
            y8c y8cVar = y8c.a;
            return "1";
        } catch (NoSuchAlgorithmException unused2) {
            y8c y8cVar2 = y8c.a;
            return "0";
        }
    }

    public static final long G(long j2) {
        return bb20.c(gmk.b(bhw.e(j2)), gmk.b(bhw.c(j2)));
    }

    public static final String H(int i2, nqg nqgVar) {
        String str;
        nqgVar.getClass();
        if (nqgVar instanceof eqg) {
            str = "body";
        } else if (Intrinsics.f(nqgVar, fqg.a)) {
            str = "divider";
        } else if (nqgVar instanceof iqg) {
            str = "header";
        } else if (nqgVar instanceof mqg) {
            str = "trail";
        } else if (nqgVar instanceof hqg) {
            str = "group";
        } else if (nqgVar instanceof jqg) {
            str = "progress-tracker";
        } else if (nqgVar instanceof lqg) {
            str = "status-badge";
        } else {
            if (!(nqgVar instanceof kqg)) {
                k530.a();
                return null;
            }
            str = "social-proof";
        }
        return "Section-" + str + "-" + i2;
    }

    public static final long I(long j2, long j3) {
        return hzg.b(fuu.a(j3) * z1o.f(j2), fuu.b(j3) * z1o.g(j2));
    }

    public static final bpy J(vli vliVar) {
        vliVar.getClass();
        int i2 = oqi.a[vliVar.ordinal()];
        if (i2 == 1) {
            return new bpy(R.string.saved_lists_sort_last_updated);
        }
        if (i2 == 2) {
            return new bpy(R.string.saved_parks_sort_name);
        }
        k530.a();
        return null;
    }

    public static String K(long j2) {
        return d6e.j(j2, "RowId(value=", ")");
    }

    public static void L(String str) {
        boolean zContains;
        if (str == null || str.length() == 0 || str.length() > 40) {
            if (str == null) {
                str = "<None Provided>";
            }
            lr6.k(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
            return;
        }
        HashSet hashSet = zm1.g;
        synchronized (hashSet) {
            zContains = hashSet.contains(str);
            Unit unit = Unit.a;
        }
        if (zContains) {
            return;
        }
        if (!new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").f(str)) {
            throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
        }
        synchronized (hashSet) {
            hashSet.add(str);
        }
    }

    public static void M(ofj ofjVar, String str) {
        switch (ofjVar.b) {
            case 10:
                ofj ofjVar2 = ofj.s;
                if (ofjVar2 != null) {
                    M(ofjVar2, str);
                }
                break;
            default:
                Log.w("Experiment", str);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ba, code lost:
    
        if (r12 != 3) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.o0 N(defpackage.xb4 r12, boolean r13) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb60.N(xb4, boolean):o0");
    }

    public static void O(Context context, boolean z) {
        synchronized (r) {
            try {
                if (q == null) {
                    q = AppSet.getClient(context);
                }
                Task task = p;
                if (task == null || ((task.isComplete() && !p.isSuccessful()) || (z && p.isComplete()))) {
                    AppSetIdClient appSetIdClient = q;
                    cn1.y(appSetIdClient, "the appSetIdClient shouldn't be null");
                    p = appSetIdClient.getAppSetIdInfo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int P(xb4 xb4Var) throws zzaz {
        int iV = xb4Var.v(4);
        if (iV == 15) {
            if (xb4Var.q() >= 24) {
                return xb4Var.v(24);
            }
            throw zzaz.a(null, "AAC header insufficient data");
        }
        if (iV < 13) {
            return n[iV];
        }
        throw zzaz.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static final void a(uh uhVar, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-73344794);
        int i3 = i2 | (wceVar.h(uhVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.p);
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(yg8.n(l7lVar, jD, owtVarB), y29.E, y29.D);
            mok mokVarC = rj3.c(jy9.c, false);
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
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            String str = uhVar.c;
            str.getClass();
            wv7.c(0, wceVar, null, str);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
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
            vlf vlfVar = vlf.u;
            vlfVar.J(dpy.f(uhVar.d), null, null, null, viy.Size100, 0, 1, null, null, null, wceVar, 1597440, 942);
            vlfVar.I(dpy.f(uhVar.e), null, null, null, uiy.Size100, 0, 2, null, null, null, wceVar, 1597440, 0, 942);
            wceVar.w(true);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new pb(function1, uhVar, (byte) 22);
                wceVar.R0(objO0);
            }
            r(0, wceVar, null, (Function0) objO0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(uhVar, function1, i2, (byte) 5);
        }
    }

    public static final void b(qh qhVar, Function1 function1, Function1 function2, rk5 rk5Var, int i2) {
        qhVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-864255532);
        int i3 = (wceVar.h(qhVar) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-555242870, wceVar, new sd4(qhVar, function2, function1, b2)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sd4(qhVar, function1, function2, i2);
        }
    }

    public static final void c(v5a v5aVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        v5aVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1492874007);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(v5aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.F0(176967815);
            ss4.i.k(v5aVar.a, new tb60(v5aVar.c, function0), null, v5aVar.b, null, function0, null, null, wceVar, (i3 << 12) & 458752, 212);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(v5aVar, function0, i2, (byte) 21);
        }
    }

    public static final void d(int i2, int i3, rk5 rk5Var, o7l o7lVar) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-317482298);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        }
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 3) != 2)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVarG = phw.g(phw.r(phw.e(o7lVar, 1.0f), 310.0f), 384.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, ry8.d.d(wceVar), pwt.b(y29.m)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51(b2, i2, i3, o7lVar);
        }
    }

    public static final void e(gf30 gf30Var, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1233880628);
        int i3 = (wceVar2.h(gf30Var) ? 32 : 16) | i2 | (wceVar2.i(z) ? 256 : 128) | 3072;
        byte b2 = 0;
        if (!wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        } else {
            if (!z || gf30Var == null) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ah8(gf30Var, z, i2, b2);
                    return;
                }
                return;
            }
            boolean zH = wceVar2.h((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = Locale.getDefault();
                wceVar2.R0(objO0);
            }
            Locale locale = (Locale) objO0;
            boolean zH2 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.h(locale);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = pqw.b(new bp5((Object) locale, (Object) gf30Var, (byte) 23));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            ka3 ka3Var = jy9.c;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(yg8.n(ut3.G0(o7lVarA, y29.J, y29.H), ry8.d.d(wceVar2), pwt.b(y29.l)), y29.C, y29.A);
            mok mokVarC = rj3.c(ka3Var, false);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.I(new apy(rr4.l("Zoom Level: ", (String) w5xVar.getValue())), null, null, l29.d, uiy.Size50, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new dy((Object) gf30Var, z, (Object) o7lVar2, i2, (byte) 10);
        }
    }

    public static final void f(final r3c r3cVar, final boolean z, final k7w k7wVar, final double d2, final vi7 vi7Var, final Function0 function0, final Function0 function1, final Function0 function2, final acb acbVar, final Function1 function3, rk5 rk5Var, final int i2) {
        int i3;
        Function0 function4;
        acb acbVar2;
        final Function1 function5;
        wce wceVar;
        r3cVar.getClass();
        k7wVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1184749187);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(r3cVar) : wceVar2.j(r3cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(k7wVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.d(d2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(vi7Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            function4 = function2;
            i3 |= wceVar2.j(function4) ? 8388608 : 4194304;
        } else {
            function4 = function2;
        }
        if ((100663296 & i2) == 0) {
            acbVar2 = acbVar;
            i3 |= wceVar2.j(acbVar2) ? 67108864 : 33554432;
        } else {
            acbVar2 = acbVar;
        }
        if ((805306368 & i2) == 0) {
            function5 = function3;
            i3 |= wceVar2.j(function5) ? 536870912 : 268435456;
        } else {
            function5 = function3;
        }
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            boolean zK = r3cVar.n.k();
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            final Function0 function6 = function4;
            final acb acbVar3 = acbVar2;
            gh5 gh5VarK = szr.K(1869339045, wceVar2, new y3e() { // from class: q9b
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        r3c r3cVar2 = r3cVar;
                        t2j.k(r3cVar2, function0, vi7Var, wceVar3, 8);
                        int size = r3cVar2.c.size();
                        k7w k7wVar2 = k7wVar;
                        kf60.h(size, z, function1, function6, acbVar3, cn1.b0(wceVar3, k7wVar2.g), cn1.b0(wceVar3, k7wVar2.e), d2, r3cVar2.n.j(), function5, wceVar3, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            wceVar = wceVar2;
            j740.g(zK, null, ipaVarF, w1bVarG, null, gh5VarK, wceVar, 200064, 18);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: r9b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cb60.f(r3cVar, z, k7wVar, d2, vi7Var, function0, function1, function2, acbVar, function3, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(onx onxVar, List list, rk5 rk5Var, int i2) {
        int i3;
        onxVar.getClass();
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(9737807);
        int i4 = (wceVar.h(onxVar) ? 4 : 2) | i2 | (wceVar.h(list) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            long jM = eg4.M(onxVar, list, wceVar);
            czg czgVar = czg.Min;
            l7l l7lVar = l7l.b;
            o7l o7lVarU0 = ut3.u0(l7lVar, czgVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarU0, py8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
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
            boolean zG = wceVar.g(jM);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                objO0 = new jc8(jM, (byte) 14);
                wceVar.R0(objO0);
            }
            egj.F(onxVar, hzg.i(phw.c(ln1.o0(l7lVar, (Function1) objO0), 1.0f), pwt.d(4.0f, 4.0f, 0.0f, 0.0f, 12)), 0.0f, wceVar, ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.J(new bpy(R.string.mod_upsell_feature_list_header_description), new uvh(1.0f, true), null, o29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 996);
            wceVar.F0(-1046970885);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                onx onxVar2 = (onx) it.next();
                onxVar2.getClass();
                if (onxVar2.equals(jnx.INSTANCE)) {
                    i3 = R.string.mod_upsell_feature_list_header_base;
                } else if (onxVar2.equals(mnx.INSTANCE)) {
                    i3 = R.string.mod_upsell_feature_list_header_plus;
                } else {
                    if (!onxVar2.equals(lnx.INSTANCE)) {
                        k530.a();
                        return;
                    }
                    i3 = R.string.mod_upsell_feature_list_header_zenith;
                }
                i(i3, 0, wceVar, onxVar.equals(onxVar2));
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(onxVar, list, i2, (byte) 2);
        }
    }

    public static final void h(o7l o7lVar, lnh lnhVar, Function1 function1, Function1 function2, gh5 gh5Var, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        lnhVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-425985520);
        int i3 = i2 | 6 | (wceVar.h(lnhVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            gh5 gh5VarK = szr.K(570000117, wceVar, new pk(lnhVar, function1, function2, (byte) 23));
            l7l l7lVar = l7l.b;
            tb20.b(l7lVar, null, 0.0f, null, null, true, null, gh5Var, gh5VarK, wceVar, 113442822, 94);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(o7lVar2, lnhVar, function1, function2, gh5Var, i2);
        }
    }

    public static final void i(int i2, int i3, rk5 rk5Var, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1886456748);
        int i4 = (wceVar.f(i2) ? 4 : 2) | i3 | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            o7l o7lVarQ = phw.q(ut3.H0(l7l.b, 0.0f, 12.0f, 1), 44.0f, 0.0f, 0.0f, 0.0f, 14);
            bpy bpyVar = new bpy(i2);
            mx8 mx8Var = zfx.a;
            vlfVar.J(bpyVar, o7lVarQ, new uhy(3), z ? l29.d : o29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24624, 992);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bgc(i2, i3, (byte) 0, z);
        }
    }

    public static final void j(vli vliVar, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1302638149);
        int i3 = i2 | (wceVar2.f(vliVar == null ? -1 : vliVar.ordinal()) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            wceVar = wceVar2;
            egcVar.j(null, szr.K(-2138653537, wceVar2, new sbe(vliVar, function1, HttpConstants.CR)), sjk.e(new Pair(f7wVar, n6w.b), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 25520, 6, 7145);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(vliVar, function1, function0, i2, (byte) 26);
        }
    }

    public static final void k(vli vliVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1031989681);
        int i3 = i2 | (wceVar.f(vliVar == null ? -1 : vliVar.ordinal()) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarI0 = ut3.I0(l7lVar, f2, f3, f2, f3);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            vlf.u.y(new bpy(R.string.lists_sort_sheet_title), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.D, 7), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar.F0(-773236241);
            for (vli vliVar2 : vli.getEntries()) {
                bpy bpyVarJ = J(vliVar2);
                boolean z = vliVar2 == vliVar;
                boolean zF = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.f(vliVar2.ordinal());
                Object objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    objO0 = new xfi((Object) function1, (Object) vliVar2, (byte) 5);
                    wceVar.R0(objO0);
                }
                l(bpyVarJ, z, (Function0) objO0, null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(vliVar, function1, o7lVar2, i2, (byte) 27);
        }
    }

    public static final void l(bpy bpyVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        long jD;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1147743932);
        int i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                wceVar.F0(-204655202);
                mx8 mx8Var = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-204585607);
                mx8 mx8Var2 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.e(l7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            float f2 = y29.m;
            o7l o7lVarC = b.c(uq50.m(hzg.i(o7lVarN, pwt.b(f2)), 1.0f, jD, pwt.b(f2)), false, null, null, function0, 15);
            float f3 = y29.D;
            float f4 = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarC, f3, f4);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e78.d(wceVar, phw.r(l7lVar, f4));
            vlf.u.J(bpyVar, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, (i3 & 14) | 24576, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og4(bpyVar, z, function0, o7lVar2, i2, (byte) 2);
        }
    }

    public static final void m(Function1 function1, th3 th3Var, tfg tfgVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-808301099);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(th3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(tfgVar) ? 256 : 128;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new rdf(function1, th3Var, b2);
                wceVar.R0(objO0);
            }
            cm60.n(tfgVar, (Function1) objO0, wceVar, ((i3 >> 6) & 14) | 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) function1, (Object) th3Var, (Object) tfgVar, i2, (byte) 11);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, String str, String str2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1343880116);
        int i3 = i2 | (wceVar2.h(str) ? 4 : 2) | (wceVar2.h(str2) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            wceVar = wceVar2;
            vlfVar.y(new apy(str), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            if (str2 == null || StringsKt.T(str2)) {
                wceVar.F0(-1512069768);
                wceVar.w(false);
            } else {
                apy apyVarD = jg3.d(wceVar, -1512296564, str2);
                tiy tiyVar = tiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.C(apyVarD, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rsd(str, str2, o7lVar, i2, (byte) 0);
        }
    }

    public static final void o(kqg kqgVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(539026933);
        int i3 = (wceVar.j(kqgVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            c8j.y(szr.K(1272753306, wceVar, new oqg(kqgVar)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oqg(kqgVar, i2);
        }
    }

    public static final void p(Function1 function1, th3 th3Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1424744906);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(th3Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new rdf(function1, th3Var, b2);
                wceVar.R0(objO0);
            }
            nn1.l((Function1) objO0, wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(function1, th3Var, i2, b2);
        }
    }

    public static final void q(exh exhVar, bpy bpyVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1383386750);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(exhVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            c8j.y(szr.K(706235107, wceVar, new ydc((Object) exhVar, (Object) bpyVar, (byte) 27)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(exhVar, bpyVar, i2, (byte) 7);
        }
    }

    public static final void r(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(266231746);
        int i3 = (wceVar2.j(function0) ? 4 : 2) | i2 | 48;
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.challenges_view_challenge);
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new aj(function0, (byte) 6);
                wceVar2.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            vlfVar.t(bpyVar, viy.Size100, b.c(l7lVar, false, null, null, (Function0) objO0, 15), false, null, null, null, null, null, null, 0, 1, ujy.c, 0, wceVar, 48, 3456, 20472);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i2, (byte) 5);
        }
    }

    public static final ScreenCoordinate s(MotionEvent motionEvent) {
        return new ScreenCoordinate(motionEvent.getX(), motionEvent.getY());
    }

    public static final String t(String str) {
        if (str.length() < 5000) {
            return str;
        }
        return (Character.isHighSurrogate(str.charAt(4999)) && Character.isLowSurrogate(str.charAt(Level.TRACE_INT))) ? sdx.J(4999, str) : sdx.J(Level.TRACE_INT, str);
    }

    public static final String u(o05 o05Var) {
        String str = o05Var.b;
        return (c.t(str, "#", false) && str.length() == 9) ? "#".concat(str.substring(3)) : str;
    }

    public static final Object v(wt8 wt8Var, Function0 function0, yk6 yk6Var) {
        Object obj;
        xs2 xs2Var;
        if (!((n7l) wt8Var).b.o) {
            return Unit.a;
        }
        n7l n7lVar = (n7l) wt8Var;
        if (!n7lVar.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar2 = n7lVar.b.f;
        bvh bvhVarY0 = ln1.y0(wt8Var);
        loop0: while (true) {
            obj = null;
            if (bvhVarY0 == null) {
                break;
            }
            if ((((n7l) bvhVarY0.G.g).e & 524288) != 0) {
                while (n7lVar2 != null) {
                    if ((n7lVar2.d & 524288) != 0) {
                        n7l n7lVarT0 = n7lVar2;
                        cil cilVar = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gl3) {
                                obj = n7lVarT0;
                                break loop0;
                            }
                            if ((n7lVarT0.d & 524288) != 0 && (n7lVarT0 instanceof du8)) {
                                int i2 = 0;
                                for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if ((n7lVar3.d & 524288) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            n7lVarT0 = n7lVar3;
                                        } else {
                                            if (cilVar == null) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar.c(n7lVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar2 = n7lVar2.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar2 = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        gl3 gl3Var = (gl3) obj;
        if (gl3Var == null) {
            return Unit.a;
        }
        w4n w4nVarX0 = ln1.x0(wt8Var);
        Object objS = gl3Var.S(w4nVarX0, new ge(function0, w4nVarX0, (byte) 6), yk6Var);
        return objS == vo6.COROUTINE_SUSPENDED ? objS : Unit.a;
    }

    public static final long w(long j2, long j3) {
        return hzg.b(z1o.f(j2) / fuu.a(j3), z1o.g(j2) / fuu.b(j3));
    }

    public static void x(String str) {
        if (ofj.s != null) {
            Log.e("Experiment", str, null);
        }
    }

    public static final boolean y(long j2, long j3) {
        return j2 == j3;
    }

    public static Context z(Context context) {
        int iG;
        Context applicationContext = context.getApplicationContext();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && (iG = n7.g(context)) != n7.g(applicationContext)) {
            applicationContext = n7.c(iG, applicationContext);
        }
        if (i2 >= 30) {
            String strD = k.d(context);
            if (!Objects.equals(strD, k.d(applicationContext))) {
                return k.a(applicationContext, strD);
            }
        }
        return applicationContext;
    }
}
