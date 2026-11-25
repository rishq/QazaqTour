package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class uq50 {
    public static final xpu c;
    public static final ypu d;
    public static final gh5 a = new gh5(false, -1196928154, new vh5(3));
    public static final pq8 b = new pq8("NO_OWNER", (byte) 4);
    public static final ga6 e = new ga6();
    public static final j5d f = new j5d();

    static {
        byte b2 = 0;
        c = new xpu(b2);
        d = new ypu(b2);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    public static final InetAddress A(int i, int i2, String str) {
        int i3;
        int i4;
        int iR;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i5 < i2) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2 && c.s(i5, false, str, "::")) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                i7 = i6;
                if (i9 == i2) {
                    break;
                }
                i8 = i9;
                i3 = 0;
                i5 = i8;
                while (i5 < i2) {
                    iR = ua20.r(str.charAt(i5));
                    if (iR != -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iR;
                    i5++;
                }
                i4 = i5 - i8;
                return i4 == 0 ? null : null;
            }
            if (i6 != 0) {
                if (!c.s(i5, false, str, ServerSentEventKt.COLON)) {
                    if (!c.s(i5, false, str, ".")) {
                        return null;
                    }
                    int i10 = i6 - 2;
                    int i11 = i10;
                    while (i8 < i2) {
                        if (i11 == 16) {
                            return null;
                        }
                        if (i11 != i10) {
                            if (str.charAt(i8) != '.') {
                                return null;
                            }
                            i8++;
                        }
                        int i12 = 0;
                        int i13 = i8;
                        while (i13 < i2) {
                            char cCharAt = str.charAt(i13);
                            if (Intrinsics.g(cCharAt, 48) < 0 || Intrinsics.g(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i12 == 0 && i8 != i13) || (i12 = ((i12 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i13++;
                        }
                        if (i13 - i8 == 0) {
                            return null;
                        }
                        bArr[i11] = (byte) i12;
                        i11++;
                        i8 = i13;
                    }
                    if (i11 != i6 + 2) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i5++;
            }
            i8 = i5;
            i3 = 0;
            i5 = i8;
            while (i5 < i2) {
                iR = ua20.r(str.charAt(i5));
                if (iR != -1) {
                    break;
                }
                i3 = (i3 << 4) + iR;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 == 0 && i4 <= 4) {
                int i14 = i6 + 1;
                bArr[i6] = (byte) (255 & (i3 >>> 8));
                i6 += 2;
                bArr[i14] = (byte) (i3 & 255);
            }
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            int i15 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final Object B(add addVar, ycd ycdVar, Continuation continuation) throws Throwable {
        cn1.L(addVar);
        Object objCollect = ycdVar.collect(addVar, continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    public static final void C(iqu iquVar) {
        k7i k7iVarB = iquVar.getLifecycle().b();
        if (k7iVarB != k7i.INITIALIZED && k7iVarB != k7i.CREATED) {
            k530.l("Failed requirement.");
            return;
        }
        fqu savedStateRegistry = iquVar.getSavedStateRegistry();
        savedStateRegistry.getClass();
        if (savedStateRegistry.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            bqu bquVar = new bqu(iquVar.getSavedStateRegistry(), (ol20) iquVar);
            fqu savedStateRegistry2 = iquVar.getSavedStateRegistry();
            savedStateRegistry2.getClass();
            savedStateRegistry2.a.g("androidx.lifecycle.internal.SavedStateHandlesProvider", bquVar);
            iquVar.getLifecycle().a(new yis(bquVar, (byte) 2));
        }
    }

    public static final boolean D(long j, long j2) {
        return j == j2;
    }

    public static ch8 E() {
        return new ch8(new i62());
    }

    public static final long F(long j, float f2, int i, boolean z) {
        int iH = ((z || i == 2 || i == 4 || i == 5) && b96.d(j)) ? b96.h(j) : Integer.MAX_VALUE;
        if (b96.j(j) != iH) {
            iH = ixr.d(hzg.h(f2), b96.j(j), iH);
        }
        return a930.D(0, iH, 0, b96.g(j));
    }

    public static final Object G(Object obj) {
        if (obj instanceof JSONObject) {
            return m0((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof BigDecimal) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if (Intrinsics.f(obj, JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(G(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static final zis H(idq idqVar, int i, uo00 uo00Var, eny enyVar, boolean z, int i2) {
        zis zisVarC = enyVar != null ? enyVar.c(uo00Var.b.e(i)) : zis.e;
        int iN = idqVar.N(2.0f);
        float f2 = zisVarC.a;
        return zis.b(zisVarC, z ? (i2 - f2) - iN : f2, z ? i2 - f2 : iN + f2, 0.0f, 10);
    }

    public static final d74 I(Continuation continuation) {
        Unsafe unsafe;
        d74 d74Var;
        d74 d74Var2;
        if (!(continuation instanceof ji9)) {
            return new d74(1, continuation);
        }
        ji9 ji9Var = (ji9) continuation;
        pq8 pq8Var = al6.k;
        long j = ji9.i;
        loop0: while (true) {
            unsafe = rp.a;
            Object objectVolatile = unsafe.getObjectVolatile(ji9Var, j);
            d74Var = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ji9Var, j, pq8Var);
                d74Var2 = null;
                break;
            }
            if (objectVolatile instanceof d74) {
                do {
                    unsafe = rp.a;
                    if (unsafe.compareAndSwapObject(ji9Var, ji9.i, objectVolatile, pq8Var)) {
                        d74Var2 = (d74) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ji9Var, j) == objectVolatile);
            } else if (objectVolatile != pq8Var && !(objectVolatile instanceof Throwable)) {
                lr6.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (d74Var2 != null) {
            long j2 = d74.j;
            Object objectVolatile2 = unsafe.getObjectVolatile(d74Var2, j2);
            if (!(objectVolatile2 instanceof ef5) || ((ef5) objectVolatile2).d == null) {
                unsafe.putIntVolatile(d74Var2, d74.h, 536870911);
                unsafe.putObjectVolatile(d74Var2, j2, jd.b);
                d74Var = d74Var2;
            } else {
                d74Var2.l();
            }
            if (d74Var != null) {
                return d74Var;
            }
        }
        return new d74(2, continuation);
    }

    public static final gdu J(znk znkVar) {
        Object objR = znkVar.r();
        if (objR instanceof gdu) {
            return (gdu) objR;
        }
        return null;
    }

    public static final cqu K(ol20 ol20Var) {
        s0f s0fVarE = dbu.e(ol20Var, new wpu(), 4);
        return (cqu) ((euw) s0fVarE.c).l(tos.a.b(cqu.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final float L(gdu gduVar) {
        if (gduVar != null) {
            return gduVar.a;
        }
        return 0.0f;
    }

    public static dkg M(yu9 yu9Var, y2t y2tVar, int i) {
        if ((i & 2) != 0) {
            y2tVar = y2t.Restart;
        }
        return new dkg(yu9Var, y2tVar, 0L);
    }

    public static final oih N(Function1 function1) {
        nih nihVar = new nih();
        function1.invoke(nihVar);
        return new oih(nihVar);
    }

    public static final y1x O(ycd ycdVar, to6 to6Var) {
        return ln1.f0(to6Var, null, null, new ra0((Object) ycdVar, (Continuation) null, (byte) 4), 3);
    }

    public static final long P(float f2, long j, long j2) {
        u3o u3oVar = j05.x;
        long jB = vz4.b(j, u3oVar);
        long jB2 = vz4.b(j2, u3oVar);
        float fD = vz4.d(jB);
        float fH = vz4.h(jB);
        float fG = vz4.g(jB);
        float fE = vz4.e(jB);
        float fD2 = vz4.d(jB2);
        float fH2 = vz4.h(jB2);
        float fG2 = vz4.g(jB2);
        float fE2 = vz4.e(jB2);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return vz4.b(i(p45.V(fH, fH2, f2), p45.V(fG, fG2, f2), p45.V(fE, fE2, f2), p45.V(fD, fD2, f2), u3oVar), vz4.f(j2));
    }

    public static final fzq Q(Function2 function2, Function1 function1) {
        ee1 ee1Var = new ee1(function2, (byte) 1);
        p310.e(1, function1);
        return new fzq(ee1Var, function1, (byte) 19);
    }

    public static final float R(long j) {
        h05 h05VarF = vz4.f(j);
        if (!p45.E(h05VarF.b, 12884901888L)) {
            fmg.a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) p45.h0(h05VarF.b)));
        }
        wtt wttVar = ((aut) h05VarF).p;
        double dC = wttVar.c(vz4.h(j));
        float fC = (float) ((wttVar.c(vz4.e(j)) * 0.0722d) + (wttVar.c(vz4.g(j)) * 0.7152d) + (dC * 0.2126d));
        if (fC < 0.0f) {
            fC = 0.0f;
        }
        if (fC > 1.0f) {
            return 1.0f;
        }
        return fC;
    }

    public static final o7l T(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new qld(function1));
    }

    public static final String V(int i, int i2, Object[] objArr, rk5 rk5Var) {
        return ((Resources) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.c)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static void W(ViewGroup viewGroup, float f2) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof bmk) {
            ((bmk) background).l(f2);
        }
    }

    public static void X(View view, bmk bmkVar) {
        o2a o2aVar = bmkVar.b.b;
        if (o2aVar == null || !o2aVar.a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = tj20.a;
            elevation += ((View) parent).getElevation();
        }
        amk amkVar = bmkVar.b;
        if (amkVar.l != elevation) {
            amkVar.l = elevation;
            bmkVar.r();
        }
    }

    public static void Y(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof bmk) {
            X(viewGroup, (bmk) background);
        }
    }

    public static final long Z(long j, float f2) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f2);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f2);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0151  */
    /* JADX WARN: Code duplicated, block: B:106:0x0158  */
    /* JADX WARN: Code duplicated, block: B:109:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0167  */
    /* JADX WARN: Code duplicated, block: B:112:0x016c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0170  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181  */
    /* JADX WARN: Code duplicated, block: B:121:0x0186  */
    /* JADX WARN: Code duplicated, block: B:122:0x0188  */
    /* JADX WARN: Code duplicated, block: B:124:0x018e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0197  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:86:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:93:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    /* JADX WARN: Code duplicated, block: B:97:0x013a  */
    public static final long a(float f2, float f3, float f4, float f5, h05 h05Var) {
        int i;
        int i2;
        int i3;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f6;
        if (h05Var.c()) {
            float f7 = f5 < 0.0f ? 0.0f : f5;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i20 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i21 = i20 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i22 = i21 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
            f6 = f4 >= 0.0f ? f4 : 0.0f;
            float f10 = f6 <= 1.0f ? f6 : 1.0f;
            k610 k610Var = l610.c;
            long j = ((long) (i22 | ((int) ((f10 * 255.0f) + 0.5f)))) << 32;
            int i23 = vz4.k;
            return j;
        }
        int i24 = h05Var.c;
        if (i24 == -1) {
            fmg.a("Unknown color space, please use a color space in ColorSpaces");
        }
        int i25 = 0;
        float fB3 = h05Var.b(0);
        float fA3 = h05Var.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i26 = iFloatToRawIntBits3 >>> 31;
        int i27 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i28 = iFloatToRawIntBits3 & 8388607;
        if (i27 == 255) {
            i2 = i28 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i27 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else {
                if (i > 0) {
                    int i29 = i28 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i3 = (((i << 10) | i29) + 1) | (i26 << 15);
                    } else {
                        i2 = i29;
                    }
                    short s = (short) i3;
                    fB = h05Var.b(1);
                    fA = h05Var.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i4 = iFloatToRawIntBits >>> 31;
                    i5 = (iFloatToRawIntBits >>> 23) & 255;
                    i6 = iFloatToRawIntBits & 8388607;
                    if (i5 == 255) {
                        if (i6 != 0) {
                            i9 = 512;
                        } else {
                            i9 = 0;
                        }
                        i7 = 31;
                    } else {
                        i7 = i5 - 112;
                        if (i7 >= 31) {
                            i9 = 0;
                            i7 = 49;
                        } else {
                            if (i7 <= 0) {
                                i8 = i6 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                                } else {
                                    i9 = i8;
                                }
                                short s2 = (short) i10;
                                fB2 = h05Var.b(2);
                                fA2 = h05Var.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i12 = iFloatToRawIntBits2 >>> 31;
                                i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i14 = 8388607 & iFloatToRawIntBits2;
                                if (i13 == 255) {
                                    i17 = i14 != 0 ? 512 : 0;
                                    i25 = 31;
                                } else {
                                    i15 = i13 - 112;
                                    if (i15 >= 31) {
                                        i17 = 0;
                                        i25 = 49;
                                    } else {
                                        if (i15 <= 0) {
                                            i16 = i14 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                            } else {
                                                i17 = i16;
                                                i25 = i15;
                                            }
                                            short s3 = (short) i18;
                                            f6 = f5 >= 0.0f ? f5 : 0.0f;
                                            long j2 = (((long) i24) & 63) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((65535 & ((long) s3)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            k610 k610Var2 = l610.c;
                                            int i30 = vz4.k;
                                            return j2;
                                        }
                                        if (i15 >= -10) {
                                            i19 = (i14 | 8388608) >> (1 - i15);
                                            if ((i19 & 4096) != 0) {
                                                i19 += 8192;
                                            }
                                            i17 = i19 >> 13;
                                        } else {
                                            i17 = 0;
                                        }
                                    }
                                }
                                i18 = i17 | (i12 << 15) | (i25 << 10);
                                short s4 = (short) i18;
                                if (f5 >= 0.0f) {
                                }
                                long j3 = (((long) i24) & 63) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((65535 & ((long) s4)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                k610 k610Var3 = l610.c;
                                int i31 = vz4.k;
                                return j3;
                            }
                            if (i7 >= -10) {
                                i11 = (i6 | 8388608) >> (1 - i7);
                                if ((i11 & 4096) != 0) {
                                    i11 += 8192;
                                }
                                i9 = i11 >> 13;
                                i7 = 0;
                            } else {
                                i9 = 0;
                                i7 = 0;
                            }
                        }
                    }
                    i10 = i9 | (i4 << 15) | (i7 << 10);
                    short s5 = (short) i10;
                    fB2 = h05Var.b(2);
                    fA2 = h05Var.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i17 = i14 != 0 ? 512 : 0;
                        i25 = 31;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i17 = 0;
                            i25 = 49;
                        } else {
                            if (i15 <= 0) {
                                i16 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                } else {
                                    i17 = i16;
                                    i25 = i15;
                                }
                                short s6 = (short) i18;
                                if (f5 >= 0.0f) {
                                }
                                long j4 = (((long) i24) & 63) | ((((long) s) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s6)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                k610 k610Var4 = l610.c;
                                int i32 = vz4.k;
                                return j4;
                            }
                            if (i15 >= -10) {
                                i19 = (i14 | 8388608) >> (1 - i15);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                            } else {
                                i17 = 0;
                            }
                        }
                    }
                    i18 = i17 | (i12 << 15) | (i25 << 10);
                    short s7 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j5 = (((long) i24) & 63) | ((((long) s) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((65535 & ((long) s7)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    k610 k610Var5 = l610.c;
                    int i33 = vz4.k;
                    return j5;
                }
                if (i >= -10) {
                    int i34 = (i28 | 8388608) >> (1 - i);
                    if ((i34 & 4096) != 0) {
                        i34 += 8192;
                    }
                    i2 = i34 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        i3 = i2 | (i26 << 15) | (i << 10);
        short s8 = (short) i3;
        fB = h05Var.b(1);
        fA = h05Var.a(1);
        if (f3 >= fB) {
            fB = f3;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i4 = iFloatToRawIntBits >>> 31;
        i5 = (iFloatToRawIntBits >>> 23) & 255;
        i6 = iFloatToRawIntBits & 8388607;
        if (i5 == 255) {
            if (i6 != 0) {
                i9 = 512;
            } else {
                i9 = 0;
            }
            i7 = 31;
        } else {
            i7 = i5 - 112;
            if (i7 >= 31) {
                i9 = 0;
                i7 = 49;
            } else {
                if (i7 <= 0) {
                    i8 = i6 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                    } else {
                        i9 = i8;
                    }
                    short s9 = (short) i10;
                    fB2 = h05Var.b(2);
                    fA2 = h05Var.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i17 = i14 != 0 ? 512 : 0;
                        i25 = 31;
                    } else {
                        i15 = i13 - 112;
                        if (i15 >= 31) {
                            i17 = 0;
                            i25 = 49;
                        } else {
                            if (i15 <= 0) {
                                i16 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                                } else {
                                    i17 = i16;
                                    i25 = i15;
                                }
                                short s10 = (short) i18;
                                if (f5 >= 0.0f) {
                                }
                                long j6 = (((long) i24) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s10)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                k610 k610Var6 = l610.c;
                                int i35 = vz4.k;
                                return j6;
                            }
                            if (i15 >= -10) {
                                i19 = (i14 | 8388608) >> (1 - i15);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                            } else {
                                i17 = 0;
                            }
                        }
                    }
                    i18 = i17 | (i12 << 15) | (i25 << 10);
                    short s11 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j7 = (((long) i24) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s11)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    k610 k610Var7 = l610.c;
                    int i36 = vz4.k;
                    return j7;
                }
                if (i7 >= -10) {
                    i11 = (i6 | 8388608) >> (1 - i7);
                    if ((i11 & 4096) != 0) {
                        i11 += 8192;
                    }
                    i9 = i11 >> 13;
                    i7 = 0;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
            }
        }
        i10 = i9 | (i4 << 15) | (i7 << 10);
        short s12 = (short) i10;
        fB2 = h05Var.b(2);
        fA2 = h05Var.a(2);
        if (f4 >= fB2) {
            fB2 = f4;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i12 = iFloatToRawIntBits2 >>> 31;
        i13 = (iFloatToRawIntBits2 >>> 23) & 255;
        i14 = 8388607 & iFloatToRawIntBits2;
        if (i13 == 255) {
            i17 = i14 != 0 ? 512 : 0;
            i25 = 31;
        } else {
            i15 = i13 - 112;
            if (i15 >= 31) {
                i17 = 0;
                i25 = 49;
            } else {
                if (i15 <= 0) {
                    i16 = i14 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i15 << 10) | i16) + 1) | (i12 << 15);
                    } else {
                        i17 = i16;
                        i25 = i15;
                    }
                    short s13 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j8 = (((long) i24) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s13)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    k610 k610Var8 = l610.c;
                    int i37 = vz4.k;
                    return j8;
                }
                if (i15 >= -10) {
                    i19 = (i14 | 8388608) >> (1 - i15);
                    if ((i19 & 4096) != 0) {
                        i19 += 8192;
                    }
                    i17 = i19 >> 13;
                } else {
                    i17 = 0;
                }
            }
        }
        i18 = i17 | (i12 << 15) | (i25 << 10);
        short s14 = (short) i18;
        if (f5 >= 0.0f) {
        }
        long j9 = (((long) i24) & 63) | ((((long) s8) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        k610 k610Var9 = l610.c;
        int i38 = vz4.k;
        return j9;
    }

    public static opw a0() {
        return new opw(0);
    }

    public static final long b(int i) {
        long j = i;
        k610 k610Var = l610.c;
        long j2 = j << 32;
        int i2 = vz4.k;
        return j2;
    }

    public static qzw b0(float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new qzw(1.0f, f2, obj);
    }

    public static final long c(long j) {
        long j2 = j << 32;
        k610 k610Var = l610.c;
        int i = vz4.k;
        return j2;
    }

    public static final String c0(int i, Object[] objArr, rk5 rk5Var) {
        return ((Resources) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static long d(int i, int i2, int i3) {
        return b(((i & 255) << 16) | (-16777216) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final String d0(rk5 rk5Var, int i) {
        return ((Resources) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.c)).getString(i);
    }

    public static final void e(z2v z2vVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-334130140);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(z2vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(48.0f) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ftu((byte) 10);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarB = yhv.b(l7lVar, (Function1) objO0);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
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
            o7l o7lVarC = phw.c(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.N());
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = z2vVar.a;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar.z();
            j740.k(z2vVar.b, wceVar, i3 & SyslogConstants.LOG_ALERT);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pj3(z2vVar, i, (byte) 4);
        }
    }

    public static final void e0(s39 s39Var) {
        s39Var.getClass();
        r01.d((String) s39Var.c, (HashMap) s39Var.d);
    }

    public static oil f() {
        return new oil(false);
    }

    public static int f0(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final void g(String str, Function1 function1, Function0 function0, z2v z2vVar, Function1 function2, long j, boolean z, rk5 rk5Var, int i) {
        str.getClass();
        function1.getClass();
        function0.getClass();
        z2vVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1636715310);
        int i2 = i | (wceVar.h(str) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.h(z2vVar) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.g(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z) ? 8388608 : 4194304);
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarJ = hzg.j(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2 >> 6;
            h(str, function1, function0, function2, j, z, wceVar, ((i2 >> 3) & 1022) | (i3 & 7168) | (57344 & i3) | (i3 & 458752));
            if (str.length() == 0) {
                wceVar.F0(-960838837);
                e(z2vVar, wceVar, ((i2 >> 12) & 14) | 48);
                wceVar.C();
            } else {
                wceVar.F0(-960716790);
                wceVar.C();
            }
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sf8(str, function1, function0, z2vVar, function2, j, z, i);
        }
    }

    public static final int g0(long j) {
        float[] fArr = j05.a;
        long jB = vz4.b(j, j05.e) >>> 32;
        k610 k610Var = l610.c;
        return (int) jB;
    }

    public static final void h(final String str, final Function1 function1, final Function0 function0, Function1 function2, final long j, final boolean z, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        Function1 function3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-811528585);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.g(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object[] objArr = new Object[0];
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            byte b2 = 6;
            if (z2 || objO0 == pk5Var) {
                objO0 = new usa(str, b2);
                wceVar2.R0(objO0);
            }
            uhl uhlVarJ0 = al6.J0(objArr, vly.d, (Function0) objO0, wceVar2, 0);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new vmd();
                wceVar2.R0(objO1);
            }
            vmd vmdVar = (vmd) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = u.d(wceVar2);
            }
            lgl lglVar = (lgl) objO2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i2 & 458752;
            boolean z3 = i4 == 131072;
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = new ra0(z, vmdVar, (Continuation) null);
                wceVar2.R0(objO3);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO3);
            uhlVarJ0.setValue(vly.b((vly) uhlVarJ0.getValue(), str, 0L, 6));
            o1r o1rVar = new o1r((byte) 12);
            l7l l7lVar = l7l.b;
            o7l o7lVarQ = yg8.Q(l7lVar, !z, o1rVar, wceVar2, 6);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.N());
            q2q q2qVarP = wceVar2.P();
            o7l o7lVarF = e78.F(wceVar2, o7lVarQ);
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
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            o7l o7lVarH = p45.H(phw.v(phw.x(ga20.m(ln1.q0(l7lVar, -16.0f, 0.0f, 2), 0.0f), 3), 1), vmdVar);
            boolean z4 = i4 == 131072;
            Object objO4 = wceVar2.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = new vj2(z, HttpConstants.CR);
                wceVar2.R0(objO4);
            }
            o7l o7lVarB = hvo.B(o7lVarH, (Function1) objO4);
            int i5 = i2 & 7168;
            boolean z5 = i5 == 2048;
            Object objO5 = wceVar2.o0();
            if (z5 || objO5 == pk5Var) {
                objO5 = new dep(function2, (byte) 20);
                wceVar2.R0(objO5);
            }
            o7l o7lVarC = u2j.C(T(o7lVarB, (Function1) objO5), "SearchTextField", wceVar2);
            vly vlyVar = (vly) uhlVarJ0.getValue();
            mx8 mx8Var = zfx.a;
            long jD = l29.d.d(wceVar2);
            long jD2 = c29.d.d(wceVar2);
            long jD3 = c09.d.d(wceVar2);
            long jD4 = d29.d.d(wceVar2);
            d19 d19Var = d19.d;
            mr8 mr8VarL = ofj.L(jD, jD2, j, jD3, jD4, d19Var.d(wceVar2), d19Var.d(wceVar2), d19Var.d(wceVar2), wceVar2, 2064256);
            tiy tiyVar = tiy.Size200;
            f39 f39Var = f39.LineHeightExtraLoose;
            ((uat) tiyVar.getFontStyle().getFont()).getClass();
            grd grdVar = ((uat) tiyVar.getFontStyle().getFont()).b;
            kqd kqdVarZ = hzg.Z(tiyVar.getFontStyle().getFont());
            long jK0 = al6.k0(wceVar2, tiyVar.getSize());
            long jK1 = al6.k0(wceVar2, tiyVar.getSize());
            float fC = qoy.c(f39Var.m407getValueXSAIIZE());
            roy.a(jK1);
            int i6 = i2;
            ioy ioyVar = new ioy(0L, jK0, grdVar, new crd(0), kqdVarZ, 0L, null, 0, roy.l(jK1 & 1095216660480L, qoy.c(jK1) * fC), null, null, 0, 16646097);
            fih fihVar = new fih(3, 0, 3, 118);
            boolean z6 = (i6 & 896) == 256;
            Object objO6 = wceVar2.o0();
            if (z6 || objO6 == pk5Var) {
                objO6 = new zik(function0, (byte) 15);
                wceVar2.R0(objO6);
            }
            dih dihVar = new dih(null, null, null, (Function1) objO6, 47);
            boolean zH = wceVar2.h(uhlVarJ0) | (i3 == 4) | ((i6 & SyslogConstants.LOG_ALERT) == 32);
            Object objO7 = wceVar2.o0();
            if (zH || objO7 == pk5Var) {
                objO7 = new k2v(uhlVarJ0, str, function1, (byte) 2);
                wceVar2.R0(objO7);
            }
            j740.l(vlyVar, (Function1) objO7, o7lVarC, false, ioyVar, null, null, fihVar, dihVar, true, 0, 0, null, mr8VarL, wceVar2, 0, 495576);
            wceVar = wceVar2;
            if (z) {
                function3 = function2;
                wceVar.F0(-186008891);
                wceVar.C();
            } else {
                wceVar.F0(-186471132);
                o7l o7lVarN = yg8.n(fk3.a.b(l7lVar), vz4.i, bb20.k);
                boolean z7 = i5 == 2048;
                Object objO8 = wceVar.o0();
                if (z7 || objO8 == pk5Var) {
                    function3 = function2;
                    objO8 = new jrr(function3, (byte) 18);
                    wceVar.R0(objO8);
                } else {
                    function3 = function2;
                }
                o7l o7lVarB2 = b.b(o7lVarN, lglVar, null, false, null, null, (Function0) objO8, 28);
                Object objO9 = wceVar.o0();
                if (objO9 == pk5Var) {
                    objO9 = new gru((byte) 19);
                    wceVar.R0(objO9);
                }
                rj3.a(ga20.m(yhv.b(o7lVarB2, (Function1) objO9), 1.0f), wceVar, 0);
                wceVar.C();
            }
            wceVar.z();
        } else {
            wceVar = wceVar2;
            function3 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function1 function4 = function3;
            f6sVarE.d = new Function2() { // from class: u6v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    uq50.h(str, function1, function0, function4, j, z, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final long h0(long j, rvh rvhVar) {
        return rvhVar == rvh.Horizontal ? e96.a(b96.j(j), b96.h(j), b96.i(j), b96.g(j)) : e96.a(b96.i(j), b96.g(j), b96.j(j), b96.h(j));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    public static final long i(float f2, float f3, float f4, float f5, h05 h05Var) {
        int i;
        int i2;
        int i3;
        int iFloatToRawIntBits;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iFloatToRawIntBits2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (h05Var.c()) {
            k610 k610Var = l610.c;
            long j = ((long) ((((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f4) + 0.5f)))) << 32;
            int i18 = vz4.k;
            return j;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
        int i19 = iFloatToRawIntBits3 >>> 31;
        int i20 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i21 = iFloatToRawIntBits3 & 8388607;
        int i22 = 49;
        int i23 = 0;
        if (i20 == 255) {
            i2 = i21 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i20 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else {
                if (i > 0) {
                    int i24 = i21 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i3 = (((i << 10) | i24) + 1) | (i19 << 15);
                    } else {
                        i2 = i24;
                    }
                    short s = (short) i3;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                    i4 = iFloatToRawIntBits >>> 31;
                    i5 = (iFloatToRawIntBits >>> 23) & 255;
                    i6 = iFloatToRawIntBits & 8388607;
                    if (i5 == 255) {
                        if (i6 != 0) {
                            i9 = 512;
                        } else {
                            i9 = 0;
                        }
                        i7 = 31;
                    } else {
                        i7 = i5 - 112;
                        if (i7 >= 31) {
                            i7 = 49;
                            i9 = 0;
                        } else {
                            if (i7 <= 0) {
                                i8 = i6 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                                } else {
                                    i9 = i8;
                                }
                                short s2 = (short) i10;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                                i12 = iFloatToRawIntBits2 >>> 31;
                                i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i14 = 8388607 & iFloatToRawIntBits2;
                                if (i13 == 255) {
                                    i15 = i13 - 112;
                                    if (i15 < 31) {
                                        if (i15 <= 0) {
                                            i23 = i14 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                            } else {
                                                i22 = i15;
                                            }
                                        } else if (i15 >= -10) {
                                            i17 = (i14 | 8388608) >> (1 - i15);
                                            if ((i17 & 4096) != 0) {
                                                i17 += 8192;
                                            }
                                            i22 = 0;
                                            i23 = i17 >> 13;
                                        } else {
                                            i22 = 0;
                                        }
                                    }
                                    long jMax = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                                    k610 k610Var2 = l610.c;
                                    int i25 = vz4.k;
                                    return jMax;
                                }
                                i23 = i14 == 0 ? 0 : 512;
                                i22 = 31;
                                i16 = (i12 << 15) | (i22 << 10) | i23;
                                long jMax2 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                                k610 k610Var3 = l610.c;
                                int i26 = vz4.k;
                                return jMax2;
                            }
                            if (i7 >= -10) {
                                i11 = (i6 | 8388608) >> (1 - i7);
                                if ((i11 & 4096) != 0) {
                                    i11 += 8192;
                                }
                                i9 = i11 >> 13;
                                i7 = 0;
                            } else {
                                i9 = 0;
                                i7 = 0;
                            }
                        }
                    }
                    i10 = i9 | (i4 << 15) | (i7 << 10);
                    short s3 = (short) i10;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i15 = i13 - 112;
                        if (i15 < 31) {
                            if (i15 <= 0) {
                                i23 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                } else {
                                    i22 = i15;
                                }
                            } else if (i15 >= -10) {
                                i17 = (i14 | 8388608) >> (1 - i15);
                                if ((i17 & 4096) != 0) {
                                    i17 += 8192;
                                }
                                i22 = 0;
                                i23 = i17 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                        long jMax3 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                        k610 k610Var4 = l610.c;
                        int i27 = vz4.k;
                        return jMax3;
                    }
                    i23 = i14 == 0 ? 0 : 512;
                    i22 = 31;
                    i16 = (i12 << 15) | (i22 << 10) | i23;
                    long jMax4 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                    k610 k610Var5 = l610.c;
                    int i28 = vz4.k;
                    return jMax4;
                }
                if (i >= -10) {
                    int i29 = (i21 | 8388608) >> (1 - i);
                    if ((i29 & 4096) != 0) {
                        i29 += 8192;
                    }
                    i2 = i29 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        i3 = i2 | (i19 << 15) | (i << 10);
        short s4 = (short) i3;
        iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        i4 = iFloatToRawIntBits >>> 31;
        i5 = (iFloatToRawIntBits >>> 23) & 255;
        i6 = iFloatToRawIntBits & 8388607;
        if (i5 == 255) {
            if (i6 != 0) {
                i9 = 512;
            } else {
                i9 = 0;
            }
            i7 = 31;
        } else {
            i7 = i5 - 112;
            if (i7 >= 31) {
                i7 = 49;
                i9 = 0;
            } else {
                if (i7 <= 0) {
                    i8 = i6 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i7 << 10) | i8) + 1) | (i4 << 15);
                    } else {
                        i9 = i8;
                    }
                    short s5 = (short) i10;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i12 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i14 = 8388607 & iFloatToRawIntBits2;
                    if (i13 == 255) {
                        i15 = i13 - 112;
                        if (i15 < 31) {
                            if (i15 <= 0) {
                                i23 = i14 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                                } else {
                                    i22 = i15;
                                }
                            } else if (i15 >= -10) {
                                i17 = (i14 | 8388608) >> (1 - i15);
                                if ((i17 & 4096) != 0) {
                                    i17 += 8192;
                                }
                                i22 = 0;
                                i23 = i17 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                        long jMax5 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                        k610 k610Var6 = l610.c;
                        int i210 = vz4.k;
                        return jMax5;
                    }
                    i23 = i14 == 0 ? 0 : 512;
                    i22 = 31;
                    i16 = (i12 << 15) | (i22 << 10) | i23;
                    long jMax6 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
                    k610 k610Var7 = l610.c;
                    int i211 = vz4.k;
                    return jMax6;
                }
                if (i7 >= -10) {
                    i11 = (i6 | 8388608) >> (1 - i7);
                    if ((i11 & 4096) != 0) {
                        i11 += 8192;
                    }
                    i9 = i11 >> 13;
                    i7 = 0;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
            }
        }
        i10 = i9 | (i4 << 15) | (i7 << 10);
        short s6 = (short) i10;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
        i12 = iFloatToRawIntBits2 >>> 31;
        i13 = (iFloatToRawIntBits2 >>> 23) & 255;
        i14 = 8388607 & iFloatToRawIntBits2;
        if (i13 == 255) {
            i15 = i13 - 112;
            if (i15 < 31) {
                if (i15 <= 0) {
                    i23 = i14 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i16 = (((i15 << 10) | i23) + 1) | (i12 << 15);
                    } else {
                        i22 = i15;
                    }
                } else if (i15 >= -10) {
                    i17 = (i14 | 8388608) >> (1 - i15);
                    if ((i17 & 4096) != 0) {
                        i17 += 8192;
                    }
                    i22 = 0;
                    i23 = i17 >> 13;
                } else {
                    i22 = 0;
                }
            }
            long jMax7 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
            k610 k610Var8 = l610.c;
            int i212 = vz4.k;
            return jMax7;
        }
        i23 = i14 == 0 ? 0 : 512;
        i22 = 31;
        i16 = (i12 << 15) | (i22 << 10) | i23;
        long jMax8 = ((((long) ((short) i16)) & 65535) << 16) | ((((long) s4) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) h05Var.c) & 63);
        k610 k610Var9 = l610.c;
        int i213 = vz4.k;
        return jMax8;
    }

    public static final String i0(String str) {
        int i;
        str.getClass();
        int i2 = 0;
        int i3 = -1;
        if (StringsKt.L(str, ServerSentEventKt.COLON, false)) {
            InetAddress inetAddressA = (c.t(str, "[", false) && c.m(str, "]", false)) ? A(1, str.length() - 1, str) : A(0, str.length(), str);
            if (inetAddressA != null) {
                byte[] address = inetAddressA.getAddress();
                if (address.length != 16) {
                    if (address.length == 4) {
                        return inetAddressA.getHostAddress();
                    }
                    k530.h(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Invalid IPv6 address: '", str));
                    return null;
                }
                int i4 = 0;
                int i5 = 0;
                while (i4 < address.length) {
                    int i6 = i4;
                    while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                        i6 += 2;
                    }
                    int i7 = i6 - i4;
                    if (i7 > i5 && i7 >= 4) {
                        i3 = i4;
                        i5 = i7;
                    }
                    i4 = i6 + 2;
                }
                fm3 fm3Var = new fm3();
                while (i2 < address.length) {
                    if (i2 == i3) {
                        fm3Var.H(58);
                        i2 += i5;
                        if (i2 == 16) {
                            fm3Var.H(58);
                        }
                    } else {
                        if (i2 > 0) {
                            fm3Var.H(58);
                        }
                        byte b2 = address[i2];
                        byte[] bArr = ua20.a;
                        fm3Var.Q(((b2 & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                return fm3Var.w();
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() != 0) {
                    int length = lowerCase.length();
                    for (0; i < length; i + 1) {
                        char cCharAt = lowerCase.charAt(i);
                        i = (Intrinsics.g(cCharAt, 31) > 0 && Intrinsics.g(cCharAt, ModuleDescriptor.MODULE_VERSION) < 0 && StringsKt.Q(" #%/:?@[\\]", cCharAt, 0, 6) == -1) ? i + 1 : 0;
                    }
                    return lowerCase;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static final gog j(g430 g430Var, rk5 rk5Var) {
        return new gog(g430Var, (j39) ((wce) rk5Var).n(lm5.h));
    }

    public static final Object j0(Object obj) {
        if (obj instanceof Map) {
            return l0((Map) obj);
        }
        return obj instanceof Collection ? k0((Collection) obj) : obj;
    }

    public static final de5 k(v93 v93Var) {
        v93Var.getClass();
        return new de5(new khd(v93Var.h(new bwm(new j0b((byte) 29), (byte) 16))), (byte) 3);
    }

    public static final JSONArray k0(Collection collection) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(j0(it.next()));
        }
        return jSONArray;
    }

    public static void l(msx msxVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                msxVar.t(i);
            } else if (obj instanceof byte[]) {
                msxVar.G0(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                msxVar.s(((Number) obj).floatValue(), i);
            } else if (obj instanceof Double) {
                msxVar.s(((Number) obj).doubleValue(), i);
            } else if (obj instanceof Long) {
                msxVar.p(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                msxVar.p(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                msxVar.p(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                msxVar.p(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                msxVar.r0(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                msxVar.p(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final JSONObject l0(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = key instanceof String ? (String) key : null;
            if (str != null) {
                jSONObject.put(str, j0(entry.getValue()));
            }
        }
        return jSONObject;
    }

    public static final o7l m(o7l o7lVar, float f2, long j, rwv rwvVar) {
        return n(o7lVar, f2, new wrw(j), rwvVar);
    }

    public static final LinkedHashMap m0(JSONObject jSONObject) {
        jSONObject.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            linkedHashMap.put(next, G(jSONObject.get(next)));
        }
        return linkedHashMap;
    }

    public static final o7l n(o7l o7lVar, float f2, wrw wrwVar, rwv rwvVar) {
        return o7lVar.d(new tg3(f2, wrwVar, rwvVar));
    }

    public static String n0(long j) {
        return "PointerId(value=" + j + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public static final float o(ch8 ch8Var, float f2, float f3) {
        return ((we1) new ae20(ch8Var.a).a(new we1(f2), new we1(f3))).a;
    }

    public static j210 o0(int i, int i2, ux9 ux9Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            ux9Var = wx9.a;
        }
        return new j210(i, i2, ux9Var);
    }

    public static boolean p(v93 v93Var) {
        v93Var.getClass();
        zgd zgdVarH = v93Var.h(new bwm(new j0b((byte) 27), (byte) 15));
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.MILLISECONDS, "timeUnit is null");
        cn1.d0(qvuVar, "scheduler is null");
        return ((Boolean) new zgd(new uid(zgdVarH, qvuVar, (byte) 1), new e42(new j0b((byte) 28), (byte) 26), (byte) 3).c()).booleanValue();
    }

    public static in50 p0() {
        String strJ;
        ClassLoader classLoader = uq50.class.getClassLoader();
        if (in50.class.equals(in50.class)) {
            strJ = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!in50.class.getPackage().equals(uq50.class.getPackage())) {
                k530.l(in50.class.getName());
                return null;
            }
            strJ = fbu.j(in50.class.getPackage().getName(), ".BlazeGenerated", in50.class.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    fbu.u(Class.forName(strJ, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e2) {
                    throw new IllegalStateException(e2);
                } catch (InstantiationException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            } catch (InvocationTargetException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            Iterator itH = n830.h();
            ArrayList arrayList = new ArrayList();
            while (itH.hasNext()) {
                try {
                    fbu.u(itH.next());
                    throw null;
                } catch (ServiceConfigurationError e6) {
                    Logger.getLogger(yk50.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(in50.class.getSimpleName()), (Throwable) e6);
                }
            }
            if (arrayList.size() == 1) {
                return (in50) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (in50) in50.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e7) {
                bwm.r(e7);
                return null;
            } catch (NoSuchMethodException e8) {
                bwm.r(e8);
                return null;
            } catch (InvocationTargetException e9) {
                bwm.r(e9);
                return null;
            }
        }
    }

    public static final Object q(ycd ycdVar, Continuation continuation) {
        Object objCollect = ycdVar.collect(j6n.b, continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    public static final Object r(ycd ycdVar, Function2 function2, Continuation continuation) {
        Object objQ = q(p45.r(ued.a(ycdVar, function2), 0), continuation);
        return objQ == vo6.COROUTINE_SUSPENDED ? objQ : Unit.a;
    }

    public static final void s(vnl vnlVar, ceh cehVar, Map map, y9a y9aVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, gh5 gh5Var) {
        pjm pjmVar = vnlVar.h;
        pjmVar.getClass();
        rj5 rj5Var = new rj5((qj5) pjmVar.b(cn1.R(qj5.class)), cehVar, map, gh5Var);
        Iterator<E> it = y9aVar.iterator();
        while (it.hasNext()) {
            bnl bnlVar = (bnl) it.next();
            bnlVar.getClass();
            rj5Var.f.add(bnlVar);
        }
        rj5Var.c(function1);
        rj5Var.d(function2);
        rj5Var.e(function3);
        rj5Var.f(function4);
        vnlVar.k.add(rj5Var.a());
    }

    public static void t(vnl vnlVar, String str, List list, Function1 function1, Function1 function2, Function1 function3, Function1 function4, gh5 gh5Var, int i) {
        if ((i & 2) != 0) {
            list = y9a.b;
        }
        y9a<bnl> y9aVar = y9a.b;
        if ((i & 8) != 0) {
            function1 = null;
        }
        if ((i & 16) != 0) {
            function2 = null;
        }
        if ((i & 32) != 0) {
            function3 = function1;
        }
        if ((i & 64) != 0) {
            function4 = function2;
        }
        pjm pjmVar = vnlVar.h;
        pjmVar.getClass();
        rj5 rj5Var = new rj5((qj5) pjmVar.b(cn1.R(qj5.class)), str, gh5Var);
        for (jkl jklVar : list) {
            String strA = jklVar.a();
            mml mmlVarB = jklVar.b();
            strA.getClass();
            rj5Var.e.put(strA, mmlVarB);
        }
        for (bnl bnlVar : y9aVar) {
            bnlVar.getClass();
            rj5Var.f.add(bnlVar);
        }
        rj5Var.c(function1);
        rj5Var.d(function2);
        rj5Var.e(function3);
        rj5Var.f(function4);
        vnlVar.k.add(rj5Var.a());
    }

    public static final long u(long j, long j2) {
        float f2;
        float f3;
        long jB = vz4.b(j, vz4.f(j2));
        float fD = vz4.d(j2);
        float fD2 = vz4.d(jB);
        float f4 = 1.0f - fD2;
        float f5 = (fD * f4) + fD2;
        float fH = vz4.h(jB);
        float fH2 = vz4.h(j2);
        float f6 = 0.0f;
        if (f5 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fH2 * fD) * f4) + (fH * fD2)) / f5;
        }
        float fG = vz4.g(jB);
        float fG2 = vz4.g(j2);
        if (f5 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((fG2 * fD) * f4) + (fG * fD2)) / f5;
        }
        float fE = vz4.e(jB);
        float fE2 = vz4.e(j2);
        if (f5 != 0.0f) {
            f6 = (((fE2 * fD) * f4) + (fE * fD2)) / f5;
        }
        return i(f2, f3, f6, f5, vz4.f(j2));
    }

    public static final float v(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static long w(long j, rvh rvhVar) {
        rvh rvhVar2 = rvh.Horizontal;
        return e96.a(rvhVar == rvhVar2 ? b96.j(j) : b96.i(j), rvhVar == rvhVar2 ? b96.h(j) : b96.g(j), rvhVar == rvhVar2 ? b96.i(j) : b96.j(j), rvhVar == rvhVar2 ? b96.g(j) : b96.h(j));
    }

    public static long x(int i, long j) {
        return e96.a(0, b96.h(j), (i & 4) != 0 ? b96.i(j) : 0, b96.g(j));
    }

    public static ut3 y(int i) {
        if (i != 0) {
            return i != 1 ? new qwt() : new lw7();
        }
        return new qwt();
    }

    public static final spu z(hw6 hw6Var) {
        spu spuVar;
        hw6Var.getClass();
        iqu iquVar = (iqu) hw6Var.a(c);
        Bundle bundle = null;
        if (iquVar == null) {
            k530.l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ol20 ol20Var = (ol20) hw6Var.a(d);
        if (ol20Var == null) {
            k530.l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) hw6Var.a(e);
        String str = (String) hw6Var.a(s0f.g);
        if (str == null) {
            k530.l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        fqu savedStateRegistry = iquVar.getSavedStateRegistry();
        savedStateRegistry.getClass();
        equ equVarB = savedStateRegistry.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        bqu bquVar = equVarB instanceof bqu ? (bqu) equVarB : null;
        if (bquVar == null) {
            k530.f("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = K(ol20Var).c;
        spu spuVar2 = (spu) linkedHashMap.get(str);
        if (spuVar2 != null) {
            return spuVar2;
        }
        bquVar.b();
        Bundle bundle3 = bquVar.d;
        if (bundle3 != null && x9j.v(bundle3, str)) {
            Bundle bundleM = x9j.M(bundle3, str);
            if (bundleM == null) {
                aaa.b.getClass();
                bundleM = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            waj.i0(bundle3, str);
            if (x9j.S(bundle3)) {
                bquVar.d = null;
            }
            bundle = bundleM;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            spuVar = new spu();
        } else {
            ClassLoader classLoader = spu.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            spuVar = new spu(x9j.h0(bundle2));
        }
        linkedHashMap.put(str, spuVar);
        return spuVar;
    }

    public abstract void S(Throwable th);

    public abstract void U(opv opvVar);
}
