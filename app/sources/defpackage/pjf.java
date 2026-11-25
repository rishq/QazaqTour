package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Base64;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class pjf {
    public static final String[] a = {"MIIEQzCCAyugAwIBAgIJAMLgh0ZkSjCNMA0GCSqGSIb3DQEBBAUAMHQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRQwEgYDVQQKEwtHb29nbGUgSW5jLjEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDAeFw0wODA4MjEyMzEzMzRaFw0zNjAxMDcyMzEzMzRaMHQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRQwEgYDVQQKEwtHb29nbGUgSW5jLjEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBAKtWLgDYO6IIrgqWbxJOKdoR8qtW0I9Y4sypEwPpt1TTcvZApxsdyxMJZ2JORland2qSGT2y5b+3JKkedxiLDmpHpDsz2WCbdxgxRczfey5YZnTJ4VZbH0xqWVW/8lGmPav5xVwnIiJS6HXk+BVKZF+JcWjAsb/GEuq/eFdpuzSqeYTcfi6idkyugwfYwXFU1+5fZKUaRKYCwkkFQVfcAs1fXA5V+++FGfvjJ/CxURaSxaBvGdGDhfXE28LWuT9ozCl5xw4Yq5OGazvV24mZVSoOO0yZ31j7kYvtwYK6NeADwbSxDdJEqO4k//0zOHKrUiGYXtqw/A0LFFtqoZKFjnkCAQOjgdkwgdYwHQYDVR0OBBYEFMd9jMIhF1Ylmn/Tgt9r45jk14alMIGmBgNVHSMEgZ4wgZuAFMd9jMIhF1Ylmn/Tgt9r45jk14aloXikdjB0MQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEUMBIGA1UEChMLR29vZ2xlIEluYy4xEDAOBgNVBAsTB0FuZHJvaWQxEDAOBgNVBAMTB0FuZHJvaWSCCQDC4IdGZEowjTAMBgNVHRMEBTADAQH/MA0GCSqGSIb3DQEBBAUAA4IBAQBt0lLO74UwLDYKqs6Tm8/yzKkEu116FmH4rkaymUIE0P9KaMftGlMexFlaYjzmB2OxZyl6euNXEsQH8gjwyxCUKRJNexBiGcCEyj6z+a1fuHHvkiaai+KL8W1EyNmgjmyy8AW7P+LLlkR+ho5zEHatRbM/YAnqGcFh5iZBqpknHf1SKMXFh4dd239FJ1jWYfbMDMy3NS5CTMQ2XFI1MvcyUTdZPErjQfTbQe3aDQsQcafEQPD+nqActifKZ0Np0IS9L9kR/wbNvyz6ENwPiTrjV2KRkEjH78ZMcUQXg0L3BYHJ3lc69Vs5Ddf9uUGGMYldX3WfMBEmh/9iFBDAaTCK", "MIIEqDCCA5CgAwIBAgIJANWFuGx90071MA0GCSqGSIb3DQEBBAUAMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTAeFw0wODA0MTUyMzM2NTZaFw0zNTA5MDEyMzM2NTZaMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBANbOLggKv+IxTdGNs8/TGFy0PTP6DHThvbbR24kT9ixcOd9W+EaBPWW+wPPKQmsHxajtWjmQwWfna8mZuSeJS48LIgAZlKkpFeVyxW0qMBujb8X8ETrWy550NaFtI6t9+u7hZeTfHwqNvacKhp1RbE6dBRGWynwMVX8XW8N1+UjFaq6GCJukT4qmpN2afb8sCjUigq0GuMwYXrFVee74bQgLHWGJwPmvmLHC69EH6kWr22ijx4OKXlSIx2xT1AsSHee70w5iDBiK4aph27yH3TxkXy9V89TDdexAcKk/cVHYNnDBapcavl7y0RiQ4biu8ymM8Ga/nmzhRKya6G0cGw8CAQOjgfwwgfkwHQYDVR0OBBYEFI0cxb6VTEM8YYY6FbBMvAPyT+CyMIHJBgNVHSMEgcEwgb6AFI0cxb6VTEM8YYY6FbBMvAPyT+CyoYGapIGXMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbYIJANWFuGx90071MAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEEBQADggEBABnTDPEF+3iSP0wNfdIjIz1AlnrPzgAIHVvXxunW7SBrDhEglQZBbKJEk5kT0mtKoOD1JMrSu1xuTKEBahWRbqHsXclaXjoBADb0kkjVEJu/Lh5hgYZnOjvlba8Ld7HCKePCVePoTJBdI4fvugnL8TsgK05aIskyY0hKI9L8KfqfGTl1lzOv2KoWD0KWwtAWPoGChZxmQ+nBli+gwYMzM1vAkP+aayLe0a1EQimlOalO762r0GXO0ks+UeXde2Z4e+8S/pf7pITEI/tP+MxJTALw9QUWEv9lKTk+jkbqxbsh8nfBUapfKqYn0eidpwq2AzVp3juYl7//fKnaPhJD9gs="};
    public static final ha3 b = new ha3(-1.0f, -1.0f);
    public static final ha3 c = new ha3(1.0f, -1.0f);
    public static final ha3 d = new ha3(-1.0f, 0.0f);
    public static final ha3 e = new ha3(1.0f, 0.0f);
    public static final gh5 f = new gh5(false, 1824435460, new rh5(10));
    public static final gh5 g = new gh5(false, 2144274499, new yh5(11));
    public static final gh5 h = new gh5(false, -649558889, new zh5(HttpConstants.CR));
    public static final gh5 i = new gh5(false, 1074797518, new zh5(14));
    public static final gh5 j = new gh5(false, -1131308890, new gi5(20));
    public static final gh5 k = new gh5(false, 1297249121, new qi5((byte) 12));
    public static final StackTraceElement[] l = new StackTraceElement[0];
    public static final String[] m = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] n = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] o = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static final lq50 p = new lq50(6);

    public static int A(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static final void B(String str) {
        File fileE = E();
        if (fileE == null || str == null) {
            return;
        }
        new File(fileE, str).delete();
    }

    public static final boolean C(int i2, int i3) {
        return i2 == i3;
    }

    public static final float D(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static final File E() {
        File file = new File(y8c.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final String F(Style style) {
        Object next;
        Object next2;
        Object next3;
        Iterator<T> it = style.getStyleLayers().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((StyleObjectInfo) next).getId(), "osm-alltrails-lines-private"));
        StyleObjectInfo styleObjectInfo = (StyleObjectInfo) next;
        if (styleObjectInfo == null) {
            Iterator<T> it2 = style.getStyleLayers().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.f(((StyleObjectInfo) next2).getId(), "osm-alltrails-lines-PRIVATE"));
            styleObjectInfo = (StyleObjectInfo) next2;
            if (styleObjectInfo == null) {
                Iterator<T> it3 = style.getStyleLayers().iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (!Intrinsics.f(((StyleObjectInfo) next3).getId(), "at_polyline_anchor"));
                styleObjectInfo = (StyleObjectInfo) next3;
            }
        }
        if (styleObjectInfo != null) {
            return styleObjectInfo.getId();
        }
        return null;
    }

    public static o7l G(qw2 qw2Var, rk5 rk5Var) {
        qw2Var.getClass();
        o7l o7lVarI = hzg.i(phw.n(l7l.b, qw2Var.m634getImageSizeD9Ej5fM()), pwt.a);
        mx8 mx8Var = zfx.a;
        return yg8.n(o7lVarI, ry8.d.d(rk5Var), bb20.k);
    }

    public static SpannableStringBuilder H(Context context, Resources resources, List list) {
        context.getClass();
        resources.getClass();
        list.getClass();
        return u(context, resources, list, new wn3(R.string.removed_from_single, R.string.removed_from_multiple));
    }

    public static SpannableStringBuilder I(Context context, Resources resources, List list) {
        context.getClass();
        resources.getClass();
        list.getClass();
        return u(context, resources, list, new wn3(R.string.saved_to_single, R.string.saved_to_multiple));
    }

    public static final boolean J(long j2) {
        return (j2 & 2) != 0;
    }

    public static final boolean K(long j2) {
        return (j2 & 1) != 0;
    }

    public static final boolean L(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                className.getClass();
                if (c.t(className, "com.facebook", false)) {
                    String className2 = stackTraceElement.getClassName();
                    className2.getClass();
                    if (!c.t(className2, "com.facebook.appevents.codeless", false)) {
                        String className3 = stackTraceElement.getClassName();
                        className3.getClass();
                        if (!c.t(className3, "com.facebook.appevents.suggestedevents", false)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    methodName.getClass();
                    if (c.t(methodName, "onClick", false)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        methodName2.getClass();
                        if (c.t(methodName2, "onItemClick", false)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            methodName3.getClass();
                            if (!c.t(methodName3, "onTouch", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static ul6 M(n5g n5gVar, String str) {
        long j2;
        String str2;
        n5gVar.getClass();
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        char c2 = ';';
        int iH = ua20.h(str, ';', 0, 0, 6);
        char c3 = '=';
        int iH2 = ua20.h(str, '=', 0, iH, 2);
        String str3 = null;
        if (iH2 != iH) {
            String strZ = ua20.z(0, iH2, str);
            if (strZ.length() != 0 && ua20.m(strZ) == -1) {
                String strZ2 = ua20.z(iH2 + 1, iH, str);
                if (ua20.m(strZ2) == -1) {
                    int i2 = iH + 1;
                    int length = str.length();
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = true;
                    long jO = 253402300799999L;
                    long j3 = -1;
                    String strSubstring = null;
                    while (true) {
                        if (i2 >= length) {
                            if (j3 == Long.MIN_VALUE) {
                                j2 = Long.MIN_VALUE;
                            } else if (j3 != -1) {
                                long j4 = jCurrentTimeMillis + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
                                j2 = (j4 < jCurrentTimeMillis || j4 > 253402300799999L) ? 253402300799999L : j4;
                            } else {
                                j2 = jO;
                            }
                            String str4 = n5gVar.d;
                            if (str3 != null) {
                                if (Intrinsics.f(str4, str3) || (c.m(str4, str3, false) && str4.charAt((str4.length() - str3.length()) - 1) == '.' && !ua20.g.f(str4))) {
                                    str2 = str3;
                                }
                                return null;
                            }
                            str2 = str4;
                            if (str4.length() == str2.length() || PublicSuffixDatabase.g.a(str2) != null) {
                                if (strSubstring == null || !c.t(strSubstring, "/", false)) {
                                    String strB = n5gVar.b();
                                    int iU = StringsKt.U(strB, '/', 0, 6);
                                    strSubstring = iU != 0 ? strB.substring(0, iU) : "/";
                                }
                                return new ul6(strZ, strZ2, j2, str2, strSubstring, z3, z, z2, z4);
                            }
                            return null;
                        }
                        int iF = ua20.f(str, i2, length, c2);
                        int iF2 = ua20.f(str, i2, iF, c3);
                        String strZ3 = ua20.z(i2, iF2, str);
                        String strZ4 = iF2 < iF ? ua20.z(iF2 + 1, iF, str) : "";
                        if (strZ3.equalsIgnoreCase("expires")) {
                            try {
                                jO = O(strZ4.length(), strZ4);
                                z2 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                        } else if (strZ3.equalsIgnoreCase("max-age")) {
                            try {
                                j3 = Long.parseLong(strZ4);
                                if (j3 <= 0) {
                                    j3 = Long.MIN_VALUE;
                                }
                            } catch (NumberFormatException e2) {
                                if (!new Regex("-?\\d+").f(strZ4)) {
                                    throw e2;
                                }
                                j3 = c.t(strZ4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            z2 = true;
                        } else if (strZ3.equalsIgnoreCase("domain")) {
                            if (c.m(strZ4, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strI0 = uq50.i0(StringsKt.Y(".", strZ4));
                            if (strI0 == null) {
                                throw new IllegalArgumentException();
                            }
                            str3 = strI0;
                            z4 = false;
                        } else if (strZ3.equalsIgnoreCase("path")) {
                            strSubstring = strZ4;
                        } else if (strZ3.equalsIgnoreCase("secure")) {
                            z3 = true;
                        } else if (strZ3.equalsIgnoreCase("httponly")) {
                            z = true;
                        }
                        i2 = iF + 1;
                        c2 = ';';
                        c3 = '=';
                    }
                }
            }
        }
        return null;
    }

    public static List N(n5g n5gVar, vkf vkfVar) {
        n5gVar.getClass();
        vkfVar.getClass();
        List listQ = vkfVar.q(HttpHeaders.Names.SET_COOKIE);
        int size = listQ.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            ul6 ul6VarM = M(n5gVar, (String) listQ.get(i2));
            if (ul6VarM != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ul6VarM);
            }
        }
        if (arrayList == null) {
            return y9a.b;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    public static long O(int i2, String str) {
        int iA = A(str, 0, i2, false);
        Matcher matcher = ul6.m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iR = -1;
        int i6 = -1;
        int i7 = -1;
        while (iA < i2) {
            int iA2 = A(str, iA + 1, i2, true);
            matcher.region(iA, iA2);
            if (i4 == -1 && matcher.usePattern(ul6.m).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i4 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i6 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i7 = Integer.parseInt(strGroup3);
            } else if (i5 == -1 && matcher.usePattern(ul6.l).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i5 = Integer.parseInt(strGroup4);
            } else if (iR == -1) {
                Pattern pattern = ul6.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iR = StringsKt.R(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i3 != -1 && matcher.usePattern(ul6.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i3 = Integer.parseInt(strGroup6);
                }
            } else if (i3 != -1) {
            }
            iA = A(str, iA2 + 1, i2, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            k530.l("Failed requirement.");
            return 0L;
        }
        if (iR == -1) {
            k530.l("Failed requirement.");
            return 0L;
        }
        if (1 > i5 || i5 >= 32) {
            k530.l("Failed requirement.");
            return 0L;
        }
        if (i4 < 0 || i4 >= 24) {
            k530.l("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            k530.l("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            k530.l("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(ua20.f);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iR - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static byte[] P(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                k530.f(fbu.f(i2, "Not enough bytes to read: "));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] Q(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static final JSONObject R(String str) {
        File fileE = E();
        if (fileE != null && str != null) {
            try {
                return new JSONObject(bb20.u0(new FileInputStream(new File(fileE, str))));
            } catch (Exception unused) {
                B(str);
            }
        }
        return null;
    }

    public static long S(InputStream inputStream, int i2) throws IOException {
        byte[] bArrP = P(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrP[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static final String T(ji8 ji8Var, String str) {
        ji8Var.getClass();
        String strB = ji8Var.b(str);
        if (strB != null) {
            return strB;
        }
        k530.l("Required string not found for ".concat(str));
        return null;
    }

    public static final void U(String str, JSONArray jSONArray, b4f b4fVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject jSONObjectN = bb20.N();
            if (jSONObjectN != null) {
                Iterator<String> itKeys = jSONObjectN.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectN.get(next));
                }
            }
            String str2 = e4f.j;
            jq6.O(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{y8c.b()}, 1)), jSONObject, b4fVar).d();
        } catch (JSONException unused) {
        }
    }

    public static final ue0 V(gr10 gr10Var) {
        switch (gr10Var == null ? -1 : q55.b[gr10Var.ordinal()]) {
            case 1:
                return ue0.AcceptRequest;
            case 2:
                return ue0.Block;
            case 3:
                return ue0.DenyRequest;
            case 4:
                return ue0.Dismiss;
            case 5:
                return ue0.RetractRequest;
            case 6:
                return ue0.RequestFollow;
            case 7:
                return ue0.FollowBack;
            case 8:
                return ue0.Unfollow;
            case 9:
                return ue0.Unblock;
            case 10:
                return ue0.RemoveFollower;
            default:
                return ue0.Unknown;
        }
    }

    public static String W(long j2) {
        return d6e.j(j2, "Id(value=", ")");
    }

    public static final void X(String str, String str2) {
        File fileE = E();
        if (fileE == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileE, str));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static void Y(OutputStream outputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static void Z(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        Y(byteArrayOutputStream, i2, 2);
    }

    public static final void a(al alVar, jm jmVar, i75 i75Var, c55 c55Var, q5z q5zVar, rk5 rk5Var, int i2) {
        int i3;
        byte b2;
        i75Var.getClass();
        c55Var.getClass();
        q5zVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1192629119);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(alVar == null ? -1 : alVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(jmVar) : wceVar.j(jmVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar.h(i75Var) : wceVar.j(i75Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar.h(c55Var) : wceVar.j(c55Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? wceVar.h(q5zVar) : wceVar.j(q5zVar) ? 16384 : 8192;
        }
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32 || ((i3 & 64) != 0 && wceVar.j(jmVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new w1(jmVar, (byte) 5);
                wceVar.R0(objO0);
            }
            isg.f(jmVar, (Function1) objO0, wceVar);
            int i5 = i3 & 7168;
            boolean z2 = (i4 == 32 || ((i3 & 64) != 0 && wceVar.j(jmVar))) | (i5 == 2048 || ((i3 & 4096) != 0 && wceVar.j(c55Var)));
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (z2 || objO1 == pk5Var) {
                objO1 = new e0((Object) c55Var, (Object) jmVar, continuation, (byte) 8);
                wceVar.R0(objO1);
            }
            int i6 = i3 >> 9;
            isg.m(c55Var, jmVar, (Function2) objO1, wceVar);
            int i7 = i3 & 896;
            boolean zJ = (i7 == 256 || ((i3 & 512) != 0 && wceVar.j(i75Var))) | wceVar.j(l8iVar);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new e0((Object) l8iVar, (Object) i75Var, continuation, (byte) 9);
                wceVar.R0(objO2);
            }
            isg.m(l8iVar, i75Var, (Function2) objO2, wceVar);
            boolean z3 = (i7 == 256 || ((i3 & 512) != 0 && wceVar.j(i75Var))) | ((57344 & i3) == 16384 || ((i3 & 32768) != 0 && wceVar.j(q5zVar)));
            Object objO3 = wceVar.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = new o1(i75Var, q5zVar, (byte) 2);
                wceVar.R0(objO3);
            }
            int i8 = q5z.q;
            int i9 = ((i3 >> 6) & 14) | 72 | (i6 & SyslogConstants.LOG_ALERT);
            int i10 = i3;
            d0f.j(i75Var, q5zVar, null, (Function1) objO3, wceVar, i9);
            boolean z4 = (i7 == 256 || ((i10 & 512) != 0 && wceVar.j(i75Var))) | ((i10 & 14) == 4);
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                b2 = 1;
                objO4 = new fl(i75Var, alVar, continuation, b2);
                wceVar.R0(objO4);
            } else {
                b2 = 1;
            }
            isg.k(wceVar, alVar, (Function2) objO4);
            byte b4 = (i5 == 2048 || ((i10 & 4096) != 0 && wceVar.j(c55Var))) ? b2 : (byte) 0;
            if (i7 == 256 || ((i10 & 512) != 0 && wceVar.j(i75Var))) {
                b3 = b2;
            }
            int i11 = b4 | b3;
            Object objO5 = wceVar.o0();
            if (i11 != 0 || objO5 == pk5Var) {
                objO5 = new e0((Object) c55Var, (Object) i75Var, continuation, (byte) 10);
                wceVar.R0(objO5);
            }
            isg.k(wceVar, c55Var, (Function2) objO5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) alVar, (Object) jmVar, (Object) i75Var, (Object) c55Var, (Object) q5zVar, i2, (byte) 1);
        }
    }

    public static g260 a0(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (kj50.e(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strA = kj50.a(xmlPullParser, strConcat2);
                String strA2 = kj50.a(xmlPullParser, strConcat3);
                String strA3 = kj50.a(xmlPullParser, strConcat4);
                String strA4 = kj50.a(xmlPullParser, strConcat5);
                if (strA == null || strA2 == null) {
                    return g260.f;
                }
                yt30 yt30Var = new yt30(strA, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L);
                int length = objArrCopyOf.length;
                int i3 = i2 + 1;
                int iD = i160.d(length, i3);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i2] = yt30Var;
                i2 = i3;
            }
        } while (!kj50.c(xmlPullParser, str.concat(":Directory")));
        return o160.s(i2, objArrCopyOf);
    }

    public static final void b(final p90 p90Var, final boolean z, final Function1 function1, final Function0 function0, final Function0 function2, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        p90 p90Var2;
        Function1 function3;
        Function0 function4;
        wce wceVar;
        f6s f6sVarE;
        Function2 function5;
        List listF0;
        boolean z2;
        p90Var.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(582433178);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(p90Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            tfg tfgVar = p90Var.g;
            r2m r2mVar = p90Var.f;
            if (!tfgVar.b.isEmpty()) {
                function3 = function1;
                function4 = function0;
                p90Var2 = p90Var;
                Object objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                boolean z3 = r2mVar instanceof o2m;
                if (z3) {
                    listF0 = CollectionsKt.F0(((o2m) r2mVar).a, tfgVar);
                } else {
                    listF0 = ((Boolean) uhlVar.getValue()).booleanValue() ? tfgVar : CollectionsKt.F0(3, tfgVar);
                }
                j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                x05 x05VarA = v05.a(j42Var, jy9.o, wceVar2, 0);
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
                h7z.f(wceVar2, x05VarA, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                if (z) {
                    wceVar2.F0(872005368);
                    ta20.q(wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(872041886);
                    wceVar2.w(false);
                }
                wceVar2.F0(720868727);
                Iterator it = listF0.iterator();
                int i4 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    l7l l7lVar = l7l.b;
                    if (!zHasNext) {
                        int i5 = i3;
                        wceVar2.w(false);
                        if (tfgVar.b.size() > 3 || z3) {
                            wceVar2.F0(873106581);
                            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                            i1r i1rVarA = r2mVar != null ? r2mVar.a() : null;
                            boolean z4 = ((i5 & 14) == 4) | ((i5 & 57344) == 16384);
                            Object objO1 = wceVar2.o0();
                            if (z4 || objO1 == pk5Var) {
                                objO1 = new ga(p90Var2, function2, uhlVar, (byte) 1);
                                wceVar2.R0(objO1);
                            }
                            wceVar = wceVar2;
                            r(zBooleanValue, i1rVarA, (Function0) objO1, phw.e(ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13), 1.0f), wceVar, 0);
                            wceVar.w(false);
                        } else {
                            wceVar2.F0(873607262);
                            wceVar2.w(false);
                            wceVar = wceVar2;
                        }
                        wceVar.w(true);
                        break;
                    }
                    Object next = it.next();
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw null;
                    }
                    k90 k90Var = (k90) next;
                    if (k90Var != null) {
                        if (k90Var instanceof i90) {
                            wceVar2.F0(787543455);
                            if (p90Var2.e) {
                                wceVar2.F0(-1355933388);
                                g((i90) k90Var, function4, wceVar2, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                                z2 = false;
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(-1355849998);
                                doj.b((i90) k90Var, function4, wceVar2, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                                z2 = false;
                                wceVar2.w(false);
                            }
                            wceVar2.w(z2);
                        } else if (k90Var instanceof j90) {
                            wceVar2.F0(787551983);
                            j90 j90Var = (j90) k90Var;
                            boolean z5 = ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
                            Object objO2 = wceVar2.o0();
                            if (z5 || objO2 == pk5Var) {
                                objO2 = new s80(function4, function3);
                                wceVar2.R0(objO2);
                            }
                            q(j90Var, (Function1) objO2, wceVar2, 0);
                            wceVar2.w(false);
                        }
                        if (i4 < iz4.i(listF0)) {
                            wceVar2.F0(-1355451524);
                            o7l o7lVarE2 = phw.e(phw.g(l7lVar, 1.0f), 1.0f);
                            mx8 mx8Var = zfx.a;
                            rj3.a(yg8.n(o7lVarE2, hz8.d.d(wceVar2), bb20.k), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(-1355199742);
                            wceVar2.w(false);
                        }
                        i4 = i6;
                        it = it;
                        i3 = i3;
                    }
                    throw yjx.p(wceVar2, 787540899, false);
                }
            }
            f6sVarE = wceVar2.E();
            if (f6sVarE == null) {
                return;
            }
            final byte b2 = 0;
            function5 = new Function2() { // from class: q80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b2) {
                        case 0:
                            ((Integer) obj2).getClass();
                            pjf.b(p90Var, z, function1, function0, function2, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            pjf.b(p90Var, z, function1, function0, function2, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function5;
        }
        p90Var2 = p90Var;
        function3 = function1;
        function4 = function0;
        wceVar = wceVar2;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final p90 p90Var3 = p90Var2;
            final Function1 function6 = function3;
            final Function0 function7 = function4;
            function5 = new Function2() { // from class: q80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            pjf.b(p90Var3, z, function6, function7, function2, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            pjf.b(p90Var3, z, function6, function7, function2, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function5;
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
    public static final void c(k5x k5xVar, yiy yiyVar, yiy yiyVar2, xfx xfxVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        String strA;
        vlf vlfVar = vlf.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-831561970);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? wceVar2.h(k5xVar) : wceVar2.j(k5xVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(yiyVar) : wceVar2.j(yiyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(yiyVar2) : wceVar2.j(yiyVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(xfxVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            String strA2 = k5xVar.a(wceVar2);
            if (k5xVar instanceof g5x) {
                wceVar2.F0(-267120634);
                g5x g5xVar = (g5x) k5xVar;
                List listB0 = CollectionsKt.B0(iz4.j(g5xVar.a, g5xVar.b), new ms7((byte) 21));
                cps cpsVar = Regex.c;
                Object objO0 = wceVar2.o0();
                if (objO0 == qk5.a) {
                    rud rudVar = new rud(1, cpsVar, cps.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 0);
                    wceVar2.R0(rudVar);
                    objO0 = rudVar;
                }
                strA = CollectionsKt.b0(listB0, "|", null, null, (Function1) ((dfh) objO0), 30);
                wceVar2.w(false);
            } else if (k5xVar instanceof e5x) {
                wceVar2.F0(-267117697);
                wceVar2.w(false);
                cps cpsVar2 = Regex.c;
                String str = ((e5x) k5xVar).a;
                cpsVar2.getClass();
                strA = cps.a(str);
            } else {
                if (!(k5xVar instanceof j5x)) {
                    throw yjx.p(wceVar2, -267127306, false);
                }
                wceVar2.F0(-267115873);
                wceVar2.w(false);
                cps cpsVar3 = Regex.c;
                String str2 = ((j5x) k5xVar).a;
                cpsVar3.getClass();
                strA = cps.a(str2);
            }
            int i4 = i3 >> 3;
            nvw nvwVarT = vlf.T(yiyVar, wceVar2);
            StringBuilder sb = new StringBuilder(16);
            new ArrayList();
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            sb.append(strA2);
            bie bieVar = new bie(Regex.c(new Regex(d6e.B("(", strA, ")")), strA2));
            while (bieVar.hasNext()) {
                MatchResult matchResult = (MatchResult) bieVar.next();
                arrayList.add(new sf1(nvwVarT, matchResult.c().b, matchResult.c().c + 1, 8));
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                arrayList2.add(((sf1) arrayList.get(i5)).a(sb.length()));
            }
            vlfVar.t(new toy(new vf1(string, arrayList2)), yiyVar2, o7lVar, false, null, null, null, xfxVar, null, null, 0, 0, null, 0, wceVar2, (i4 & SyslogConstants.LOG_ALERT) | ((i3 >> 6) & 896) | ((i3 << 15) & 234881024), 0, 32504);
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) k5xVar, (Object) yiyVar, (Object) yiyVar2, (Object) xfxVar, (Object) o7lVar, i2, (byte) 12);
        }
    }

    public static final void d(ljl ljlVar, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-543918424);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ljlVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            yil yilVar = ljlVar.b().c;
            if (yilVar == null) {
                wceVar.F0(1038076505);
                wceVar.w(false);
            } else {
                wceVar.F0(1038076506);
                bpy bpyVar = yilVar.a;
                bpy bpyVar2 = yilVar.b;
                boolean zJ = ((i3 & 14) == 4) | wceVar.j(context) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                Object objO0 = wceVar.o0();
                byte b2 = 3;
                if (zJ || objO0 == qk5.a) {
                    objO0 = new ga(ljlVar, context, function1, b2);
                    wceVar.R0(objO0);
                }
                p(bpyVar, bpyVar2, (Function0) objO0, function0, wceVar, (i3 << 3) & 7168);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) ljlVar, (Object) function1, (Object) function0, i2, (byte) 7);
        }
    }

    public static final void e(ArrayList arrayList, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1059065152);
        int i3 = i2 | (wceVar.h(arrayList) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | 3072;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new gf4(arrayList, b2);
                wceVar.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.b(0);
                wceVar.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            zfx.b.getClass();
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            int iM = yp8VarB.m();
            o7l o7lVarW = phw.w(l7lVar, 3);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new g32(hqwVar, (byte) 4);
                wceVar.R0(objO2);
            }
            ln1.c(yp8VarB, cn3.n0(o7lVarW, (Function1) objO2), csoVarM, null, iM, f2, null, null, false, null, null, null, null, szr.K(1504973027, wceVar, new fv1((byte) 4, (Object) arrayList, (Object) function2, (Object) hqwVar, function1)), wceVar, 48, 24576, 16328);
            ofj.v.k(yp8VarB, phw.w(l7lVar, 3), yp8VarB.m(), null, null, 0.0f, 0.0f, wceVar, 48, SyslogConstants.LOG_CLOCK);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) arrayList, (Object) function1, (Object) function2, (Object) o7lVar2, i2, (byte) 12);
        }
    }

    public static final void f(cpy cpyVar, cpy cpyVar2, rk5 rk5Var, int i2) {
        cpy cpyVar3;
        cpy cpyVar4;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-839923484);
        int i3 = i2 | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.o;
            String strD0 = uq50.d0(wceVar, R.string.navigator_stat_label_distance);
            m8g m8gVar = m8g.ExtraSmall;
            mx8 mx8Var2 = zfx.a;
            o29 o29Var = o29.d;
            float f2 = y29.A;
            ofjVar.o(dx8Var, strD0, ut3.J0(l7lVar, 0.0f, 0.0f, f2, 0.0f, 11), m8gVar, o29Var, wceVar, 3072, 0);
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            tbi tbiVar = p80.a;
            Boolean bool = Boolean.TRUE;
            tbi tbiVar2 = tbi.d;
            vlfVar.I(cpyVar, null, null, o29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar, (i3 & 14) | 100687872, 0, 230);
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            ofjVar.o(ax8.h, uq50.d0(wceVar, R.string.navigator_stat_label_elevation_gain), ut3.J0(l7lVar, 0.0f, 0.0f, f2, 0.0f, 11), m8gVar, o29Var, wceVar, 3072, 0);
            cpyVar3 = cpyVar;
            cpyVar4 = cpyVar2;
            vlfVar.I(cpyVar4, null, null, o29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar, ((i3 >> 3) & 14) | 100687872, 0, 230);
            b2 = 1;
            wceVar.w(true);
        } else {
            cpyVar3 = cpyVar;
            cpyVar4 = cpyVar2;
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dj(cpyVar3, cpyVar4, i2, b2);
        }
    }

    public static final void g(final i90 i90Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1146048872);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(i90Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            apy apyVar = new apy(i90Var.e.b(wceVar) + ": " + uq50.d0(wceVar, i90Var.d.getLabel()));
            o90 o90Var = i90Var.b;
            Unit unit = Unit.a;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new v80(function0, b2);
                wceVar.R0(objO0);
            }
            n(apyVar, o90Var, owx.a(l7l.b, unit, (PointerInputEventHandler) objO0), szr.K(-1737420485, wceVar, new Function2() { // from class: t80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b2;
                    i90 i90Var2 = i90Var;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (b4) {
                        case 0:
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                x1a x1aVar = i90Var2.d;
                                nq4 nq4Var = nq4.Incline;
                                o7l o7lVarN = phw.n(l7l.b, 48.0f);
                                Object objO1 = wceVar2.o0();
                                if (objO1 == qk5.a) {
                                    objO1 = new z9((byte) 20);
                                    wceVar2.R0(objO1);
                                }
                                coj.a(x1aVar, o7lVarN, nq4Var, (Function1) objO1, wceVar2, 3504, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                pjf.f(i90Var2.f, i90Var2.g, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), szr.K(1273635644, wceVar, new Function2() { // from class: t80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    i90 i90Var2 = i90Var;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (b4) {
                        case 0:
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                x1a x1aVar = i90Var2.d;
                                nq4 nq4Var = nq4.Incline;
                                o7l o7lVarN = phw.n(l7l.b, 48.0f);
                                Object objO1 = wceVar2.o0();
                                if (objO1 == qk5.a) {
                                    objO1 = new z9((byte) 20);
                                    wceVar2.R0(objO1);
                                }
                                coj.a(x1aVar, o7lVarN, nq4Var, (Function1) objO1, wceVar2, 3504, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                pjf.f(i90Var2.f, i90Var2.g, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 27648);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new u80(i90Var, function0, i2, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(rj7 rj7Var, ii7 ii7Var, w5x w5xVar, w5x w5xVar2, w5x w5xVar3, w5x w5xVar4, lf7 lf7Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        lf7 lf7Var2;
        byte b2;
        pk5 pk5Var;
        byte b3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1287699407);
        int i3 = i2 | (wceVar2.h(rj7Var) ? 4 : 2) | (wceVar2.h(ii7Var) ? 32 : 16) | (wceVar2.h(w5xVar) ? 256 : 128) | (wceVar2.h(w5xVar2) ? 2048 : 1024) | (wceVar2.h(w5xVar3) ? 16384 : 8192) | (wceVar2.h(w5xVar4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(lf7Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function1) ? 8388608 : 4194304) | (wceVar2.h(o7lVar) ? 67108864 : 33554432);
        byte b4 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 38347923) != 38347922)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            boolean zE = wceVar2.e(fA);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (zE || objO0 == pk5Var2) {
                objO0 = pqw.b(new fj7(b4, fA, w5xVar));
                wceVar2.R0(objO0);
            }
            w5x w5xVar5 = (w5x) objO0;
            zyu zyuVarL = szr.L(wceVar2);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO1);
            }
            to6 to6Var = (to6) objO1;
            f7w f7wVar = ((ll7) w5xVar3.getValue()).f;
            boolean zH = ((i3 & 57344) == 16384) | wceVar2.h(zyuVarL);
            Object objO2 = wceVar2.o0();
            Continuation continuation = null;
            if (zH || objO2 == pk5Var2) {
                objO2 = new l26((Object) w5xVar3, (Object) zyuVarL, continuation, (byte) 29);
                wceVar2.R0(objO2);
            }
            isg.k(wceVar2, f7wVar, (Function2) objO2);
            o7l o7lVarV = szr.V(o7lVar, zyuVarL, 14);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarV);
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
            gh5 gh5VarK = szr.K(-1107576889, wceVar2, new oa((Object) rj7Var, (Object) w5xVar3, (Object) lf7Var, (Object) function1, (byte) 25));
            zf7 zf7Var = rj7Var.b;
            float f2 = y29.G;
            l7l l7lVar = l7l.b;
            int i4 = i3 >> 9;
            eg4.f(gh5VarK, zf7Var, w5xVar3, lf7Var, ut3.H0(l7lVar, f2, 0.0f, 2), wceVar2, ((i3 >> 6) & 896) | 6 | (i4 & 7168), 0);
            tfg tfgVar = ((tcv) w5xVar2.getValue()).a;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (ecv ecvVar : tfgVar.b) {
                arrayList.add(new mcv(ecvVar.a, ecvVar.b, ecvVar.j, ecvVar.c, ecvVar.d, ecvVar.g, ecvVar.e, ecvVar.h, ecvVar.i));
            }
            tfg tfgVarC0 = isg.c0(arrayList);
            int i5 = i3 & 3670016;
            boolean z = i5 == 1048576;
            Object objO3 = wceVar2.o0();
            if (z || objO3 == pk5Var2) {
                b2 = 0;
                objO3 = new aj7(lf7Var, b2);
                wceVar2.R0(objO3);
            } else {
                b2 = 0;
            }
            Function1 function2 = (Function1) objO3;
            byte b5 = i5 == 1048576 ? (byte) 1 : b2;
            Object objO4 = wceVar2.o0();
            if (b5 != 0 || objO4 == pk5Var2) {
                pk5Var = pk5Var2;
                b3 = b2;
                wceVar = wceVar2;
                ui7 ui7Var = new ui7(0, lf7Var, lf7.class, "onAddSegmentClick", "onAddSegmentClick()V", 0, (byte) 12);
                wceVar.R0(ui7Var);
                objO4 = ui7Var;
            } else {
                wceVar = wceVar2;
                pk5Var = pk5Var2;
                b3 = b2;
            }
            Function0 function0 = (Function0) ((dfh) objO4);
            byte b6 = i5 == 1048576 ? (byte) 1 : b3;
            Object objO5 = wceVar.o0();
            if (b6 != 0 || objO5 == pk5Var) {
                objO5 = new aj7(lf7Var, (byte) 1);
                wceVar.R0(objO5);
            }
            Function1 function3 = (Function1) objO5;
            byte b7 = i5 == 1048576 ? (byte) 1 : b3;
            Object objO6 = wceVar.o0();
            if (b7 != 0 || objO6 == pk5Var) {
                objO6 = new aj7(lf7Var, (byte) 2);
                wceVar.R0(objO6);
            }
            Function1 function4 = (Function1) objO6;
            byte b8 = i5 == 1048576 ? (byte) 1 : b3;
            Object objO7 = wceVar.o0();
            if (b8 != 0 || objO7 == pk5Var) {
                objO7 = new bj7(lf7Var, b3);
                wceVar.R0(objO7);
            }
            Function2 function5 = (Function2) objO7;
            byte b9 = i5 == 1048576 ? (byte) 1 : b3;
            Object objO8 = wceVar.o0();
            if (b9 != 0 || objO8 == pk5Var) {
                objO8 = new aj7(lf7Var, (byte) 3);
                wceVar.R0(objO8);
            }
            Function1 function6 = (Function1) objO8;
            byte b10 = i5 == 1048576 ? (byte) 1 : b3;
            Object objO9 = wceVar.o0();
            if (b10 != 0 || objO9 == pk5Var) {
                objO9 = new aj7(lf7Var, (byte) 4);
                wceVar.R0(objO9);
            }
            Function1 function7 = (Function1) objO9;
            float f3 = y29.G;
            wce wceVar3 = wceVar;
            cvt.f(tfgVarC0, function2, function0, function3, function4, function5, function6, function7, ut3.G0(l7lVar, f3, f3), wceVar3, 0);
            wceVar2 = wceVar3;
            d8j.s((qxt) w5xVar4.getValue(), lf7Var, null, wceVar2, (i3 >> 15) & SyslogConstants.LOG_ALERT);
            cm60.j(ii7Var, w5xVar3, lf7Var, ((fp9) w5xVar5.getValue()).b, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar2, ((i3 >> 3) & 14) | (i4 & SyslogConstants.LOG_ALERT) | ((i3 >> 12) & 896));
            lf7Var2 = lf7Var;
            nv20 nv20Var = (nv20) w5xVar.getValue();
            o7l o7lVarJ0 = ut3.J0(l7lVar, f3, 0.0f, f3, y29.K + fA, 2);
            boolean z2 = (wceVar2.j(to6Var) ? 1 : 0) | (wceVar2.h(zyuVarL) ? 1 : 0) | (i5 == 1048576 ? (byte) 1 : b3);
            Object objO10 = wceVar2.o0();
            if (z2 != 0 || objO10 == pk5Var) {
                objO10 = new lr((Object) to6Var, (Object) lf7Var2, (Object) zyuVarL, (byte) 27);
                wceVar2.R0(objO10);
            }
            Function1 function8 = (Function1) objO10;
            Object objO11 = wceVar2.o0();
            if (objO11 == pk5Var) {
                objO11 = new b97((byte) 17);
                wceVar2.R0(objO11);
            }
            Function0 function9 = (Function0) objO11;
            boolean z3 = (wceVar2.j(to6Var) ? 1 : 0) | (wceVar2.h(zyuVarL) ? 1 : 0) | (i5 == 1048576 ? (byte) 1 : b3);
            Object objO12 = wceVar2.o0();
            if (z3 != 0 || objO12 == pk5Var) {
                objO12 = new ga(to6Var, lf7Var2, zyuVarL, (byte) 20);
                wceVar2.R0(objO12);
            }
            lwi.G(nv20Var, function8, function9, o7lVarJ0, (Function0) objO12, wceVar2, 384, 0);
            wceVar2.w(true);
        } else {
            lf7Var2 = lf7Var;
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(rj7Var, ii7Var, w5xVar, w5xVar2, w5xVar3, w5xVar4, lf7Var2, function1, o7lVar, i2);
        }
    }

    public static final void i(final rj7 rj7Var, final ii7 ii7Var, final w5x w5xVar, final w5x w5xVar2, final w5x w5xVar3, final w5x w5xVar4, final foq foqVar, final w5x w5xVar5, final du20 du20Var, final w5x w5xVar6, final lf7 lf7Var, final Function1 function1, final Function1 function2, final o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        rj7Var.getClass();
        ii7Var.getClass();
        w5xVar.getClass();
        w5xVar2.getClass();
        w5xVar3.getClass();
        w5xVar4.getClass();
        foqVar.getClass();
        w5xVar5.getClass();
        du20Var.getClass();
        w5xVar6.getClass();
        lf7Var.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1294422147);
        int i3 = i2 | (wceVar2.h(rj7Var) ? 4 : 2) | (wceVar2.h(ii7Var) ? 32 : 16) | (wceVar2.h(w5xVar) ? 256 : 128) | (wceVar2.h(w5xVar2) ? 2048 : 1024) | (wceVar2.h(w5xVar3) ? 16384 : 8192) | (wceVar2.h(w5xVar4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(foqVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(w5xVar5) ? 8388608 : 4194304) | (wceVar2.h(du20Var) ? 67108864 : 33554432) | (wceVar2.h(w5xVar6) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (((('0' | (wceVar2.h(lf7Var) ? (char) 4 : (char) 2)) | (wceVar2.j(function2) ? 256 : 128)) | (wceVar2.h(o7lVar) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            qj7 qj7Var = rj7Var.c;
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = new ys6((byte) 24);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            oo3.b(qj7Var, null, (Function1) objO0, null, "Custom Route Sheet Animated Content", null, szr.K(1922286627, wceVar2, new a4e() { // from class: cj7
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    final qj7 qj7Var2 = (qj7) obj2;
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ic1) obj).getClass();
                    qj7Var2.getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(qj7Var2) ? 32 : 16;
                    }
                    final byte b2 = 1;
                    final byte b3 = 0;
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                        boolean zEquals = qj7Var2.equals(ij7.a);
                        rj7 rj7Var2 = rj7Var;
                        final lf7 lf7Var2 = lf7Var;
                        o7l o7lVar2 = o7lVar;
                        if (zEquals) {
                            wceVar3.F0(2042102794);
                            pjf.h(rj7Var2, ii7Var, w5xVar, w5xVar2, w5xVar4, w5xVar6, lf7Var2, function1, o7lVar2, wceVar3, 0);
                            wceVar3.w(false);
                        } else if (qj7Var2 instanceof jj7) {
                            wceVar3.F0(2042805657);
                            nw4.g(rj7Var2, lf7Var2, o7lVar2, wceVar3, 0);
                            wceVar3.w(false);
                        } else {
                            boolean z = qj7Var2 instanceof kj7;
                            pk5 pk5Var = qk5.a;
                            if (z) {
                                wceVar3.F0(2043113859);
                                boolean zH = wceVar3.h(lf7Var2);
                                int i4 = iIntValue & SyslogConstants.LOG_ALERT;
                                boolean z2 = zH | (i4 == 32);
                                Object objO1 = wceVar3.o0();
                                if (z2 || objO1 == pk5Var) {
                                    objO1 = new Function0() { // from class: zi7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b4 = b3;
                                            qj7 qj7Var3 = qj7Var2;
                                            lf7 lf7Var3 = lf7Var2;
                                            switch (b4) {
                                                case 0:
                                                    lf7Var3.n5(((kj7) qj7Var3).a);
                                                    break;
                                                case 1:
                                                    lf7Var3.d2(((kj7) qj7Var3).a);
                                                    break;
                                                default:
                                                    lf7Var3.s0(((kj7) qj7Var3).a);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar3.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zH2 = wceVar3.h(lf7Var2);
                                Object objO2 = wceVar3.o0();
                                if (zH2 || objO2 == pk5Var) {
                                    ui7 ui7Var = new ui7(0, lf7Var2, lf7.class, "onPoiPageShowLessDescription", "onPoiPageShowLessDescription()V", 0, (byte) 9);
                                    wceVar3.R0(ui7Var);
                                    objO2 = ui7Var;
                                }
                                Function0 function3 = (Function0) ((dfh) objO2);
                                boolean zH3 = wceVar3.h(lf7Var2) | (i4 == 32);
                                Object objO3 = wceVar3.o0();
                                if (zH3 || objO3 == pk5Var) {
                                    objO3 = new Function0() { // from class: zi7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b4 = b2;
                                            qj7 qj7Var3 = qj7Var2;
                                            lf7 lf7Var3 = lf7Var2;
                                            switch (b4) {
                                                case 0:
                                                    lf7Var3.n5(((kj7) qj7Var3).a);
                                                    break;
                                                case 1:
                                                    lf7Var3.d2(((kj7) qj7Var3).a);
                                                    break;
                                                default:
                                                    lf7Var3.s0(((kj7) qj7Var3).a);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar3.R0(objO3);
                                }
                                Function0 function4 = (Function0) objO3;
                                boolean zH4 = wceVar3.h(lf7Var2);
                                Object objO4 = wceVar3.o0();
                                if (zH4 || objO4 == pk5Var) {
                                    ui7 ui7Var2 = new ui7(0, lf7Var2, lf7.class, "onPoiPageRetryClick", "onPoiPageRetryClick()V", 0, (byte) 10);
                                    wceVar3.R0(ui7Var2);
                                    objO4 = ui7Var2;
                                }
                                Function0 function5 = (Function0) ((dfh) objO4);
                                boolean zH5 = wceVar3.h(lf7Var2);
                                Object objO5 = wceVar3.o0();
                                if (zH5 || objO5 == pk5Var) {
                                    objO5 = new ui7(0, lf7Var2, lf7.class, "onPoiPageCloseClick", "onPoiPageCloseClick()V", 0, (byte) 11);
                                    wceVar3.R0(objO5);
                                }
                                Function0 function6 = (Function0) ((dfh) objO5);
                                boolean zH6 = wceVar3.h(lf7Var2) | (i4 == 32);
                                Object objO6 = wceVar3.o0();
                                if (zH6 || objO6 == pk5Var) {
                                    final byte b4 = 2;
                                    objO6 = new Function0() { // from class: zi7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b5 = b4;
                                            qj7 qj7Var3 = qj7Var2;
                                            lf7 lf7Var3 = lf7Var2;
                                            switch (b5) {
                                                case 0:
                                                    lf7Var3.n5(((kj7) qj7Var3).a);
                                                    break;
                                                case 1:
                                                    lf7Var3.d2(((kj7) qj7Var3).a);
                                                    break;
                                                default:
                                                    lf7Var3.s0(((kj7) qj7Var3).a);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar3.R0(objO6);
                                }
                                Function0 function7 = (Function0) objO6;
                                boolean zH7 = wceVar3.h(lf7Var2) | (i4 == 32);
                                Object objO7 = wceVar3.o0();
                                if (zH7 || objO7 == pk5Var) {
                                    objO7 = new Function1() { // from class: ej7
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) {
                                            byte b5 = b3;
                                            qj7 qj7Var3 = qj7Var2;
                                            lf7 lf7Var3 = lf7Var2;
                                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                            switch (b5) {
                                                case 0:
                                                    lf7Var3.Q4(((kj7) qj7Var3).a, zBooleanValue);
                                                    break;
                                                default:
                                                    lf7Var3.I1(((kj7) qj7Var3).a, zBooleanValue);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar3.R0(objO7);
                                }
                                Function1 function8 = (Function1) objO7;
                                boolean zH8 = wceVar3.h(lf7Var2) | (i4 == 32);
                                Object objO8 = wceVar3.o0();
                                if (zH8 || objO8 == pk5Var) {
                                    final byte b5 = 1;
                                    objO8 = new Function1() { // from class: ej7
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) {
                                            byte b6 = b5;
                                            qj7 qj7Var3 = qj7Var2;
                                            lf7 lf7Var3 = lf7Var2;
                                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                            switch (b6) {
                                                case 0:
                                                    lf7Var3.Q4(((kj7) qj7Var3).a, zBooleanValue);
                                                    break;
                                                default:
                                                    lf7Var3.I1(((kj7) qj7Var3).a, zBooleanValue);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar3.R0(objO8);
                                }
                                qri.k(foqVar, function0, function3, function4, function5, function6, function7, null, null, null, null, null, null, null, null, function8, (Function1) objO8, wceVar3, 0, 0, 163712);
                                wceVar3.w(false);
                            } else if (qj7Var2 instanceof oj7) {
                                wceVar3.F0(2044369142);
                                tsi.y(du20Var, lf7Var2, null, wceVar3, 0);
                                wceVar3.w(false);
                            } else {
                                boolean z3 = qj7Var2 instanceof nj7;
                                w5x w5xVar7 = w5xVar5;
                                Function1 function9 = function2;
                                if (z3) {
                                    wceVar3.F0(2044636021);
                                    wr20 wr20Var = (wr20) w5xVar7.getValue();
                                    boolean zH9 = wceVar3.h(function9);
                                    Object objO9 = wceVar3.o0();
                                    if (zH9 || objO9 == pk5Var) {
                                        objO9 = new qq(function9, (byte) 24);
                                        wceVar3.R0(objO9);
                                    }
                                    qri.E(wr20Var, lf7Var2, (Function1) objO9, wceVar3, 0);
                                    wceVar3.w(false);
                                } else if (qj7Var2 instanceof pj7) {
                                    wceVar3.F0(2045094294);
                                    pjf.t((pj7) qj7Var2, w5xVar7, lf7Var2, function9, wceVar3, (iIntValue >> 3) & 14);
                                    wceVar3.w(false);
                                } else if (qj7Var2 instanceof hj7) {
                                    wceVar3.F0(2045503463);
                                    tfg tfgVar = ((hj7) qj7Var2).a;
                                    boolean zH10 = wceVar3.h(lf7Var2);
                                    Object objO10 = wceVar3.o0();
                                    if (zH10 || objO10 == pk5Var) {
                                        ui7 ui7Var3 = new ui7(0, lf7Var2, lf7.class, "onActivitySelectionCloseCLick", "onActivitySelectionCloseCLick()V", 0, (byte) 8);
                                        wceVar3.R0(ui7Var3);
                                        objO10 = ui7Var3;
                                    }
                                    dfh dfhVar = (dfh) objO10;
                                    boolean zH11 = wceVar3.h(lf7Var2);
                                    Object objO11 = wceVar3.o0();
                                    if (zH11 || objO11 == pk5Var) {
                                        vi7 vi7Var = new vi7(1, lf7Var2, lf7.class, "onActivitySelect", "onActivitySelect(Lcom/alltrails/byot/ui/model/CustomRouteActivityTypeViewState;)V", 0, (byte) 4);
                                        wceVar3.R0(vi7Var);
                                        objO11 = vi7Var;
                                    }
                                    c5q.c(tfgVar, (Function0) dfhVar, (Function1) ((dfh) objO11), o7lVar2, wceVar3, 0);
                                    wceVar3.w(false);
                                } else if (qj7Var2 instanceof mj7) {
                                    wceVar3.F0(2045920537);
                                    ccv ccvVar = (ccv) w5xVar3.getValue();
                                    boolean zH12 = wceVar3.h(function9);
                                    Object objO12 = wceVar3.o0();
                                    if (zH12 || objO12 == pk5Var) {
                                        objO12 = new qq(function9, (byte) 25);
                                        wceVar3.R0(objO12);
                                    }
                                    iaj.C(ccvVar, lf7Var2, null, (Function1) objO12, wceVar3, 0);
                                    wceVar3.w(false);
                                } else {
                                    if (!(qj7Var2 instanceof lj7)) {
                                        throw yjx.p(wceVar3, 481516870, false);
                                    }
                                    wceVar3.F0(2046374160);
                                    lj7 lj7Var = (lj7) qj7Var2;
                                    boolean zH13 = wceVar3.h(function9);
                                    Object objO13 = wceVar3.o0();
                                    if (zH13 || objO13 == pk5Var) {
                                        objO13 = new qq(function9, (byte) 26);
                                        wceVar3.R0(objO13);
                                    }
                                    f9j.j(lj7Var, lf7Var2, null, (Function1) objO13, wceVar3, (iIntValue >> 3) & 14);
                                    wceVar3.w(false);
                                }
                            }
                        }
                    } else {
                        wceVar3.w0();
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
            f6sVarE.d = new dj7(rj7Var, ii7Var, w5xVar, w5xVar2, w5xVar3, w5xVar4, foqVar, w5xVar5, du20Var, w5xVar6, lf7Var, function1, function2, o7lVar, i2);
        }
    }

    public static final void j(boolean z, boolean z2, pm9 pm9Var, bpy bpyVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        pm9Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1760028484);
        int i3 = i2 | (wceVar2.i(z) ? 4 : 2) | (wceVar2.i(z2) ? 32 : 16) | (wceVar2.h(pm9Var) ? 256 : 128) | (wceVar2.h(bpyVar) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            x05 x05VarA = v05.a(al6.d, jy9.q, wceVar2, 48);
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
            j740.b(y05.a, z, null, null, null, null, szr.K(684819118, wceVar2, new ml(bpyVar, z2, pm9Var, function0)), wceVar2, 1572870 | ((i3 << 3) & SyslogConstants.LOG_ALERT), 30);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            o(dx8.t, uq50.d0(wceVar2, R.string.custom_routes_full_screen_action_menu_title), function1, e78.T(l7l.b, "customRouteButton"), false, wceVar2, ((i3 >> 9) & 896) | 3072, 16);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sn(z, z2, pm9Var, bpyVar, function0, function1, o7lVar, i2);
        }
    }

    public static final void k(String str, String str2, String str3, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        String str4;
        vlf vlfVar = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-842312461);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarI = hzg.i(jq6.n(1.3333334f, phw.e(o7lVar, 1.0f), false), pwt.b(y29.m));
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = androidx.compose.foundation.b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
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
            l7l l7lVar = l7l.b;
            thj.s(str3, str, phw.d(l7lVar, 1.0f), dl5.d, dl5.e, dl5.f, null, null, null, null, wceVar, ((i3 >> 6) & 14) | 1794432 | ((i3 << 3) & SyslogConstants.LOG_ALERT), 0, 130952);
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 160.0f);
            ka3 ka3Var = jy9.j;
            fk3 fk3Var = fk3.a;
            b0f.e(fk3Var.a(o7lVarG, ka3Var), 0.5f, null, false, wceVar, 48, 12);
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            o7l o7lVarF0 = ut3.F0(fk3Var.a(l7lVar, jy9.i), y29.E);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
            if (str == null || StringsKt.T(str)) {
                wceVar.F0(-1085559349);
                wceVar.w(false);
            } else {
                vlfVar.y(jg3.d(wceVar, -1085846161, str), null, null, f29.d, riy.Size300, null, null, 2, 4, null, wceVar, 113270784, 0, 614);
                wceVar.w(false);
            }
            if (str2 == null || StringsKt.T(str2)) {
                str4 = str2;
                wceVar.F0(-1085174453);
                wceVar.w(false);
            } else {
                str4 = str2;
                vlfVar.C(jg3.d(wceVar, -1085467992, str4), tiy.Size200, null, null, null, f29.d, 2, 4, null, wceVar, 14155824, 0, 796);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            str4 = str2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k94(str, str4, str3, function0, o7lVar, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public static final void l(k5x k5xVar, yiy yiyVar, yiy yiyVar2, xfx xfxVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        k5xVar.getClass();
        yiyVar.getClass();
        yiyVar2.getClass();
        xfxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(24550565);
        int i4 = (wceVar.h(k5xVar) ? 4 : 2) | i2 | (wceVar.h(xfxVar) ? 2048 : 1024);
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (k5xVar.getLabel() == null) {
                    wceVar.F0(1241676701);
                    int i6 = i4 & 126;
                    int i7 = i4 >> 3;
                    s(k5xVar, yiyVar, xfxVar, o7lVar4, wceVar, i6 | (i7 & 896) | (i7 & 7168));
                    wceVar.w(false);
                } else {
                    wceVar.F0(1241842954);
                    c(k5xVar, yiyVar, yiyVar2, xfxVar, o7lVar4, wceVar, i4 & 65534);
                    wceVar.w(false);
                }
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new y4b((Object) k5xVar, (Object) yiyVar, (Object) yiyVar2, (Object) xfxVar, o7lVar3, i2, i3, (byte) 1);
            }
        }
        i4 |= 24576;
        o7lVar2 = o7lVar;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (k5xVar.getLabel() == null) {
                wceVar.F0(1241676701);
                int i8 = i4 & 126;
                int i9 = i4 >> 3;
                s(k5xVar, yiyVar, xfxVar, o7lVar4, wceVar, i8 | (i9 & 896) | (i9 & 7168));
                wceVar.w(false);
            } else {
                wceVar.F0(1241842954);
                c(k5xVar, yiyVar, yiyVar2, xfxVar, o7lVar4, wceVar, i4 & 65534);
                wceVar.w(false);
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b((Object) k5xVar, (Object) yiyVar, (Object) yiyVar2, (Object) xfxVar, o7lVar3, i2, i3, (byte) 1);
        }
    }

    public static final long m(int i2) {
        if (!(i2 > 0)) {
            jmg.a("The span value should be higher than 0");
        }
        return i2;
    }

    public static final void n(apy apyVar, o90 o90Var, o7l o7lVar, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i2) {
        gh5 gh5Var3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1161175155);
        int i3 = i2 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(o90Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.e(l7lVar, 1.0f).d(o7lVar);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            gh5Var.invoke(wceVar, 6);
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            tbi tbiVar = tbi.d;
            vlf.u.I(apyVar, null, null, null, null, 0, 0, null, Boolean.TRUE, p80.a, wceVar, (i3 & 14) | 100663296, 0, 254);
            gh5Var3 = gh5Var2;
            gh5Var3.invoke(wceVar, 6);
            wceVar.w(true);
            if (o90Var == null) {
                wceVar.F0(968192725);
                wceVar.w(false);
            } else if (o90Var instanceof l90) {
                wceVar.F0(968184316);
                nn1.f(null, wceVar, 0);
                wceVar.w(false);
            } else if (o90Var instanceof m90) {
                wceVar.F0(968186604);
                nn1.n(((m90) o90Var).a, 0, wceVar, null);
                wceVar.w(false);
            } else {
                if (!(o90Var instanceof n90)) {
                    throw yjx.p(wceVar, 968182288, false);
                }
                wceVar.F0(968190034);
                nn1.o(((n90) o90Var).a, new tf20(jy9.l), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            gh5Var3 = gh5Var2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(apyVar, o90Var, o7lVar, gh5Var, gh5Var3, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void o(x8g x8gVar, String str, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i2, int i3) {
        int i4;
        boolean z2;
        boolean z3;
        f6s f6sVarE;
        boolean z4;
        vuh vuhVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-294730858);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                o7l o7lVarN = phw.n(o7lVar, a8g.MEDIUM.m10getAccessibleSizeD9Ej5fM());
                owt owtVar = pwt.a;
                o7l o7lVarI = hzg.i(isg.X(o7lVarN, 4.0f, owtVar, false, 28), owtVar);
                mx8 mx8Var = zfx.a;
                o7l o7lVarC = androidx.compose.foundation.b.c(yg8.n(o7lVarI, py8.d.d(wceVar), owtVar), z4, str, new put(0), function0, 8);
                z2 = z4;
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarC);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                oo3.g(x8gVar.a(c9g.b, wceVar), str, phw.n(l7l.b, 24.0f), null, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 384, SyslogConstants.LOG_CLOCK);
                wceVar.w(true);
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(x8gVar, str, function0, o7lVar, z2, i2, i3);
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            o7l o7lVarN2 = phw.n(o7lVar, a8g.MEDIUM.m10getAccessibleSizeD9Ej5fM());
            owt owtVar2 = pwt.a;
            o7l o7lVarI2 = hzg.i(isg.X(o7lVarN2, 4.0f, owtVar2, false, 28), owtVar2);
            mx8 mx8Var2 = zfx.a;
            o7l o7lVarC2 = androidx.compose.foundation.b.c(yg8.n(o7lVarI2, py8.d.d(wceVar), owtVar2), z4, str, new put(0), function0, 8);
            z2 = z4;
            mok mokVarC2 = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            oo3.g(x8gVar.a(c9g.b, wceVar), str, phw.n(l7l.b, 24.0f), null, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 384, SyslogConstants.LOG_CLOCK);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(x8gVar, str, function0, o7lVar, z2, i2, i3);
        }
    }

    public static final void p(bpy bpyVar, bpy bpyVar2, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        bpy bpyVar3;
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1756850679);
        if ((i2 & 6) == 0) {
            bpyVar3 = bpyVar;
            i3 = (wceVar2.h(bpyVar3) ? 4 : 2) | i2;
        } else {
            bpyVar3 = bpyVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(bpyVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar = wceVar2;
            ss4.i.a(bpyVar3, new tb60(new bpy(R.string.poi_dialog_change_settings_cta), function0), new tb60(new bpy(R.string.poi_dialog_deny_cta), function1), null, null, bpyVar2, null, null, null, null, wceVar, (i3 & 14) | ((i3 << 12) & 458752), 0, 984);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) bpyVar, (Object) bpyVar2, (Object) function0, (Object) function1, i2, (byte) 2);
        }
    }

    public static final void q(final j90 j90Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1955373635);
        int i3 = (wceVar.h(j90Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            apy apyVar = j90Var.d;
            o90 o90Var = j90Var.b;
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new pb(function1, j90Var, (byte) 6);
                wceVar.R0(objO0);
            }
            n(apyVar, o90Var, androidx.compose.foundation.b.c(l7l.b, false, null, null, (Function0) objO0, 15), szr.K(-1344942490, wceVar, new Function2() { // from class: r80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b2;
                    j90 j90Var2 = j90Var;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                boolean z2 = j90Var2.f;
                                x8g x8gVar = j90Var2.g;
                                if (z2) {
                                    wceVar2.F0(568223794);
                                    u8o.r(j90Var2.c, x8gVar, m8g.ExtraLarge, null, wceVar2, 384, 8);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(568460200);
                                    u8o.q(x8gVar, m8g.ExtraLarge, null, wceVar2, 48, 4);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                vlf vlfVar = vlf.u;
                                apy apyVar2 = j90Var2.e;
                                tbi tbiVar = p80.a;
                                uiy uiyVar = uiy.Size100;
                                mx8 mx8Var = zfx.a;
                                o29 o29Var = o29.d;
                                Boolean bool = Boolean.TRUE;
                                tbi tbiVar2 = tbi.d;
                                vlfVar.I(apyVar2, null, null, o29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar3, 100687872, 0, 230);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), szr.K(-1864234777, wceVar, new Function2() { // from class: r80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    j90 j90Var2 = j90Var;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                boolean z2 = j90Var2.f;
                                x8g x8gVar = j90Var2.g;
                                if (z2) {
                                    wceVar2.F0(568223794);
                                    u8o.r(j90Var2.c, x8gVar, m8g.ExtraLarge, null, wceVar2, 384, 8);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(568460200);
                                    u8o.q(x8gVar, m8g.ExtraLarge, null, wceVar2, 48, 4);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                vlf vlfVar = vlf.u;
                                apy apyVar2 = j90Var2.e;
                                tbi tbiVar = p80.a;
                                uiy uiyVar = uiy.Size100;
                                mx8 mx8Var = zfx.a;
                                o29 o29Var = o29.d;
                                Boolean bool = Boolean.TRUE;
                                tbi tbiVar2 = tbi.d;
                                vlfVar.I(apyVar2, null, null, o29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar3, 100687872, 0, 230);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 27648);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(j90Var, function1, i2, (byte) 8);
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
    public static final void r(boolean z, i1r i1rVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        x8g x8gVar;
        m1r m1rVarA;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1472057192);
        byte b2 = 2;
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = z ? R.string.climb_mode_show_less : R.string.climb_mode_show_more;
            if (z) {
                mx8 mx8Var = mx8.a;
                x8gVar = fx8.z;
            } else {
                mx8 mx8Var2 = mx8.a;
                x8gVar = gx8.l;
            }
            x8g x8gVar2 = x8gVar;
            String strD0 = uq50.d0(wceVar, i4);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVar, false, null, null, function0, 15);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uk(strD0, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC2 = yhv.c(o7lVarC, true, (Function1) objO0);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC2);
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
            ofj.p.o(x8gVar2, null, ut3.F0(yg8.n(phw.n(l7l.b, 48.0f), wy8.d.d(wceVar), pwt.a), 12.0f), m8g.Medium, null, wceVar, 3120, 16);
            vlf.u.I(new bpy(i4), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            if (i1rVar != null) {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            } else {
                m1rVarA = null;
            }
            if (m1rVarA == null) {
                wceVar.F0(1003919833);
            } else {
                wceVar.F0(1417857832);
                m1rVarA.e(k1r.Small, wceVar, 6);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, (Object) i1rVar, (Object) function0, (Object) o7lVar, i2, (byte) 1);
        }
    }

    public static final void s(k5x k5xVar, yiy yiyVar, xfx xfxVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1034552378);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(k5xVar) : wceVar2.j(k5xVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(yiyVar) : wceVar2.j(yiyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(xfxVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar = wceVar2;
            vlf.u.t(dpy.f(k5xVar.a(wceVar2)), yiyVar, o7lVar2, false, null, null, null, xfxVar, null, null, 0, 0, null, 0, wceVar, (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 3) & 896) | ((i3 << 18) & 234881024), 0, 32504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) k5xVar, (Object) yiyVar, (Object) xfxVar, (Object) o7lVar, i2, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    public static final void t(pj7 pj7Var, w5x w5xVar, lf7 lf7Var, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        w5x w5xVar2;
        pu20 ou20Var;
        long j2 = pj7Var.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-340618112);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(pj7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            w5xVar2 = w5xVar;
            i3 |= wceVar.h(w5xVar2) ? 32 : 16;
        } else {
            w5xVar2 = w5xVar;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(lf7Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object value = w5xVar2.getValue();
            ur20 ur20Var = value instanceof ur20 ? (ur20) value : null;
            if (ur20Var == null) {
                ou20Var = nu20.a;
            } else {
                ur20 ur20Var2 = d50.b(ur20Var.b.a, j2) ? ur20Var : null;
                if (ur20Var2 != null) {
                    ou20Var = new ou20(j2, ur20Var2.b.g, pj7Var.b);
                } else {
                    ou20Var = nu20.a;
                }
            }
            boolean z = (i3 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new qq(function1, (byte) 23);
                wceVar.R0(objO0);
            }
            mu20.e(ou20Var, lf7Var, (Function1) objO0, wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) pj7Var, (Object) w5xVar2, (Object) lf7Var, (b4e) function1, i2, (byte) 11);
        }
    }

    public static SpannableStringBuilder u(Context context, Resources resources, List list, wn3 wn3Var) {
        String string;
        j020 j020Var = (j020) CollectionsKt.U(list);
        j020Var.getClass();
        resources.getClass();
        String string2 = j020Var.b() == 1000 ? resources.getString(R.string.system_list_favorites) : j020Var.getName();
        string2.getClass();
        if (list.size() == 1) {
            string = resources.getString(wn3Var.a, string2);
        } else {
            int size = list.size() - 1;
            String quantityString = resources.getQuantityString(R.plurals.other_lists, size, Integer.valueOf(size));
            quantityString.getClass();
            string = resources.getString(wn3Var.b, string2, quantityString);
        }
        string.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        int iR = StringsKt.R(spannableStringBuilder, string2, 0, false, 6);
        int length = string2.length() + iR;
        if (iR >= 0) {
            waj.L(spannableStringBuilder, 0, iR, new TextAppearanceSpan(context, R.style.DenaliText_Text200), new ForegroundColorSpan(j740.y(R.attr.denaliColorTextPrimaryInverse, context)));
            waj.L(spannableStringBuilder, iR, length, new TextAppearanceSpan(context, R.style.DenaliText_TextBold200), new ForegroundColorSpan(j740.y(R.attr.denaliColorTextPrimaryInverse, context)));
            waj.L(spannableStringBuilder, length, string.length(), new TextAppearanceSpan(context, R.style.DenaliText_Text200), new ForegroundColorSpan(j740.y(R.attr.denaliColorTextPrimaryInverse, context)));
        }
        return spannableStringBuilder;
    }

    public static final int v(long j2, long j3) {
        boolean zK = K(j2);
        if (zK != K(j3)) {
            return zK ? -1 : 1;
        }
        int iSignum = (int) Math.signum(D(j2) - D(j3));
        if (Math.min(D(j2), D(j3)) >= 0.0f && J(j2) != J(j3)) {
            return J(j2) ? -1 : 1;
        }
        return iSignum;
    }

    public static byte[] w(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static final String x(String str) throws IOException {
        int i2;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(str)), 1024);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[1024];
            do {
                i2 = bufferedInputStream.read(bArr);
                if (i2 > 0) {
                    messageDigest.update(bArr, 0, i2);
                }
            } while (i2 != -1);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            string.getClass();
            bufferedInputStream.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    public static final String y(Context context) throws CertificateException {
        context.getClass();
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        ArrayList arrayList = new ArrayList(2);
        for (int i2 = 0; i2 < 2; i2++) {
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(Base64.decode(a[i2], 0))));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        els elsVar = new els();
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        reentrantLock.lock();
        try {
            Field field = Class.forName("android.content.pm.Checksum").getField("TYPE_WHOLE_MD5");
            field.getClass();
            Object obj = field.get(null);
            Class<?> cls = Class.forName("android.content.pm.PackageManager$OnChecksumsReadyListener");
            Object objNewProxyInstance = Proxy.newProxyInstance(pjf.class.getClassLoader(), new Class[]{cls}, new ojf(obj, elsVar, reentrantLock, conditionNewCondition));
            objNewProxyInstance.getClass();
            Method method = PackageManager.class.getMethod("requestChecksums", String.class, Boolean.TYPE, Integer.TYPE, List.class, cls);
            method.getClass();
            method.invoke(context.getPackageManager(), context.getPackageName(), Boolean.FALSE, obj, new ArrayList(arrayList2), objNewProxyInstance);
            conditionNewCondition.await();
            String str = (String) elsVar.b;
            reentrantLock.unlock();
            return str;
        } catch (Throwable unused) {
            reentrantLock.unlock();
            return null;
        }
    }

    public static Intent z(Context context) {
        context.getClass();
        return new Intent(context, (Class<?>) GuidesLandingPageActivity.class);
    }
}
