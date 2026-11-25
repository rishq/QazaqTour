package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.foundation.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.classic.Level;
import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.BaseResponse;
import com.amplitude.android.plugins.AndroidContextPlugin;
import com.google.gson.Gson;
import com.mapbox.maps.plugin.compass.generated.CompassSettings;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.DoubleUnaryOperator;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.c;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class eo1 {
    public static final sa1 a = new sa1();
    public static final vn6 b = new vn6();
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final nkw e = new nkw((byte) 1);
    public static final okw f = new okw((byte) 1);
    public static volatile y0f g;

    public static final void A(ik20 ik20Var, bvh bvhVar) {
        long jV = ((smg) bvhVar.G.d).V(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jV >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jV & 4294967295L)));
        ik20Var.layout(iRound, iRound2, ik20Var.getMeasuredWidth() + iRound, ik20Var.getMeasuredHeight() + iRound2);
    }

    public static void B(zm1 zm1Var, y6 y6Var) {
        an1 an1Var = fn1.a;
        if (!qp6.a.contains(fn1.class)) {
            try {
                y6Var.getClass();
                fn1.b.execute(new s41(y6Var, zm1Var, (byte) 4));
            } catch (Throwable th) {
                qp6.a(fn1.class, th);
            }
        }
        ehc ehcVar = ehc.a;
        if (ehc.b(bhc.OnDevicePostInstallEventProcessing) && w4o.a()) {
            w4o.b(y6Var.b, zm1Var);
        }
        if (zm1Var.a()) {
            return;
        }
        boolean z = false;
        if (!qp6.a.contains(ao1.class)) {
            try {
                z = ao1.g;
            } catch (Throwable th2) {
                qp6.a(ao1.class, th2);
            }
        }
        if (z) {
            return;
        }
        if (!Intrinsics.f(zm1Var.getName(), "fb_mobile_activate_app")) {
            ug5 ug5Var = ahj.d;
            ug5.p(ohj.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        } else {
            if (qp6.a.contains(ao1.class)) {
                return;
            }
            try {
                ao1.g = true;
            } catch (Throwable th3) {
                qp6.a(ao1.class, th3);
            }
        }
    }

    public static wpw C(wpw wpwVar) {
        if (wpwVar instanceof oq00) {
            oq00 oq00Var = (oq00) wpwVar;
            if (oq00Var.t == zfj.F()) {
                oq00Var.r = null;
                return wpwVar;
            }
        }
        if (wpwVar instanceof pq00) {
            pq00 pq00Var = (pq00) wpwVar;
            if (pq00Var.i == zfj.F()) {
                pq00Var.h = null;
                return wpwVar;
            }
        }
        wpw wpwVarE = cqw.e(wpwVar, null, false);
        wpwVarE.j();
        return wpwVarE;
    }

    public static Object D(i49 i49Var, Function0 function0) {
        wpw oq00Var;
        wpw wpwVar = (wpw) cqw.b.f();
        if (wpwVar instanceof oq00) {
            oq00 oq00Var2 = (oq00) wpwVar;
            if (oq00Var2.t == zfj.F()) {
                Function1 function1 = oq00Var2.r;
                Function1 function2 = oq00Var2.s;
                try {
                    ((oq00) wpwVar).r = cqw.i(i49Var, function1, true);
                    ((oq00) wpwVar).s = function2;
                    return function0.invoke();
                } finally {
                    oq00Var2.r = function1;
                    oq00Var2.s = function2;
                }
            }
        }
        if (wpwVar == null || (wpwVar instanceof shl)) {
            oq00Var = new oq00(wpwVar instanceof shl ? (shl) wpwVar : null, i49Var, null, true, false);
        } else {
            oq00Var = wpwVar.u(i49Var);
        }
        try {
            wpw wpwVarJ = oq00Var.j();
            try {
                Object objInvoke = function0.invoke();
                wpw.q(wpwVarJ);
                oq00Var.c();
                return objInvoke;
            } catch (Throwable th) {
                wpw.q(wpwVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            oq00Var.c();
            throw th2;
        }
    }

    public static void E(Throwable th) {
        y0f y0fVar = g;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        if (y0fVar != null) {
            try {
                y0fVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final o7l F(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new e5o(function1));
    }

    public static uo3 G(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        IntRange intRange = new IntRange(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            ((hug) it).nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrL0 = CollectionsKt.L0(arrayList);
        int[] iArrCopyOf = Arrays.copyOf(iArrL0, iArrL0.length);
        return new uo3(Arrays.copyOf(iArrCopyOf, iArrCopyOf.length));
    }

    public static void H(wpw wpwVar, wpw wpwVar2, Function1 function1) {
        if (wpwVar != wpwVar2) {
            wpwVar2.getClass();
            wpw.q(wpwVar);
            wpwVar2.c();
        } else if (wpwVar instanceof oq00) {
            ((oq00) wpwVar).r = function1;
        } else if (wpwVar instanceof pq00) {
            ((pq00) wpwVar).h = function1;
        } else {
            lr6.i(wpwVar, "Non-transparent snapshot was reused: ");
        }
    }

    public static byte[] I(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            k530.l("Hex string has odd number of characters");
            return null;
        }
        byte[] bArr = new byte[length / 2];
        int i = 0;
        while (i < length) {
            int i2 = i + 2;
            bArr[i / 2] = (byte) Integer.parseInt(str.substring(i, i2), 16);
            i = i2;
        }
        return bArr;
    }

    public static final o7l J(o7l o7lVar, rwv rwvVar, long j, ug3 ug3Var, float f2) {
        o7l o7lVarX = isg.X(o7lVar, f2, rwvVar, false, 24);
        o7l o7lVarN = l7l.b;
        if (ug3Var != null) {
            o7lVarN = uq50.n(o7lVarN, ug3Var.a, ug3Var.b, rwvVar);
        }
        return hzg.i(yg8.n(o7lVarX.d(o7lVarN), j, rwvVar), rwvVar);
    }

    public static final long K(long j, mm8 mm8Var, float f2, wce wceVar) {
        long jF = ((t05) wceVar.n(u05.a)).f();
        int i = vz4.k;
        if (!l610.a(j, jF) || mm8Var == null) {
            wceVar.F0(-1124546347);
            wceVar.C();
            return j;
        }
        wceVar.F0(-1124614454);
        long jA = mm8Var.a(j, f2, wceVar, 0);
        wceVar.C();
        return jA;
    }

    public static final ErrorCollection L(lbt lbtVar, String str, Gson gson) {
        List<Error> errors;
        gson.getClass();
        try {
            pbt pbtVar = lbtVar.c;
            String strString = pbtVar != null ? pbtVar.string() : null;
            Object obj = lbtVar.b;
            if (obj != null) {
                ErrorCollection errors2 = ((BaseResponse) obj).getErrors();
                return errors2 == null ? new ErrorCollection() : errors2;
            }
            if (strString == null || strString.length() <= 0) {
                y.h(str, "No body found to parse for error collection");
                return new ErrorCollection();
            }
            ita itaVar = (ita) gson.fromJson(strString, ita.class);
            ErrorCollection errorCollection = new ErrorCollection();
            if (itaVar != null && (errors = itaVar.getErrors()) != null) {
                Iterator<T> it = errors.iterator();
                while (it.hasNext()) {
                    errorCollection.addError((Error) it.next());
                }
            }
            return errorCollection;
        } catch (Throwable th) {
            y.i(str, "Unable to construct error collection", th);
            return new ErrorCollection();
        }
    }

    public static final umq M(wrb wrbVar, boolean z) {
        wrbVar.getClass();
        long jE = wrbVar.e();
        vie vieVarA = wrbVar.a();
        String strC = wrbVar.c();
        kqq kqqVar = lqq.Companion;
        String value = wrbVar.f().getValue();
        kqqVar.getClass();
        return new umq(jE, vieVarA, strC, kqq.a(value), wrbVar.b(), wrbVar.d(), z, 0);
    }

    public static final Class N(ClassLoader classLoader, String str) {
        classLoader.getClass();
        str.getClass();
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static boolean O(String str) {
        str.getClass();
        return (str.length() == 0 || AndroidContextPlugin.e.contains(str)) ? false : true;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "member";
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                objArr[0] = "descriptor";
                break;
            case 3:
                objArr[0] = "element";
                break;
            case 5:
                objArr[0] = "field";
                break;
            case 7:
                objArr[0] = "javaClass";
                break;
            default:
                objArr[0] = "fqName";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "recordMethod";
                break;
            case 3:
            case 4:
                objArr[2] = "recordConstructor";
                break;
            case 5:
            case 6:
                objArr[2] = "recordField";
                break;
            case 7:
            case 8:
                objArr[2] = "recordClass";
                break;
            default:
                objArr[2] = "getClassResolvedFromSource";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void b(o7l o7lVar, rwv rwvVar, long j, long j2, ug3 ug3Var, float f2, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            rwvVar = ((vxv) ((wce) rk5Var).n(wxv.a)).b;
        }
        rwv rwvVar2 = rwvVar;
        if ((i2 & 4) != 0) {
            j = ((t05) ((wce) rk5Var).n(u05.a)).f();
        }
        long j3 = j;
        h(o7lVar, rwvVar2, j3, (i2 & 8) != 0 ? u05.b(j3, rk5Var) : j2, (i2 & 16) != 0 ? null : ug3Var, f2, gh5Var, rk5Var, i & 4194302, 0);
    }

    public static final CompassSettings c(xb2 xb2Var) {
        gd5 gd5Var = new gd5();
        gd5Var.a = true;
        gd5Var.b = 8388661;
        gd5Var.c = 4.0f;
        gd5Var.d = 4.0f;
        gd5Var.e = 4.0f;
        gd5Var.f = 4.0f;
        gd5Var.g = 1.0f;
        gd5Var.i = true;
        gd5Var.j = true;
        gd5Var.k = true;
        xb2Var.invoke(gd5Var);
        return new CompassSettings(gd5Var.a, gd5Var.b, gd5Var.c, gd5Var.d, gd5Var.e, gd5Var.f, gd5Var.g, gd5Var.h, gd5Var.i, gd5Var.j, gd5Var.k, gd5Var.l);
    }

    public static final pup d(int i) {
        return new pup(i);
    }

    public static m39 e() {
        return new m39(1.0f, 1.0f);
    }

    public static l61 f(int i, int i2, int i3, int i4) {
        ColorSpace rgb;
        byte b2;
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace rgb2;
        int i5 = (i4 & 4) != 0 ? 0 : i3;
        aut autVar = j05.e;
        oo3.V(i5);
        Bitmap.Config configV = oo3.V(i5);
        if (Intrinsics.f(autVar, autVar)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (Intrinsics.f(autVar, j05.q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (Intrinsics.f(autVar, j05.r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (Intrinsics.f(autVar, j05.o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (Intrinsics.f(autVar, j05.j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (Intrinsics.f(autVar, j05.i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (Intrinsics.f(autVar, j05.t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (Intrinsics.f(autVar, j05.s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (Intrinsics.f(autVar, j05.k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (Intrinsics.f(autVar, j05.l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (Intrinsics.f(autVar, j05.g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (Intrinsics.f(autVar, j05.h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (Intrinsics.f(autVar, j05.f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (Intrinsics.f(autVar, j05.m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (Intrinsics.f(autVar, j05.p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!Intrinsics.f(autVar, j05.n)) {
                if (Build.VERSION.SDK_INT < 34 || (rgb = n7.o(autVar)) == null) {
                    if (autVar != null) {
                        String str = autVar.a;
                        float[] fArrA = autVar.d.a();
                        zn00 zn00Var = autVar.g;
                        if (zn00Var != null) {
                            b2 = 0;
                            transferParameters = new ColorSpace.Rgb.TransferParameters(zn00Var.b, zn00Var.c, zn00Var.d, zn00Var.e, zn00Var.f, zn00Var.g, zn00Var.a);
                        } else {
                            b2 = 0;
                            transferParameters = null;
                        }
                        float[] fArr = autVar.i;
                        if (transferParameters != null) {
                            ColorSpace.Rgb rgb3 = new ColorSpace.Rgb(str, autVar.h, fArrA, transferParameters);
                            if (Float.isNaN(fArr[b2]) || Arrays.equals(rgb3.getTransform(), fArr)) {
                                rgb2 = rgb3;
                            } else {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr2 = autVar.h;
                            final ztt zttVar = autVar.l;
                            final byte b3 = b2;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: i05
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b4 = b3;
                                    Function1 function1 = zttVar;
                                    switch (b4) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) function1.invoke(Double.valueOf(d2))).doubleValue();
                                }
                            };
                            final ztt zttVar2 = autVar.o;
                            final byte b4 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: i05
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b5 = b4;
                                    Function1 function1 = zttVar2;
                                    switch (b5) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) function1.invoke(Double.valueOf(d2))).doubleValue();
                                }
                            }, autVar.e, autVar.f);
                        }
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                }
                return new l61(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configV, true, rgb2));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb2 = rgb;
        return new l61(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configV, true, rgb2));
    }

    public static final void g(jzh jzhVar, Object obj, int i, Object obj2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1439843069);
        int i3 = (wceVar.h(jzhVar) ? 4 : 2) | i2 | (wceVar.h(obj) ? 32 : 16) | (wceVar.f(i) ? 256 : 128) | (wceVar.h(obj2) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ((eju) obj).b(obj2, szr.K(980966366, wceVar, new o74(i, jzhVar, obj2)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh5(jzhVar, obj, i, obj2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0160  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0151  */
    public static final void h(o7l o7lVar, rwv rwvVar, final long j, long j2, ug3 ug3Var, float f2, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        int i3;
        rwv rwvVar2;
        long jB;
        int i4;
        ug3 ug3Var2;
        int i5;
        int i6;
        float f3;
        int i7;
        gh5 gh5Var2;
        boolean z;
        final o7l o7lVar2;
        final rwv rwvVar3;
        final long j3;
        final ug3 ug3Var3;
        final float f4;
        f6s f6sVarE;
        o7l o7lVar3;
        final ug3 ug3Var4;
        long j4;
        final float f5;
        int i8;
        int i9;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(174096871);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                rwvVar2 = rwvVar;
                i3 |= wceVar.h(rwvVar2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (wceVar.g(j)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    jB = j2;
                    int i12 = wceVar.g(jB) ? 2048 : 1024;
                    i3 |= i12;
                } else {
                    jB = j2;
                }
                i3 |= i12;
            } else {
                jB = j2;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    ug3Var2 = ug3Var;
                    if (wceVar.h(ug3Var2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        f3 = f2;
                        if (wceVar.e(f3)) {
                            i7 = 131072;
                        } else {
                            i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i7;
                    }
                    if ((1572864 & i) == 0) {
                        gh5Var2 = gh5Var;
                        if (wceVar.j(gh5Var2)) {
                            i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i8 = 524288;
                        }
                        i3 |= i8;
                    } else {
                        gh5Var2 = gh5Var;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        wceVar.y0();
                        if ((i & 1) != 0 || wceVar.R()) {
                            if (i10 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar;
                            }
                            if (i11 != 0) {
                                rwvVar2 = bb20.k;
                            }
                            if ((i2 & 8) != 0) {
                                jB = u05.b(j, wceVar);
                            }
                            if (i4 != 0) {
                                ug3Var2 = null;
                            }
                            if (i6 != 0) {
                                rwvVar3 = rwvVar2;
                                ug3Var4 = ug3Var2;
                                j4 = jB;
                                f5 = 0.0f;
                                o7lVar2 = o7lVar3;
                            } else {
                                o7lVar2 = o7lVar3;
                            }
                            wceVar.x();
                            bx9 bx9Var = n2a.b;
                            final float f6 = ((fp9) wceVar.n(bx9Var)).b + f5;
                            final gh5 gh5Var3 = gh5Var2;
                            isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var.a(new fp9(f6))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    rk5 rk5Var2 = (rk5) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    wce wceVar2 = (wce) rk5Var2;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f6, wceVar2), ug3Var4, f5);
                                        Object objO0 = wceVar2.o0();
                                        pk5 pk5Var = qk5.a;
                                        if (objO0 == pk5Var) {
                                            objO0 = new o0x((byte) 26);
                                            wceVar2.R0(objO0);
                                        }
                                        o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                                        Unit unit = Unit.a;
                                        Object objO1 = wceVar2.o0();
                                        if (objO1 == pk5Var) {
                                            objO1 = es6.l;
                                            wceVar2.R0(objO1);
                                        }
                                        o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                                        mok mokVarC = rj3.c(jy9.c, true);
                                        int iQ0 = al6.q0(wceVar2);
                                        q2q q2qVarP = wceVar2.P();
                                        o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                                        jk5.j0.getClass();
                                        vuh vuhVar = ik5.b;
                                        wceVar2.J0();
                                        if (wceVar2.U()) {
                                            wceVar2.o(vuhVar);
                                        } else {
                                            wceVar2.U0();
                                        }
                                        h7z.f(wceVar2, mokVarC, ik5.g);
                                        h7z.f(wceVar2, q2qVarP, ik5.f);
                                        wa1 wa1Var = ik5.j;
                                        if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                            u.z(iQ0, wceVar2, iQ0, wa1Var);
                                        }
                                        h7z.f(wceVar2, o7lVarF, ik5.d);
                                        gh5Var3.invoke(wceVar2, 0);
                                        wceVar2.z();
                                    } else {
                                        wceVar2.w0();
                                    }
                                    return Unit.a;
                                }
                            }), wceVar, 56);
                            f4 = f5;
                            ug3Var3 = ug3Var4;
                            j3 = j4;
                        } else {
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                        }
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                        wceVar.x();
                        bx9 bx9Var2 = n2a.b;
                        final float f7 = ((fp9) wceVar.n(bx9Var2)).b + f5;
                        final gh5 gh5Var4 = gh5Var2;
                        isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var2.a(new fp9(f7))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                rk5 rk5Var2 = (rk5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f7, wceVar2), ug3Var4, f5);
                                    Object objO0 = wceVar2.o0();
                                    pk5 pk5Var = qk5.a;
                                    if (objO0 == pk5Var) {
                                        objO0 = new o0x((byte) 26);
                                        wceVar2.R0(objO0);
                                    }
                                    o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                                    Unit unit = Unit.a;
                                    Object objO1 = wceVar2.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = es6.l;
                                        wceVar2.R0(objO1);
                                    }
                                    o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                                    mok mokVarC = rj3.c(jy9.c, true);
                                    int iQ0 = al6.q0(wceVar2);
                                    q2q q2qVarP = wceVar2.P();
                                    o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                                    jk5.j0.getClass();
                                    vuh vuhVar = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.U()) {
                                        wceVar2.o(vuhVar);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, mokVarC, ik5.g);
                                    h7z.f(wceVar2, q2qVarP, ik5.f);
                                    wa1 wa1Var = ik5.j;
                                    if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                        u.z(iQ0, wceVar2, iQ0, wa1Var);
                                    }
                                    h7z.f(wceVar2, o7lVarF, ik5.d);
                                    gh5Var4.invoke(wceVar2, 0);
                                    wceVar2.z();
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar, 56);
                        f4 = f5;
                        ug3Var3 = ug3Var4;
                        j3 = j4;
                    } else {
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        rwvVar3 = rwvVar2;
                        j3 = jB;
                        ug3Var3 = ug3Var2;
                        f4 = f3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: stx
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                f3 = f2;
                if ((1572864 & i) == 0) {
                    gh5Var2 = gh5Var;
                    if (wceVar.j(gh5Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                } else {
                    gh5Var2 = gh5Var;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    }
                    wceVar.x();
                    bx9 bx9Var3 = n2a.b;
                    final float f8 = ((fp9) wceVar.n(bx9Var3)).b + f5;
                    final gh5 gh5Var5 = gh5Var2;
                    isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var3.a(new fp9(f8))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f8, wceVar2), ug3Var4, f5);
                                Object objO0 = wceVar2.o0();
                                pk5 pk5Var = qk5.a;
                                if (objO0 == pk5Var) {
                                    objO0 = new o0x((byte) 26);
                                    wceVar2.R0(objO0);
                                }
                                o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                                Unit unit = Unit.a;
                                Object objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = es6.l;
                                    wceVar2.R0(objO1);
                                }
                                o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                                mok mokVarC = rj3.c(jy9.c, true);
                                int iQ0 = al6.q0(wceVar2);
                                q2q q2qVarP = wceVar2.P();
                                o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.U()) {
                                    wceVar2.o(vuhVar);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, mokVarC, ik5.g);
                                h7z.f(wceVar2, q2qVarP, ik5.f);
                                wa1 wa1Var = ik5.j;
                                if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                    u.z(iQ0, wceVar2, iQ0, wa1Var);
                                }
                                h7z.f(wceVar2, o7lVarF, ik5.d);
                                gh5Var5.invoke(wceVar2, 0);
                                wceVar2.z();
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 56);
                    f4 = f5;
                    ug3Var3 = ug3Var4;
                    j3 = j4;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    rwvVar3 = rwvVar2;
                    j3 = jB;
                    ug3Var3 = ug3Var2;
                    f4 = f3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: stx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            ug3Var2 = ug3Var;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f3 = f2;
                    if (wceVar.e(f3)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    gh5Var2 = gh5Var;
                    if (wceVar.j(gh5Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                } else {
                    gh5Var2 = gh5Var;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    }
                    wceVar.x();
                    bx9 bx9Var4 = n2a.b;
                    final float f9 = ((fp9) wceVar.n(bx9Var4)).b + f5;
                    final gh5 gh5Var6 = gh5Var2;
                    isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var4.a(new fp9(f9))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f9, wceVar2), ug3Var4, f5);
                                Object objO0 = wceVar2.o0();
                                pk5 pk5Var = qk5.a;
                                if (objO0 == pk5Var) {
                                    objO0 = new o0x((byte) 26);
                                    wceVar2.R0(objO0);
                                }
                                o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                                Unit unit = Unit.a;
                                Object objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = es6.l;
                                    wceVar2.R0(objO1);
                                }
                                o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                                mok mokVarC = rj3.c(jy9.c, true);
                                int iQ0 = al6.q0(wceVar2);
                                q2q q2qVarP = wceVar2.P();
                                o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.U()) {
                                    wceVar2.o(vuhVar);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, mokVarC, ik5.g);
                                h7z.f(wceVar2, q2qVarP, ik5.f);
                                wa1 wa1Var = ik5.j;
                                if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                    u.z(iQ0, wceVar2, iQ0, wa1Var);
                                }
                                h7z.f(wceVar2, o7lVarF, ik5.d);
                                gh5Var6.invoke(wceVar2, 0);
                                wceVar2.z();
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 56);
                    f4 = f5;
                    ug3Var3 = ug3Var4;
                    j3 = j4;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    rwvVar3 = rwvVar2;
                    j3 = jB;
                    ug3Var3 = ug3Var2;
                    f4 = f3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: stx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            f3 = f2;
            if ((1572864 & i) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                }
                wceVar.x();
                bx9 bx9Var5 = n2a.b;
                final float f10 = ((fp9) wceVar.n(bx9Var5)).b + f5;
                final gh5 gh5Var7 = gh5Var2;
                isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var5.a(new fp9(f10))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        rk5 rk5Var2 = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                            o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f10, wceVar2), ug3Var4, f5);
                            Object objO0 = wceVar2.o0();
                            pk5 pk5Var = qk5.a;
                            if (objO0 == pk5Var) {
                                objO0 = new o0x((byte) 26);
                                wceVar2.R0(objO0);
                            }
                            o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                            Unit unit = Unit.a;
                            Object objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = es6.l;
                                wceVar2.R0(objO1);
                            }
                            o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                            mok mokVarC = rj3.c(jy9.c, true);
                            int iQ0 = al6.q0(wceVar2);
                            q2q q2qVarP = wceVar2.P();
                            o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.U()) {
                                wceVar2.o(vuhVar);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, mokVarC, ik5.g);
                            h7z.f(wceVar2, q2qVarP, ik5.f);
                            wa1 wa1Var = ik5.j;
                            if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                u.z(iQ0, wceVar2, iQ0, wa1Var);
                            }
                            h7z.f(wceVar2, o7lVarF, ik5.d);
                            gh5Var7.invoke(wceVar2, 0);
                            wceVar2.z();
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, 56);
                f4 = f5;
                ug3Var3 = ug3Var4;
                j3 = j4;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                rwvVar3 = rwvVar2;
                j3 = jB;
                ug3Var3 = ug3Var2;
                f4 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: stx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        rwvVar2 = rwvVar;
        if ((i & 384) == 0) {
            if (wceVar.g(j)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                jB = j2;
                if (wceVar.g(jB)) {
                }
                i3 |= i12;
            } else {
                jB = j2;
            }
            i3 |= i12;
        } else {
            jB = j2;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                ug3Var2 = ug3Var;
                if (wceVar.h(ug3Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f3 = f2;
                    if (wceVar.e(f3)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    gh5Var2 = gh5Var;
                    if (wceVar.j(gh5Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                } else {
                    gh5Var2 = gh5Var;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if (i11 != 0) {
                            rwvVar2 = bb20.k;
                        }
                        if ((i2 & 8) != 0) {
                            jB = u05.b(j, wceVar);
                        }
                        if (i4 != 0) {
                            ug3Var2 = null;
                        }
                        if (i6 != 0) {
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = 0.0f;
                            o7lVar2 = o7lVar3;
                        } else {
                            o7lVar2 = o7lVar3;
                            rwvVar3 = rwvVar2;
                            ug3Var4 = ug3Var2;
                            j4 = jB;
                            f5 = f3;
                        }
                    }
                    wceVar.x();
                    bx9 bx9Var6 = n2a.b;
                    final float f11 = ((fp9) wceVar.n(bx9Var6)).b + f5;
                    final gh5 gh5Var8 = gh5Var2;
                    isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var6.a(new fp9(f11))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f11, wceVar2), ug3Var4, f5);
                                Object objO0 = wceVar2.o0();
                                pk5 pk5Var = qk5.a;
                                if (objO0 == pk5Var) {
                                    objO0 = new o0x((byte) 26);
                                    wceVar2.R0(objO0);
                                }
                                o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                                Unit unit = Unit.a;
                                Object objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = es6.l;
                                    wceVar2.R0(objO1);
                                }
                                o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                                mok mokVarC = rj3.c(jy9.c, true);
                                int iQ0 = al6.q0(wceVar2);
                                q2q q2qVarP = wceVar2.P();
                                o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.U()) {
                                    wceVar2.o(vuhVar);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, mokVarC, ik5.g);
                                h7z.f(wceVar2, q2qVarP, ik5.f);
                                wa1 wa1Var = ik5.j;
                                if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                    u.z(iQ0, wceVar2, iQ0, wa1Var);
                                }
                                h7z.f(wceVar2, o7lVarF, ik5.d);
                                gh5Var8.invoke(wceVar2, 0);
                                wceVar2.z();
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 56);
                    f4 = f5;
                    ug3Var3 = ug3Var4;
                    j3 = j4;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    rwvVar3 = rwvVar2;
                    j3 = jB;
                    ug3Var3 = ug3Var2;
                    f4 = f3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: stx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            f3 = f2;
            if ((1572864 & i) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                }
                wceVar.x();
                bx9 bx9Var7 = n2a.b;
                final float f12 = ((fp9) wceVar.n(bx9Var7)).b + f5;
                final gh5 gh5Var9 = gh5Var2;
                isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var7.a(new fp9(f12))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        rk5 rk5Var2 = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                            o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f12, wceVar2), ug3Var4, f5);
                            Object objO0 = wceVar2.o0();
                            pk5 pk5Var = qk5.a;
                            if (objO0 == pk5Var) {
                                objO0 = new o0x((byte) 26);
                                wceVar2.R0(objO0);
                            }
                            o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                            Unit unit = Unit.a;
                            Object objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = es6.l;
                                wceVar2.R0(objO1);
                            }
                            o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                            mok mokVarC = rj3.c(jy9.c, true);
                            int iQ0 = al6.q0(wceVar2);
                            q2q q2qVarP = wceVar2.P();
                            o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.U()) {
                                wceVar2.o(vuhVar);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, mokVarC, ik5.g);
                            h7z.f(wceVar2, q2qVarP, ik5.f);
                            wa1 wa1Var = ik5.j;
                            if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                u.z(iQ0, wceVar2, iQ0, wa1Var);
                            }
                            h7z.f(wceVar2, o7lVarF, ik5.d);
                            gh5Var9.invoke(wceVar2, 0);
                            wceVar2.z();
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, 56);
                f4 = f5;
                ug3Var3 = ug3Var4;
                j3 = j4;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                rwvVar3 = rwvVar2;
                j3 = jB;
                ug3Var3 = ug3Var2;
                f4 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: stx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 24576;
        ug3Var2 = ug3Var;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                f3 = f2;
                if (wceVar.e(f3)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if (i11 != 0) {
                        rwvVar2 = bb20.k;
                    }
                    if ((i2 & 8) != 0) {
                        jB = u05.b(j, wceVar);
                    }
                    if (i4 != 0) {
                        ug3Var2 = null;
                    }
                    if (i6 != 0) {
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = 0.0f;
                        o7lVar2 = o7lVar3;
                    } else {
                        o7lVar2 = o7lVar3;
                        rwvVar3 = rwvVar2;
                        ug3Var4 = ug3Var2;
                        j4 = jB;
                        f5 = f3;
                    }
                }
                wceVar.x();
                bx9 bx9Var8 = n2a.b;
                final float f13 = ((fp9) wceVar.n(bx9Var8)).b + f5;
                final gh5 gh5Var10 = gh5Var2;
                isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var8.a(new fp9(f13))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        rk5 rk5Var2 = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                            o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f13, wceVar2), ug3Var4, f5);
                            Object objO0 = wceVar2.o0();
                            pk5 pk5Var = qk5.a;
                            if (objO0 == pk5Var) {
                                objO0 = new o0x((byte) 26);
                                wceVar2.R0(objO0);
                            }
                            o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                            Unit unit = Unit.a;
                            Object objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = es6.l;
                                wceVar2.R0(objO1);
                            }
                            o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                            mok mokVarC = rj3.c(jy9.c, true);
                            int iQ0 = al6.q0(wceVar2);
                            q2q q2qVarP = wceVar2.P();
                            o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.U()) {
                                wceVar2.o(vuhVar);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, mokVarC, ik5.g);
                            h7z.f(wceVar2, q2qVarP, ik5.f);
                            wa1 wa1Var = ik5.j;
                            if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                                u.z(iQ0, wceVar2, iQ0, wa1Var);
                            }
                            h7z.f(wceVar2, o7lVarF, ik5.d);
                            gh5Var10.invoke(wceVar2, 0);
                            wceVar2.z();
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, 56);
                f4 = f5;
                ug3Var3 = ug3Var4;
                j3 = j4;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                rwvVar3 = rwvVar2;
                j3 = jB;
                ug3Var3 = ug3Var2;
                f4 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: stx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        f3 = f2;
        if ((1572864 & i) == 0) {
            gh5Var2 = gh5Var;
            if (wceVar.j(gh5Var2)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if (i11 != 0) {
                    rwvVar2 = bb20.k;
                }
                if ((i2 & 8) != 0) {
                    jB = u05.b(j, wceVar);
                }
                if (i4 != 0) {
                    ug3Var2 = null;
                }
                if (i6 != 0) {
                    rwvVar3 = rwvVar2;
                    ug3Var4 = ug3Var2;
                    j4 = jB;
                    f5 = 0.0f;
                    o7lVar2 = o7lVar3;
                } else {
                    o7lVar2 = o7lVar3;
                    rwvVar3 = rwvVar2;
                    ug3Var4 = ug3Var2;
                    j4 = jB;
                    f5 = f3;
                }
            } else {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if (i11 != 0) {
                    rwvVar2 = bb20.k;
                }
                if ((i2 & 8) != 0) {
                    jB = u05.b(j, wceVar);
                }
                if (i4 != 0) {
                    ug3Var2 = null;
                }
                if (i6 != 0) {
                    rwvVar3 = rwvVar2;
                    ug3Var4 = ug3Var2;
                    j4 = jB;
                    f5 = 0.0f;
                    o7lVar2 = o7lVar3;
                } else {
                    o7lVar2 = o7lVar3;
                    rwvVar3 = rwvVar2;
                    ug3Var4 = ug3Var2;
                    j4 = jB;
                    f5 = f3;
                }
            }
            wceVar.x();
            bx9 bx9Var9 = n2a.b;
            final float f14 = ((fp9) wceVar.n(bx9Var9)).b + f5;
            final gh5 gh5Var11 = gh5Var2;
            isg.c(new cor[]{wa6.a.a(new vz4(j4)), bx9Var9.a(new fp9(f14))}, szr.K(-2004281689, wceVar, new Function2() { // from class: rtx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        o7l o7lVarJ = eo1.J(o7lVar2, rwvVar3, eo1.K(j, (mm8) wceVar2.n(n2a.a), f14, wceVar2), ug3Var4, f5);
                        Object objO0 = wceVar2.o0();
                        pk5 pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = new o0x((byte) 26);
                            wceVar2.R0(objO0);
                        }
                        o7l o7lVarC = yhv.c(o7lVarJ, false, (Function1) objO0);
                        Unit unit = Unit.a;
                        Object objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = es6.l;
                            wceVar2.R0(objO1);
                        }
                        o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) objO1);
                        mok mokVarC = rj3.c(jy9.c, true);
                        int iQ0 = al6.q0(wceVar2);
                        q2q q2qVarP = wceVar2.P();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarA);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.U()) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC, ik5.g);
                        h7z.f(wceVar2, q2qVarP, ik5.f);
                        wa1 wa1Var = ik5.j;
                        if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                            u.z(iQ0, wceVar2, iQ0, wa1Var);
                        }
                        h7z.f(wceVar2, o7lVarF, ik5.d);
                        gh5Var11.invoke(wceVar2, 0);
                        wceVar2.z();
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 56);
            f4 = f5;
            ug3Var3 = ug3Var4;
            j3 = j4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            rwvVar3 = rwvVar2;
            j3 = jB;
            ug3Var3 = ug3Var2;
            f4 = f3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: stx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eo1.h(o7lVar2, rwvVar3, j, j3, ug3Var3, f4, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(final Function0 function0, final o7l o7lVar, final boolean z, final rwv rwvVar, final long j, final long j2, final float f2, final lgl lglVar, final gh5 gh5Var, rk5 rk5Var, final int i) {
        Function0 function1;
        int i2;
        boolean z2;
        long j3;
        lgl lglVar2;
        gh5 gh5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2141308794);
        if ((i & 6) == 0) {
            function1 = function0;
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i2 |= wceVar.i(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(rwvVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            j3 = j;
            i2 |= wceVar.g(j3) ? 16384 : 8192;
        } else {
            j3 = j;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.e(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            lglVar2 = lglVar;
            i2 |= wceVar.h(lglVar2) ? 67108864 : 33554432;
        } else {
            lglVar2 = lglVar;
        }
        if ((805306368 & i) == 0) {
            gh5Var2 = gh5Var;
            i2 |= wceVar.j(gh5Var2) ? 536870912 : 268435456;
        } else {
            gh5Var2 = gh5Var;
        }
        if (wceVar.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            bx9 bx9Var = n2a.b;
            final float f3 = ((fp9) wceVar.n(bx9Var)).b + f2;
            final Function0 function2 = function1;
            final boolean z3 = z2;
            final lgl lglVar3 = lglVar2;
            final gh5 gh5Var3 = gh5Var2;
            final long j4 = j3;
            isg.c(new cor[]{wa6.a.a(new vz4(j2)), bx9Var.a(new fp9(f3))}, szr.K(-1766606150, wceVar, new Function2() { // from class: ptx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        bx9 bx9Var2 = lvg.a;
                        o7l o7lVarB = b.b(eo1.J(o7lVar.d(q4l.c), rwvVar, eo1.K(j4, (mm8) wceVar2.n(n2a.a), f3, wceVar2), null, f2), lglVar3, kut.a(7, 0L, false), z3, null, null, function2, 24);
                        mok mokVarC = rj3.c(jy9.c, true);
                        int iQ0 = al6.q0(wceVar2);
                        q2q q2qVarP = wceVar2.P();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarB);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.U()) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC, ik5.g);
                        h7z.f(wceVar2, q2qVarP, ik5.f);
                        wa1 wa1Var = ik5.j;
                        if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                            u.z(iQ0, wceVar2, iQ0, wa1Var);
                        }
                        h7z.f(wceVar2, o7lVarF, ik5.d);
                        gh5Var3.invoke(wceVar2, 0);
                        wceVar2.z();
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: qtx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eo1.i(function0, o7lVar, z, rwvVar, j, j2, f2, lglVar, gh5Var, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static String j(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i = 0;
        for (byte b2 : bArr) {
            char[] cArr2 = d;
            cArr[i] = cArr2[(b2 & 255) >>> 4];
            cArr[i + 1] = cArr2[b2 & 15];
            i += 2;
        }
        return new String(cArr);
    }

    public static String k(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i = 0; i < length; i++) {
            int i2 = (bArr[i] & 240) >>> 4;
            char[] cArr = c;
            sb.append(cArr[i2]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public static qvu l(Callable callable) {
        try {
            Object objCall = callable.call();
            cn1.d0(objCall, "Scheduler Callable result can't be null");
            return (qvu) objCall;
        } catch (Throwable th) {
            throw jza.d(th);
        }
    }

    public static final xdd m(ycd ycdVar, String str, String str2) {
        ycdVar.getClass();
        return new xdd(ycdVar, new rta(str, str2, null), (byte) 1);
    }

    public static void n(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static final qin o(qgn qgnVar) {
        return new qin(qgnVar, new cjd(new m1e(HttpConstants.CR)), (byte) 0);
    }

    public static final qin p(qgn qgnVar) {
        qgnVar.getClass();
        byte b2 = 0;
        return new qin(new qin(qgnVar.q(new k8c(new m1e((byte) 11), (byte) 24)), new f5e(kyi.class), b2), new k8c(new m1e((byte) 12), (byte) 25), b2);
    }

    public static final ged q(ycd ycdVar, int i) {
        if (i >= 0) {
            return new ged(ycdVar, i);
        }
        wg3.l(fbu.f(i, "Drop count should be non-negative, but had "));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 r(add addVar, Object obj, Object obj2, yk6 yk6Var) {
        ked kedVar;
        if (yk6Var instanceof ked) {
            kedVar = (ked) yk6Var;
            int i = kedVar.j;
            if ((i & Level.ALL_INT) != 0) {
                kedVar.j = i - Level.ALL_INT;
            } else {
                kedVar = new ked(yk6Var);
            }
        } else {
            kedVar = new ked(yk6Var);
        }
        Object obj3 = kedVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kedVar.j;
        if (i2 == 0) {
            hzg.W(obj3);
            kedVar.h = obj2;
            kedVar.j = 1;
            if (addVar.emit(obj, kedVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = kedVar.h;
            hzg.W(obj3);
        }
        throw new AbortFlowException(obj2);
    }

    public static usk s(String str) {
        str.getClass();
        Matcher matcher = usk.e.matcher(str);
        if (!matcher.lookingAt()) {
            wg3.l(fbu.d('\"', "No subtype found for: \"", str));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strGroup.toLowerCase(locale);
        lowerCase.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        String lowerCase2 = strGroup2.toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = usk.f.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                i1f.l("Parameter is not formatted correctly: \"", str.substring(iEnd), "\" for: \"", str, 34);
                return null;
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (c.t(strGroup4, "'", false) && c.m(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = d6e.g(1, 1, strGroup4);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new usk(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
    }

    public static final int t(Bitmap bitmap) {
        int i;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i = 2;
                } else {
                    i = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
                }
                return height * i;
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap.Config config2 = bitmap.getConfig();
        sb.append(" [");
        sb.append(width);
        sb.append(" x ");
        sb.append(height2);
        sb.append("] + ");
        sb.append(config2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final qok u(mzh mzhVar, int i, long j, rzo rzoVar, long j2, lbo lboVar, ja3 ja3Var, huh huhVar, int i2, jgl jglVar) {
        List list;
        Object objE = rzoVar.e(i);
        List list2 = (List) jglVar.b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List listA = mzhVar.a(i);
            int size = listA.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((znk) listA.get(i3)).S(j));
            }
            jglVar.i(i, arrayList);
            list = arrayList;
        }
        return new qok(i, i2, list, j2, objE, lboVar, ja3Var, huhVar);
    }

    public static wpw v() {
        return (wpw) cqw.b.f();
    }

    public static zn1 w() {
        zn1 zn1Var;
        synchronized (ao1.c()) {
            zn1Var = null;
            if (!qp6.a.contains(ao1.class)) {
                try {
                    zn1Var = ao1.d;
                } catch (Throwable th) {
                    qp6.a(ao1.class, th);
                }
            }
        }
        return zn1Var;
    }

    public static d0r x(String str) {
        str.getClass();
        return new d0r("map_data_".concat(str));
    }

    public static final Object y(whv whvVar, liv livVar) {
        Object objG = whvVar.b.g(livVar);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static void z() {
        synchronized (ao1.c()) {
            if (ao1.b() != null) {
                return;
            }
            byte b2 = 1;
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!qp6.a.contains(ao1.class)) {
                try {
                    ao1.c = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    qp6.a(ao1.class, th);
                }
            }
            Unit unit = Unit.a;
            en1 en1Var = new en1(b2);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = ao1.b();
            if (scheduledThreadPoolExecutorB != null) {
                scheduledThreadPoolExecutorB.scheduleAtFixedRate(en1Var, 0L, 86400L, TimeUnit.SECONDS);
            } else {
                k530.f("Required value was null.");
            }
        }
    }
}
