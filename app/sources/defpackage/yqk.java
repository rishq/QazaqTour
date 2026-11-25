package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextPaint;
import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.EOFException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yqk {
    public static final gh5 a = new gh5(false, -788237609, new xx4((byte) 16));
    public static final gh5 b = new gh5(false, -664599488, new xx4((byte) 17));
    public static final gh5 c = new gh5(false, 2116866528, new qh5(21));
    public static final gh5 d = new gh5(false, -863591912, new yh5(28));
    public static final gh5 e = new gh5(false, 792956450, new li5(9));
    public static final gh5 f = new gh5(false, 870083382, new li5(12));
    public static final gh5 g = new gh5(false, -754566528, new li5(HttpConstants.CR));
    public static final gh5 h = new gh5(false, 180107742, new li5(14));
    public static final gh5 i = new gh5(false, -764622350, new li5(15));
    public static final gh5 j = new gh5(false, -347684164, new li5(16));
    public static final gh5 k;
    public static final pg9 l;
    public static final pg9 m;
    public static final pq8 n;
    public static final i650 o;
    public static final /* synthetic */ int p = 0;

    static {
        new gh5(false, -1383713763, new li5((byte) 17));
        new gh5(false, -1291017186, new ji5((byte) 9));
        new gh5(false, -475051590, new li5((byte) 10));
        k = new gh5(false, -841282608, new ji5((byte) 8));
        new gh5(false, 1297616942, new li5((byte) 11));
        l = new pg9((byte) 4);
        m = new pg9((byte) 5);
        n = new pq8("StdlibClassFinder", (byte) 2);
        o = new i650((byte) 4);
    }

    public static int A(int i2, lop lopVar) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return lopVar.z() + 1;
            case 7:
                return lopVar.G() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static final f6f B(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.A0(1766717726, Integer.valueOf(i2));
        ywh ywhVarA = axh.a(wceVar);
        wceVar.w(false);
        wceVar.A0(1766719710, Integer.valueOf(i2));
        e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
        wceVar.w(false);
        Object[] objArr = new Object[0];
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new bwc((byte) 29);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
        boolean zH = wceVar.h(ywhVarA) | wceVar.h(e1iVarA);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new f6f(ywhVarA, e1iVarA, uhlVar);
            wceVar.R0(objO1);
        }
        return (f6f) objO1;
    }

    public static final String[] C(Metadata metadata) {
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 != null) {
            return strArrD1;
        }
        throw new InconsistentKotlinMetadataException("Metadata is missing: kotlin.Metadata.data1 must not be an empty array", null);
    }

    public static final void D(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255.0f));
    }

    public static final boolean E(String str, Map map) {
        map.getClass();
        str.getClass();
        return map.get(new pq4(str)) == rq4.Started;
    }

    public static Bitmap F(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
            }
            k530.l("bitmap is null");
            return null;
        }
        Rect bounds = drawable.getBounds();
        int i2 = bounds.left;
        int i3 = bounds.top;
        int i4 = bounds.right;
        int i5 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i2, i3, i4, i5);
        return bitmapCreateBitmap;
    }

    public static String G(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            if (z(str.charAt(i2))) {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (z(c2)) {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static String H(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static final void a(u48 u48Var, o7l o7lVar, rk5 rk5Var, int i2) {
        tfg tfgVar = u48Var.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1124075301);
        int i3 = ((i2 & 6) == 0 ? (wceVar.h(u48Var) ? 4 : 2) | i2 : i2) | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            float f2 = y29.m;
            owt owtVarB = pwt.b(f2);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(yg8.n(l7lVar, jD, owtVarB), pwt.b(f2));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(568275339);
            int i4 = 0;
            for (Object obj : tfgVar.b) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                p((s48) obj, null, wceVar, 0);
                if (i4 != tfgVar.size() - 1) {
                    wceVar.F0(167619471);
                    jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar, 6, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(167754972);
                    wceVar.w(false);
                }
                i4 = i5;
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(u48Var, o7lVar, i2, (byte) 19);
        }
    }

    public static final void b(iy iyVar, apy apyVar, Function0 function0, o7l o7lVar, cpy cpyVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        wce wceVar;
        iyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1745588462);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.f(iyVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(apyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(cpyVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar2);
            }
            mx8 mx8Var = zfx.a;
            o7l o7lVarB = b.b(o7lVarE, (lgl) objO0, kut.a(3, qy8.d.d(wceVar2), false), false, null, null, function1, 28);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarB, 0.0f, y29.E, 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar2, 48);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            ofj ofjVar = ofj.p;
            int i4 = i3;
            ofjVar.h(iyVar.getIconSource(), null, null, m8g.Medium, iyVar.getIconColor(), wceVar2, 3120, 4);
            o7l o7lVarH1 = ut3.H0(new uvh(1.0f, true), y29.D, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarH1);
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
            vlf vlfVar = vlf.u;
            vlfVar.I(apyVar, null, null, iyVar.getHeaderTextColor(), uiy.Size200, 2, 1, null, null, null, wceVar2, ((i4 >> 3) & 14) | 1794048, 0, 902);
            wce wceVar3 = wceVar2;
            if (cpyVar == null) {
                wceVar3.F0(-1121389430);
                wceVar3.w(false);
            } else {
                wceVar3.F0(-1121389429);
                vlfVar.I(cpyVar, null, null, iyVar.getBodyTextColor(), uiy.Size100, 2, 1, null, null, null, wceVar3, 1794048, 0, 902);
                wceVar3 = wceVar3;
                Unit unit = Unit.a;
                wceVar3.w(false);
            }
            wceVar3.w(true);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            wce wceVar4 = wceVar3;
            ofjVar.o(bx8.z, null, null, null, l29.d, wceVar4, 48, 12);
            wceVar = wceVar4;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(iyVar, apyVar, function0, o7lVar, cpyVar, i2);
        }
    }

    public static final void c(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-716577992);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            d(uq50.d0(wceVar, R.string.route_directions_error_download_failed_body), uq50.d0(wceVar, R.string.route_directions_error_retry), function0, wceVar, (i3 << 6) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, b2);
        }
    }

    public static final void d(String str, String str2, Function0 function0, rk5 rk5Var, int i2) {
        String str3;
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1741228460);
        if ((i2 & 6) == 0) {
            str3 = str;
            i3 = (wceVar2.h(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.d(l7lVar, 1.0f), y29.G, 0.0f, 2), 0.0f, 64.0f, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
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
            vlfVar.y(new bpy(R.string.route_directions_error_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            e78.d(wceVar2, phw.g(l7lVar, y29.C));
            apy apyVarF = dpy.f(str3);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVarF, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            e78.d(wceVar2, phw.g(l7lVar, 32.0f));
            jy9.r.y(dpy.f(str2), null, function0, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar2, (i3 & 896) | 24624, 4072);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j07(str3, str2, function0, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x022c  */
    /* JADX WARN: Code duplicated, block: B:105:0x022f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0241  */
    /* JADX WARN: Code duplicated, block: B:114:0x026b  */
    /* JADX WARN: Code duplicated, block: B:115:0x026e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0276  */
    /* JADX WARN: Code duplicated, block: B:121:0x027d  */
    /* JADX WARN: Code duplicated, block: B:122:0x028c  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x0312  */
    /* JADX WARN: Code duplicated, block: B:145:0x0315  */
    /* JADX WARN: Code duplicated, block: B:148:0x031d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x031f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0337  */
    /* JADX WARN: Code duplicated, block: B:155:0x0348  */
    /* JADX WARN: Code duplicated, block: B:158:0x0352  */
    /* JADX WARN: Code duplicated, block: B:161:0x0360 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x0362  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e7  */
    public static final void e(final r3c r3cVar, final huj hujVar, final r5w r5wVar, final ugb ugbVar, final d4y d4yVar, final dhb dhbVar, final boolean z, final boolean z2, final boolean z3, final q3c q3cVar, final yvb yvbVar, final xvb xvbVar, rk5 rk5Var, final int i2) {
        wce wceVar;
        pm9 pm9Var;
        boolean z4;
        bpy bpyVar;
        int i3;
        boolean z5;
        Object objO0;
        pk5 pk5Var;
        int i4;
        int i5;
        wce wceVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO1;
        pk5 pk5Var2;
        q3c q3cVar2;
        pk5 pk5Var3;
        boolean z9;
        Object objO2;
        pk5 pk5Var4;
        pk5 pk5Var5;
        Object ijbVar;
        boolean z10;
        Object objO3;
        boolean z11;
        Object objO4;
        boolean z12;
        Object objO5;
        boolean z13;
        boolean zH;
        Object objO6;
        trb trbVar;
        r3cVar.getClass();
        hujVar.getClass();
        r5wVar.getClass();
        ugbVar.getClass();
        d4yVar.getClass();
        q3cVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1470168860);
        int i6 = i2 | (wceVar3.j(r3cVar) ? 4 : 2) | (wceVar3.h(hujVar) ? 32 : 16) | (wceVar3.h(r5wVar) ? 256 : 128) | (wceVar3.h(ugbVar) ? 2048 : 1024) | (wceVar3.j(d4yVar) ? 16384 : 8192) | (wceVar3.h(dhbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.i(z2) ? 8388608 : 4194304) | (wceVar3.i(z3) ? 67108864 : 33554432) | (wceVar3.h(q3cVar) ? 536870912 : 268435456);
        int i7 = '\b' | (wceVar3.j(yvbVar) ? (char) 4 : (char) 2) | (wceVar3.h(xvbVar) ? ' ' : (char) 16);
        if (wceVar3.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            uhl uhlVarD0 = ut3.d0(q3cVar.e.f, wceVar3, 0);
            uhl uhlVarU = hvo.u(q3cVar.R2, wceVar3, 0);
            uhl uhlVarC0 = ut3.c0(q3cVar.M2, Boolean.FALSE, null, wceVar3, 48, 2);
            uhl uhlVarU2 = hvo.u(q3cVar.K1.d, wceVar3, 0);
            uhl uhlVarU3 = hvo.u(q3cVar.I2, wceVar3, 0);
            uhl uhlVarU4 = hvo.u(q3cVar.H1.f, wceVar3, 0);
            uhl uhlVarU5 = hvo.u(q3cVar.H2, wceVar3, 0);
            uhl uhlVarU6 = hvo.u(q3cVar.Q2, wceVar3, 0);
            boolean zB = ((cr1) hvo.u(q3cVar.j.d, wceVar3, 0).getValue()).b();
            boolean zH2 = wceVar3.h((wvb) uhlVarU2.getValue());
            Object objO7 = wceVar3.o0();
            pk5 pk5Var6 = qk5.a;
            if (zH2 || objO7 == pk5Var6) {
                wvb wvbVar = (wvb) uhlVarU2.getValue();
                uvb uvbVar = wvbVar instanceof uvb ? (uvb) wvbVar : null;
                objO7 = androidx.compose.runtime.b.d(uvbVar != null ? uvbVar.a : null, vlf.t);
                wceVar3.R0(objO7);
            }
            uhl uhlVar = (uhl) objO7;
            wvb wvbVar2 = (wvb) uhlVarU2.getValue();
            yho yhoVar = zB ? (yho) uhlVarD0.getValue() : null;
            uor uorVar = zB ? (uor) uhlVarU.getValue() : null;
            boolean zBooleanValue = ((Boolean) uhlVarU3.getValue()).booleanValue();
            zcp zcpVar = (zcp) uhlVarU5.getValue();
            if (zcpVar == null || (pm9Var = zcpVar.a) == null) {
                pm9Var = pm9.c;
            }
            pm9 pm9Var2 = pm9Var;
            vrb vrbVar = (vrb) uhlVar.getValue();
            if (vrbVar == null || (trbVar = vrbVar.o) == null) {
                z4 = true;
            } else {
                z4 = true;
                if (trbVar.d) {
                    bpyVar = new bpy(R.string.park_download_education_download_park);
                }
                bpy bpyVar2 = bpyVar;
                z7b z7bVar = xvbVar.a;
                i3 = i6 & 1879048192;
                if (i3 == 536870912) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                objO0 = wceVar3.o0();
                if (!z5 || objO0 == pk5Var6) {
                    pk5Var = pk5Var6;
                    i4 = i3;
                    i5 = 536870912;
                    wceVar2 = wceVar3;
                    z6 = false;
                    z7 = true;
                    ijb ijbVar2 = new ijb(0, q3cVar, q3c.class, "onDownloadCTAClick", "onDownloadCTAClick()V", 0, (byte) 15);
                    wceVar2.R0(ijbVar2);
                    objO0 = ijbVar2;
                } else {
                    i4 = i3;
                    i5 = 536870912;
                    pk5Var = pk5Var6;
                    z6 = false;
                    z7 = true;
                    wceVar2 = wceVar3;
                }
                dfh dfhVar = (dfh) objO0;
                if (i4 == i5) {
                    z8 = z7;
                } else {
                    z8 = z6;
                }
                objO1 = wceVar2.o0();
                pk5Var2 = pk5Var;
                if (!z8 || objO1 == pk5Var2) {
                    q3cVar2 = q3cVar;
                    pk5Var3 = pk5Var2;
                    objO1 = new adb(1, q3cVar2, q3c.class, "onExploreMapParkCardClick", "onExploreMapParkCardClick(Ljava/lang/Long;)V", 0, (byte) 17);
                    wceVar2.R0(objO1);
                } else {
                    q3cVar2 = q3cVar;
                    pk5Var3 = pk5Var2;
                }
                dfh dfhVar2 = (dfh) objO1;
                boolean z14 = q3cVar2.Y1;
                p8o p8oVar = yvbVar.a;
                ygz ygzVar = yvbVar.b;
                ybb ybbVar = xvbVar.c;
                acb acbVar = yvbVar.c;
                ybb ybbVar2 = xvbVar.d;
                if (i4 == i5) {
                    z9 = z7;
                } else {
                    z9 = z6;
                }
                objO2 = wceVar2.o0();
                if (z9) {
                    pk5Var4 = pk5Var3;
                } else {
                    pk5Var4 = pk5Var3;
                    if (objO2 == pk5Var4) {
                        ijbVar = objO2;
                        pk5Var5 = pk5Var4;
                    }
                    dfh dfhVar3 = (dfh) ijbVar;
                    if (i4 == 536870912) {
                        z10 = z7;
                    } else {
                        z10 = z6;
                    }
                    objO3 = wceVar2.o0();
                    if (z10 || objO3 == pk5Var5) {
                        objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                        wceVar2.R0(objO3);
                    }
                    dfh dfhVar4 = (dfh) objO3;
                    uu1 uu1Var = xvbVar.e;
                    if (i4 == 536870912) {
                        z11 = z7;
                    } else {
                        z11 = z6;
                    }
                    objO4 = wceVar2.o0();
                    if (z11 || objO4 == pk5Var5) {
                        ijb ijbVar3 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                        wceVar2.R0(ijbVar3);
                        objO4 = ijbVar3;
                    }
                    dfh dfhVar5 = (dfh) objO4;
                    if (i4 == 536870912) {
                        z12 = z7;
                    } else {
                        z12 = z6;
                    }
                    objO5 = wceVar2.o0();
                    if (z12 || objO5 == pk5Var5) {
                        objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                        wceVar2.R0(objO5);
                    }
                    dfh dfhVar6 = (dfh) objO5;
                    if (zB || !((List) uhlVarU6.getValue()).contains(qlo.FallFoliageOverlay)) {
                        z13 = z6;
                    } else {
                        z13 = z7;
                    }
                    Function0 function0 = (Function0) dfhVar;
                    if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                        z6 = z7;
                    }
                    zH = z6 | wceVar2.h(r27);
                    objO6 = wceVar2.o0();
                    if (zH || objO6 == pk5Var5) {
                        objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                        wceVar2.R0(objO6);
                    }
                    int i8 = i6 << 9;
                    wceVar = wceVar2;
                    yub.a(r3cVar, wvbVar2, yhoVar, uorVar, hujVar, ugbVar, uhlVarC0, zBooleanValue, z3, pm9Var2, bpyVar2, d4yVar, dhbVar, z, z2, r5wVar, z7bVar, function0, (Function0) objO6, (Function1) dfhVar2, z14, p8oVar, ygzVar, ybbVar, acbVar, ybbVar2, (Function0) dfhVar3, z13, (Function1) dfhVar4, uu1Var, (Function0) dfhVar5, (Function1) dfhVar6, wceVar, 8 | (i6 & 14) | (57344 & i8) | ((i6 << 6) & 458752) | (i6 & 234881024), ((i6 >> 9) & 65520) | (i8 & 458752));
                }
                pk5Var5 = pk5Var4;
                ijbVar = new ijb(0, q3cVar2, q3c.class, "showLandManagerSelectionSheet", "showLandManagerSelectionSheet()V", 0, (byte) 16);
                wceVar2.R0(ijbVar);
                dfh dfhVar7 = (dfh) ijbVar;
                if (i4 == 536870912) {
                    z10 = z7;
                } else {
                    z10 = z6;
                }
                objO3 = wceVar2.o0();
                if (z10) {
                    objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                    wceVar2.R0(objO3);
                } else {
                    objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                    wceVar2.R0(objO3);
                }
                dfh dfhVar8 = (dfh) objO3;
                uu1 uu1Var2 = xvbVar.e;
                if (i4 == 536870912) {
                    z11 = z7;
                } else {
                    z11 = z6;
                }
                objO4 = wceVar2.o0();
                if (z11) {
                    ijb ijbVar4 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                    wceVar2.R0(ijbVar4);
                    objO4 = ijbVar4;
                } else {
                    ijb ijbVar5 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                    wceVar2.R0(ijbVar5);
                    objO4 = ijbVar5;
                }
                dfh dfhVar9 = (dfh) objO4;
                if (i4 == 536870912) {
                    z12 = z7;
                } else {
                    z12 = z6;
                }
                objO5 = wceVar2.o0();
                if (z12) {
                    objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                    wceVar2.R0(objO5);
                }
                dfh dfhVar10 = (dfh) objO5;
                if (zB) {
                    z13 = z6;
                } else {
                    z13 = z6;
                }
                Function0 function1 = (Function0) dfhVar;
                if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = z7;
                }
                zH = z6 | wceVar2.h(r27);
                objO6 = wceVar2.o0();
                if (zH) {
                    objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                    wceVar2.R0(objO6);
                }
                int i9 = i6 << 9;
                wceVar = wceVar2;
                yub.a(r3cVar, wvbVar2, yhoVar, uorVar, hujVar, ugbVar, uhlVarC0, zBooleanValue, z3, pm9Var2, bpyVar2, d4yVar, dhbVar, z, z2, r5wVar, z7bVar, function1, (Function0) objO6, (Function1) dfhVar2, z14, p8oVar, ygzVar, ybbVar, acbVar, ybbVar2, (Function0) dfhVar7, z13, (Function1) dfhVar8, uu1Var2, (Function0) dfhVar9, (Function1) dfhVar10, wceVar, 8 | (i6 & 14) | (57344 & i9) | ((i6 << 6) & 458752) | (i6 & 234881024), ((i6 >> 9) & 65520) | (i9 & 458752));
            }
            bpyVar = new bpy(R.string.download_area_cta);
            bpy bpyVar3 = bpyVar;
            z7b z7bVar2 = xvbVar.a;
            i3 = i6 & 1879048192;
            if (i3 == 536870912) {
                z5 = z4;
            } else {
                z5 = false;
            }
            objO0 = wceVar3.o0();
            if (z5) {
                pk5Var = pk5Var6;
                i4 = i3;
                i5 = 536870912;
                wceVar2 = wceVar3;
                z6 = false;
                z7 = true;
                ijb ijbVar6 = new ijb(0, q3cVar, q3c.class, "onDownloadCTAClick", "onDownloadCTAClick()V", 0, (byte) 15);
                wceVar2.R0(ijbVar6);
                objO0 = ijbVar6;
            } else {
                pk5Var = pk5Var6;
                i4 = i3;
                i5 = 536870912;
                wceVar2 = wceVar3;
                z6 = false;
                z7 = true;
                ijb ijbVar7 = new ijb(0, q3cVar, q3c.class, "onDownloadCTAClick", "onDownloadCTAClick()V", 0, (byte) 15);
                wceVar2.R0(ijbVar7);
                objO0 = ijbVar7;
            }
            dfh dfhVar11 = (dfh) objO0;
            if (i4 == i5) {
                z8 = z7;
            } else {
                z8 = z6;
            }
            objO1 = wceVar2.o0();
            pk5Var2 = pk5Var;
            if (z8) {
                q3cVar2 = q3cVar;
                pk5Var3 = pk5Var2;
                objO1 = new adb(1, q3cVar2, q3c.class, "onExploreMapParkCardClick", "onExploreMapParkCardClick(Ljava/lang/Long;)V", 0, (byte) 17);
                wceVar2.R0(objO1);
            } else {
                q3cVar2 = q3cVar;
                pk5Var3 = pk5Var2;
                objO1 = new adb(1, q3cVar2, q3c.class, "onExploreMapParkCardClick", "onExploreMapParkCardClick(Ljava/lang/Long;)V", 0, (byte) 17);
                wceVar2.R0(objO1);
            }
            dfh dfhVar12 = (dfh) objO1;
            boolean z15 = q3cVar2.Y1;
            p8o p8oVar2 = yvbVar.a;
            ygz ygzVar2 = yvbVar.b;
            ybb ybbVar3 = xvbVar.c;
            acb acbVar2 = yvbVar.c;
            ybb ybbVar4 = xvbVar.d;
            if (i4 == i5) {
                z9 = z7;
            } else {
                z9 = z6;
            }
            objO2 = wceVar2.o0();
            if (z9) {
                pk5Var4 = pk5Var3;
                if (objO2 == pk5Var4) {
                    ijbVar = objO2;
                    pk5Var5 = pk5Var4;
                }
                dfh dfhVar13 = (dfh) ijbVar;
                if (i4 == 536870912) {
                    z10 = z7;
                } else {
                    z10 = z6;
                }
                objO3 = wceVar2.o0();
                if (z10) {
                    objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                    wceVar2.R0(objO3);
                } else {
                    objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                    wceVar2.R0(objO3);
                }
                dfh dfhVar14 = (dfh) objO3;
                uu1 uu1Var3 = xvbVar.e;
                if (i4 == 536870912) {
                    z11 = z7;
                } else {
                    z11 = z6;
                }
                objO4 = wceVar2.o0();
                if (z11) {
                    ijb ijbVar8 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                    wceVar2.R0(ijbVar8);
                    objO4 = ijbVar8;
                } else {
                    ijb ijbVar9 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                    wceVar2.R0(ijbVar9);
                    objO4 = ijbVar9;
                }
                dfh dfhVar15 = (dfh) objO4;
                if (i4 == 536870912) {
                    z12 = z7;
                } else {
                    z12 = z6;
                }
                objO5 = wceVar2.o0();
                if (z12) {
                    objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                    wceVar2.R0(objO5);
                }
                dfh dfhVar16 = (dfh) objO5;
                if (zB) {
                    z13 = z6;
                } else {
                    z13 = z6;
                }
                Function0 function2 = (Function0) dfhVar11;
                if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = z7;
                }
                zH = z6 | wceVar2.h(r27);
                objO6 = wceVar2.o0();
                if (zH) {
                    objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                    wceVar2.R0(objO6);
                }
                int i10 = i6 << 9;
                wceVar = wceVar2;
                yub.a(r3cVar, wvbVar2, yhoVar, uorVar, hujVar, ugbVar, uhlVarC0, zBooleanValue, z3, pm9Var2, bpyVar3, d4yVar, dhbVar, z, z2, r5wVar, z7bVar2, function2, (Function0) objO6, (Function1) dfhVar12, z15, p8oVar2, ygzVar2, ybbVar3, acbVar2, ybbVar4, (Function0) dfhVar13, z13, (Function1) dfhVar14, uu1Var3, (Function0) dfhVar15, (Function1) dfhVar16, wceVar, 8 | (i6 & 14) | (57344 & i10) | ((i6 << 6) & 458752) | (i6 & 234881024), ((i6 >> 9) & 65520) | (i10 & 458752));
            } else {
                pk5Var4 = pk5Var3;
            }
            pk5Var5 = pk5Var4;
            ijbVar = new ijb(0, q3cVar2, q3c.class, "showLandManagerSelectionSheet", "showLandManagerSelectionSheet()V", 0, (byte) 16);
            wceVar2.R0(ijbVar);
            dfh dfhVar17 = (dfh) ijbVar;
            if (i4 == 536870912) {
                z10 = z7;
            } else {
                z10 = z6;
            }
            objO3 = wceVar2.o0();
            if (z10) {
                objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                wceVar2.R0(objO3);
            } else {
                objO3 = new adb(1, q3cVar, q3c.class, "onMiniCardHeightChange", "onMiniCardHeightChange(I)V", 0, (byte) 18);
                wceVar2.R0(objO3);
            }
            dfh dfhVar18 = (dfh) objO3;
            uu1 uu1Var4 = xvbVar.e;
            if (i4 == 536870912) {
                z11 = z7;
            } else {
                z11 = z6;
            }
            objO4 = wceVar2.o0();
            if (z11) {
                ijb ijbVar10 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                wceVar2.R0(ijbVar10);
                objO4 = ijbVar10;
            } else {
                ijb ijbVar11 = new ijb(0, q3cVar, q3c.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 17);
                wceVar2.R0(ijbVar11);
                objO4 = ijbVar11;
            }
            dfh dfhVar19 = (dfh) objO4;
            if (i4 == 536870912) {
                z12 = z7;
            } else {
                z12 = z6;
            }
            objO5 = wceVar2.o0();
            if (z12) {
                objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                wceVar2.R0(objO5);
            } else {
                objO5 = new adb(1, q3cVar, q3c.class, "trailCarouselScrolled", "trailCarouselScrolled-gfrnxcY(J)V", 0, (byte) 19);
                wceVar2.R0(objO5);
            }
            dfh dfhVar110 = (dfh) objO5;
            if (zB) {
                z13 = z6;
            } else {
                z13 = z6;
            }
            Function0 function3 = (Function0) dfhVar11;
            if ((i7 & SyslogConstants.LOG_ALERT) == 32) {
                z6 = z7;
            }
            zH = z6 | wceVar2.h(r27);
            objO6 = wceVar2.o0();
            if (zH) {
                objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                wceVar2.R0(objO6);
            } else {
                objO6 = new p2a(xvbVar, uhlVarU4, (byte) 14);
                wceVar2.R0(objO6);
            }
            int i11 = i6 << 9;
            wceVar = wceVar2;
            yub.a(r3cVar, wvbVar2, yhoVar, uorVar, hujVar, ugbVar, uhlVarC0, zBooleanValue, z3, pm9Var2, bpyVar3, d4yVar, dhbVar, z, z2, r5wVar, z7bVar2, function3, (Function0) objO6, (Function1) dfhVar12, z15, p8oVar2, ygzVar2, ybbVar3, acbVar2, ybbVar4, (Function0) dfhVar17, z13, (Function1) dfhVar18, uu1Var4, (Function0) dfhVar19, (Function1) dfhVar110, wceVar, 8 | (i6 & 14) | (57344 & i11) | ((i6 << 6) & 458752) | (i6 & 234881024), ((i6 >> 9) & 65520) | (i11 & 458752));
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(hujVar, r5wVar, ugbVar, d4yVar, dhbVar, z, z2, z3, q3cVar, yvbVar, xvbVar, i2) { // from class: zvb
                public final /* synthetic */ huj c;
                public final /* synthetic */ r5w d;
                public final /* synthetic */ ugb e;
                public final /* synthetic */ d4y f;
                public final /* synthetic */ dhb g;
                public final /* synthetic */ boolean h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ q3c k;
                public final /* synthetic */ yvb l;
                public final /* synthetic */ xvb m;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(9);
                    yqk.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(final i8e i8eVar, final tfg tfgVar, final int i2, final Function1 function1, final dol dolVar, final float f2, final aqu aquVar, final el20 el20Var, final l18 l18Var, final doj dojVar, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        float f3;
        int i6;
        wce wceVar;
        boolean z;
        i8eVar.getClass();
        tfgVar.getClass();
        List list = tfgVar.b;
        function1.getClass();
        dolVar.getClass();
        el20Var.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(984540364);
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.f(i8eVar.ordinal()) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.h(tfgVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.f(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.j(dolVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            f3 = f2;
            i5 |= wceVar2.e(f3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            f3 = f2;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= wceVar2.j(aquVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar2.j(el20Var) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= (i3 & 134217728) == 0 ? wceVar2.h(l18Var) : wceVar2.j(l18Var) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= wceVar2.j(dojVar) ? 536870912 : 268435456;
        }
        int i7 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (wceVar2.j(function2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.j(function3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= wceVar2.j(function5) ? 2048 : 1024;
        }
        int i8 = i6;
        if (wceVar2.t0(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            wceVar2.F0(1250516044);
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                pk5 pk5Var = qk5.a;
                if (!zHasNext) {
                    wceVar2.w(false);
                    String str = ((kbe) list.get(i2)).b;
                    boolean zJ = ((i7 & 14) == 4) | ((i7 & SyslogConstants.LOG_ALERT) == 32) | ((i7 & 458752) == 131072) | wceVar2.j(aquVar) | wceVar2.j(el20Var) | ((i7 & 234881024) == 67108864 || ((i7 & 134217728) != 0 && wceVar2.j(l18Var))) | wceVar2.j(dojVar) | wceVar2.j(dolVar) | wceVar2.j(linkedHashMap) | ((i8 & 14) == 4) | ((i8 & SyslogConstants.LOG_ALERT) == 32) | ((i8 & 896) == 256) | ((i8 & 7168) == 2048);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        wceVar = wceVar2;
                        final float f4 = f3;
                        Function1 function6 = new Function1() { // from class: j8e
                            /* JADX WARN: Code duplicated, block: B:31:0x0435  */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Iterator it2;
                                vnl vnlVar;
                                dnl dnlVar;
                                ArrayList arrayList;
                                rae raeVar;
                                wae waeVar;
                                bpy bpyVar;
                                j8e j8eVar = this;
                                vnl vnlVar2 = (vnl) obj;
                                vnlVar2.getClass();
                                ArrayList arrayList2 = vnlVar2.k;
                                pjm pjmVar = vnlVar2.h;
                                Iterator it3 = tfgVar.b.iterator();
                                while (it3.hasNext()) {
                                    final kbe kbeVar = (kbe) it3.next();
                                    Object obj2 = null;
                                    if (kbeVar != null) {
                                        String str2 = kbeVar.b;
                                        boolean z2 = kbeVar instanceof jbe;
                                        final float f5 = f4;
                                        final aqu aquVar2 = aquVar;
                                        final dol dolVar2 = dolVar;
                                        final Function1 function7 = function3;
                                        final Function1 function8 = function4;
                                        vnl vnlVar3 = vnlVar2;
                                        bg3 bg3Var = yol.f;
                                        bg3 bg3Var2 = yol.i;
                                        bg3 bg3Var3 = yol.b;
                                        bg3 bg3Var4 = yol.o;
                                        if (z2) {
                                            it2 = it3;
                                            lml lmlVar = new lml();
                                            lmlVar.d = bg3Var;
                                            jbe jbeVar = (jbe) kbeVar;
                                            lmlVar.b(Long.valueOf(jbeVar.d));
                                            Unit unit = Unit.a;
                                            jkl jklVar = new jkl("TrailTour.trailRemoteIdArg", lmlVar.a());
                                            lml lmlVar2 = new lml();
                                            lmlVar2.d = bg3Var2;
                                            lmlVar2.b(Float.valueOf(jbeVar.e));
                                            jkl jklVar2 = new jkl("TrailTour.trailLengthArg", lmlVar2.a());
                                            lml lmlVar3 = new lml();
                                            lmlVar3.d = bg3Var3;
                                            lmlVar3.b(Integer.valueOf(jbeVar.f));
                                            jkl jklVar3 = new jkl("TrailTour.galleryStartIndex", lmlVar3.a());
                                            lml lmlVar4 = new lml();
                                            lmlVar4.d = bg3Var4;
                                            lmlVar4.a = true;
                                            jkl jklVar4 = new jkl("TrailTour.trailNameArg", lmlVar4.a());
                                            lml lmlVar5 = new lml();
                                            lmlVar5.d = bg3Var4;
                                            lmlVar5.a = true;
                                            final byte b2 = 0;
                                            uq50.t(vnlVar3, str2, iz4.j(jklVar, jklVar2, jklVar3, jklVar4, new jkl("TrailTour.trailSlugArg", lmlVar5.a())), null, null, null, null, new gh5(true, 1261456065, new a4e() { // from class: l8e
                                                @Override // defpackage.a4e
                                                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                    byte b3 = b2;
                                                    aqu aquVar3 = aquVar2;
                                                    switch (b3) {
                                                        case 0:
                                                            nml nmlVar = (nml) obj4;
                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar);
                                                            ivf ivfVar = nmlVar.i;
                                                            ll20 ll20VarH = ivfVar.h();
                                                            zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar3);
                                                            fw6 fw6Var = fw6.b;
                                                            j9z j9zVar = (j9z) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(j9z.class));
                                                            baj.I(kbeVar, dolVar2, j9zVar, f5, function7, function8, null, (rk5) obj5, 512);
                                                            break;
                                                        case 1:
                                                            nml nmlVar2 = (nml) obj4;
                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar2);
                                                            ivf ivfVar2 = nmlVar2.i;
                                                            ll20 ll20VarH2 = ivfVar2.h();
                                                            zpu zpuVar2 = new zpu(nmlVar2, ivfVar2.b(), aquVar3);
                                                            fw6 fw6Var2 = fw6.b;
                                                            j9z j9zVar2 = (j9z) euw.m(cy3.e(fw6Var2, ll20VarH2, zpuVar2, fw6Var2), tos.a.b(j9z.class));
                                                            baj.I(kbeVar, dolVar2, j9zVar2, f5, function7, function8, null, (rk5) obj5, 512);
                                                            break;
                                                        default:
                                                            hbe hbeVar = (hbe) kbeVar;
                                                            nml nmlVar3 = (nml) obj4;
                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar3);
                                                            ivf ivfVar3 = nmlVar3.i;
                                                            ll20 ll20VarH3 = ivfVar3.h();
                                                            zpu zpuVar3 = new zpu(nmlVar3, ivfVar3.b(), aquVar3);
                                                            fw6 fw6Var3 = fw6.b;
                                                            j9z j9zVar3 = (j9z) euw.m(cy3.e(fw6Var3, ll20VarH3, zpuVar3, fw6Var3), tos.a.b(j9z.class));
                                                            baj.I(hbeVar, dolVar2, j9zVar3, f5, function7, function8, null, (rk5) obj5, 512);
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            }), 252);
                                            vnlVar = vnlVar3;
                                        } else {
                                            it2 = it3;
                                            if (kbeVar instanceof hbe) {
                                                final hbe hbeVar = (hbe) kbeVar;
                                                dolVar2.getClass();
                                                function8.getClass();
                                                function7.getClass();
                                                vnl vnlVar4 = new vnl(pjmVar, "custom_route_photo_tour_sub_graph_start_destination", hbeVar.b);
                                                lml lmlVar6 = new lml();
                                                lmlVar6.d = bg3Var2;
                                                lmlVar6.b(Double.valueOf(hbeVar.e));
                                                Unit unit2 = Unit.a;
                                                jkl jklVar5 = new jkl("RouteTour.routeLengthArg", lmlVar6.a());
                                                lml lmlVar7 = new lml();
                                                lmlVar7.d = new tol(k9z.class);
                                                lmlVar7.b(k9z.CustomRoute);
                                                jkl jklVar6 = new jkl("RouteTour.tourType", lmlVar7.a());
                                                lml lmlVar8 = new lml();
                                                lmlVar8.d = new wol(String.class);
                                                lmlVar8.b(hbeVar.f.toArray(new String[0]));
                                                final byte b3 = 2;
                                                uq50.t(vnlVar4, "custom_route_photo_tour_sub_graph_start_destination", iz4.j(jklVar5, jklVar6, new jkl("RouteTour.routePolylinesArg", lmlVar8.a())), null, null, null, null, new gh5(true, -663816573, new a4e() { // from class: l8e
                                                    @Override // defpackage.a4e
                                                    public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                        byte b4 = b3;
                                                        aqu aquVar3 = aquVar2;
                                                        switch (b4) {
                                                            case 0:
                                                                nml nmlVar = (nml) obj4;
                                                                sh5.v((Integer) obj6, (ic1) obj3, nmlVar);
                                                                ivf ivfVar = nmlVar.i;
                                                                ll20 ll20VarH = ivfVar.h();
                                                                zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar3);
                                                                fw6 fw6Var = fw6.b;
                                                                j9z j9zVar = (j9z) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(j9z.class));
                                                                baj.I(hbeVar, dolVar2, j9zVar, f5, function7, function8, null, (rk5) obj5, 512);
                                                                break;
                                                            case 1:
                                                                nml nmlVar2 = (nml) obj4;
                                                                sh5.v((Integer) obj6, (ic1) obj3, nmlVar2);
                                                                ivf ivfVar2 = nmlVar2.i;
                                                                ll20 ll20VarH2 = ivfVar2.h();
                                                                zpu zpuVar2 = new zpu(nmlVar2, ivfVar2.b(), aquVar3);
                                                                fw6 fw6Var2 = fw6.b;
                                                                j9z j9zVar2 = (j9z) euw.m(cy3.e(fw6Var2, ll20VarH2, zpuVar2, fw6Var2), tos.a.b(j9z.class));
                                                                baj.I(hbeVar, dolVar2, j9zVar2, f5, function7, function8, null, (rk5) obj5, 512);
                                                                break;
                                                            default:
                                                                hbe hbeVar2 = (hbe) hbeVar;
                                                                nml nmlVar3 = (nml) obj4;
                                                                sh5.v((Integer) obj6, (ic1) obj3, nmlVar3);
                                                                ivf ivfVar3 = nmlVar3.i;
                                                                ll20 ll20VarH3 = ivfVar3.h();
                                                                zpu zpuVar3 = new zpu(nmlVar3, ivfVar3.b(), aquVar3);
                                                                fw6 fw6Var3 = fw6.b;
                                                                j9z j9zVar3 = (j9z) euw.m(cy3.e(fw6Var3, ll20VarH3, zpuVar3, fw6Var3), tos.a.b(j9z.class));
                                                                baj.I(hbeVar2, dolVar2, j9zVar3, f5, function7, function8, null, (rk5) obj5, 512);
                                                                break;
                                                        }
                                                        return Unit.a;
                                                    }
                                                }), 252);
                                                lml lmlVar9 = new lml();
                                                lmlVar9.d = bg3Var4;
                                                jkl jklVar7 = new jkl("PhotoUrlArg", lmlVar9.a());
                                                lml lmlVar10 = new lml();
                                                lmlVar10.d = bg3Var4;
                                                lmlVar10.a = true;
                                                jkl jklVar8 = new jkl("UserProfilePhotoThumbnailUrlArg", lmlVar10.a());
                                                lml lmlVar11 = new lml();
                                                lmlVar11.d = bg3Var4;
                                                lmlVar11.a = true;
                                                jkl jklVar9 = new jkl("UserFirstNameArg", lmlVar11.a());
                                                lml lmlVar12 = new lml();
                                                lmlVar12.d = bg3Var4;
                                                lmlVar12.a = true;
                                                jkl jklVar10 = new jkl("UserLastNameArg", lmlVar12.a());
                                                lml lmlVar13 = new lml();
                                                lmlVar13.d = bg3Var4;
                                                jkl jklVar11 = new jkl("DateArg", lmlVar13.a());
                                                lml lmlVar14 = new lml();
                                                lmlVar14.d = bg3Var4;
                                                lmlVar14.a = true;
                                                jkl jklVar12 = new jkl("DescriptionArg", lmlVar14.a());
                                                lml lmlVar15 = new lml();
                                                lmlVar15.d = bg3Var4;
                                                lmlVar15.a = true;
                                                jkl jklVar13 = new jkl("PhotoIdArg", lmlVar15.a());
                                                lml lmlVar16 = new lml();
                                                lmlVar16.d = bg3Var4;
                                                lmlVar16.a = true;
                                                jkl jklVar14 = new jkl("UserIdArg", lmlVar16.a());
                                                lml lmlVar17 = new lml();
                                                lmlVar17.d = bg3Var4;
                                                lmlVar17.a = true;
                                                jkl jklVar15 = new jkl("TrailSlugArg", lmlVar17.a());
                                                lml lmlVar18 = new lml();
                                                lmlVar18.d = bg3Var4;
                                                lmlVar18.a = true;
                                                uq50.t(vnlVar4, "individual_photo_destination?PhotoUrlArg={PhotoUrlArg}&UserProfilePhotoThumbnailUrlArg={UserProfilePhotoThumbnailUrlArg}&UserFirstNameArg={UserFirstNameArg}&UserLastNameArg={UserLastNameArg}&DateArg={DateArg}&DescriptionArg={DescriptionArg}&PhotoIdArg={PhotoIdArg}&UserIdArg={UserIdArg}&TrailSlugArg={TrailSlugArg}&TrailIdArg={TrailIdArg}", iz4.j(jklVar7, jklVar8, jklVar9, jklVar10, jklVar11, jklVar12, jklVar13, jklVar14, jklVar15, new jkl("TrailIdArg", lmlVar18.a())), null, null, null, null, new gh5(true, 1472686202, new fr(function7, aquVar2, (byte) 2)), 252);
                                                arrayList2.add(vnlVar4.a());
                                                vnlVar = vnlVar3;
                                            } else if (kbeVar instanceof ibe) {
                                                ibe ibeVar = (ibe) kbeVar;
                                                vnlVar = vnlVar3;
                                                final zae zaeVar = ibeVar.e;
                                                String str3 = zaeVar.a;
                                                xae xaeVar = xae.c;
                                                boolean zEquals = zaeVar.equals(xaeVar);
                                                vae vaeVar = vae.c;
                                                tae taeVar = tae.c;
                                                ArrayList arrayList3 = arrayList2;
                                                sae saeVar = sae.c;
                                                uae uaeVar = uae.c;
                                                rae raeVar2 = rae.c;
                                                wae waeVar2 = wae.c;
                                                i8e i8eVar2 = i8eVar;
                                                el20 el20Var2 = el20Var;
                                                final l18 l18Var2 = l18Var;
                                                final doj dojVar2 = dojVar;
                                                LinkedHashMap linkedHashMap2 = linkedHashMap;
                                                yae yaeVar = yae.c;
                                                if (zEquals || zaeVar.equals(uaeVar) || zaeVar.equals(saeVar) || zaeVar.equals(taeVar)) {
                                                    m1i m1iVar = (m1i) linkedHashMap2.get(str3);
                                                    if (m1iVar == null) {
                                                        j8eVar = this;
                                                        arrayList = arrayList3;
                                                    } else {
                                                        if (l18Var2 == null) {
                                                            k530.l("Required value was null.");
                                                            return null;
                                                        }
                                                        String str4 = ibeVar.f;
                                                        if (zaeVar.equals(raeVar2) || zaeVar.equals(saeVar) || zaeVar.equals(taeVar) || zaeVar.equals(vaeVar) || zaeVar.equals(waeVar2) || zaeVar.equals(yaeVar)) {
                                                            dnlVar = kav.a;
                                                        } else {
                                                            if (!zaeVar.equals(uaeVar) && !zaeVar.equals(xaeVar)) {
                                                                k530.a();
                                                                return null;
                                                            }
                                                            dnlVar = y9v.a;
                                                        }
                                                        i8eVar2.getClass();
                                                        el20Var2.getClass();
                                                        dolVar2.getClass();
                                                        j8eVar = this;
                                                        Function1 function9 = function2;
                                                        function9.getClass();
                                                        function7.getClass();
                                                        vnl vnlVar5 = new vnl(pjmVar, dnlVar.a(), str2);
                                                        uq50.t(vnlVar5, "sub_graph_start_destination", null, null, null, null, null, new gh5(true, -122030736, new sdp(dolVar2, m1iVar, i8eVar2, f5, function7, el20Var2)), 254);
                                                        lml lmlVar19 = new lml();
                                                        lmlVar19.d = bg3Var4;
                                                        lmlVar19.a = true;
                                                        lmlVar19.b(str4);
                                                        Unit unit3 = Unit.a;
                                                        uq50.t(vnlVar5, "section_photos_destination?SectionphotoCursorArg={SectionphotoCursorArg}", a.c(new jkl("SectionphotoCursorArg", lmlVar19.a())), null, null, null, null, new gh5(true, 875605657, new aae(zaeVar, dolVar2, f5, i8eVar2, function7, l18Var2, dojVar2, function9)), 252);
                                                        lml lmlVar20 = new lml();
                                                        lmlVar20.d = bg3Var3;
                                                        final byte b4 = 1;
                                                        uq50.t(vnlVar5, "swipeable_photos_destination?InitialPageIndexArg={InitialPageIndexArg}", a.c(new jkl("InitialPageIndexArg", lmlVar20.a())), null, null, null, null, new gh5(true, -390270728, new a4e() { // from class: cae
                                                            @Override // defpackage.a4e
                                                            public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                                byte b5 = b4;
                                                                pk5 pk5Var2 = qk5.a;
                                                                aqu aquVar3 = aquVar2;
                                                                dol dolVar3 = dolVar2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        nml nmlVar = (nml) obj4;
                                                                        rk5 rk5Var2 = (rk5) obj5;
                                                                        ((Integer) obj6).getClass();
                                                                        ((ic1) obj3).getClass();
                                                                        nmlVar.getClass();
                                                                        ivf ivfVar = nmlVar.i;
                                                                        final nml nmlVarK = sao.K(dolVar3);
                                                                        if (nmlVarK != null) {
                                                                            ll20 ll20VarH = nmlVarK.i.h();
                                                                            swf swfVar = new swf((byte) 1);
                                                                            iae iaeVar = new iae(l18Var2, dojVar2, zaeVar, nmlVarK, (byte) 1);
                                                                            uos uosVar = tos.a;
                                                                            swfVar.w(uosVar.b(pae.class), iaeVar);
                                                                            kk kkVarX = swfVar.x();
                                                                            fw6 fw6Var = fw6.b;
                                                                            fw6Var.getClass();
                                                                            m1i m1iVarA = p1i.a(((pae) euw.m(new euw(ll20VarH, kkVarX, fw6Var), uosVar.b(pae.class))).c, rk5Var2);
                                                                            wce wceVar3 = (wce) rk5Var2;
                                                                            boolean zH = wceVar3.h(m1iVarA.d());
                                                                            Object objO1 = wceVar3.o0();
                                                                            Object obj7 = objO1;
                                                                            if (zH || objO1 == pk5Var2) {
                                                                                ArrayList arrayList4 = m1iVarA.d().e;
                                                                                ArrayList arrayList5 = new ArrayList();
                                                                                for (Object obj8 : arrayList4) {
                                                                                    if (obj8 instanceof w9v) {
                                                                                        arrayList5.add(obj8);
                                                                                    }
                                                                                }
                                                                                wceVar3.R0(arrayList5);
                                                                                obj7 = arrayList5;
                                                                            }
                                                                            List list2 = (List) obj7;
                                                                            ll20 ll20VarH2 = ivfVar.h();
                                                                            zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar3);
                                                                            fw6 fw6Var2 = fw6.b;
                                                                            final ixx ixxVar = (ixx) euw.m(cy3.e(fw6Var2, ll20VarH2, zpuVar, fw6Var2), tos.a.b(ixx.class));
                                                                            boolean zJ2 = wceVar3.j(ixxVar) | wceVar3.j(nmlVarK);
                                                                            Object objO2 = wceVar3.o0();
                                                                            if (zJ2 || objO2 == pk5Var2) {
                                                                                final byte b6 = 0;
                                                                                objO2 = new Function1() { // from class: fae
                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public final Object invoke(Object obj9) {
                                                                                        byte b7 = b6;
                                                                                        nml nmlVar2 = nmlVarK;
                                                                                        ixx ixxVar2 = ixxVar;
                                                                                        Integer num = (Integer) obj9;
                                                                                        num.intValue();
                                                                                        switch (b7) {
                                                                                            case 0:
                                                                                                e6x e6xVar = ixxVar2.g;
                                                                                                e6xVar.getClass();
                                                                                                e6xVar.m(null, num);
                                                                                                ixxVar2.c.c(num, "current_photo_index");
                                                                                                nmlVar2.a().c(num, "CurrentPhotoIndex");
                                                                                                break;
                                                                                            default:
                                                                                                e6x e6xVar2 = ixxVar2.g;
                                                                                                e6xVar2.getClass();
                                                                                                e6xVar2.m(null, num);
                                                                                                ixxVar2.c.c(num, "current_photo_index");
                                                                                                nmlVar2.a().c(num, "CurrentPhotoIndex");
                                                                                                break;
                                                                                        }
                                                                                        return Unit.a;
                                                                                    }
                                                                                };
                                                                                wceVar3.R0(objO2);
                                                                            }
                                                                            z7j.r(ixxVar, list2, (Function1) objO2, function7, wceVar3, 8);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        nml nmlVar2 = (nml) obj4;
                                                                        rk5 rk5Var3 = (rk5) obj5;
                                                                        ((Integer) obj6).getClass();
                                                                        ((ic1) obj3).getClass();
                                                                        nmlVar2.getClass();
                                                                        ivf ivfVar2 = nmlVar2.i;
                                                                        final nml nmlVarK2 = sao.K(dolVar3);
                                                                        if (nmlVarK2 != null) {
                                                                            ll20 ll20VarH3 = nmlVarK2.i.h();
                                                                            swf swfVar2 = new swf((byte) 1);
                                                                            iae iaeVar2 = new iae(l18Var2, dojVar2, zaeVar, nmlVarK2, (byte) 3);
                                                                            uos uosVar2 = tos.a;
                                                                            swfVar2.w(uosVar2.b(pae.class), iaeVar2);
                                                                            kk kkVarX2 = swfVar2.x();
                                                                            fw6 fw6Var3 = fw6.b;
                                                                            fw6Var3.getClass();
                                                                            m1i m1iVarA2 = p1i.a(((pae) euw.m(new euw(ll20VarH3, kkVarX2, fw6Var3), uosVar2.b(pae.class))).c, rk5Var3);
                                                                            wce wceVar4 = (wce) rk5Var3;
                                                                            boolean zH2 = wceVar4.h(m1iVarA2.d());
                                                                            Object objO3 = wceVar4.o0();
                                                                            Object obj9 = objO3;
                                                                            if (zH2 || objO3 == pk5Var2) {
                                                                                ArrayList arrayList6 = m1iVarA2.d().e;
                                                                                ArrayList arrayList7 = new ArrayList();
                                                                                for (Object obj10 : arrayList6) {
                                                                                    if (obj10 instanceof w9v) {
                                                                                        arrayList7.add(obj10);
                                                                                    }
                                                                                }
                                                                                wceVar4.R0(arrayList7);
                                                                                obj9 = arrayList7;
                                                                            }
                                                                            List list3 = (List) obj9;
                                                                            ll20 ll20VarH4 = ivfVar2.h();
                                                                            zpu zpuVar2 = new zpu(nmlVar2, ivfVar2.b(), aquVar3);
                                                                            fw6 fw6Var4 = fw6.b;
                                                                            final ixx ixxVar2 = (ixx) euw.m(cy3.e(fw6Var4, ll20VarH4, zpuVar2, fw6Var4), tos.a.b(ixx.class));
                                                                            boolean zJ3 = wceVar4.j(ixxVar2) | wceVar4.j(nmlVarK2);
                                                                            Object objO4 = wceVar4.o0();
                                                                            if (zJ3 || objO4 == pk5Var2) {
                                                                                final byte b7 = 1;
                                                                                objO4 = new Function1() { // from class: fae
                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public final Object invoke(Object obj11) {
                                                                                        byte b8 = b7;
                                                                                        nml nmlVar3 = nmlVarK2;
                                                                                        ixx ixxVar3 = ixxVar2;
                                                                                        Integer num = (Integer) obj11;
                                                                                        num.intValue();
                                                                                        switch (b8) {
                                                                                            case 0:
                                                                                                e6x e6xVar = ixxVar3.g;
                                                                                                e6xVar.getClass();
                                                                                                e6xVar.m(null, num);
                                                                                                ixxVar3.c.c(num, "current_photo_index");
                                                                                                nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                break;
                                                                                            default:
                                                                                                e6x e6xVar2 = ixxVar3.g;
                                                                                                e6xVar2.getClass();
                                                                                                e6xVar2.m(null, num);
                                                                                                ixxVar3.c.c(num, "current_photo_index");
                                                                                                nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                break;
                                                                                        }
                                                                                        return Unit.a;
                                                                                    }
                                                                                };
                                                                                wceVar4.R0(objO4);
                                                                            }
                                                                            z7j.r(ixxVar2, list3, (Function1) objO4, function7, wceVar4, 8);
                                                                        }
                                                                        break;
                                                                }
                                                                return Unit.a;
                                                            }
                                                        }), 252);
                                                        arrayList = arrayList3;
                                                        arrayList.add(vnlVar5.a());
                                                    }
                                                } else {
                                                    if (zaeVar.equals(yaeVar)) {
                                                        m1i m1iVar2 = (m1i) linkedHashMap2.get(str3);
                                                        if (m1iVar2 != null) {
                                                            i8eVar2.getClass();
                                                            el20Var2.getClass();
                                                            dolVar2.getClass();
                                                            function7.getClass();
                                                            function8.getClass();
                                                            vnl vnlVar6 = new vnl(pjmVar, "sub_graph_start_destination", str2);
                                                            uq50.t(vnlVar6, "sub_graph_start_destination", null, null, null, null, null, new gh5(true, -2113255750, new sdp(dolVar2, el20Var2, m1iVar2, i8eVar2, f5, function7)), 254);
                                                            lml lmlVar21 = new lml();
                                                            lmlVar21.d = bg3Var;
                                                            Unit unit4 = Unit.a;
                                                            jkl jklVar16 = new jkl("TrailTour.trailRemoteIdArg", lmlVar21.a());
                                                            lml lmlVar22 = new lml();
                                                            lmlVar22.d = bg3Var2;
                                                            jkl jklVar17 = new jkl("TrailTour.trailLengthArg", lmlVar22.a());
                                                            lml lmlVar23 = new lml();
                                                            lmlVar23.d = bg3Var3;
                                                            jkl jklVar18 = new jkl("TrailTour.galleryStartIndex", lmlVar23.a());
                                                            lml lmlVar24 = new lml();
                                                            lmlVar24.d = bg3Var4;
                                                            lmlVar24.a = true;
                                                            jkl jklVar19 = new jkl("TrailTour.trailNameArg", lmlVar24.a());
                                                            lml lmlVar25 = new lml();
                                                            lmlVar25.d = bg3Var4;
                                                            lmlVar25.a = true;
                                                            final byte b5 = 1;
                                                            uq50.t(vnlVar6, "section_trail_tour_destination/?TrailTour.trailRemoteIdArg={TrailTour.trailRemoteIdArg}&TrailTour.trailLengthArg={TrailTour.trailLengthArg}&TrailTour.trailNameArg={TrailTour.trailNameArg}&TrailTour.trailSlugArg={TrailTour.trailSlugArg}&TrailTour.galleryStartIndex={TrailTour.galleryStartIndex}&TrailTour.tourType={TrailTour.tourType}", iz4.j(jklVar16, jklVar17, jklVar18, jklVar19, new jkl("TrailTour.trailSlugArg", lmlVar25.a())), null, null, null, null, new gh5(true, 887626979, new a4e() { // from class: l8e
                                                                @Override // defpackage.a4e
                                                                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                                    byte b6 = b5;
                                                                    aqu aquVar3 = aquVar2;
                                                                    switch (b6) {
                                                                        case 0:
                                                                            nml nmlVar = (nml) obj4;
                                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar);
                                                                            ivf ivfVar = nmlVar.i;
                                                                            ll20 ll20VarH = ivfVar.h();
                                                                            zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar3);
                                                                            fw6 fw6Var = fw6.b;
                                                                            j9z j9zVar = (j9z) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(j9z.class));
                                                                            baj.I(kbeVar, dolVar2, j9zVar, f5, function7, function8, null, (rk5) obj5, 512);
                                                                            break;
                                                                        case 1:
                                                                            nml nmlVar2 = (nml) obj4;
                                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar2);
                                                                            ivf ivfVar2 = nmlVar2.i;
                                                                            ll20 ll20VarH2 = ivfVar2.h();
                                                                            zpu zpuVar2 = new zpu(nmlVar2, ivfVar2.b(), aquVar3);
                                                                            fw6 fw6Var2 = fw6.b;
                                                                            j9z j9zVar2 = (j9z) euw.m(cy3.e(fw6Var2, ll20VarH2, zpuVar2, fw6Var2), tos.a.b(j9z.class));
                                                                            baj.I(kbeVar, dolVar2, j9zVar2, f5, function7, function8, null, (rk5) obj5, 512);
                                                                            break;
                                                                        default:
                                                                            hbe hbeVar2 = (hbe) kbeVar;
                                                                            nml nmlVar3 = (nml) obj4;
                                                                            sh5.v((Integer) obj6, (ic1) obj3, nmlVar3);
                                                                            ivf ivfVar3 = nmlVar3.i;
                                                                            ll20 ll20VarH3 = ivfVar3.h();
                                                                            zpu zpuVar3 = new zpu(nmlVar3, ivfVar3.b(), aquVar3);
                                                                            fw6 fw6Var3 = fw6.b;
                                                                            j9z j9zVar3 = (j9z) euw.m(cy3.e(fw6Var3, ll20VarH3, zpuVar3, fw6Var3), tos.a.b(j9z.class));
                                                                            baj.I(hbeVar2, dolVar2, j9zVar3, f5, function7, function8, null, (rk5) obj5, 512);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            }), 252);
                                                            arrayList = arrayList3;
                                                            arrayList.add(vnlVar6.a());
                                                        } else {
                                                            j8eVar = this;
                                                            arrayList = arrayList3;
                                                        }
                                                    } else {
                                                        arrayList = arrayList3;
                                                        if (zaeVar.equals(vaeVar)) {
                                                            raeVar = raeVar2;
                                                            waeVar = waeVar2;
                                                        } else {
                                                            waeVar = waeVar2;
                                                            if (zaeVar.equals(waeVar)) {
                                                                raeVar = raeVar2;
                                                            } else {
                                                                raeVar = raeVar2;
                                                                if (!zaeVar.equals(raeVar)) {
                                                                    k530.a();
                                                                    return null;
                                                                }
                                                            }
                                                        }
                                                        m1i m1iVar3 = (m1i) linkedHashMap2.get(str3);
                                                        if (m1iVar3 != null) {
                                                            boolean z3 = ibeVar.g;
                                                            if (l18Var2 == null) {
                                                                k530.l("Required value was null.");
                                                                return null;
                                                            }
                                                            y2e y2eVar = new y2e((byte) 1, (Object) zaeVar, function5);
                                                            i8eVar2.getClass();
                                                            el20Var2.getClass();
                                                            dolVar2.getClass();
                                                            function7.getClass();
                                                            if (zaeVar.equals(waeVar)) {
                                                                bpyVar = new bpy(R.string.gallery_unlock_sights_title);
                                                            } else if (zaeVar.equals(vaeVar)) {
                                                                bpyVar = new bpy(R.string.gallery_unlock_seasons_title);
                                                            } else {
                                                                if (!zaeVar.equals(raeVar) && !zaeVar.equals(saeVar) && !zaeVar.equals(taeVar) && !zaeVar.equals(uaeVar) && !zaeVar.equals(xaeVar) && !zaeVar.equals(yaeVar)) {
                                                                    k530.a();
                                                                    return null;
                                                                }
                                                                bpyVar = null;
                                                            }
                                                            bpy bpyVar2 = (bpyVar == null || !z3) ? null : bpyVar;
                                                            vnl vnlVar7 = new vnl(pjmVar, "sub_graph_start_destination", str2);
                                                            uq50.t(vnlVar7, "sub_graph_start_destination", null, null, null, null, null, new gh5(true, -1056049913, new aae(function7, i8eVar2, dolVar2, bpyVar2, y2eVar, el20Var2, m1iVar3, f5)), 254);
                                                            lml lmlVar26 = new lml();
                                                            lmlVar26.d = bg3Var4;
                                                            lmlVar26.a = true;
                                                            lmlVar26.b(null);
                                                            Unit unit5 = Unit.a;
                                                            final byte b6 = 0;
                                                            uq50.t(vnlVar7, "section_photos_destination?SectionphotoCursorArg={SectionphotoCursorArg}", a.c(new jkl("SectionphotoCursorArg", lmlVar26.a())), null, null, null, null, new gh5(true, -1263799568, new bae(i8eVar2, dolVar2, function7, l18Var2, dojVar2, zaeVar, b6)), 252);
                                                            lml lmlVar27 = new lml();
                                                            lmlVar27.d = bg3Var3;
                                                            uq50.t(vnlVar7, "swipeable_photos_destination?InitialPageIndexArg={InitialPageIndexArg}", a.c(new jkl("InitialPageIndexArg", lmlVar27.a())), null, null, null, null, new gh5(true, -29735281, new a4e() { // from class: cae
                                                                @Override // defpackage.a4e
                                                                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                                                                    byte b7 = b6;
                                                                    pk5 pk5Var2 = qk5.a;
                                                                    aqu aquVar3 = aquVar2;
                                                                    dol dolVar3 = dolVar2;
                                                                    switch (b7) {
                                                                        case 0:
                                                                            nml nmlVar = (nml) obj4;
                                                                            rk5 rk5Var2 = (rk5) obj5;
                                                                            ((Integer) obj6).getClass();
                                                                            ((ic1) obj3).getClass();
                                                                            nmlVar.getClass();
                                                                            ivf ivfVar = nmlVar.i;
                                                                            final nml nmlVarK = sao.K(dolVar3);
                                                                            if (nmlVarK != null) {
                                                                                ll20 ll20VarH = nmlVarK.i.h();
                                                                                swf swfVar = new swf((byte) 1);
                                                                                iae iaeVar = new iae(l18Var2, dojVar2, zaeVar, nmlVarK, (byte) 1);
                                                                                uos uosVar = tos.a;
                                                                                swfVar.w(uosVar.b(pae.class), iaeVar);
                                                                                kk kkVarX = swfVar.x();
                                                                                fw6 fw6Var = fw6.b;
                                                                                fw6Var.getClass();
                                                                                m1i m1iVarA = p1i.a(((pae) euw.m(new euw(ll20VarH, kkVarX, fw6Var), uosVar.b(pae.class))).c, rk5Var2);
                                                                                wce wceVar3 = (wce) rk5Var2;
                                                                                boolean zH = wceVar3.h(m1iVarA.d());
                                                                                Object objO1 = wceVar3.o0();
                                                                                Object obj7 = objO1;
                                                                                if (zH || objO1 == pk5Var2) {
                                                                                    ArrayList arrayList4 = m1iVarA.d().e;
                                                                                    ArrayList arrayList5 = new ArrayList();
                                                                                    for (Object obj8 : arrayList4) {
                                                                                        if (obj8 instanceof w9v) {
                                                                                            arrayList5.add(obj8);
                                                                                        }
                                                                                    }
                                                                                    wceVar3.R0(arrayList5);
                                                                                    obj7 = arrayList5;
                                                                                }
                                                                                List list2 = (List) obj7;
                                                                                ll20 ll20VarH2 = ivfVar.h();
                                                                                zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar3);
                                                                                fw6 fw6Var2 = fw6.b;
                                                                                final ixx ixxVar = (ixx) euw.m(cy3.e(fw6Var2, ll20VarH2, zpuVar, fw6Var2), tos.a.b(ixx.class));
                                                                                boolean zJ2 = wceVar3.j(ixxVar) | wceVar3.j(nmlVarK);
                                                                                Object objO2 = wceVar3.o0();
                                                                                if (zJ2 || objO2 == pk5Var2) {
                                                                                    final byte b8 = 0;
                                                                                    objO2 = new Function1() { // from class: fae
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj11) {
                                                                                            byte b9 = b8;
                                                                                            nml nmlVar3 = nmlVarK;
                                                                                            ixx ixxVar3 = ixxVar;
                                                                                            Integer num = (Integer) obj11;
                                                                                            num.intValue();
                                                                                            switch (b9) {
                                                                                                case 0:
                                                                                                    e6x e6xVar = ixxVar3.g;
                                                                                                    e6xVar.getClass();
                                                                                                    e6xVar.m(null, num);
                                                                                                    ixxVar3.c.c(num, "current_photo_index");
                                                                                                    nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                    break;
                                                                                                default:
                                                                                                    e6x e6xVar2 = ixxVar3.g;
                                                                                                    e6xVar2.getClass();
                                                                                                    e6xVar2.m(null, num);
                                                                                                    ixxVar3.c.c(num, "current_photo_index");
                                                                                                    nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                    break;
                                                                                            }
                                                                                            return Unit.a;
                                                                                        }
                                                                                    };
                                                                                    wceVar3.R0(objO2);
                                                                                }
                                                                                z7j.r(ixxVar, list2, (Function1) objO2, function7, wceVar3, 8);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            nml nmlVar2 = (nml) obj4;
                                                                            rk5 rk5Var3 = (rk5) obj5;
                                                                            ((Integer) obj6).getClass();
                                                                            ((ic1) obj3).getClass();
                                                                            nmlVar2.getClass();
                                                                            ivf ivfVar2 = nmlVar2.i;
                                                                            final nml nmlVarK2 = sao.K(dolVar3);
                                                                            if (nmlVarK2 != null) {
                                                                                ll20 ll20VarH3 = nmlVarK2.i.h();
                                                                                swf swfVar2 = new swf((byte) 1);
                                                                                iae iaeVar2 = new iae(l18Var2, dojVar2, zaeVar, nmlVarK2, (byte) 3);
                                                                                uos uosVar2 = tos.a;
                                                                                swfVar2.w(uosVar2.b(pae.class), iaeVar2);
                                                                                kk kkVarX2 = swfVar2.x();
                                                                                fw6 fw6Var3 = fw6.b;
                                                                                fw6Var3.getClass();
                                                                                m1i m1iVarA2 = p1i.a(((pae) euw.m(new euw(ll20VarH3, kkVarX2, fw6Var3), uosVar2.b(pae.class))).c, rk5Var3);
                                                                                wce wceVar4 = (wce) rk5Var3;
                                                                                boolean zH2 = wceVar4.h(m1iVarA2.d());
                                                                                Object objO3 = wceVar4.o0();
                                                                                Object obj9 = objO3;
                                                                                if (zH2 || objO3 == pk5Var2) {
                                                                                    ArrayList arrayList6 = m1iVarA2.d().e;
                                                                                    ArrayList arrayList7 = new ArrayList();
                                                                                    for (Object obj10 : arrayList6) {
                                                                                        if (obj10 instanceof w9v) {
                                                                                            arrayList7.add(obj10);
                                                                                        }
                                                                                    }
                                                                                    wceVar4.R0(arrayList7);
                                                                                    obj9 = arrayList7;
                                                                                }
                                                                                List list3 = (List) obj9;
                                                                                ll20 ll20VarH4 = ivfVar2.h();
                                                                                zpu zpuVar2 = new zpu(nmlVar2, ivfVar2.b(), aquVar3);
                                                                                fw6 fw6Var4 = fw6.b;
                                                                                final ixx ixxVar2 = (ixx) euw.m(cy3.e(fw6Var4, ll20VarH4, zpuVar2, fw6Var4), tos.a.b(ixx.class));
                                                                                boolean zJ3 = wceVar4.j(ixxVar2) | wceVar4.j(nmlVarK2);
                                                                                Object objO4 = wceVar4.o0();
                                                                                if (zJ3 || objO4 == pk5Var2) {
                                                                                    final byte b9 = 1;
                                                                                    objO4 = new Function1() { // from class: fae
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj11) {
                                                                                            byte b10 = b9;
                                                                                            nml nmlVar3 = nmlVarK2;
                                                                                            ixx ixxVar3 = ixxVar2;
                                                                                            Integer num = (Integer) obj11;
                                                                                            num.intValue();
                                                                                            switch (b10) {
                                                                                                case 0:
                                                                                                    e6x e6xVar = ixxVar3.g;
                                                                                                    e6xVar.getClass();
                                                                                                    e6xVar.m(null, num);
                                                                                                    ixxVar3.c.c(num, "current_photo_index");
                                                                                                    nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                    break;
                                                                                                default:
                                                                                                    e6x e6xVar2 = ixxVar3.g;
                                                                                                    e6xVar2.getClass();
                                                                                                    e6xVar2.m(null, num);
                                                                                                    ixxVar3.c.c(num, "current_photo_index");
                                                                                                    nmlVar3.a().c(num, "CurrentPhotoIndex");
                                                                                                    break;
                                                                                            }
                                                                                            return Unit.a;
                                                                                        }
                                                                                    };
                                                                                    wceVar4.R0(objO4);
                                                                                }
                                                                                z7j.r(ixxVar2, list3, (Function1) objO4, function7, wceVar4, 8);
                                                                            }
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            }), 252);
                                                            arrayList.add(vnlVar7.a());
                                                        }
                                                    }
                                                    j8eVar = this;
                                                }
                                            } else {
                                                obj2 = null;
                                            }
                                            arrayList2 = arrayList;
                                            j8eVar = j8eVar;
                                            it3 = it2;
                                            vnlVar2 = vnlVar;
                                        }
                                        arrayList = arrayList2;
                                        arrayList2 = arrayList;
                                        j8eVar = j8eVar;
                                        it3 = it2;
                                        vnlVar2 = vnlVar;
                                    }
                                    k530.a();
                                    return obj2;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(function6);
                        objO0 = function6;
                    } else {
                        wceVar = wceVar2;
                    }
                    wceVar2 = wceVar;
                    p45.i(dolVar, str, null, null, null, null, null, null, (Function1) objO0, wceVar2, (i7 >> 12) & 14, 1020);
                    break;
                }
                Iterator it2 = it;
                kbe kbeVar = (kbe) it.next();
                if (kbeVar != null) {
                    if (kbeVar instanceof ibe) {
                        wceVar2.F0(-1199027056);
                        Object objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = (ycd) function1.invoke(((ibe) kbeVar).e);
                            wceVar2.R0(objO1);
                        }
                        linkedHashMap.put(((ibe) kbeVar).e.a, p1i.a((ycd) objO1, wceVar2));
                        wceVar2.w(false);
                    } else {
                        z = false;
                        if (kbeVar instanceof jbe) {
                            wceVar2.F0(-1978331650);
                            wceVar2.w(false);
                        } else if (kbeVar instanceof hbe) {
                            wceVar2.F0(-1978329570);
                            wceVar2.w(false);
                        }
                    }
                    it = it2;
                } else {
                    z = false;
                }
                throw yjx.p(wceVar2, -1978342859, z);
            }
        }
        wceVar2.w0();
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: k8e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    yqk.f(i8eVar, tfgVar, i2, function1, dolVar, f2, aquVar, el20Var, l18Var, dojVar, function2, function3, function4, function5, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(76361900);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            d(uq50.d0(wceVar, R.string.route_directions_error_generic_body), uq50.d0(wceVar, R.string.route_directions_error_back_to_map), function0, wceVar, (i3 << 6) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, b2);
        }
    }

    public static final void h(final t48 t48Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        float fFloatValue;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1035093600);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar2.h(t48Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            final long jC = vz4.c(o09.d.d(wceVar2), 0.06f);
            final long jD = my8.d.d(wceVar2);
            final long jD2 = ry8.d.d(wceVar2);
            float fQ = u84.Q(8.0f, wceVar2);
            final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(u84.Q(8.0f, wceVar2))) & 4294967295L) | (((long) Float.floatToRawIntBits(fQ)) << 32);
            final float fQ2 = (u84.Q(10.0f, wceVar2) - u84.Q(6.0f, wceVar2)) / 2.0f;
            Float f2 = t48Var.f;
            float f3 = t48Var.a;
            float f4 = t48Var.b;
            if (f2 == null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = f4 == f3 ? 0.5f : (f2.floatValue() - f3) / (f4 - f3);
            }
            final w5x w5xVarB = ub1.b(fFloatValue, xww.a, "animatedMarkerOffset", wceVar2, 3072, 20);
            o7l o7lVarG = phw.g(o7lVar, 10.0f);
            boolean zG = wceVar2.g(jC) | wceVar2.g(jFloatToRawIntBits) | wceVar2.e(fQ2) | ((i4 & 14) == 4) | wceVar2.h(w5xVarB) | wceVar2.g(jD) | wceVar2.g(jD2);
            Object objO0 = wceVar2.o0();
            if (zG || objO0 == qk5.a) {
                wceVar = wceVar2;
                o7lVar2 = o7lVarG;
                Function1 function1 = new Function1() { // from class: c58
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        long jA = bhw.a(yr9Var.e(), 1, 0.0f, yr9Var.x0(6.0f));
                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                        float f5 = fQ2;
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (jFloatToRawIntBits2 << 32);
                        long j2 = jC;
                        long j3 = jFloatToRawIntBits;
                        yr9.t0(yr9Var, j2, jFloatToRawIntBits3, jA, j3, null, 0.0f, 240);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
                        t48 t48Var2 = t48Var;
                        float f6 = t48Var2.b;
                        float f7 = t48Var2.c;
                        float f8 = t48Var2.a;
                        float f9 = fIntBitsToFloat * (f6 == f8 ? 1.0f : (t48Var2.d - f7) / (f6 - f8));
                        yr9.W(yr9Var, t48Var2.e, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)) * (f6 == f8 ? 0.0f : (f7 - f8) / (f6 - f8)))) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(yr9Var.x0(6.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(f9)) << 32), j3, null, 240);
                        if (t48Var2.f != null) {
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) * ((Number) w5xVarB.getValue()).floatValue();
                            yr9.o0(yr9Var, jD2, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (yr9Var.x0(2.0f) / 2.0f))) << 32), (((long) Float.floatToRawIntBits(yr9Var.x0(2.0f) * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(yr9Var.x0(10.0f))) & 4294967295L), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                            yr9.o0(yr9Var, jD, (((long) Float.floatToRawIntBits(ixr.c(fIntBitsToFloat2, 0.0f, Float.intBitsToFloat((int) (yr9Var.e() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(yr9Var.x0(2.0f))) << 32) | (((long) Float.floatToRawIntBits(yr9Var.x0(10.0f))) & 4294967295L), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(function1);
                objO0 = function1;
            } else {
                wceVar = wceVar2;
                o7lVar2 = o7lVarG;
            }
            o41.a(0, wceVar, o7lVar2, (Function1) objO0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(t48Var, o7lVar, i2, (byte) 20);
        }
    }

    public static final void i(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-56927120);
        int i3 = i2 | (wceVar2.j(function0) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | 384;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, y29.G, 0.0f, y29.E, 5);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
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
            boolean z2 = false;
            vlf.u.y(new bpy(R.string.land_boundaries_land_managers_title), null, null, l29.d, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            String strH = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar2);
            String strH2 = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar2);
            boolean z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            byte b2 = 4;
            if ((i3 & 14) == 4) {
                z2 = true;
            }
            boolean z4 = z2 | z3;
            Object objO0 = wceVar2.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new qu5(z, function0, b2);
                wceVar2.R0(objO0);
            }
            vlfVar.r(bx8Var, strH, strH2, null, false, a8gVar, null, null, (Function0) objO0, wceVar2, 196608, 216);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new moh(i2, o7lVar2, function0, z);
        }
    }

    public static final void j(ooh oohVar, aoh aohVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        aohVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2126621484);
        int i3 = i2 | (wceVar.h(oohVar) ? 4 : 2) | (wceVar.h(aohVar) ? 32 : 16) | 384;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zfx.b.getClass();
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.J, 7);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new loh(oohVar, aohVar, b2);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarH0, null, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, 0, 506);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new koh(oohVar, aohVar, o7lVar2, i2, (byte) 1);
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v9 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void k(defpackage.ooh r16, defpackage.aoh r17, defpackage.o7l r18, defpackage.rk5 r19, int r20) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqk.k(ooh, aoh, o7l, rk5, int):void");
    }

    public static final void l(ntw ntwVar, String str, ybi ybiVar, rk5 rk5Var, int i2) {
        ntwVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1260839953);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of LineLayer inside unsupported composable function");
            return;
        }
        MapView mapView = tojVar.f;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        pk5 pk5Var = qk5.a;
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == pk5Var) {
            objO0 = new nth(mapView.getMapboxMapDeprecated(), "line", str, ntwVar, to6Var);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        nth nthVar = (nth) objO0;
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(nthVar);
        Object objO1 = wceVar.o0();
        byte b2 = 2;
        if (zH || objO1 == pk5Var) {
            objO1 = new hm4(nthVar, b2);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        Function0 function0 = (Function0) objO1;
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
        h7z.h(wceVar, ntwVar, new hyc(ntwVar, (byte) 1));
        h7z.h(wceVar, str, new jm4(str, b2));
        wceVar.G0(-742524362);
        wceVar.A0(-1936298227, ybiVar);
        ybiVar.a(nthVar, wceVar, 6);
        uhl uhlVar = ybiVar.a;
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        ntwVar.a(wceVar, 8);
        wceVar.A0(-731183392, (vsh) ((nqw) uhlVar).getValue());
        ((vsh) ((nqw) uhlVar).getValue()).f(mapView.getMapboxMapDeprecated(), str, wceVar, 8 | (i2 & SyslogConstants.LOG_ALERT));
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new km4(ntwVar, str, ybiVar, i2, (byte) 2);
    }

    public static final void m(joh johVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        String str = johVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1856648230);
        int i3 = i2 | (wceVar.h(johVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            put putVar = new put(1);
            boolean z2 = (i3 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new qk(function0, (byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarS = mwr.S(o7lVarE, z, putVar, (Function1) objO0);
            zfx.b.getClass();
            float f2 = y29.C;
            o7l o7lVarH0 = ut3.H0(o7lVarS, 0.0f, f2, 1);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z3 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new vj2(z, (byte) 8);
                wceVar.R0(objO1);
            }
            o7l o7lVarZ = ln1.Z(o7lVarH0, (Function1) objO1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarZ);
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
            egc.z.i(str, z, null, false, null, null, wceVar, i4 | 24576, 44);
            e78.d(wceVar, phw.n(l7lVar, y29.D));
            rj3.a(yg8.n(hzg.i(phw.n(l7lVar, 14.0f), pwt.a), johVar.d, bb20.k), wceVar, 0);
            e78.d(wceVar, phw.n(l7lVar, f2));
            wceVar = wceVar;
            vlf.u.I(new apy(str), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(johVar, z, function0, o7lVar2, i2, HttpConstants.CR);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1747381016);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            bpy bpyVar = z ? new bpy(R.string.land_boundaries_deselect_all) : new bpy(R.string.land_boundaries_select_all);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            put putVar = new put(1);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new qk(function0, (byte) 23);
                wceVar.R0(objO0);
            }
            o7l o7lVarS = mwr.S(o7lVarE, z, putVar, (Function1) objO0);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarS);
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
            egc.z.i(bpyVar.c(wceVar, 0), z, null, false, null, null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 24576, 44);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.D));
            vlf.u.I(bpyVar, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new moh(z, function0, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void o(t48 t48Var, uoy uoyVar, uoy uoyVar2, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1172144833);
        int i3 = i2 | (wceVar2.h(t48Var) ? 4 : 2) | (wceVar2.h(uoyVar) ? 32 : 16) | (wceVar2.h(uoyVar2) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        byte b2 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.q, b2)), ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            vlfVar.I(uoyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, ((i3 >> 3) & 14) | 24576, 0, 1006);
            h(t48Var, new uvh(1.0f, true), wceVar2, i3 & 14);
            vlfVar.I(uoyVar2, null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, ((i3 >> 6) & 14) | 24576, 0, 1006);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) t48Var, (Object) uoyVar, (Object) uoyVar2, (Object) o7lVar, i2, (byte) 1);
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
    public static final void p(s48 s48Var, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        String strC0;
        t48 t48Var;
        kdu kduVar;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1736816553);
        int i3 = i2 | (wceVar.h(s48Var) ? 4 : 2) | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.F0(77151549);
            apy apyVar = s48Var.a;
            cpy cpyVar = s48Var.a;
            t48 t48Var2 = s48Var.d;
            uoy uoyVar = s48Var.c;
            uoy uoyVar2 = s48Var.b;
            String strC = apyVar.c(wceVar, 0);
            String strC2 = uoyVar2.c(wceVar, 0);
            String strC3 = uoyVar.c(wceVar, 0);
            wceVar.w(false);
            Float f2 = t48Var2.f;
            if (f2 != null) {
                wceVar.F0(-1903083833);
                strC0 = uq50.c0(R.string.trail_conditions_temperature_row_accessibility_with_current, new Object[]{strC, strC2, strC3, f2}, wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-1902883170);
                strC0 = uq50.c0(R.string.trail_conditions_temperature_row_accessibility_no_current, new Object[]{strC, strC2, strC3}, wceVar);
                wceVar.w(false);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
            boolean zH = wceVar.h(strC0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uk(strC0, (byte) 15);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarG0, (Function1) objO0);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            boolean z = s48Var.e;
            kdu kduVar2 = kdu.a;
            if (z) {
                wceVar.F0(-510732169);
                o7lVar2 = l7lVar;
                t48Var = t48Var2;
                vlfVar.J(cpyVar, ut3.J0(kduVar2.a(1.0f, l7lVar, true), 0.0f, 0.0f, y29.C, 0.0f, 11), null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1004);
                wceVar.w(false);
                kduVar = kduVar2;
            } else {
                t48Var = t48Var2;
                o7lVar2 = l7lVar;
                wceVar.F0(-510429857);
                vlfVar.I(cpyVar, ut3.J0(kduVar2.a(1.0f, o7lVar2, true), 0.0f, 0.0f, y29.C, 0.0f, 11), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1004);
                wceVar.w(false);
                kduVar = kduVar2;
            }
            o(t48Var, uoyVar2, uoyVar, kduVar.a(1.0f, o7lVar2, true), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(s48Var, o7lVar2, i2, (byte) 5);
        }
    }

    public static boolean q(lop lopVar, u5d u5dVar, int i2, s5d s5dVar) {
        long jB = lopVar.B();
        long j2 = jB >>> 16;
        if (j2 != i2) {
            return false;
        }
        boolean z = (j2 & 1) == 1;
        int i3 = (int) ((jB >> 12) & 15);
        int i4 = (int) ((jB >> 8) & 15);
        int i5 = (int) ((jB >> 4) & 15);
        int i6 = (int) ((jB >> 1) & 7);
        boolean z2 = (jB & 1) == 1;
        if (i5 <= 7) {
            if (i5 != u5dVar.g - 1) {
                return false;
            }
        } else if (i5 > 10 || u5dVar.g != 2) {
            return false;
        }
        if (!(i6 == 0 || i6 == u5dVar.i) || z2) {
            return false;
        }
        try {
            long jH = lopVar.H();
            if (!z) {
                jH *= (long) u5dVar.b;
            }
            long j3 = u5dVar.j;
            if (j3 != 0 && jH > j3) {
                return false;
            }
            s5dVar.b = jH;
            int iA = A(i3, lopVar);
            long j4 = u5dVar.j;
            boolean z3 = j4 == 0 || jH + ((long) iA) >= j4;
            if (iA == -1) {
                return false;
            }
            if ((!z3 && iA < u5dVar.a) || iA > u5dVar.b) {
                return false;
            }
            int i7 = u5dVar.e;
            if (i4 != 0) {
                if (i4 <= 11) {
                    if (i4 != u5dVar.f) {
                        return false;
                    }
                } else if (i4 != 12) {
                    if (i4 > 14) {
                        return false;
                    }
                    int iG = lopVar.G();
                    if (i4 == 14) {
                        iG *= 10;
                    }
                    if (iG != i7) {
                        return false;
                    }
                } else if (lopVar.z() * 1000 != i7) {
                    return false;
                }
            }
            int iZ = lopVar.z();
            int i8 = lopVar.b;
            byte[] bArr = lopVar.a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = lopVar.b; i11 < i9; i11++) {
                i10 = va20.k[i10 ^ (bArr[i11] & 255)];
            }
            String str = va20.a;
            if (iZ != i10) {
                return false;
            }
            if (lopVar.a() != 0) {
                int iJ = lopVar.j();
                if ((iJ & 128) != 0) {
                    return false;
                }
                int i12 = (iJ & 126) >> 1;
                if ((i12 >= 2 && i12 <= 7) || (i12 >= 13 && i12 <= 31)) {
                    sm30.y("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i12);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static pua r(String str) {
        return new pua(str);
    }

    public static final boolean s(a20 a20Var, a20 a20Var2) {
        a20Var.getClass();
        if (a20Var instanceof q10) {
            if (a20Var2 instanceof q10) {
                if (((q10) a20Var).a == ((q10) a20Var2).a) {
                    return true;
                }
            } else if (!(a20Var2 instanceof t10)) {
                if (a20Var2 instanceof w10) {
                    if (((q10) a20Var).a == ((w10) a20Var2).a * 7) {
                        return true;
                    }
                } else if (!(a20Var2 instanceof z10)) {
                    k530.a();
                    return false;
                }
            }
        } else if (a20Var instanceof w10) {
            if (a20Var2 instanceof q10) {
                if (((w10) a20Var).a * 7 == ((q10) a20Var2).a) {
                    return true;
                }
            } else if (!(a20Var2 instanceof t10)) {
                if (a20Var2 instanceof w10) {
                    if (((w10) a20Var).a == ((w10) a20Var2).a) {
                        return true;
                    }
                } else if (!(a20Var2 instanceof z10)) {
                    k530.a();
                    return false;
                }
            }
        } else if (a20Var instanceof t10) {
            if (!(a20Var2 instanceof q10)) {
                if (a20Var2 instanceof t10) {
                    if (((t10) a20Var).a == ((t10) a20Var2).a) {
                        return true;
                    }
                } else if (!(a20Var2 instanceof w10)) {
                    if (!(a20Var2 instanceof z10)) {
                        k530.a();
                        return false;
                    }
                    if (((t10) a20Var).a == ((z10) a20Var2).a * 12) {
                        return true;
                    }
                }
            }
        } else {
            if (!(a20Var instanceof z10)) {
                k530.a();
                return false;
            }
            if (!(a20Var2 instanceof q10)) {
                if (a20Var2 instanceof t10) {
                    if (((z10) a20Var).a * 12 == ((t10) a20Var2).a) {
                        return true;
                    }
                } else if (!(a20Var2 instanceof w10)) {
                    if (!(a20Var2 instanceof z10)) {
                        k530.a();
                        return false;
                    }
                    if (((z10) a20Var).a == ((z10) a20Var2).a) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean t(String str, String str2) {
        char c2;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                char cCharAt2 = str2.charAt(i2);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:271:0x049f  */
    /* JADX WARN: Code duplicated, block: B:273:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:276:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:281:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:283:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:286:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:288:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:291:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:298:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:300:0x0506  */
    /* JADX WARN: Code duplicated, block: B:303:0x050f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0515 A[PHI: r7
  0x0515: PHI (r7v69 java.lang.String) = 
  (r7v64 java.lang.String)
  (r7v64 java.lang.String)
  (r7v64 java.lang.String)
  (r7v64 java.lang.String)
  (r7v64 java.lang.String)
  (r7v65 java.lang.String)
  (r7v66 java.lang.String)
  (r7v67 java.lang.String)
  (r7v70 java.lang.String)
 binds: [B:304:0x0513, B:299:0x0504, B:301:0x050c, B:294:0x04f3, B:289:0x04e4, B:284:0x04d5, B:279:0x04c2, B:274:0x04af, B:269:0x049b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:306:0x0517  */
    /* JADX WARN: Multi-variable type inference failed */
    public static jkh u(g24 g24Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        String str2;
        Integer num;
        vur vurVar = vur.c;
        vurVar.getClass();
        try {
            try {
                Object obj = vurVar.a.c.get();
                uur uurVar = (uur) (obj instanceof zu2 ? new dfg(null, 1 == true ? 1 : 0) : k4q.T(obj)).get();
                ArrayList arrayList = new ArrayList();
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num2 = (Integer) g24Var.a(key);
                if (uurVar.a(AeFpsRangeLegacyQuirk.class, num2 != null && num2.intValue() == 2)) {
                    arrayList.add(new AeFpsRangeLegacyQuirk(g24Var));
                }
                if (uurVar.a(AspectRatioLegacyApi21Quirk.class, false)) {
                    arrayList.add(new AspectRatioLegacyApi21Quirk());
                }
                HashSet hashSet = JpegHalCorruptImageQuirk.a;
                String str3 = Build.DEVICE;
                Locale locale = Locale.US;
                if (uurVar.a(JpegHalCorruptImageQuirk.class, hashSet.contains(str3.toLowerCase(locale)))) {
                    arrayList.add(new JpegHalCorruptImageQuirk());
                }
                HashSet hashSet2 = JpegCaptureDownsizingQuirk.a;
                String str4 = Build.MODEL;
                if (uurVar.a(JpegCaptureDownsizingQuirk.class, hashSet2.contains(str4.toLowerCase(locale)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new JpegCaptureDownsizingQuirk());
                }
                Integer num3 = (Integer) g24Var.a(key);
                if (uurVar.a(CamcorderProfileResolutionQuirk.class, num3 != null && num3.intValue() == 2)) {
                    CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = new CamcorderProfileResolutionQuirk();
                    g24Var.c();
                    arrayList.add(camcorderProfileResolutionQuirk);
                }
                String str5 = Build.HARDWARE;
                if (uurVar.a(CaptureNoResponseQuirk.class, ("samsungexynos7420".equalsIgnoreCase(str5) || "universal7420".equalsIgnoreCase(str5)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new CaptureNoResponseQuirk());
                }
                Integer num4 = (Integer) g24Var.a(key);
                if (uurVar.a(LegacyCameraOutputConfigNullPointerQuirk.class, num4 != null && num4.intValue() == 2)) {
                    arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
                }
                if (uurVar.a(LegacyCameraSurfaceCleanupQuirk.class, Build.VERSION.SDK_INT < 29 && (num = (Integer) g24Var.a(key)) != null && num.intValue() == 2)) {
                    arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
                }
                if (uurVar.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.a.contains(str4.toUpperCase(locale)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new ImageCaptureWashedOutImageQuirk());
                }
                if (uurVar.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.a.contains(str4.toUpperCase(locale)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
                }
                String str6 = Build.BRAND;
                if (uurVar.a(YuvImageOnePixelShiftQuirk.class, ("motorola".equalsIgnoreCase(str6) && "MotoG3".equalsIgnoreCase(str4)) || ("samsung".equalsIgnoreCase(str6) && "SM-G532F".equalsIgnoreCase(str4)) || (("samsung".equalsIgnoreCase(str6) && "SM-J700F".equalsIgnoreCase(str4)) || (("samsung".equalsIgnoreCase(str6) && "SM-A920F".equalsIgnoreCase(str4)) || (("samsung".equalsIgnoreCase(str6) && "SM-J415F".equalsIgnoreCase(str4)) || ("xiaomi".equalsIgnoreCase(str6) && "Mi A1".equalsIgnoreCase(str4))))))) {
                    arrayList.add(new YuvImageOnePixelShiftQuirk());
                }
                Iterator it = FlashTooSlowQuirk.a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                            if (((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    break;
                }
                if (uurVar.a(FlashTooSlowQuirk.class, z)) {
                    arrayList.add(new FlashTooSlowQuirk());
                }
                if (uurVar.a(AfRegionFlipHorizontallyQuirk.class, Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new AfRegionFlipHorizontallyQuirk());
                }
                CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num5 = (Integer) g24Var.a(key2);
                if (uurVar.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, num5 != null && num5.intValue() == 2)) {
                    arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
                }
                Integer num6 = (Integer) g24Var.a(key2);
                if (uurVar.a(PreviewOrientationIncorrectQuirk.class, num6 != null && num6.intValue() == 2)) {
                    arrayList.add(new PreviewOrientationIncorrectQuirk());
                }
                Integer num7 = (Integer) g24Var.a(key2);
                if (uurVar.a(CaptureSessionStuckQuirk.class, num7 != null && num7.intValue() == 2)) {
                    arrayList.add(new CaptureSessionStuckQuirk());
                }
                List list = ImageCaptureFlashNotFireQuirk.b;
                String str7 = Build.MODEL;
                Locale locale2 = Locale.US;
                if (uurVar.a(ImageCaptureFlashNotFireQuirk.class, (list.contains(str7.toLowerCase(locale2)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) == true || ImageCaptureFlashNotFireQuirk.a.contains(str7.toLowerCase(locale2)))) {
                    arrayList.add(new ImageCaptureFlashNotFireQuirk());
                }
                if (uurVar.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.a.contains(str7.toLowerCase(locale2)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
                }
                if (uurVar.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.a.contains(str7.toLowerCase(locale2)) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
                }
                Integer num8 = (Integer) g24Var.a(key2);
                if (uurVar.a(IncorrectCaptureStateQuirk.class, num8 != null && num8.intValue() == 2)) {
                    arrayList.add(new IncorrectCaptureStateQuirk());
                }
                Iterator it2 = TorchFlashRequiredFor3aUpdateQuirk.b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Build.MODEL.toUpperCase(Locale.US).equals((String) it2.next())) {
                            if (((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
                if (uurVar.a(TorchFlashRequiredFor3aUpdateQuirk.class, z2)) {
                    arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(g24Var));
                }
                String str8 = Build.MANUFACTURER;
                if (uurVar.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, ("HUAWEI".equalsIgnoreCase(str8) && "HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL)) || ("Samsung".equalsIgnoreCase(str8) && "sm-j320f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str8) && "sm-j700f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str8) && "sm-j111f".equalsIgnoreCase(Build.MODEL)) || (("OPPO".equalsIgnoreCase(str8) && "A37F".equalsIgnoreCase(Build.MODEL)) || ("Samsung".equalsIgnoreCase(str8) && "sm-j510fn".equalsIgnoreCase(Build.MODEL))))))) {
                    arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
                }
                if (uurVar.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, "Huawei".equalsIgnoreCase(str8))) {
                    arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
                }
                String str9 = Build.BRAND;
                if ("blu".equalsIgnoreCase(str9)) {
                    str = Build.MODEL;
                    if ("studio x10".equalsIgnoreCase(str)) {
                        z3 = true;
                    } else if ("itel".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("itel w6004".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else if ("vivo".equalsIgnoreCase(str9)) {
                            str = Build.MODEL;
                            if ("vivo 1805".equalsIgnoreCase(str)) {
                                z3 = true;
                            } else if ("positivo".equalsIgnoreCase(str9)) {
                                str = Build.MODEL;
                                if ("twist 2 pro".equalsIgnoreCase(str)) {
                                    z3 = true;
                                } else {
                                    str = Build.MODEL;
                                    if ((!"pixel 4 xl".equalsIgnoreCase(str) && Build.VERSION.SDK_INT == 29) || ("motorola".equalsIgnoreCase(str9) && "moto e13".equalsIgnoreCase(str))) {
                                        z3 = true;
                                    } else if ("samsung".equalsIgnoreCase(str9)) {
                                        str2 = Build.DEVICE;
                                        if (!"gta8".equalsIgnoreCase(str2) || "gta8wifi".equalsIgnoreCase(str2)) {
                                            z3 = true;
                                        } else if (t41.l()) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                    } else if (t41.l()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                            } else {
                                str = Build.MODEL;
                                if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                    if ("samsung".equalsIgnoreCase(str9)) {
                                        str2 = Build.DEVICE;
                                        if ("gta8".equalsIgnoreCase(str2)) {
                                        }
                                        z3 = true;
                                    } else if (t41.l()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        } else if ("positivo".equalsIgnoreCase(str9)) {
                            str = Build.MODEL;
                            if ("twist 2 pro".equalsIgnoreCase(str)) {
                                z3 = true;
                            } else {
                                str = Build.MODEL;
                                if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                    if ("samsung".equalsIgnoreCase(str9)) {
                                        str2 = Build.DEVICE;
                                        if ("gta8".equalsIgnoreCase(str2)) {
                                        }
                                        z3 = true;
                                    } else if (t41.l()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else if ("vivo".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("vivo 1805".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else if ("positivo".equalsIgnoreCase(str9)) {
                            str = Build.MODEL;
                            if ("twist 2 pro".equalsIgnoreCase(str)) {
                                z3 = true;
                            } else {
                                str = Build.MODEL;
                                if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                    if ("samsung".equalsIgnoreCase(str9)) {
                                        str2 = Build.DEVICE;
                                        if ("gta8".equalsIgnoreCase(str2)) {
                                        }
                                        z3 = true;
                                    } else if (t41.l()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else if ("positivo".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("twist 2 pro".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else {
                        str = Build.MODEL;
                        if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                            if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else if ("samsung".equalsIgnoreCase(str9)) {
                            str2 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str2)) {
                            }
                            z3 = true;
                        } else if (t41.l()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                } else if ("itel".equalsIgnoreCase(str9)) {
                    str = Build.MODEL;
                    if ("itel w6004".equalsIgnoreCase(str)) {
                        z3 = true;
                    } else if ("vivo".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("vivo 1805".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else if ("positivo".equalsIgnoreCase(str9)) {
                            str = Build.MODEL;
                            if ("twist 2 pro".equalsIgnoreCase(str)) {
                                z3 = true;
                            } else {
                                str = Build.MODEL;
                                if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                    if ("samsung".equalsIgnoreCase(str9)) {
                                        str2 = Build.DEVICE;
                                        if ("gta8".equalsIgnoreCase(str2)) {
                                        }
                                        z3 = true;
                                    } else if (t41.l()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else if ("positivo".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("twist 2 pro".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else {
                        str = Build.MODEL;
                        if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                            if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else if ("samsung".equalsIgnoreCase(str9)) {
                            str2 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str2)) {
                            }
                            z3 = true;
                        } else if (t41.l()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                } else if ("vivo".equalsIgnoreCase(str9)) {
                    str = Build.MODEL;
                    if ("vivo 1805".equalsIgnoreCase(str)) {
                        z3 = true;
                    } else if ("positivo".equalsIgnoreCase(str9)) {
                        str = Build.MODEL;
                        if ("twist 2 pro".equalsIgnoreCase(str)) {
                            z3 = true;
                        } else {
                            str = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                                if ("samsung".equalsIgnoreCase(str9)) {
                                    str2 = Build.DEVICE;
                                    if ("gta8".equalsIgnoreCase(str2)) {
                                    }
                                    z3 = true;
                                } else if (t41.l()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else {
                        str = Build.MODEL;
                        if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                            if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else if ("samsung".equalsIgnoreCase(str9)) {
                            str2 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str2)) {
                            }
                            z3 = true;
                        } else if (t41.l()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                } else if ("positivo".equalsIgnoreCase(str9)) {
                    str = Build.MODEL;
                    if ("twist 2 pro".equalsIgnoreCase(str)) {
                        z3 = true;
                    } else {
                        str = Build.MODEL;
                        if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                            if ("samsung".equalsIgnoreCase(str9)) {
                                str2 = Build.DEVICE;
                                if ("gta8".equalsIgnoreCase(str2)) {
                                }
                                z3 = true;
                            } else if (t41.l()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else if ("samsung".equalsIgnoreCase(str9)) {
                            str2 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str2)) {
                            }
                            z3 = true;
                        } else if (t41.l()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                } else {
                    str = Build.MODEL;
                    if (!"pixel 4 xl".equalsIgnoreCase(str)) {
                        if ("samsung".equalsIgnoreCase(str9)) {
                            str2 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str2)) {
                            }
                            z3 = true;
                        } else if (t41.l()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else if ("samsung".equalsIgnoreCase(str9)) {
                        str2 = Build.DEVICE;
                        if ("gta8".equalsIgnoreCase(str2)) {
                        }
                        z3 = true;
                    } else if (t41.l()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (uurVar.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z3)) {
                    arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
                }
                if (uurVar.a(TemporalNoiseQuirk.class, "Pixel 8".equalsIgnoreCase(str) && ((Integer) g24Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new TemporalNoiseQuirk());
                }
                if (uurVar.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.b())) {
                    arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
                }
                if (uurVar.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, "motorola".equalsIgnoreCase(str9) && "moto e20".equalsIgnoreCase(str) && g24Var.c.equals("1"))) {
                    arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
                }
                if (uurVar.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, "samsung".equalsIgnoreCase(str9) && Build.DEVICE.equalsIgnoreCase("m55xq"))) {
                    arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
                }
                jkh jkhVar = new jkh(arrayList, (byte) 2);
                chj.D("CameraQuirks", "camera2 CameraQuirks = " + jkh.f(jkhVar));
                return jkhVar;
            } catch (InterruptedException e2) {
                e = e2;
                throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
            }
        } catch (InterruptedException | ExecutionException e3) {
            e = e3;
        }
    }

    public static q7 v() {
        q7 q7Var = q7.d;
        if (q7Var != null) {
            return q7Var;
        }
        q7 q7Var2 = new q7((byte) 0);
        q7.d = q7Var2;
        return q7Var2;
    }

    public static String w(String str) {
        String strReplace = str.toLowerCase(Locale.ROOT).replace("-", ".");
        String str2 = (String) ((Properties) System.getProperties().clone()).entrySet().stream().filter(new ft5(strReplace, (byte) 0)).map(new wc2((byte) 5)).findFirst().orElse(null);
        return str2 != null ? str2 : (String) System.getenv().entrySet().stream().filter(new ft5(strReplace, (byte) 1)).map(new wc2((byte) 6)).findFirst().orElse("false");
    }

    public static Object x(Object obj, String str) {
        try {
            return Class.forName(str).getDeclaredMethod("getNoop", null).invoke(null, null);
        } catch (Exception unused) {
            return obj;
        }
    }

    public static final boolean y(IOException iOException) {
        iOException.getClass();
        return (iOException instanceof UnknownHostException) || (iOException instanceof NoRouteToHostException) || (iOException instanceof EOFException) || (iOException instanceof ConnectException) || (iOException instanceof SocketException) || (iOException instanceof SocketTimeoutException);
    }

    public static boolean z(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }
}
