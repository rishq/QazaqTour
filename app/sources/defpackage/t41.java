package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.media.AudioDescriptor;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.LongSparseArray;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.View;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t41 {
    public static RenderEffect a(int i, float f, float f2) {
        return (f == 0.0f && f2 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f, f2, hzg.X(i));
    }

    public static void b(Context context, o0n o0nVar) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            m0n m0nVar = new m0n(o0nVar, (byte) 0);
            telephonyManager.registerTelephonyCallback((Executor) o0nVar.c, m0nVar);
            telephonyManager.unregisterTelephonyCallback(m0nVar);
        } catch (RuntimeException unused) {
            o0nVar.g(5);
        }
    }

    public static void c(x41 x41Var, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        eiv eivVar;
        civ civVar;
        Function1 function1;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (eivVar = (eiv) x41Var.d().b((int) jKeyAt)) != null && (civVar = eivVar.a) != null) {
                Object objG = civVar.d.b.g(vhv.l);
                if (objG == null) {
                    objG = null;
                }
                j7 j7Var = (j7) objG;
                if (j7Var != null && (function1 = (Function1) j7Var.b) != null) {
                }
            }
        }
    }

    public static void d(Canvas canvas, int[] iArr, int i, float[] fArr, int i2, int i3, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i, fArr, i2, i3, font, paint);
    }

    public static void e(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    public static void f(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }

    public static sfg g(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            ofg ofgVar = sfg.c;
            return cqs.f;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new wc2((byte) 0)).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorE = r82.e(it.next());
            if (audioDescriptorE.getStandard() == 1) {
                byte[] descriptor = audioDescriptorE.getDescriptor();
                if (descriptor.length != 3) {
                    sm30.I("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b = descriptor[0];
                    int i = (b & 7) + 1;
                    if (((b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(va20.s(i)));
                    }
                }
            }
        }
        return sfg.u(treeSet);
    }

    public static Path h(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static Shader.TileMode i() {
        return Shader.TileMode.DECAL;
    }

    public static nwt j(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        k530.l(fbu.f(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new nwt(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static boolean k(Location location) {
        return location.isMock();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final boolean l() {
        String lowerCase;
        if (Build.VERSION.SDK_INT >= 31 && "Spreadtrum".equalsIgnoreCase(Build.SOC_MANUFACTURER)) {
            return true;
        }
        String str = Build.HARDWARE;
        str.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase2 = str.toLowerCase(locale);
        lowerCase2.getClass();
        if (c.t(lowerCase2, "ums", false)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        if (str2.equalsIgnoreCase("Itel")) {
            lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            if (c.t(lowerCase, "sp", false)) {
                return true;
            }
        } else {
            String str3 = Build.BRAND;
            str3.getClass();
            if (str3.equalsIgnoreCase("Itel")) {
                lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                if (c.t(lowerCase, "sp", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Typeface m(Configuration configuration, Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT < 31 || (i = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i == 0) {
            return null;
        }
        return Typeface.create(typeface, o41.j(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }

    public static void n(x41 x41Var, long[] jArr, Consumer consumer) {
        civ civVar;
        for (long j : jArr) {
            eiv eivVar = (eiv) x41Var.d().b((int) j);
            if (eivVar != null && (civVar = eivVar.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(x41Var.b.getAutofillId(), civVar.f);
                Object objG = civVar.d.b.g(hiv.C);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new vf1(ioi.b(62, "\n", list, null))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static void o(LocationManager locationManager, String str, LocationRequest locationRequest, c71 c71Var, LocationListener locationListener) {
        locationManager.requestLocationUpdates(str, locationRequest, c71Var, locationListener);
    }

    public static void p(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void q(Notification.Builder builder, int i) {
        builder.setForegroundServiceBehavior(i);
    }

    public static void r(sb60 sb60Var, tiq tiqVar) {
        LogSessionId logSessionIdA = tiqVar.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        ((MediaFormat) sb60Var.d).setString("log-session-id", logSessionIdA.getStringId());
    }

    public static void s(RenderNode renderNode, df1 df1Var) {
        renderNode.setRenderEffect(df1Var != null ? df1Var.h0() : null);
    }

    public static void t(View view, df1 df1Var) {
        view.setRenderEffect(df1Var != null ? df1Var.h0() : null);
    }

    public static final String u(frd frdVar, Context context) {
        List list = frdVar.a;
        n39 n39VarG = cn3.g(context);
        int i = (Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        if (i == 0) {
            return ioi.b(31, null, list, new v3q(n39VarG));
        }
        if (list.size() > 0) {
            list.get(0).getClass();
            rbc.f();
            return null;
        }
        return (!list.isEmpty() ? "," : "") + "'wght' " + ixr.c(i + 400.0f, 1.0f, 1000.0f);
    }

    public static LocationRequest v(yaj yajVar) {
        LocationRequest.Builder quality = new LocationRequest.Builder(yajVar.b).setQuality(yajVar.a);
        long j = yajVar.c;
        if (j == -1) {
            j = yajVar.b;
        }
        return quality.setMinUpdateIntervalMillis(j).setDurationMillis(Long.MAX_VALUE).setMaxUpdates(Integer.MAX_VALUE).setMinUpdateDistanceMeters(yajVar.d).setMaxUpdateDelayMillis(0L).build();
    }
}
