package defpackage;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.appsflyer.AdRevenueScheme;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.RandomAccess;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn1 {
    public static final pq8 b;
    public static final pq8 i;
    public static Method k;
    public static Method l;
    public static boolean m;
    public static final Continuation[] a = new Continuation[0];
    public static final c66 c = new c66((byte) 8);
    public static final u8a d = new u8a(1);
    public static final g5e e = new g5e();
    public static final h5e f = new h5e(0);
    public static final h5e g = new h5e(1);
    public static final ug5 h = new ug5();
    public static final qyx j = new qyx(6);

    static {
        byte b2 = 4;
        b = new pq8("CLOSED", b2);
        i = new pq8("NO_VALUE", b2);
    }

    public static void A(boolean z) {
        if (z) {
            return;
        }
        ea20.q();
    }

    public static final void B(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            wg3.l(i2 != i3 ? fbu.e(i2, i3, "Both size ", " and step ", " must be greater than zero.") : d6e.h(i2, "size ", " must be greater than zero."));
        }
    }

    public static opv C(opv opvVar, on4 on4Var, kns knsVar, int i2) {
        if ((i2 & 2) != 0) {
            knsVar = null;
        }
        opvVar.getClass();
        return new opv((b00) opvVar.b, knsVar != null ? new zez(opvVar, on4Var, knsVar, 0) : (z310) opvVar.c, myh.a(f2i.NONE, new x5(opvVar, on4Var, (byte) 9)));
    }

    public static final Set D(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            JSONArray jSONArray = jSONObject.getJSONArray(itKeys.next());
            jSONArray.getClass();
            for (int i2 : p0(jSONArray)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return CollectionsKt.Q0(arrayList);
    }

    public static final void E(qro qroVar, evd evdVar, ArrayList arrayList) {
        qroVar.getClass();
        evdVar.getClass();
        if (qroVar instanceof qro) {
            qroVar.c(evdVar, arrayList);
        } else {
            arrayList.addAll(qroVar.b(evdVar));
        }
    }

    public static String F(int i2) {
        int i3 = (i2 >> 16) & 255;
        int i4 = (i2 >> 8) & 255;
        Locale locale = Locale.US;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(locale);
        numberInstance.getClass();
        DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
        decimalFormat.applyPattern("#.########");
        String str = decimalFormat.format(((double) ((i2 >> 24) & 255)) / 255.0d);
        str.getClass();
        return String.format(locale, "rgba(%d, %d, %d, %s)", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2 & 255), str}, 4));
    }

    public static final opv G(opv opvVar, zg1 zg1Var) {
        opvVar.getClass();
        zg1Var.getClass();
        return zg1Var.isEmpty() ? opvVar : new opv((b00) opvVar.b, (z310) opvVar.c, myh.a(f2i.NONE, new x5(opvVar, zg1Var, (byte) 10)));
    }

    public static final ArrayList H(ArrayList arrayList, y3e y3eVar) {
        am6 am6Var = new am6(0, 0);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jdq jdqVar = (jdq) it.next();
            int i2 = am6Var.a;
            y3eVar.invoke(jdqVar, Integer.valueOf(i2), 0);
            s3h s3hVar = new s3h((((long) Float.floatToRawIntBits(i2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(jdqVar.b + i2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            int i3 = jdqVar.b;
            am6 am6Var2 = new am6(i2 + i3 + 1, i3);
            arrayList2.add(s3hVar);
            am6Var = am6Var2;
        }
        return arrayList2;
    }

    public static final Object I(long j2, Continuation continuation) {
        if (j2 <= 0) {
            return Unit.a;
        }
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        if (j2 < Long.MAX_VALUE) {
            P(d74Var.f).i(j2, d74Var);
        }
        Object objO = d74Var.o();
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }

    public static final Object J(long j2, Continuation continuation) {
        Object objI = I(n0(j2), continuation);
        return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
    }

    public static void K(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            c31.b(canvas, z);
            return;
        }
        if (!m) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    k = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    l = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    k = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    l = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = k;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = l;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            m = true;
        }
        if (z) {
            try {
                Method method4 = k;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = l) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final void L(add addVar) throws Throwable {
        if (addVar instanceof csy) {
            throw ((csy) addVar).b;
        }
    }

    public static boolean M(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final Object N(nbv nbvVar, long j2, Function2 function2) {
        Unsafe unsafe;
        long j3;
        while (true) {
            nbv nbvVar2 = nbvVar;
            while (true) {
                if (nbvVar2.e >= j2 && !nbvVar2.d()) {
                    return nbvVar2;
                }
                Object objectVolatile = rp.a.getObjectVolatile(nbvVar2, fn5.c);
                pq8 pq8Var = b;
                if (objectVolatile == pq8Var) {
                    return pq8Var;
                }
                nbvVar = (nbv) ((fn5) objectVolatile);
                if (nbvVar != null) {
                    break;
                }
                nbv nbvVar3 = (nbv) function2.invoke(Long.valueOf(nbvVar2.e + 1), nbvVar2);
                do {
                    unsafe = rp.a;
                    j3 = fn5.c;
                    if (unsafe.compareAndSwapObject(nbvVar2, j3, (Object) null, nbvVar3)) {
                        if (nbvVar2.d()) {
                            nbvVar2.e();
                        }
                        nbvVar2 = nbvVar3;
                        break;
                    }
                } while (unsafe.getObjectVolatile(nbvVar2, j3) == null);
            }
        }
    }

    public static final ycd O(i4w i4wVar, CoroutineContext coroutineContext, int i2, im3 im3Var) {
        return ((i2 == 0 || i2 == -3) && im3Var == im3.SUSPEND) ? i4wVar : new kh4(i2, im3Var, i4wVar, coroutineContext);
    }

    public static final rt8 P(CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(e.m1);
        rt8 rt8Var = element instanceof rt8 ? (rt8) element : null;
        return rt8Var == null ? qm8.a : rt8Var;
    }

    public static Drawable Q(Context context, int i2) {
        return yat.c().d(context, i2);
    }

    public static String R(Class cls) {
        LinkedHashMap linkedHashMap = pjm.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            twl twlVar = (twl) cls.getAnnotation(twl.class);
            strValue = twlVar != null ? twlVar.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                wg3.l("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final String S(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("error")) {
            return "";
        }
        String string = jSONObject.getString("error");
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object T(csy csyVar, y3e y3eVar, Throwable th, yk6 yk6Var) {
        vdd vddVar;
        if (yk6Var instanceof vdd) {
            vddVar = (vdd) yk6Var;
            int i2 = vddVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                vddVar.j = i2 - Level.ALL_INT;
            } else {
                vddVar = new vdd(yk6Var);
            }
        } else {
            vddVar = new vdd(yk6Var);
        }
        Object obj = vddVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = vddVar.j;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                vddVar.h = th;
                vddVar.j = 1;
                if (y3eVar.invoke(csyVar, th, vddVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = vddVar.h;
                hzg.W(obj);
            }
            return Unit.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                lza.a(th2, th);
            }
            throw th2;
        }
    }

    public static final boolean U(qro qroVar, evd evdVar) {
        qroVar.getClass();
        evdVar.getClass();
        return qroVar instanceof qro ? qroVar.a(evdVar) : Z(qroVar, evdVar).isEmpty();
    }

    public static final boolean V(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static Integer W(Matcher matcher) {
        if (!matcher.matches() || matcher.groupCount() != 4) {
            Log.e("ColorUtils", "Not a valid rgb/rgba value");
            return null;
        }
        String strGroup = matcher.group(4);
        float f2 = strGroup != null ? Float.parseFloat(strGroup) : 1.0f;
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        int i2 = (int) Float.parseFloat(strGroup2);
        String strGroup3 = matcher.group(2);
        strGroup3.getClass();
        int i3 = (int) Float.parseFloat(strGroup3);
        String strGroup4 = matcher.group(3);
        strGroup4.getClass();
        return Integer.valueOf(Color.argb((int) ((f2 * 255.0f) + 0.5f), i2, i3, (int) Float.parseFloat(strGroup4)));
    }

    public static final JSONObject X(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }

    public static final String Y(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public static final ArrayList Z(qro qroVar, evd evdVar) {
        qroVar.getClass();
        evdVar.getClass();
        ArrayList arrayList = new ArrayList();
        E(qroVar, evdVar, arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void a(final Function0 function0, o7l o7lVar, boolean z, gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        gh5 gh5Var2;
        final o7l o7lVar3;
        final boolean z4;
        f6s f6sVarE;
        o7l o7lVar4;
        boolean z5;
        int iQ0;
        vuh vuhVar;
        wa1 wa1Var;
        long j2;
        float fFloatValue;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1316660641);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i5 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i5 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i5 |= wceVar.i(z2) ? 256 : 128;
            }
            i6 = i5 | 3072;
            if ((i6 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i6 & 1, z3)) {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                bx9 bx9Var = lvg.a;
                o7l o7lVarB = b.b(o7lVar4.d(q4l.c), null, kut.a(4, 0L, false), z5, null, new put(0), function0, 8);
                mok mokVarC = rj3.c(jy9.g, false);
                iQ0 = al6.q0(wceVar);
                q2q q2qVarP = wceVar.P();
                o7l o7lVarF = e78.F(wceVar, o7lVarB);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                wa1Var = ik5.j;
                if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                    u.z(iQ0, wceVar, iQ0, wa1Var);
                }
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (z5) {
                    wceVar.F0(-1874697310);
                    fFloatValue = ((Number) wceVar.n(ka6.a)).floatValue();
                    wceVar.C();
                } else {
                    wceVar.F0(-1874696477);
                    j2 = ((vz4) wceVar.n(wa6.a)).a;
                    if (((t05) wceVar.n(u05.a)).g()) {
                        uq50.R(j2);
                    } else {
                        uq50.R(j2);
                    }
                    wceVar.C();
                    fFloatValue = 0.38f;
                }
                gh5Var2 = gh5Var;
                isg.b(ka6.a.a(Float.valueOf(fFloatValue)), gh5Var2, wceVar, 56);
                wceVar.z();
                o7lVar3 = o7lVar4;
                z4 = z5;
            } else {
                gh5Var2 = gh5Var;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final gh5 gh5Var3 = gh5Var2;
                f6sVarE.d = new Function2() { // from class: i8g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        cn1.a(function0, o7lVar3, z4, gh5Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 384;
        z2 = z;
        i6 = i5 | 3072;
        if ((i6 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i6 & 1, z3)) {
            if (i7 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i8 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            bx9 bx9Var2 = lvg.a;
            o7l o7lVarB2 = b.b(o7lVar4.d(q4l.c), null, kut.a(4, 0L, false), z5, null, new put(0), function0, 8);
            mok mokVarC2 = rj3.c(jy9.g, false);
            iQ0 = al6.q0(wceVar);
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarB2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            wa1Var = ik5.j;
            if (wceVar.U()) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            } else {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if (z5) {
                wceVar.F0(-1874697310);
                fFloatValue = ((Number) wceVar.n(ka6.a)).floatValue();
                wceVar.C();
            } else {
                wceVar.F0(-1874696477);
                j2 = ((vz4) wceVar.n(wa6.a)).a;
                if (((t05) wceVar.n(u05.a)).g()) {
                    uq50.R(j2);
                } else {
                    uq50.R(j2);
                }
                wceVar.C();
                fFloatValue = 0.38f;
            }
            gh5Var2 = gh5Var;
            isg.b(ka6.a.a(Float.valueOf(fFloatValue)), gh5Var2, wceVar, 56);
            wceVar.z();
            o7lVar3 = o7lVar4;
            z4 = z5;
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final gh5 gh5Var4 = gh5Var2;
            f6sVarE.d = new Function2() { // from class: i8g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cn1.a(function0, o7lVar3, z4, gh5Var4, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final float a0(float f2, rk5 rk5Var) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).q0(f2);
    }

    public static final m4w b(int i2, int i3, im3 im3Var) {
        if (i2 < 0) {
            wg3.l(fbu.f(i2, "replay cannot be negative, but was "));
            return null;
        }
        if (i3 < 0) {
            wg3.l(fbu.f(i3, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i2 <= 0 && i3 <= 0 && im3Var != im3.SUSPEND) {
            bwm.s(im3Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new m4w(i2, i4, im3Var);
    }

    public static final float b0(rk5 rk5Var, int i2) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).p0(i2);
    }

    public static /* synthetic */ m4w c(int i2, int i3, im3 im3Var, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            im3Var = im3.SUSPEND;
        }
        return b(i2, i3, im3Var);
    }

    public static final synchronized j2q c0() {
        j2q j2qVar;
        Throwable th;
        bn1 bn1Var;
        String str;
        Context contextA = y8c.a();
        j2qVar = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = contextA.openFileInput("AppEventsLogger.persistedevents");
                fileInputStreamOpenFileInput.getClass();
                bn1Var = new bn1(new BufferedInputStream(fileInputStreamOpenFileInput));
                try {
                    Object object = bn1Var.readObject();
                    if (object == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                    }
                    j2q j2qVar2 = (j2q) object;
                    bb20.q(bn1Var);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e2) {
                        Log.w("cn1", "Got unexpected exception when removing events file: ", e2);
                    }
                    j2qVar = j2qVar2;
                    if (j2qVar == null) {
                        j2qVar = new j2q();
                    }
                } catch (FileNotFoundException unused) {
                    bb20.q(bn1Var);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e3) {
                        e = e3;
                        str = "cn1";
                        Log.w(str, "Got unexpected exception when removing events file: ", e);
                    }
                } catch (Exception e4) {
                    e = e4;
                    Log.w("cn1", "Got unexpected exception while reading events: ", e);
                    bb20.q(bn1Var);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e5) {
                        e = e5;
                        str = "cn1";
                        Log.w(str, "Got unexpected exception when removing events file: ", e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bb20.q(null);
                try {
                    contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e6) {
                    Log.w("cn1", "Got unexpected exception when removing events file: ", e6);
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            bn1Var = null;
        } catch (Exception e7) {
            e = e7;
            bn1Var = null;
        } catch (Throwable th3) {
            th = th3;
            bb20.q(null);
            contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            throw th;
        }
        return j2qVar;
    }

    public static final zis d(long j2, long j3) {
        return new zis(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
    }

    public static void d0(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static final zis e(long j2, long j3) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return new zis(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3));
    }

    public static Object e0(Function2 function2) {
        return gn1.U(h.b, function2);
    }

    public static final void f(final zyu zyuVar, final int i2, final int i3, final o7l o7lVar, te1 te1Var, final Function0 function0, final gh5 gh5Var, rk5 rk5Var, final int i4) {
        final te1 te1Var2;
        zyuVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1918658783);
        byte b2 = 2;
        int i5 = i4 | (wceVar.h(zyuVar) ? 4 : 2) | (wceVar.f(i2) ? 32 : 16) | (wceVar.f(i3) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | 24576 | (wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i5 & 1, (599187 & i5) != 599186)) {
            j210 j210VarO0 = uq50.o0(250, 0, null, 6);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO0);
            }
            final hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = isg.y(h.b, wceVar);
                wceVar.R0(objO1);
            }
            final to6 to6Var = (to6) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new f3v(hqwVar, b2);
                wceVar.R0(objO2);
            }
            o7l o7lVarQ = szr.Q(eo1.F(o7lVar, (Function1) objO2), zyuVar, true, false);
            boolean zJ = ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i5 & 896) == 256) | wceVar.j(to6Var) | ((i5 & 14) == 4) | ((i5 & 458752) == 131072);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                te1Var2 = j210VarO0;
                Function2 function2 = new Function2() { // from class: jev
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Float fValueOf;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        byte b3 = 3;
                        int i6 = i2;
                        int i7 = i3;
                        gh5 gh5Var2 = gh5Var;
                        Integer num = null;
                        Object[] objArr = 0;
                        if (i6 != i7) {
                            hqw hqwVar2 = hqwVar;
                            if (hqwVar2.g() > 0) {
                                int iG = hqwVar2.g();
                                long j2 = b96Var.a;
                                List listJ = fhxVar.j(hok.a, new gh5(true, 800325919, new zom(gh5Var2, (byte) 7)));
                                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                                Iterator it = listJ.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((znk) it.next()).S(j2));
                                }
                                s3h s3hVar = (s3h) cn1.H(arrayList, new o1r((byte) 17)).get(i7);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (s3hVar.a >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (s3hVar.b >> 32));
                                zyu zyuVar2 = zyuVar;
                                int iG2 = zyuVar2.g();
                                int iG3 = zyuVar2.g() + iG;
                                if (fIntBitsToFloat < iG2 || fIntBitsToFloat2 > iG3) {
                                    fValueOf = ((float) iG3) < fIntBitsToFloat2 ? Float.valueOf(fIntBitsToFloat2 - iG) : Float.valueOf(fIntBitsToFloat);
                                } else {
                                    fValueOf = null;
                                }
                                ln1.f0(to6Var, null, null, new k3v(fValueOf, zyuVar2, te1Var2, objArr == true ? 1 : 0, (byte) 2), 3);
                                function0.invoke();
                            }
                        }
                        long j3 = b96Var.a;
                        List listJ2 = fhxVar.j(gok.a, new gh5(true, -113169374, new r1i(gh5Var2, (byte) 2)));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ2));
                        Iterator it2 = listJ2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((znk) it2.next()).S(j3));
                        }
                        Iterator it3 = arrayList2.iterator();
                        int i8 = 0;
                        while (it3.hasNext()) {
                            i8 += ((jdq) it3.next()).b;
                        }
                        Iterator it4 = arrayList2.iterator();
                        if (it4.hasNext()) {
                            Integer numValueOf = Integer.valueOf(((jdq) it4.next()).c);
                            loop3: while (true) {
                                num = numValueOf;
                                do {
                                    if (!it4.hasNext()) {
                                        break loop3;
                                    }
                                    numValueOf = Integer.valueOf(((jdq) it4.next()).c);
                                } while (num.compareTo(numValueOf) >= 0);
                            }
                        }
                        return ook.w0(fhxVar, i8, num != null ? num.intValue() : 0, new f3v(arrayList2, b3));
                    }
                };
                wceVar.R0(function2);
                objO3 = function2;
            } else {
                te1Var2 = j210VarO0;
            }
            jq6.k(o7lVarQ, (Function2) objO3, wceVar, 0, 0);
        } else {
            wceVar.w0();
            te1Var2 = te1Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i2, i3, o7lVar, te1Var2, function0, gh5Var, i4) { // from class: kev
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ o7l e;
                public final /* synthetic */ te1 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ gh5 h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1572865);
                    cn1.f(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f0(j2q j2qVar) {
        Context contextA = y8c.a();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextA.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(j2qVar);
                bb20.q(objectOutputStream2);
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
                try {
                    Log.w("cn1", "Got unexpected exception while persisting events: ", th);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                } finally {
                    bb20.q(objectOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void g(b8 b8Var, civ civVar) {
        whv whvVar = civVar.d;
        nhl nhlVar = whvVar.b;
        Object objG = whvVar.b.g(hiv.z);
        if (objG == null) {
            objG = null;
        }
        put putVar = (put) objG;
        if (ln1.N(civVar)) {
            if (putVar != null && putVar.a == 8) {
                return;
            }
            Object objG2 = nhlVar.g(vhv.y);
            if (objG2 == null) {
                objG2 = null;
            }
            j7 j7Var = (j7) objG2;
            if (j7Var != null) {
                b8Var.b(new v7(R.id.accessibilityActionPageUp, j7Var.a));
            }
            Object objG3 = nhlVar.g(vhv.A);
            if (objG3 == null) {
                objG3 = null;
            }
            j7 j7Var2 = (j7) objG3;
            if (j7Var2 != null) {
                b8Var.b(new v7(R.id.accessibilityActionPageDown, j7Var2.a));
            }
            Object objG4 = nhlVar.g(vhv.z);
            if (objG4 == null) {
                objG4 = null;
            }
            j7 j7Var3 = (j7) objG4;
            if (j7Var3 != null) {
                b8Var.b(new v7(R.id.accessibilityActionPageLeft, j7Var3.a));
            }
            Object objG5 = nhlVar.g(vhv.B);
            j7 j7Var4 = (j7) (objG5 != null ? objG5 : null);
            if (j7Var4 != null) {
                b8Var.b(new v7(R.id.accessibilityActionPageRight, j7Var4.a));
            }
        }
    }

    public static final void g0(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final r96 h(Function1 function1) {
        Object aixVar = function1;
        if (function1 == bro.p) {
            return f;
        }
        if (function1 != null) {
            aixVar = new aix(function1);
        }
        return (r96) aixVar;
    }

    public static final yd5 h0(ddw ddwVar, Function1 function1, Function1 function2) {
        ddwVar.getClass();
        function1.getClass();
        function2.getClass();
        return ddwVar.h(h(function2), m(function1));
    }

    public static final nw3 i(njn njnVar) {
        return a930.p(new oa0(njnVar, null, (byte) 27));
    }

    public static final cj9 i0(xd5 xd5Var, Function1 function1, Function0 function0) {
        function1.getClass();
        function0.getClass();
        bro broVar = bro.o;
        if (function1 == broVar && function0 == vuh.n) {
            e74 e74Var = new e74((byte) 1);
            xd5Var.i(e74Var);
            return e74Var;
        }
        if (function1 != broVar) {
            return xd5Var.h(l(function0), new aix(function1));
        }
        kw3 kw3Var = new kw3(new zhx(function0));
        xd5Var.i(kw3Var);
        return kw3Var;
    }

    public static final vf3 j(ycd ycdVar, CoroutineContext coroutineContext) {
        return new vf3(new tg5(coroutineContext, ycdVar, (byte) 7), (byte) 2);
    }

    public static final vnh j0(qgn qgnVar, Function1 function1, Function0 function0, Function1 function2) {
        function1.getClass();
        function0.getClass();
        function2.getClass();
        r96 r96VarH = h(function2);
        r96 r96VarM = m(function1);
        wb wbVarL = l(function0);
        d0(r96VarH, "onNext is null");
        d0(r96VarM, "onError is null");
        d0(wbVarL, "onComplete is null");
        vnh vnhVar = new vnh(r96VarH, r96VarM, wbVarL);
        qgnVar.b(vnhVar);
        return vnhVar;
    }

    public static /* synthetic */ vnh k0(qgn qgnVar, Function1 function1, Function0 function0, Function1 function2, int i2) {
        if ((i2 & 1) != 0) {
            function1 = bro.o;
        }
        if ((i2 & 2) != 0) {
            function0 = vuh.n;
        }
        if ((i2 & 4) != 0) {
            function2 = bro.p;
        }
        return j0(qgnVar, function1, function0, function2);
    }

    public static final wb l(Function0 function0) {
        Object zhxVar = function0;
        if (function0 == vuh.n) {
            return e;
        }
        if (function0 != null) {
            zhxVar = new zhx(function0);
        }
        return (wb) zhxVar;
    }

    public static wnh l0(egd egdVar, Function1 function1, Function1 function2, int i2) {
        if ((i2 & 1) != 0) {
            function1 = bro.o;
        }
        vuh vuhVar = vuh.n;
        egdVar.getClass();
        return (wnh) egdVar.n(h(function2), m(function1), l(vuhVar), aid.INSTANCE);
    }

    public static final r96 m(Function1 function1) {
        Object aixVar = function1;
        if (function1 == bro.o) {
            return g;
        }
        if (function1 != null) {
            aixVar = new aix(function1);
        }
        return (r96) aixVar;
    }

    public static final d33 m0(JSONObject jSONObject) throws JSONException {
        opv opvVarI;
        jSONObject.getClass();
        d33 d33Var = new d33();
        String string = jSONObject.getString("event_type");
        string.getClass();
        d33Var.N = string;
        d33Var.a = Y("user_id", jSONObject);
        d33Var.b = Y("device_id", jSONObject);
        fzq fzqVarJ = null;
        d33Var.c = jSONObject.has(RtspHeaders.Values.TIME) ? Long.valueOf(jSONObject.getLong(RtspHeaders.Values.TIME)) : null;
        JSONObject jSONObjectX = X("event_properties", jSONObject);
        d33Var.O = jSONObjectX != null ? new LinkedHashMap(p45.g0(jSONObjectX)) : null;
        JSONObject jSONObjectX2 = X("user_properties", jSONObject);
        d33Var.P = jSONObjectX2 != null ? new LinkedHashMap(p45.g0(jSONObjectX2)) : null;
        JSONObject jSONObjectX3 = X("groups", jSONObject);
        d33Var.Q = jSONObjectX3 != null ? new LinkedHashMap(p45.g0(jSONObjectX3)) : null;
        JSONObject jSONObjectX4 = X("group_properties", jSONObject);
        d33Var.R = jSONObjectX4 != null ? new LinkedHashMap(p45.g0(jSONObjectX4)) : null;
        d33Var.i = Y("app_version", jSONObject);
        d33Var.k = Y("platform", jSONObject);
        d33Var.l = Y("os_name", jSONObject);
        d33Var.m = Y("os_version", jSONObject);
        d33Var.n = Y("device_brand", jSONObject);
        d33Var.o = Y("device_manufacturer", jSONObject);
        d33Var.p = Y("device_model", jSONObject);
        d33Var.q = Y("carrier", jSONObject);
        d33Var.r = Y(AdRevenueScheme.COUNTRY, jSONObject);
        d33Var.s = Y("region", jSONObject);
        d33Var.t = Y("city", jSONObject);
        d33Var.u = Y("dma", jSONObject);
        d33Var.A = Y("language", jSONObject);
        d33Var.G = jSONObject.has("price") ? Double.valueOf(jSONObject.getDouble("price")) : null;
        d33Var.H = jSONObject.has("quantity") ? Integer.valueOf(jSONObject.getInt("quantity")) : null;
        d33Var.F = jSONObject.has("revenue") ? Double.valueOf(jSONObject.getDouble("revenue")) : null;
        d33Var.I = Y("productId", jSONObject);
        d33Var.J = Y("revenueType", jSONObject);
        d33Var.K = Y("currency", jSONObject);
        d33Var.g = jSONObject.has("location_lat") ? Double.valueOf(jSONObject.getDouble("location_lat")) : null;
        d33Var.h = jSONObject.has("location_lng") ? Double.valueOf(jSONObject.getDouble("location_lng")) : null;
        d33Var.C = Y("ip", jSONObject);
        d33Var.j = Y("version_name", jSONObject);
        d33Var.v = Y("idfa", jSONObject);
        d33Var.w = Y("idfv", jSONObject);
        d33Var.x = Y("adid", jSONObject);
        d33Var.z = Y("android_id", jSONObject);
        d33Var.y = jSONObject.optString("android_app_set_id", null);
        d33Var.d = jSONObject.has("event_id") ? Long.valueOf(jSONObject.getLong("event_id")) : null;
        d33Var.e = jSONObject.has("session_id") ? Long.valueOf(jSONObject.getLong("session_id")) : null;
        d33Var.f = Y("insert_id", jSONObject);
        d33Var.B = jSONObject.has("library") ? jSONObject.getString("library") : null;
        d33Var.M = Y("partner_id", jSONObject);
        if (jSONObject.has("plan")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("plan");
            jSONObject2.getClass();
            opvVarI = f6j.I(jSONObject2);
        } else {
            opvVarI = null;
        }
        d33Var.D = opvVarI;
        if (jSONObject.has("ingestion_metadata")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("ingestion_metadata");
            jSONObject3.getClass();
            fzqVarJ = k4q.J(jSONObject3);
        }
        d33Var.E = fzqVarJ;
        return d33Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 n(yk6 yk6Var) {
        st8 st8Var;
        if (yk6Var instanceof st8) {
            st8Var = (st8) yk6Var;
            int i2 = st8Var.i;
            if ((i2 & Level.ALL_INT) != 0) {
                st8Var.i = i2 - Level.ALL_INT;
            } else {
                st8Var = new st8(yk6Var);
            }
        } else {
            st8Var = new st8(yk6Var);
        }
        Object obj = st8Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = st8Var.i;
        if (i3 == 0) {
            hzg.W(obj);
            st8Var.i = 1;
            d74 d74Var = new d74(1, ozg.b(st8Var));
            d74Var.q();
            if (d74Var.o() == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    public static final long n0(long j2) {
        boolean zL = wu9.l(j2);
        if (zL) {
            return wu9.f(wu9.n(j2, bb20.H0(999999L, cv9.NANOSECONDS)));
        }
        if (!zL) {
            return 0L;
        }
        k530.a();
        return 0L;
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static final ArrayList o0(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        Iterator it = ixr.l(0, jSONArray.length()).iterator();
        while (((oug) it).d) {
            JSONObject jSONObject = jSONArray.getJSONObject(((hug) it).nextInt());
            jSONObject.getClass();
            arrayList.add(m0(jSONObject));
        }
        return arrayList;
    }

    public static void p(boolean z) {
        if (z) {
            return;
        }
        qfu.e();
    }

    public static final int[] p0(JSONArray jSONArray) {
        jSONArray.getClass();
        int length = jSONArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = jSONArray.optInt(i2);
        }
        return iArr;
    }

    public static void q(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static final ArrayList q0(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        Iterator it = ixr.l(0, jSONArray.length()).iterator();
        while (((oug) it).d) {
            JSONObject jSONObject = jSONArray.getJSONObject(((hug) it).nextInt());
            jSONObject.getClass();
            arrayList.add(jSONObject);
        }
        return arrayList;
    }

    public static final void r(WorkDatabase workDatabase, kt5 kt5Var, l830 l830Var) {
        int i2;
        workDatabase.getClass();
        kt5Var.getClass();
        ArrayList arrayListL = iz4.l(l830Var);
        int i3 = 0;
        while (!arrayListL.isEmpty()) {
            l830 l830Var2 = (l830) oz4.C(arrayListL);
            List list = l830Var2.d;
            list.getClass();
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (!((o8o) it.next()).b.j.h.isEmpty() && (i2 = i2 + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            i3 += i2;
            List list3 = l830Var2.g;
            if (list3 != null) {
                arrayListL.addAll(list3);
            }
        }
        if (i3 == 0) {
            return;
        }
        x930 x930VarE = workDatabase.E();
        x930VarE.getClass();
        ivt ivtVarA = ivt.a(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            int i4 = cursorA0.moveToFirst() ? cursorA0.getInt(0) : 0;
            cursorA0.close();
            ivtVarA.b();
            if (i4 + i3 <= 8) {
                return;
            }
            k530.l(fbu.e(i4, i3, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: 8;\nalready enqueued count: ", ";\ncurrent enqueue operation count: ", ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        } catch (Throwable th) {
            cursorA0.close();
            ivtVarA.b();
            throw th;
        }
    }

    public static final Set r0(JSONObject jSONObject) {
        jSONObject.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        return zlv.s(vlv.b(itKeys));
    }

    public static void s(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            rr4.B(sb, "Must be called on ", name2, " thread, but got ", name);
            ea20.l(sb, ".");
        }
    }

    public static AbstractList s0(List list, t3e t3eVar) {
        return list instanceof RandomAccess ? new bqi(list, t3eVar) : new cqi(list, t3eVar);
    }

    public static void t(String str) {
        if (hf50.b()) {
            return;
        }
        k530.f(str);
    }

    public static void t0(Object obj) throws Throwable {
        if (obj instanceof sa30) {
            sao.V(((sa30) obj).a);
            throw null;
        }
    }

    public static void u(String str) {
        if (TextUtils.isEmpty(str)) {
            k530.l("Given String is empty or null");
        }
    }

    public static void u0(int i2, String str) {
        if (i2 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i2);
    }

    public static void v(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            k530.l(str2);
        }
    }

    public static void w(String str) {
        if (hf50.b()) {
            k530.f(str);
        }
    }

    public static void x(Object obj) {
        if (obj != null) {
            return;
        }
        k530.j("null reference");
    }

    public static void y(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void z(String str, boolean z) {
        if (z) {
            return;
        }
        k530.f(str);
    }
}
