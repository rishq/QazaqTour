package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.node.Owner;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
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
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.c;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ln1 {
    public static rdt h;
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};
    public static final int[] e = new int[0];
    public static final long[] f = new long[0];
    public static final Object[] g = new Object[0];
    public static final nkw i = new nkw((byte) 0);
    public static final okw j = new okw((byte) 0);
    public static final v540 k = new v540((byte) 4);

    public static void A(Object obj) {
        obj.getClass();
    }

    public static final cj9 A0(xd5 xd5Var, String str, String str2, Function0 function0) {
        function0.getClass();
        return cn1.i0(xd5Var, new weu(str, str2, (byte) 0), function0);
    }

    public static void B(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static yd5 B0(ddw ddwVar, String str, String str2, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        byte b2 = 3;
        if ((i2 & 4) != 0) {
            function1 = new ebu(b2);
        }
        ddwVar.getClass();
        return cn1.h0(ddwVar, new weu(str, str2, b2), function1);
    }

    public static void C(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            wg3.m(l(i2, i3, "index"));
        }
    }

    public static /* synthetic */ cj9 C0(xd5 xd5Var, String str, Function0 function0, int i2) {
        String str2 = (i2 & 2) != 0 ? null : "error restarting from notification";
        if ((i2 & 4) != 0) {
            function0 = new a8j((byte) 8);
        }
        return A0(xd5Var, str, str2, function0);
    }

    public static void D(int i2, int i3, int i4) {
        String strL;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strL = l(i2, i4, "start index");
            } else {
                strL = (i3 < 0 || i3 > i4) ? l(i3, i4, "end index") : mcj.Z("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strL);
        }
    }

    public static vnh D0(qgn qgnVar, String str, String str2, h0x h0xVar, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        Function0 a8jVar = h0xVar;
        if ((i2 & 4) != 0) {
            a8jVar = new a8j((byte) 6);
        }
        byte b2 = 2;
        if ((i2 & 8) != 0) {
            function1 = new ebu(b2);
        }
        qgnVar.getClass();
        byte b3 = 1;
        vnh vnhVar = new vnh(new xeu(function1, b3), new qo4(new weu(str, str2, b2), (byte) 4), new yeu(a8jVar, b3));
        qgnVar.b(vnhVar);
        return vnhVar;
    }

    public static void E(String str, boolean z) {
        if (z) {
            return;
        }
        k530.f(str);
    }

    public static wnh E0(n2 n2Var, String str, Function1 function1, int i2) {
        byte b2 = 0;
        return (wnh) n2Var.n(new xeu(function1, b2), new qo4(new weu(str, (i2 & 2) != 0 ? null : "Error retrieving location", (byte) 1), (byte) 3), new yeu(new a8j((byte) 7), b2), aid.INSTANCE);
    }

    public static void F(boolean z) {
        if (z) {
            return;
        }
        ea20.q();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c A[PHI: r14
  0x004c: PHI (r14v5 float) = (r14v4 float), (r14v6 float) binds: [B:16:0x0059, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073 A[PHI: r10
  0x0073: PHI (r10v9 float) = (r10v3 float), (r10v10 float) binds: [B:24:0x0080, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    public static final long F0(long j2, int i2, int[] iArr, int i3) {
        float f2;
        float fIntBitsToFloat;
        float f3;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3 = Math.abs(iArr[0]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j2 >> 32)) - (i2 * (-1.0f));
        float fIntBitsToFloat4 = Math.abs(iArr[1]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j2 & 4294967295L)) - (i3 * (-1.0f));
        int i4 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i4) >= 0.0f) {
            f2 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i4);
            if (f2 > fIntBitsToFloat) {
                f2 = fIntBitsToFloat;
            }
        } else {
            f2 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i4);
            if (f2 < fIntBitsToFloat) {
                f2 = fIntBitsToFloat;
            }
        }
        int i5 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i5) >= 0.0f) {
            f3 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i5);
            if (f3 > fIntBitsToFloat2) {
                f3 = fIntBitsToFloat2;
            }
        } else {
            f3 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i5);
            if (f3 < fIntBitsToFloat2) {
                f3 = fIntBitsToFloat2;
            }
        }
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static mn4 G(Class cls) {
        int i2 = 0;
        while (cls.isArray()) {
            i2++;
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.isPrimitive()) {
            if (cls.equals(Void.TYPE)) {
                return new mn4(oie.L(j2x.d.i()), i2);
            }
            l5r primitiveType = vch.get(cls.getName()).getPrimitiveType();
            primitiveType.getClass();
            return i2 > 0 ? new mn4(oie.L(primitiveType.getArrayTypeFqName()), i2 - 1) : new mn4(oie.L(primitiveType.getTypeFqName()), i2);
        }
        jn4 jn4VarA = zms.a(cls);
        String str = v6h.a;
        jn4 jn4VarF = v6h.f(jn4VarA.a());
        if (jn4VarF != null) {
            jn4VarA = jn4VarF;
        }
        return new mn4(jn4VarA, i2);
    }

    public static final float G0(float f2, rk5 rk5Var) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).x0(f2);
    }

    public static final Object H(add addVar, y3e y3eVar, Continuation continuation, Function0 function0, ycd[] ycdVarArr) {
        c15 c15Var = new c15(addVar, y3eVar, null, function0, ycdVarArr);
        bdd bddVar = new bdd(continuation, continuation.getContext());
        Object objE = wsy.e(bddVar, true, bddVar, c15Var);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
    }

    public static final mtk H0(mgl mglVar) {
        return l3j.J(mglVar, new y5i((byte) 25));
    }

    public static final qgn I(qgn qgnVar, qgn qgnVar2) {
        qgnVar.getClass();
        qgnVar2.getClass();
        return qgn.i(new bwm((byte) 29), qgnVar, qgnVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r15 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object I0(defpackage.swx r12, defpackage.aky r13, defpackage.msq r14, defpackage.x23 r15) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.I0(swx, aky, msq, x23):java.lang.Object");
    }

    public static final mtk J(mgl mglVar, mgl mglVar2, Function2 function2) {
        return l3j.N(mglVar, new nwh((Object) mglVar2, (Object) function2, (byte) 17));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c3, code lost:
    
        if (r14 == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object J0(defpackage.swx r10, defpackage.aky r11, defpackage.msq r12, int r13, defpackage.x23 r14) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.J0(swx, aky, msq, int, x23):java.lang.Object");
    }

    public static final int K(float f2) {
        return gmk.b(f2) * (-1);
    }

    public static final Object K0(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        Unsafe unsafe;
        long j2;
        Object objY0;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(Boolean.FALSE, new oh5((byte) 11))).booleanValue() ? context.plus(coroutineContext) : go6.a(context, coroutineContext, false);
        cn3.K(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            fxu fxuVar = new fxu(continuation, coroutineContextPlus);
            objY0 = wsy.e(fxuVar, true, fxuVar, function2);
        } else {
            zk6 zk6Var = e.m1;
            if (Intrinsics.f(coroutineContextPlus.get(zk6Var), context.get(zk6Var))) {
                oa10 oa10Var = new oa10(continuation, coroutineContextPlus);
                CoroutineContext coroutineContext2 = oa10Var.e;
                Object objC = dry.c(coroutineContext2, null);
                try {
                    Object objE = wsy.e(oa10Var, true, oa10Var, function2);
                    dry.a(coroutineContext2, objC);
                    objY0 = objE;
                } catch (Throwable th) {
                    dry.a(coroutineContext2, objC);
                    throw th;
                }
            } else {
                ki9 ki9Var = new ki9(continuation, coroutineContextPlus);
                p45.c0(function2, ki9Var, ki9Var);
                do {
                    unsafe = rp.a;
                    j2 = ki9.g;
                    int intVolatile = unsafe.getIntVolatile(ki9Var, j2);
                    if (intVolatile != 0) {
                        if (intVolatile != 2) {
                            k530.f("Already suspended");
                            return null;
                        }
                        objY0 = al6.Y0(ki9Var.M());
                        if (objY0 instanceof gf5) {
                            throw ((gf5) objY0).a;
                        }
                    }
                } while (!unsafe.compareAndSwapInt(ki9Var, j2, 0, 1));
                objY0 = vo6.COROUTINE_SUSPENDED;
            }
        }
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objY0;
    }

    public static final c410 L(c410 c410Var, t310 t310Var) {
        if (t310Var == null || c410Var.a() == sc20.INVARIANT) {
            return c410Var;
        }
        if (t310Var.s() != c410Var.a()) {
            return new d410(new v84(c410Var));
        }
        if (!c410Var.c()) {
            return new d410(c410Var.b());
        }
        vbj vbjVar = fcj.e;
        vbjVar.getClass();
        return new d410(new j2i(vbjVar, new e6(c410Var, (byte) 5)));
    }

    public static i410 L0(i410 i410Var) {
        i410Var.getClass();
        if (!(i410Var instanceof rig)) {
            return new a94(i410Var, (byte) 0);
        }
        rig rigVar = (rig) i410Var;
        t310[] t310VarArr = rigVar.b;
        ArrayList<Pair> arrayListE0 = w52.e0(rigVar.c, t310VarArr);
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListE0));
        for (Pair pair : arrayListE0) {
            arrayList.add(L((c410) pair.b, (t310) pair.c));
        }
        return new rig(t310VarArr, (c410[]) arrayList.toArray(new c410[0]), true);
    }

    public static boolean M(cw3 cw3Var, cw3 cw3Var2) {
        cw3Var.getClass();
        cw3Var2.getClass();
        if (!(cw3Var2 instanceof n6h) || !(cw3Var instanceof q4e)) {
            return false;
        }
        n6h n6hVar = (n6h) cw3Var2;
        n6hVar.x().size();
        q4e q4eVar = (q4e) cw3Var;
        q4eVar.x().size();
        List listX = n6hVar.a().x();
        listX.getClass();
        List listX2 = q4eVar.q0().x();
        listX2.getClass();
        for (Pair pair : CollectionsKt.U0(listX, listX2)) {
            lc20 lc20Var = (lc20) pair.b;
            lc20 lc20Var2 = (lc20) pair.c;
            lc20Var.getClass();
            boolean z = h0((q4e) cw3Var2, lc20Var) instanceof tdh;
            lc20Var2.getClass();
            if (z != (h0(q4eVar, lc20Var2) instanceof tdh)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean N(civ civVar) {
        return !civVar.k().b.c(hiv.j);
    }

    public static final yra O(Enum[] enumArr) {
        enumArr.getClass();
        return new yra(enumArr);
    }

    public static int P(int i2, float f2, int i3) {
        if (i2 == i3 || f2 <= 0.0f) {
            return i2;
        }
        if (f2 >= 1.0f) {
            return i3;
        }
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fA = a(((i2 >> 16) & 255) / 255.0f);
        float fA2 = a(((i2 >> 8) & 255) / 255.0f);
        float fA3 = a((i2 & 255) / 255.0f);
        float fA4 = a(((i3 >> 16) & 255) / 255.0f);
        float fA5 = a(((i3 >> 8) & 255) / 255.0f);
        float fA6 = a((i3 & 255) / 255.0f);
        float fA7 = u.a(f4, f3, f2, f3);
        float fA8 = u.a(fA4, fA, f2, fA);
        float fA9 = u.a(fA5, fA2, f2, fA2);
        float fA10 = u.a(fA6, fA3, f2, fA3);
        float fD = d(fA8) * 255.0f;
        float fD2 = d(fA9) * 255.0f;
        return Math.round(d(fA10) * 255.0f) | (Math.round(fD) << 16) | (Math.round(fA7 * 255.0f) << 24) | (Math.round(fD2) << 8);
    }

    public static final ne5 Q(xd5 xd5Var) {
        return xd5Var.k(tvu.a).g(tvu.e);
    }

    public static final ehn R(qgn qgnVar) {
        return qgnVar.E(tvu.a).w(tvu.e);
    }

    public static final gfw S(ddw ddwVar) {
        ddwVar.getClass();
        return ddwVar.l(tvu.a).g(tvu.e);
    }

    public static String T(Context context) {
        context.getClass();
        if (ao1.a() == null) {
            synchronized (ao1.c()) {
                try {
                    if (ao1.a() == null) {
                        String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                        if (!qp6.a.contains(ao1.class)) {
                            try {
                                ao1.f = string;
                            } catch (Throwable th) {
                                qp6.a(ao1.class, th);
                            }
                        }
                        if (ao1.a() == null) {
                            UUID uuidRandomUUID = UUID.randomUUID();
                            uuidRandomUUID.getClass();
                            String strJ = Intrinsics.j(uuidRandomUUID, "XZ");
                            if (!qp6.a.contains(ao1.class)) {
                                try {
                                    ao1.f = strJ;
                                } catch (Throwable th2) {
                                    qp6.a(ao1.class, th2);
                                }
                            }
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", ao1.a()).apply();
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        String strA = ao1.a();
        if (strA != null) {
            return strA;
        }
        k530.f("Required value was null.");
        return null;
    }

    public static final boolean U(civ civVar) {
        Object objG = civVar.d.b.g(hiv.K);
        if (objG == null) {
            objG = null;
        }
        bxy bxyVar = (bxy) objG;
        nhl nhlVar = civVar.d.b;
        Object objG2 = nhlVar.g(hiv.z);
        if (objG2 == null) {
            objG2 = null;
        }
        put putVar = (put) objG2;
        boolean z = bxyVar != null;
        Object objG3 = nhlVar.g(hiv.J);
        if (((Boolean) (objG3 != null ? objG3 : null)) == null || (putVar != null && putVar.a == 4)) {
            return z;
        }
        return true;
    }

    public static final String V(civ civVar, Resources resources) {
        int iD;
        whv whvVar = civVar.d;
        whv whvVar2 = civVar.d;
        Object objG = whvVar.b.g(hiv.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        nhl nhlVar = whvVar2.b;
        Object objG2 = nhlVar.g(hiv.K);
        if (objG2 == null) {
            objG2 = null;
        }
        bxy bxyVar = (bxy) objG2;
        Object objG3 = nhlVar.g(hiv.z);
        if (objG3 == null) {
            objG3 = null;
        }
        put putVar = (put) objG3;
        if (bxyVar != null) {
            int i2 = h41.a[bxyVar.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        k530.a();
                        return null;
                    }
                    if (objG == null) {
                        objG = resources.getString(com.alltrails.alltrails.R.string.indeterminate);
                    }
                } else if (putVar != null && putVar.a == 2 && objG == null) {
                    objG = resources.getString(com.alltrails.alltrails.R.string.state_off);
                }
            } else if (putVar != null && putVar.a == 2 && objG == null) {
                objG = resources.getString(com.alltrails.alltrails.R.string.state_on);
            }
        }
        Object objG4 = nhlVar.g(hiv.J);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((putVar == null || putVar.a != 4) && objG == null) {
                objG = zBooleanValue ? resources.getString(com.alltrails.alltrails.R.string.selected) : resources.getString(com.alltrails.alltrails.R.string.not_selected);
            }
        }
        Object objG5 = nhlVar.g(hiv.c);
        if (objG5 == null) {
            objG5 = null;
        }
        cfr cfrVar = (cfr) objG5;
        if (cfrVar != null) {
            if (cfrVar != cfr.d) {
                if (objG == null) {
                    pr4 pr4Var = cfrVar.b;
                    float fFloatValue = ((Number) pr4Var.l()).floatValue() - ((Number) pr4Var.f()).floatValue() == 0.0f ? 0.0f : (cfrVar.a - ((Number) pr4Var.f()).floatValue()) / (((Number) pr4Var.l()).floatValue() - ((Number) pr4Var.f()).floatValue());
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    if (fFloatValue == 0.0f) {
                        iD = 0;
                    } else {
                        iD = fFloatValue == 1.0f ? 100 : ixr.d(Math.round(fFloatValue * 100.0f), 1, 99);
                    }
                    objG = resources.getString(com.alltrails.alltrails.R.string.template_percent, Integer.valueOf(iD));
                }
            } else if (objG == null) {
                objG = resources.getString(com.alltrails.alltrails.R.string.in_progress);
            }
        }
        liv livVar = hiv.G;
        if (nhlVar.c(livVar)) {
            nhl nhlVar2 = new civ(civVar.a, true, civVar.c, whvVar2).k().b;
            Object objG6 = nhlVar2.g(hiv.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = nhlVar2.g(hiv.C);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = nhlVar2.g(livVar);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(com.alltrails.alltrails.R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final vf1 W(civ civVar) {
        Object objG = civVar.d.b.g(hiv.G);
        if (objG == null) {
            objG = null;
        }
        vf1 vf1Var = (vf1) objG;
        Object objG2 = civVar.d.b.g(hiv.C);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return vf1Var == null ? list != null ? (vf1) CollectionsKt.firstOrNull(list) : null : vf1Var;
    }

    public static final View X(Activity activity) {
        if (qp6.a.contains(ln1.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            qp6.a(ln1.class, th);
            return null;
        }
    }

    public static final int Y(long j2) {
        int i2 = Math.abs(Float.intBitsToFloat((int) (j2 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j2 & 4294967295L))) >= 0.5f ? i2 | 2 : i2;
    }

    public static final o7l Z(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new ie3(function1));
    }

    public static float a(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static o7l a0(float f2, float f3, float f4, float f5, rwv rwvVar, int i2) {
        float f6 = (i2 & 1) != 0 ? 1.0f : f2;
        float f7 = (i2 & 2) != 0 ? 1.0f : f3;
        float f8 = (i2 & 4) != 0 ? 1.0f : f4;
        float f9 = (i2 & 32) != 0 ? 0.0f : f5;
        long j2 = fo00.b;
        rwv rwvVar2 = (i2 & 2048) != 0 ? bb20.k : rwvVar;
        long j3 = q4f.a;
        return new n4f(f6, f7, f8, f9, 0.0f, j2, rwvVar2, false, j3, j3, 0);
    }

    public static final void b(final how howVar, o7l o7lVar, y3e y3eVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1354335728);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? wceVar.h(howVar) : wceVar.j(howVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(y3eVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            Object obj = objO0;
            if (objO0 == qk5.a) {
                n9c n9cVar = new n9c();
                n9cVar.a = new Object();
                n9cVar.b = new ArrayList();
                wceVar.R0(n9cVar);
                obj = n9cVar;
            }
            final n9c n9cVar2 = (n9c) obj;
            final String strG = o41.G(wceVar, 7);
            Object obj2 = n9cVar2.a;
            ArrayList arrayList = n9cVar2.b;
            if (Intrinsics.f(howVar, obj2)) {
                wceVar.F0(95881138);
                wceVar.C();
            } else {
                wceVar.F0(93279711);
                n9cVar2.a = howVar;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList2.add((how) ((m9c) arrayList.get(i4)).c());
                }
                final ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(howVar)) {
                    arrayList3.add(howVar);
                }
                arrayList.clear();
                ArrayList arrayListA = ioi.a(arrayList3);
                int size2 = arrayListA.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    final how howVar2 = (how) arrayListA.get(i5);
                    arrayList.add(new m9c(howVar2, szr.K(-1032415134, wceVar, new y3e() { // from class: kow
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            Function2 function2 = (Function2) obj3;
                            rk5 rk5Var2 = (rk5) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((wce) rk5Var2).j(function2) ? 4 : 2;
                            }
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                how howVar3 = howVar2;
                                boolean zF = Intrinsics.f(howVar3, howVar);
                                int i6 = zF ? 150 : 75;
                                int i7 = (!zF || ioi.a(arrayList3).size() == 1) ? 0 : 75;
                                j210 j210Var = new j210(i6, i7, wx9.d);
                                boolean zJ = wceVar2.j(howVar3);
                                n9c n9cVar3 = n9cVar2;
                                boolean zJ2 = zJ | wceVar2.j(n9cVar3);
                                Object objO1 = wceVar2.o0();
                                pk5 pk5Var = qk5.a;
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new ycv(howVar3, n9cVar3, HttpConstants.CR);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                Object objO2 = wceVar2.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = cn3.a(!zF ? 1.0f : 0.0f);
                                    wceVar2.R0(objO2);
                                }
                                hb1 hb1Var = (hb1) objO2;
                                Boolean boolValueOf = Boolean.valueOf(zF);
                                boolean zJ3 = wceVar2.j(hb1Var) | wceVar2.i(zF) | wceVar2.j(j210Var) | wceVar2.h(function0);
                                Object objO3 = wceVar2.o0();
                                if (zJ3 || objO3 == pk5Var) {
                                    ep5 ep5Var = new ep5(hb1Var, zF, j210Var, function0, (Continuation) null);
                                    wceVar2.R0(ep5Var);
                                    objO3 = ep5Var;
                                }
                                isg.k(wceVar2, boolValueOf, (Function2) objO3);
                                ue1 ue1Var = hb1Var.c;
                                j210 j210Var2 = new j210(i6, i7, wx9.a);
                                Object objO4 = wceVar2.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = cn3.a(zF ? 0.8f : 1.0f);
                                    wceVar2.R0(objO4);
                                }
                                hb1 hb1Var2 = (hb1) objO4;
                                Boolean boolValueOf2 = Boolean.valueOf(zF);
                                boolean zJ4 = wceVar2.j(hb1Var2) | wceVar2.i(zF) | wceVar2.j(j210Var2);
                                Object objO5 = wceVar2.o0();
                                if (zJ4 || objO5 == pk5Var) {
                                    q93 q93Var = new q93((Object) hb1Var2, zF, (Object) j210Var2, (Continuation) null, (byte) 19);
                                    wceVar2.R0(q93Var);
                                    objO5 = q93Var;
                                }
                                isg.k(wceVar2, boolValueOf2, (Function2) objO5);
                                ue1 ue1Var2 = hb1Var2.c;
                                o7l o7lVarA0 = ln1.a0(((Number) ((nqw) ue1Var2.c).getValue()).floatValue(), ((Number) ((nqw) ue1Var2.c).getValue()).floatValue(), ((Number) ((nqw) ue1Var.c).getValue()).floatValue(), 0.0f, null, 131064);
                                boolean zI = wceVar2.i(zF);
                                String str = strG;
                                boolean zH = zI | wceVar2.h(str) | wceVar2.j(howVar3);
                                Object objO6 = wceVar2.o0();
                                if (zH || objO6 == pk5Var) {
                                    objO6 = new e43(zF, str, howVar3);
                                    wceVar2.R0(objO6);
                                }
                                o7l o7lVarC = yhv.c(o7lVarA0, false, (Function1) objO6);
                                mok mokVarC = rj3.c(jy9.c, false);
                                int iQ0 = al6.q0(wceVar2);
                                q2q q2qVarP = wceVar2.P();
                                o7l o7lVarF = e78.F(wceVar2, o7lVarC);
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
                                function2.invoke(wceVar2, Integer.valueOf(iIntValue & 14));
                                wceVar2.z();
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    })));
                }
                wceVar.C();
            }
            mok mokVarC = rj3.c(jy9.c, false);
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            wa1 wa1Var = ik5.j;
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            h7z.f(wceVar, o7lVarF, ik5.d);
            f6s f6sVarV = wceVar.V();
            if (f6sVarV == null) {
                k530.f("no recompose scope found");
                return;
            }
            wceVar.n0(f6sVarV);
            n9cVar2.c = f6sVarV;
            wceVar.F0(-1757732554);
            int size3 = arrayList.size();
            for (int i6 = 0; i6 < size3; i6++) {
                m9c m9cVar = (m9c) arrayList.get(i6);
                how howVar3 = (how) m9cVar.a();
                y3e y3eVarB = m9cVar.b();
                wceVar.A0(-1515535286, howVar3);
                ((gh5) y3eVarB).invoke(szr.K(2017516783, wceVar, new jd9(y3eVar, howVar3, (byte) 6)), wceVar, 6);
                wceVar.y();
            }
            wceVar.C();
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh5((Object) howVar, (Object) o7lVar, (Object) y3eVar, i2, (byte) 5);
        }
    }

    public static o7l b0(o7l o7lVar, float f2, float f3, float f4, float f5, long j2, rwv rwvVar, int i2) {
        float f6 = (i2 & 1) != 0 ? 1.0f : f2;
        float f7 = (i2 & 2) != 0 ? 1.0f : f3;
        float f8 = (i2 & 4) != 0 ? 1.0f : f4;
        float f9 = (i2 & 256) != 0 ? 0.0f : f5;
        long j3 = (i2 & 1024) != 0 ? fo00.b : j2;
        rwv rwvVar2 = (i2 & 2048) != 0 ? bb20.k : rwvVar;
        boolean z = (i2 & 4096) == 0;
        long j4 = q4f.a;
        return o7lVar.d(new n4f(f6, f7, f8, 0.0f, f9, j3, rwvVar2, z, j4, j4, (i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? 0 : 1));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0136  */
    /* JADX WARN: Code duplicated, block: B:105:0x0139  */
    /* JADX WARN: Code duplicated, block: B:108:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0147  */
    /* JADX WARN: Code duplicated, block: B:112:0x014c  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0167  */
    /* JADX WARN: Code duplicated, block: B:122:0x0170  */
    /* JADX WARN: Code duplicated, block: B:124:0x017a  */
    /* JADX WARN: Code duplicated, block: B:128:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:154:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x022a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0242  */
    /* JADX WARN: Code duplicated, block: B:159:0x0244  */
    /* JADX WARN: Code duplicated, block: B:161:0x0248  */
    /* JADX WARN: Code duplicated, block: B:162:0x024a  */
    /* JADX WARN: Code duplicated, block: B:165:0x025b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0261  */
    /* JADX WARN: Code duplicated, block: B:172:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x026f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0300  */
    /* JADX WARN: Code duplicated, block: B:179:0x031b  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0118  */
    /* JADX WARN: Code duplicated, block: B:96:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    public static final void c(final h0p h0pVar, o7l o7lVar, aso asoVar, iwo iwoVar, int i2, float f2, ja3 ja3Var, hpw hpwVar, boolean z, Function1 function1, nvm nvmVar, gjk gjkVar, t51 t51Var, final gh5 gh5Var, rk5 rk5Var, final int i3, final int i4, final int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        aso asoVar2;
        int i8;
        int i9;
        iwo iwoVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f3;
        int i15;
        int i16;
        ja3 ja3Var2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z2;
        final boolean z3;
        final nvm nvmVar2;
        final t51 t51Var2;
        final ja3 ja3Var3;
        final o7l o7lVar3;
        final aso asoVar3;
        final iwo iwoVar3;
        final hpw hpwVar2;
        final Function1 function2;
        final gjk gjkVar2;
        final float f4;
        final int i27;
        f6s f6sVarE;
        o7l o7lVar4;
        aso csoVar;
        iwo iwoVar4;
        yzo yzoVar;
        ch8 ch8VarA;
        qzw qzwVarB0;
        huh huhVar;
        boolean zH;
        Object objO0;
        boolean z4;
        Function1 function3;
        lbo lboVar;
        boolean z5;
        Object objO1;
        ja3 ja3Var4;
        gjk gjkVar3;
        t51 t51VarA;
        int i28;
        int i29;
        Function1 function4;
        nvm nvmVar3;
        int i30;
        aso asoVar4;
        o7l o7lVar5;
        float f5;
        boolean z6;
        hpw hpwVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1860873769);
        if ((i3 & 6) == 0) {
            i6 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i31 = i5 & 2;
        if (i31 == 0) {
            if ((i3 & 48) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i3 & 384) == 0) {
                    asoVar2 = asoVar;
                    if (wceVar.h(asoVar2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i3 & 3072) == 0) {
                        iwoVar2 = iwoVar;
                        if (wceVar.h(iwoVar2)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i3 & 24576) == 0) {
                            i12 = i2;
                            if (wceVar.f(i12)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i6 |= i13;
                        }
                        i14 = i5 & 32;
                        if (i14 != 0) {
                            i6 |= 196608;
                            f3 = f2;
                        } else {
                            f3 = f2;
                            if ((i3 & 196608) == 0) {
                                if (wceVar.e(f3)) {
                                    i15 = 131072;
                                } else {
                                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                                }
                                i6 |= i15;
                            }
                        }
                        i16 = i5 & 64;
                        if (i16 != 0) {
                            i6 |= 1572864;
                            ja3Var2 = ja3Var;
                        } else {
                            ja3Var2 = ja3Var;
                            if ((i3 & 1572864) == 0) {
                                if (wceVar.h(ja3Var2)) {
                                    i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i17 = 524288;
                                }
                                i6 |= i17;
                            }
                        }
                        if ((i3 & 12582912) == 0) {
                            i6 |= 4194304;
                        }
                        i18 = i5 & 256;
                        if (i18 != 0) {
                            if ((i3 & 100663296) == 0) {
                                if (wceVar.i(z)) {
                                    i19 = 67108864;
                                } else {
                                    i19 = 33554432;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 805306368;
                            i21 = i5 & 1024;
                            if (i21 != 0) {
                                i22 = i4 | 6;
                            } else if ((i4 & 6) == 0) {
                                if (wceVar.j(function1)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i4 | i23;
                            } else {
                                i22 = i4;
                            }
                            if ((i4 & 48) == 0) {
                                i22 |= 16;
                            }
                            i24 = i22;
                            i25 = i24 | 384;
                            if ((i4 & 3072) == 0) {
                                i26 = i24 | 1408;
                            } else {
                                i26 = i25;
                            }
                            if ((i4 & 24576) != 0) {
                                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                            }
                            if ((i20 & 306783379) == 306783378 || (i26 & 9363) != 9362) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (wceVar.t0(i20 & 1, z2)) {
                                wceVar.y0();
                                if ((i3 & 1) != 0 || wceVar.R()) {
                                    if (i31 != 0) {
                                        o7lVar4 = l7l.b;
                                    } else {
                                        o7lVar4 = o7lVar2;
                                    }
                                    if (i7 != 0) {
                                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                    } else {
                                        csoVar = asoVar2;
                                    }
                                    if (i9 != 0) {
                                        iwoVar4 = vlf.p;
                                    } else {
                                        iwoVar4 = iwoVar2;
                                    }
                                    if (i11 != 0) {
                                        i12 = 0;
                                    }
                                    if (i14 != 0) {
                                        f3 = 0.0f;
                                    }
                                    if (i16 != 0) {
                                        ja3Var2 = jy9.m;
                                    }
                                    int i32 = (i20 & 14) | 196608;
                                    yzoVar = new yzo();
                                    ch8VarA = hxw.a(wceVar);
                                    Map map = hp20.a;
                                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                    j39 j39Var = (j39) wceVar.n(lm5.h);
                                    huhVar = (huh) wceVar.n(lm5.n);
                                    o7l o7lVar6 = o7lVar4;
                                    zH = ((((i32 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i32 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var) | wceVar.f(huhVar.ordinal());
                                    objO0 = wceVar.o0();
                                    pk5 pk5Var = qk5.a;
                                    if (zH || objO0 == pk5Var) {
                                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                        wceVar.R0(objO0);
                                    }
                                    hpw hpwVar4 = (hpw) objO0;
                                    int i33 = i20 & (-29360129);
                                    if (i18 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z;
                                    }
                                    if (i21 != 0) {
                                        function3 = null;
                                    } else {
                                        function3 = function1;
                                    }
                                    lboVar = lbo.Horizontal;
                                    int i34 = (i20 & 14) | 432;
                                    z5 = (((i34 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i34 & 6) == 4;
                                    objO1 = wceVar.o0();
                                    if (z5 || objO1 == pk5Var) {
                                        objO1 = new wp8(h0pVar, lboVar);
                                        wceVar.R0(objO1);
                                    }
                                    ja3Var4 = ja3Var2;
                                    gjkVar3 = gjk.r;
                                    t51VarA = uqo.a(wceVar);
                                    i28 = i12;
                                    i29 = i26 & (-7281);
                                    function4 = function3;
                                    nvmVar3 = (wp8) objO1;
                                    i30 = i33;
                                    asoVar4 = csoVar;
                                    o7lVar5 = o7lVar6;
                                    f5 = f3;
                                    z6 = z4;
                                    hpwVar3 = hpwVar4;
                                } else {
                                    wceVar.w0();
                                    int i35 = i20 & (-29360129);
                                    int i36 = i26 & (-7281);
                                    hpwVar3 = hpwVar;
                                    function4 = function1;
                                    gjkVar3 = gjkVar;
                                    i30 = i35;
                                    o7lVar5 = o7lVar2;
                                    iwoVar4 = iwoVar2;
                                    i28 = i12;
                                    i29 = i36;
                                    f5 = f3;
                                    ja3Var4 = ja3Var2;
                                    asoVar4 = asoVar2;
                                    z6 = z;
                                    nvmVar3 = nvmVar;
                                    t51VarA = t51Var;
                                }
                                wceVar.x();
                                o7l o7lVar7 = o7lVar5;
                                int i37 = i30 >> 6;
                                int i38 = i30 << 12;
                                int i39 = i29 << 6;
                                ut3.O(o7lVar7, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i37 & 3670016) | (i38 & 234881024) | (i38 & 1879048192), (i39 & 896) | ((i30 >> 9) & 14) | 3072 | (i37 & 57344) | (458752 & (i29 << 9)) | (i39 & 3670016));
                                float f6 = f5;
                                hpwVar2 = hpwVar3;
                                iwoVar3 = iwoVar4;
                                z3 = z6;
                                i27 = i28;
                                ja3Var3 = ja3Var4;
                                gjkVar2 = gjkVar3;
                                t51Var2 = t51VarA;
                                f4 = f6;
                                Function1 function5 = function4;
                                nvmVar2 = nvmVar3;
                                function2 = function5;
                                asoVar3 = asoVar4;
                                o7lVar3 = o7lVar7;
                            } else {
                                wceVar.w0();
                                z3 = z;
                                nvmVar2 = nvmVar;
                                t51Var2 = t51Var;
                                ja3Var3 = ja3Var2;
                                o7lVar3 = o7lVar2;
                                asoVar3 = asoVar2;
                                iwoVar3 = iwoVar2;
                                hpwVar2 = hpwVar;
                                function2 = function1;
                                gjkVar2 = gjkVar;
                                f4 = f3;
                                i27 = i12;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new Function2() { // from class: ozo
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iI0 = p45.i0(i3 | 1);
                                        int iI1 = p45.i0(i4);
                                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                        return Unit.a;
                                    }
                                };
                            }
                        }
                        i6 |= 100663296;
                        i20 = i6 | 805306368;
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (wceVar.j(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i22 |= 16;
                        }
                        i24 = i22;
                        i25 = i24 | 384;
                        if ((i4 & 3072) == 0) {
                            i26 = i24 | 1408;
                        } else {
                            i26 = i25;
                        }
                        if ((i4 & 24576) != 0) {
                            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                        }
                        if ((i20 & 306783379) == 306783378) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (wceVar.t0(i20 & 1, z2)) {
                            wceVar.y0();
                            if ((i3 & 1) != 0) {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i310 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map2 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var2 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar8 = o7lVar4;
                                zH = ((((i310 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i310 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var2) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var2 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar5 = (hpw) objO0;
                                int i311 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i312 = (i20 & 14) | 432;
                                if (((i312 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i311;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar8;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar5;
                            } else {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i313 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map3 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var3 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar9 = o7lVar4;
                                zH = ((((i313 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i313 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var3) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var3 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar6 = (hpw) objO0;
                                int i314 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i315 = (i20 & 14) | 432;
                                if (((i315 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i314;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar9;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar6;
                            }
                            wceVar.x();
                            o7l o7lVar10 = o7lVar5;
                            int i316 = i30 >> 6;
                            int i317 = i30 << 12;
                            int i318 = i29 << 6;
                            ut3.O(o7lVar10, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i316 & 3670016) | (i317 & 234881024) | (i317 & 1879048192), (i318 & 896) | ((i30 >> 9) & 14) | 3072 | (i316 & 57344) | (458752 & (i29 << 9)) | (i318 & 3670016));
                            float f7 = f5;
                            hpwVar2 = hpwVar3;
                            iwoVar3 = iwoVar4;
                            z3 = z6;
                            i27 = i28;
                            ja3Var3 = ja3Var4;
                            gjkVar2 = gjkVar3;
                            t51Var2 = t51VarA;
                            f4 = f7;
                            Function1 function6 = function4;
                            nvmVar2 = nvmVar3;
                            function2 = function6;
                            asoVar3 = asoVar4;
                            o7lVar3 = o7lVar10;
                        } else {
                            wceVar.w0();
                            z3 = z;
                            nvmVar2 = nvmVar;
                            t51Var2 = t51Var;
                            ja3Var3 = ja3Var2;
                            o7lVar3 = o7lVar2;
                            asoVar3 = asoVar2;
                            iwoVar3 = iwoVar2;
                            hpwVar2 = hpwVar;
                            function2 = function1;
                            gjkVar2 = gjkVar;
                            f4 = f3;
                            i27 = i12;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ozo
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i3 | 1);
                                    int iI1 = p45.i0(i4);
                                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 24576;
                    i12 = i2;
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= 196608;
                        f3 = f2;
                    } else {
                        f3 = f2;
                        if ((i3 & 196608) == 0) {
                            if (wceVar.e(f3)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                        ja3Var2 = ja3Var;
                    } else {
                        ja3Var2 = ja3Var;
                        if ((i3 & 1572864) == 0) {
                            if (wceVar.h(ja3Var2)) {
                                i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                    }
                    if ((i3 & 12582912) == 0) {
                        i6 |= 4194304;
                    }
                    i18 = i5 & 256;
                    if (i18 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (wceVar.i(z)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 805306368;
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (wceVar.j(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i22 |= 16;
                        }
                        i24 = i22;
                        i25 = i24 | 384;
                        if ((i4 & 3072) == 0) {
                            i26 = i24 | 1408;
                        } else {
                            i26 = i25;
                        }
                        if ((i4 & 24576) != 0) {
                            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                        }
                        if ((i20 & 306783379) == 306783378) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (wceVar.t0(i20 & 1, z2)) {
                            wceVar.y0();
                            if ((i3 & 1) != 0) {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i319 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map4 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var4 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar11 = o7lVar4;
                                zH = ((((i319 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i319 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var4) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var4 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar7 = (hpw) objO0;
                                int i3110 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i3111 = (i20 & 14) | 432;
                                if (((i3111 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i3110;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar11;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar7;
                            } else {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i3112 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map5 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var5 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar12 = o7lVar4;
                                zH = ((((i3112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var5) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var5 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar8 = (hpw) objO0;
                                int i3113 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i3114 = (i20 & 14) | 432;
                                if (((i3114 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i3113;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar12;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar8;
                            }
                            wceVar.x();
                            o7l o7lVar13 = o7lVar5;
                            int i3115 = i30 >> 6;
                            int i3116 = i30 << 12;
                            int i3117 = i29 << 6;
                            ut3.O(o7lVar13, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3115 & 3670016) | (i3116 & 234881024) | (i3116 & 1879048192), (i3117 & 896) | ((i30 >> 9) & 14) | 3072 | (i3115 & 57344) | (458752 & (i29 << 9)) | (i3117 & 3670016));
                            float f8 = f5;
                            hpwVar2 = hpwVar3;
                            iwoVar3 = iwoVar4;
                            z3 = z6;
                            i27 = i28;
                            ja3Var3 = ja3Var4;
                            gjkVar2 = gjkVar3;
                            t51Var2 = t51VarA;
                            f4 = f8;
                            Function1 function7 = function4;
                            nvmVar2 = nvmVar3;
                            function2 = function7;
                            asoVar3 = asoVar4;
                            o7lVar3 = o7lVar13;
                        } else {
                            wceVar.w0();
                            z3 = z;
                            nvmVar2 = nvmVar;
                            t51Var2 = t51Var;
                            ja3Var3 = ja3Var2;
                            o7lVar3 = o7lVar2;
                            asoVar3 = asoVar2;
                            iwoVar3 = iwoVar2;
                            hpwVar2 = hpwVar;
                            function2 = function1;
                            gjkVar2 = gjkVar;
                            f4 = f3;
                            i27 = i12;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ozo
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i3 | 1);
                                    int iI1 = p45.i0(i4);
                                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 100663296;
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3118 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map6 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var6 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar14 = o7lVar4;
                            zH = ((((i3118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var6) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var6 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar9 = (hpw) objO0;
                            int i3119 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31110 = (i20 & 14) | 432;
                            if (((i31110 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3119;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar14;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar9;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map7 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var7 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar15 = o7lVar4;
                            zH = ((((i31111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var7) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var7 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar10 = (hpw) objO0;
                            int i31112 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31113 = (i20 & 14) | 432;
                            if (((i31113 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31112;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar15;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar10;
                        }
                        wceVar.x();
                        o7l o7lVar16 = o7lVar5;
                        int i31114 = i30 >> 6;
                        int i31115 = i30 << 12;
                        int i31116 = i29 << 6;
                        ut3.O(o7lVar16, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31114 & 3670016) | (i31115 & 234881024) | (i31115 & 1879048192), (i31116 & 896) | ((i30 >> 9) & 14) | 3072 | (i31114 & 57344) | (458752 & (i29 << 9)) | (i31116 & 3670016));
                        float f9 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f9;
                        Function1 function8 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function8;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar16;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 3072;
                iwoVar2 = iwoVar;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i3 & 24576) == 0) {
                        i12 = i2;
                        if (wceVar.f(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= 196608;
                        f3 = f2;
                    } else {
                        f3 = f2;
                        if ((i3 & 196608) == 0) {
                            if (wceVar.e(f3)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                        ja3Var2 = ja3Var;
                    } else {
                        ja3Var2 = ja3Var;
                        if ((i3 & 1572864) == 0) {
                            if (wceVar.h(ja3Var2)) {
                                i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                    }
                    if ((i3 & 12582912) == 0) {
                        i6 |= 4194304;
                    }
                    i18 = i5 & 256;
                    if (i18 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (wceVar.i(z)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 805306368;
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (wceVar.j(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i22 |= 16;
                        }
                        i24 = i22;
                        i25 = i24 | 384;
                        if ((i4 & 3072) == 0) {
                            i26 = i24 | 1408;
                        } else {
                            i26 = i25;
                        }
                        if ((i4 & 24576) != 0) {
                            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                        }
                        if ((i20 & 306783379) == 306783378) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (wceVar.t0(i20 & 1, z2)) {
                            wceVar.y0();
                            if ((i3 & 1) != 0) {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i31117 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map8 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var8 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar17 = o7lVar4;
                                zH = ((((i31117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var8) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var8 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar11 = (hpw) objO0;
                                int i31118 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i31119 = (i20 & 14) | 432;
                                if (((i31119 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i31118;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar17;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar11;
                            } else {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i311110 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map9 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var9 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar18 = o7lVar4;
                                zH = ((((i311110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var9) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var9 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar12 = (hpw) objO0;
                                int i311111 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i311112 = (i20 & 14) | 432;
                                if (((i311112 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i311111;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar18;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar12;
                            }
                            wceVar.x();
                            o7l o7lVar19 = o7lVar5;
                            int i311113 = i30 >> 6;
                            int i311114 = i30 << 12;
                            int i311115 = i29 << 6;
                            ut3.O(o7lVar19, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311113 & 3670016) | (i311114 & 234881024) | (i311114 & 1879048192), (i311115 & 896) | ((i30 >> 9) & 14) | 3072 | (i311113 & 57344) | (458752 & (i29 << 9)) | (i311115 & 3670016));
                            float f10 = f5;
                            hpwVar2 = hpwVar3;
                            iwoVar3 = iwoVar4;
                            z3 = z6;
                            i27 = i28;
                            ja3Var3 = ja3Var4;
                            gjkVar2 = gjkVar3;
                            t51Var2 = t51VarA;
                            f4 = f10;
                            Function1 function9 = function4;
                            nvmVar2 = nvmVar3;
                            function2 = function9;
                            asoVar3 = asoVar4;
                            o7lVar3 = o7lVar19;
                        } else {
                            wceVar.w0();
                            z3 = z;
                            nvmVar2 = nvmVar;
                            t51Var2 = t51Var;
                            ja3Var3 = ja3Var2;
                            o7lVar3 = o7lVar2;
                            asoVar3 = asoVar2;
                            iwoVar3 = iwoVar2;
                            hpwVar2 = hpwVar;
                            function2 = function1;
                            gjkVar2 = gjkVar;
                            f4 = f3;
                            i27 = i12;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ozo
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i3 | 1);
                                    int iI1 = p45.i0(i4);
                                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 100663296;
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311116 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map10 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var10 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar110 = o7lVar4;
                            zH = ((((i311116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var10) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var10 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar13 = (hpw) objO0;
                            int i311117 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i311118 = (i20 & 14) | 432;
                            if (((i311118 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i311117;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar110;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar13;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311119 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map11 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var11 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar111 = o7lVar4;
                            zH = ((((i311119 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311119 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var11 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar14 = (hpw) objO0;
                            int i3111110 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111111 = (i20 & 14) | 432;
                            if (((i3111111 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111110;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar111;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar14;
                        }
                        wceVar.x();
                        o7l o7lVar112 = o7lVar5;
                        int i3111112 = i30 >> 6;
                        int i3111113 = i30 << 12;
                        int i3111114 = i29 << 6;
                        ut3.O(o7lVar112, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111112 & 3670016) | (i3111113 & 234881024) | (i3111113 & 1879048192), (i3111114 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111112 & 57344) | (458752 & (i29 << 9)) | (i3111114 & 3670016));
                        float f11 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f11;
                        Function1 function10 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function10;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar112;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3111115 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map12 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var12 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar113 = o7lVar4;
                            zH = ((((i3111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var12) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var12 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar15 = (hpw) objO0;
                            int i3111116 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111117 = (i20 & 14) | 432;
                            if (((i3111117 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111116;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar113;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar15;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3111118 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map13 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var13 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar114 = o7lVar4;
                            zH = ((((i3111118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var13) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var13 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar16 = (hpw) objO0;
                            int i3111119 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111110 = (i20 & 14) | 432;
                            if (((i31111110 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111119;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar114;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar16;
                        }
                        wceVar.x();
                        o7l o7lVar115 = o7lVar5;
                        int i31111111 = i30 >> 6;
                        int i31111112 = i30 << 12;
                        int i31111113 = i29 << 6;
                        ut3.O(o7lVar115, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111 & 3670016) | (i31111112 & 234881024) | (i31111112 & 1879048192), (i31111113 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111 & 57344) | (458752 & (i29 << 9)) | (i31111113 & 3670016));
                        float f12 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f12;
                        Function1 function11 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function11;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar115;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i31111114 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map14 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var14 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar116 = o7lVar4;
                        zH = ((((i31111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var14) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var14 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar17 = (hpw) objO0;
                        int i31111115 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111116 = (i20 & 14) | 432;
                        if (((i31111116 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i31111115;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar116;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar17;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i31111117 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map15 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var15 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar117 = o7lVar4;
                        zH = ((((i31111117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var15) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var15 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar18 = (hpw) objO0;
                        int i31111118 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111119 = (i20 & 14) | 432;
                        if (((i31111119 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i31111118;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar117;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar18;
                    }
                    wceVar.x();
                    o7l o7lVar118 = o7lVar5;
                    int i311111110 = i30 >> 6;
                    int i311111111 = i30 << 12;
                    int i311111112 = i29 << 6;
                    ut3.O(o7lVar118, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111110 & 3670016) | (i311111111 & 234881024) | (i311111111 & 1879048192), (i311111112 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111110 & 57344) | (458752 & (i29 << 9)) | (i311111112 & 3670016));
                    float f13 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f13;
                    Function1 function12 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function12;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar118;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 384;
            asoVar2 = asoVar;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i3 & 3072) == 0) {
                    iwoVar2 = iwoVar;
                    if (wceVar.h(iwoVar2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i3 & 24576) == 0) {
                        i12 = i2;
                        if (wceVar.f(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= 196608;
                        f3 = f2;
                    } else {
                        f3 = f2;
                        if ((i3 & 196608) == 0) {
                            if (wceVar.e(f3)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                        ja3Var2 = ja3Var;
                    } else {
                        ja3Var2 = ja3Var;
                        if ((i3 & 1572864) == 0) {
                            if (wceVar.h(ja3Var2)) {
                                i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                    }
                    if ((i3 & 12582912) == 0) {
                        i6 |= 4194304;
                    }
                    i18 = i5 & 256;
                    if (i18 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (wceVar.i(z)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 805306368;
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (wceVar.j(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i22 |= 16;
                        }
                        i24 = i22;
                        i25 = i24 | 384;
                        if ((i4 & 3072) == 0) {
                            i26 = i24 | 1408;
                        } else {
                            i26 = i25;
                        }
                        if ((i4 & 24576) != 0) {
                            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                        }
                        if ((i20 & 306783379) == 306783378) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (wceVar.t0(i20 & 1, z2)) {
                            wceVar.y0();
                            if ((i3 & 1) != 0) {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i311111113 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map16 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var16 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar119 = o7lVar4;
                                zH = ((((i311111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var16) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var16 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar19 = (hpw) objO0;
                                int i311111114 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i311111115 = (i20 & 14) | 432;
                                if (((i311111115 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i311111114;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar119;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar19;
                            } else {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i311111116 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map17 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var17 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar1110 = o7lVar4;
                                zH = ((((i311111116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var17) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var17 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar110 = (hpw) objO0;
                                int i311111117 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i311111118 = (i20 & 14) | 432;
                                if (((i311111118 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i311111117;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar1110;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar110;
                            }
                            wceVar.x();
                            o7l o7lVar1111 = o7lVar5;
                            int i311111119 = i30 >> 6;
                            int i3111111110 = i30 << 12;
                            int i3111111111 = i29 << 6;
                            ut3.O(o7lVar1111, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111119 & 3670016) | (i3111111110 & 234881024) | (i3111111110 & 1879048192), (i3111111111 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111119 & 57344) | (458752 & (i29 << 9)) | (i3111111111 & 3670016));
                            float f14 = f5;
                            hpwVar2 = hpwVar3;
                            iwoVar3 = iwoVar4;
                            z3 = z6;
                            i27 = i28;
                            ja3Var3 = ja3Var4;
                            gjkVar2 = gjkVar3;
                            t51Var2 = t51VarA;
                            f4 = f14;
                            Function1 function13 = function4;
                            nvmVar2 = nvmVar3;
                            function2 = function13;
                            asoVar3 = asoVar4;
                            o7lVar3 = o7lVar1111;
                        } else {
                            wceVar.w0();
                            z3 = z;
                            nvmVar2 = nvmVar;
                            t51Var2 = t51Var;
                            ja3Var3 = ja3Var2;
                            o7lVar3 = o7lVar2;
                            asoVar3 = asoVar2;
                            iwoVar3 = iwoVar2;
                            hpwVar2 = hpwVar;
                            function2 = function1;
                            gjkVar2 = gjkVar;
                            f4 = f3;
                            i27 = i12;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ozo
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i3 | 1);
                                    int iI1 = p45.i0(i4);
                                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 100663296;
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3111111112 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map18 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var18 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1112 = o7lVar4;
                            zH = ((((i3111111112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var18) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var18 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar111 = (hpw) objO0;
                            int i3111111113 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111111114 = (i20 & 14) | 432;
                            if (((i3111111114 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111111113;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1112;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar111;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3111111115 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map19 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var19 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1113 = o7lVar4;
                            zH = ((((i3111111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var19) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var19 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar112 = (hpw) objO0;
                            int i3111111116 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111111117 = (i20 & 14) | 432;
                            if (((i3111111117 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111111116;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1113;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar112;
                        }
                        wceVar.x();
                        o7l o7lVar1114 = o7lVar5;
                        int i3111111118 = i30 >> 6;
                        int i3111111119 = i30 << 12;
                        int i31111111110 = i29 << 6;
                        ut3.O(o7lVar1114, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111118 & 3670016) | (i3111111119 & 234881024) | (i3111111119 & 1879048192), (i31111111110 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111118 & 57344) | (458752 & (i29 << 9)) | (i31111111110 & 3670016));
                        float f15 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f15;
                        Function1 function14 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function14;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar1114;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map110 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var110 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1115 = o7lVar4;
                            zH = ((((i31111111111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var110) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var110 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar113 = (hpw) objO0;
                            int i31111111112 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111113 = (i20 & 14) | 432;
                            if (((i31111111113 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111112;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1115;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar113;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111114 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map111 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var111 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1116 = o7lVar4;
                            zH = ((((i31111111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var111 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar114 = (hpw) objO0;
                            int i31111111115 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111116 = (i20 & 14) | 432;
                            if (((i31111111116 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111115;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1116;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar114;
                        }
                        wceVar.x();
                        o7l o7lVar1117 = o7lVar5;
                        int i31111111117 = i30 >> 6;
                        int i31111111118 = i30 << 12;
                        int i31111111119 = i29 << 6;
                        ut3.O(o7lVar1117, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111117 & 3670016) | (i31111111118 & 234881024) | (i31111111118 & 1879048192), (i31111111119 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111117 & 57344) | (458752 & (i29 << 9)) | (i31111111119 & 3670016));
                        float f16 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f16;
                        Function1 function15 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function15;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar1117;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111110 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map112 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var112 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1118 = o7lVar4;
                        zH = ((((i311111111110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var112) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var112 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar115 = (hpw) objO0;
                        int i311111111111 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111112 = (i20 & 14) | 432;
                        if (((i311111111112 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1118;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar115;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111113 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map113 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var113 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1119 = o7lVar4;
                        zH = ((((i311111111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var113) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var113 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar116 = (hpw) objO0;
                        int i311111111114 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111115 = (i20 & 14) | 432;
                        if (((i311111111115 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111114;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1119;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar116;
                    }
                    wceVar.x();
                    o7l o7lVar11110 = o7lVar5;
                    int i311111111116 = i30 >> 6;
                    int i311111111117 = i30 << 12;
                    int i311111111118 = i29 << 6;
                    ut3.O(o7lVar11110, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111116 & 3670016) | (i311111111117 & 234881024) | (i311111111117 & 1879048192), (i311111111118 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111116 & 57344) | (458752 & (i29 << 9)) | (i311111111118 & 3670016));
                    float f17 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f17;
                    Function1 function16 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function16;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar11110;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            iwoVar2 = iwoVar;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i3 & 24576) == 0) {
                    i12 = i2;
                    if (wceVar.f(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311111111119 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map114 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var114 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar11111 = o7lVar4;
                            zH = ((((i311111111119 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111119 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var114) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var114 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar117 = (hpw) objO0;
                            int i3111111111110 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111111111111 = (i20 & 14) | 432;
                            if (((i3111111111111 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111111111110;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar11111;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar117;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i3111111111112 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map115 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var115 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar11112 = o7lVar4;
                            zH = ((((i3111111111112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var115) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var115 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar118 = (hpw) objO0;
                            int i3111111111113 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i3111111111114 = (i20 & 14) | 432;
                            if (((i3111111111114 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i3111111111113;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar11112;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar118;
                        }
                        wceVar.x();
                        o7l o7lVar11113 = o7lVar5;
                        int i3111111111115 = i30 >> 6;
                        int i3111111111116 = i30 << 12;
                        int i3111111111117 = i29 << 6;
                        ut3.O(o7lVar11113, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111115 & 3670016) | (i3111111111116 & 234881024) | (i3111111111116 & 1879048192), (i3111111111117 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111115 & 57344) | (458752 & (i29 << 9)) | (i3111111111117 & 3670016));
                        float f18 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f18;
                        Function1 function17 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function17;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar11113;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111118 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map116 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var116 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11114 = o7lVar4;
                        zH = ((((i3111111111118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var116) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var116 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar119 = (hpw) objO0;
                        int i3111111111119 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111111111110 = (i20 & 14) | 432;
                        if (((i31111111111110 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111119;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11114;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar119;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i31111111111111 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map117 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var117 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11115 = o7lVar4;
                        zH = ((((i31111111111111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var117) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var117 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar1110 = (hpw) objO0;
                        int i31111111111112 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111111111113 = (i20 & 14) | 432;
                        if (((i31111111111113 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i31111111111112;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11115;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar1110;
                    }
                    wceVar.x();
                    o7l o7lVar11116 = o7lVar5;
                    int i31111111111114 = i30 >> 6;
                    int i31111111111115 = i30 << 12;
                    int i31111111111116 = i29 << 6;
                    ut3.O(o7lVar11116, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111114 & 3670016) | (i31111111111115 & 234881024) | (i31111111111115 & 1879048192), (i31111111111116 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111114 & 57344) | (458752 & (i29 << 9)) | (i31111111111116 & 3670016));
                    float f19 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f19;
                    Function1 function18 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function18;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar11116;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (wceVar.e(f3)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
                ja3Var2 = ja3Var;
            } else {
                ja3Var2 = ja3Var;
                if ((i3 & 1572864) == 0) {
                    if (wceVar.h(ja3Var2)) {
                        i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
            }
            if ((i3 & 12582912) == 0) {
                i6 |= 4194304;
            }
            i18 = i5 & 256;
            if (i18 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (wceVar.i(z)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i31111111111117 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map118 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var118 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11117 = o7lVar4;
                        zH = ((((i31111111111117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var118) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var118 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar1111 = (hpw) objO0;
                        int i31111111111118 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111111111119 = (i20 & 14) | 432;
                        if (((i31111111111119 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i31111111111118;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11117;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar1111;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111110 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map119 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var119 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11118 = o7lVar4;
                        zH = ((((i311111111111110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var119) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var119 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar1112 = (hpw) objO0;
                        int i311111111111111 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111112 = (i20 & 14) | 432;
                        if (((i311111111111112 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11118;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar1112;
                    }
                    wceVar.x();
                    o7l o7lVar11119 = o7lVar5;
                    int i311111111111113 = i30 >> 6;
                    int i311111111111114 = i30 << 12;
                    int i311111111111115 = i29 << 6;
                    ut3.O(o7lVar11119, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111113 & 3670016) | (i311111111111114 & 234881024) | (i311111111111114 & 1879048192), (i311111111111115 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111113 & 57344) | (458752 & (i29 << 9)) | (i311111111111115 & 3670016));
                    float f110 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f110;
                    Function1 function19 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function19;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar11119;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 100663296;
            i20 = i6 | 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar.j(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) == 0) {
                i22 |= 16;
            }
            i24 = i22;
            i25 = i24 | 384;
            if ((i4 & 3072) == 0) {
                i26 = i24 | 1408;
            } else {
                i26 = i25;
            }
            if ((i4 & 24576) != 0) {
                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i20 & 1, z2)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i311111111111116 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map1110 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var1110 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar111110 = o7lVar4;
                    zH = ((((i311111111111116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1110) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var1110 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1113 = (hpw) objO0;
                    int i311111111111117 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i311111111111118 = (i20 & 14) | 432;
                    if (((i311111111111118 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i311111111111117;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar111110;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1113;
                } else {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i311111111111119 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map1111 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var1111 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar111111 = o7lVar4;
                    zH = ((((i311111111111119 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111119 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1111) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var1111 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1114 = (hpw) objO0;
                    int i3111111111111110 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i3111111111111111 = (i20 & 14) | 432;
                    if (((i3111111111111111 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i3111111111111110;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar111111;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1114;
                }
                wceVar.x();
                o7l o7lVar111112 = o7lVar5;
                int i3111111111111112 = i30 >> 6;
                int i3111111111111113 = i30 << 12;
                int i3111111111111114 = i29 << 6;
                ut3.O(o7lVar111112, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111111112 & 3670016) | (i3111111111111113 & 234881024) | (i3111111111111113 & 1879048192), (i3111111111111114 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111111112 & 57344) | (458752 & (i29 << 9)) | (i3111111111111114 & 3670016));
                float f111 = f5;
                hpwVar2 = hpwVar3;
                iwoVar3 = iwoVar4;
                z3 = z6;
                i27 = i28;
                ja3Var3 = ja3Var4;
                gjkVar2 = gjkVar3;
                t51Var2 = t51VarA;
                f4 = f111;
                Function1 function110 = function4;
                nvmVar2 = nvmVar3;
                function2 = function110;
                asoVar3 = asoVar4;
                o7lVar3 = o7lVar111112;
            } else {
                wceVar.w0();
                z3 = z;
                nvmVar2 = nvmVar;
                t51Var2 = t51Var;
                ja3Var3 = ja3Var2;
                o7lVar3 = o7lVar2;
                asoVar3 = asoVar2;
                iwoVar3 = iwoVar2;
                hpwVar2 = hpwVar;
                function2 = function1;
                gjkVar2 = gjkVar;
                f4 = f3;
                i27 = i12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ozo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 48;
        o7lVar2 = o7lVar;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i3 & 384) == 0) {
                asoVar2 = asoVar;
                if (wceVar.h(asoVar2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i3 & 3072) == 0) {
                    iwoVar2 = iwoVar;
                    if (wceVar.h(iwoVar2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i3 & 24576) == 0) {
                        i12 = i2;
                        if (wceVar.f(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= 196608;
                        f3 = f2;
                    } else {
                        f3 = f2;
                        if ((i3 & 196608) == 0) {
                            if (wceVar.e(f3)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                        ja3Var2 = ja3Var;
                    } else {
                        ja3Var2 = ja3Var;
                        if ((i3 & 1572864) == 0) {
                            if (wceVar.h(ja3Var2)) {
                                i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                    }
                    if ((i3 & 12582912) == 0) {
                        i6 |= 4194304;
                    }
                    i18 = i5 & 256;
                    if (i18 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (wceVar.i(z)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 805306368;
                        i21 = i5 & 1024;
                        if (i21 != 0) {
                            i22 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (wceVar.j(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i4 | i23;
                        } else {
                            i22 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i22 |= 16;
                        }
                        i24 = i22;
                        i25 = i24 | 384;
                        if ((i4 & 3072) == 0) {
                            i26 = i24 | 1408;
                        } else {
                            i26 = i25;
                        }
                        if ((i4 & 24576) != 0) {
                            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                        }
                        if ((i20 & 306783379) == 306783378) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (wceVar.t0(i20 & 1, z2)) {
                            wceVar.y0();
                            if ((i3 & 1) != 0) {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i3111111111111115 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map1112 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var1112 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar111113 = o7lVar4;
                                zH = ((((i3111111111111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1112) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var1112 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar1115 = (hpw) objO0;
                                int i3111111111111116 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i3111111111111117 = (i20 & 14) | 432;
                                if (((i3111111111111117 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i3111111111111116;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar111113;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar1115;
                            } else {
                                if (i31 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i7 != 0) {
                                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    csoVar = asoVar2;
                                }
                                if (i9 != 0) {
                                    iwoVar4 = vlf.p;
                                } else {
                                    iwoVar4 = iwoVar2;
                                }
                                if (i11 != 0) {
                                    i12 = 0;
                                }
                                if (i14 != 0) {
                                    f3 = 0.0f;
                                }
                                if (i16 != 0) {
                                    ja3Var2 = jy9.m;
                                }
                                int i3111111111111118 = (i20 & 14) | 196608;
                                yzoVar = new yzo();
                                ch8VarA = hxw.a(wceVar);
                                Map map1113 = hp20.a;
                                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                                j39 j39Var1113 = (j39) wceVar.n(lm5.h);
                                huhVar = (huh) wceVar.n(lm5.n);
                                o7l o7lVar111114 = o7lVar4;
                                zH = ((((i3111111111111118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1113) | wceVar.f(huhVar.ordinal());
                                objO0 = wceVar.o0();
                                pk5 pk5Var1113 = qk5.a;
                                if (zH) {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                } else {
                                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                    wceVar.R0(objO0);
                                }
                                hpw hpwVar1116 = (hpw) objO0;
                                int i3111111111111119 = i20 & (-29360129);
                                if (i18 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                lboVar = lbo.Horizontal;
                                int i31111111111111110 = (i20 & 14) | 432;
                                if (((i31111111111111110 & 14) ^ 6) <= 4) {
                                }
                                objO1 = wceVar.o0();
                                if (z5) {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new wp8(h0pVar, lboVar);
                                    wceVar.R0(objO1);
                                }
                                ja3Var4 = ja3Var2;
                                gjkVar3 = gjk.r;
                                t51VarA = uqo.a(wceVar);
                                i28 = i12;
                                i29 = i26 & (-7281);
                                function4 = function3;
                                nvmVar3 = (wp8) objO1;
                                i30 = i3111111111111119;
                                asoVar4 = csoVar;
                                o7lVar5 = o7lVar111114;
                                f5 = f3;
                                z6 = z4;
                                hpwVar3 = hpwVar1116;
                            }
                            wceVar.x();
                            o7l o7lVar111115 = o7lVar5;
                            int i31111111111111111 = i30 >> 6;
                            int i31111111111111112 = i30 << 12;
                            int i31111111111111113 = i29 << 6;
                            ut3.O(o7lVar111115, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111111111 & 3670016) | (i31111111111111112 & 234881024) | (i31111111111111112 & 1879048192), (i31111111111111113 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111111111 & 57344) | (458752 & (i29 << 9)) | (i31111111111111113 & 3670016));
                            float f112 = f5;
                            hpwVar2 = hpwVar3;
                            iwoVar3 = iwoVar4;
                            z3 = z6;
                            i27 = i28;
                            ja3Var3 = ja3Var4;
                            gjkVar2 = gjkVar3;
                            t51Var2 = t51VarA;
                            f4 = f112;
                            Function1 function111 = function4;
                            nvmVar2 = nvmVar3;
                            function2 = function111;
                            asoVar3 = asoVar4;
                            o7lVar3 = o7lVar111115;
                        } else {
                            wceVar.w0();
                            z3 = z;
                            nvmVar2 = nvmVar;
                            t51Var2 = t51Var;
                            ja3Var3 = ja3Var2;
                            o7lVar3 = o7lVar2;
                            asoVar3 = asoVar2;
                            iwoVar3 = iwoVar2;
                            hpwVar2 = hpwVar;
                            function2 = function1;
                            gjkVar2 = gjkVar;
                            f4 = f3;
                            i27 = i12;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ozo
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i3 | 1);
                                    int iI1 = p45.i0(i4);
                                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 100663296;
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111111114 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map1114 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var1114 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar111116 = o7lVar4;
                            zH = ((((i31111111111111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1114) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var1114 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar1117 = (hpw) objO0;
                            int i31111111111111115 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111111111116 = (i20 & 14) | 432;
                            if (((i31111111111111116 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111111111115;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar111116;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar1117;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111111117 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map1115 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var1115 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar111117 = o7lVar4;
                            zH = ((((i31111111111111117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1115) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var1115 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar1118 = (hpw) objO0;
                            int i31111111111111118 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111111111119 = (i20 & 14) | 432;
                            if (((i31111111111111119 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111111111118;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar111117;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar1118;
                        }
                        wceVar.x();
                        o7l o7lVar111118 = o7lVar5;
                        int i311111111111111110 = i30 >> 6;
                        int i311111111111111111 = i30 << 12;
                        int i311111111111111112 = i29 << 6;
                        ut3.O(o7lVar111118, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111110 & 3670016) | (i311111111111111111 & 234881024) | (i311111111111111111 & 1879048192), (i311111111111111112 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111110 & 57344) | (458752 & (i29 << 9)) | (i311111111111111112 & 3670016));
                        float f113 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f113;
                        Function1 function112 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function112;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar111118;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311111111111111113 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map1116 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var1116 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar111119 = o7lVar4;
                            zH = ((((i311111111111111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1116) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var1116 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar1119 = (hpw) objO0;
                            int i311111111111111114 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i311111111111111115 = (i20 & 14) | 432;
                            if (((i311111111111111115 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i311111111111111114;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar111119;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar1119;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311111111111111116 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map1117 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var1117 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1111110 = o7lVar4;
                            zH = ((((i311111111111111116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1117) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var1117 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar11110 = (hpw) objO0;
                            int i311111111111111117 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i311111111111111118 = (i20 & 14) | 432;
                            if (((i311111111111111118 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i311111111111111117;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1111110;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar11110;
                        }
                        wceVar.x();
                        o7l o7lVar1111111 = o7lVar5;
                        int i311111111111111119 = i30 >> 6;
                        int i3111111111111111110 = i30 << 12;
                        int i3111111111111111111 = i29 << 6;
                        ut3.O(o7lVar1111111, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111119 & 3670016) | (i3111111111111111110 & 234881024) | (i3111111111111111110 & 1879048192), (i3111111111111111111 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111119 & 57344) | (458752 & (i29 << 9)) | (i3111111111111111111 & 3670016));
                        float f114 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f114;
                        Function1 function113 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function113;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar1111111;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111111111112 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map1118 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var1118 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1111112 = o7lVar4;
                        zH = ((((i3111111111111111112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1118) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var1118 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11111 = (hpw) objO0;
                        int i3111111111111111113 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111114 = (i20 & 14) | 432;
                        if (((i3111111111111111114 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111113;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1111112;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11111;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111111111115 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map1119 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var1119 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1111113 = o7lVar4;
                        zH = ((((i3111111111111111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1119) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var1119 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11112 = (hpw) objO0;
                        int i3111111111111111116 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111117 = (i20 & 14) | 432;
                        if (((i3111111111111111117 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111116;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1111113;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11112;
                    }
                    wceVar.x();
                    o7l o7lVar1111114 = o7lVar5;
                    int i3111111111111111118 = i30 >> 6;
                    int i3111111111111111119 = i30 << 12;
                    int i31111111111111111110 = i29 << 6;
                    ut3.O(o7lVar1111114, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111111111118 & 3670016) | (i3111111111111111119 & 234881024) | (i3111111111111111119 & 1879048192), (i31111111111111111110 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111111111118 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111110 & 3670016));
                    float f115 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f115;
                    Function1 function114 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function114;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar1111114;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            iwoVar2 = iwoVar;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i3 & 24576) == 0) {
                    i12 = i2;
                    if (wceVar.f(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111111111111 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map11110 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var11110 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1111115 = o7lVar4;
                            zH = ((((i31111111111111111111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11110) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var11110 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar11113 = (hpw) objO0;
                            int i31111111111111111112 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111111111111113 = (i20 & 14) | 432;
                            if (((i31111111111111111113 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111111111111112;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1111115;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar11113;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111111111114 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map11111 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var11111 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar1111116 = o7lVar4;
                            zH = ((((i31111111111111111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11111) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var11111 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar11114 = (hpw) objO0;
                            int i31111111111111111115 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111111111111116 = (i20 & 14) | 432;
                            if (((i31111111111111111116 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111111111111115;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar1111116;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar11114;
                        }
                        wceVar.x();
                        o7l o7lVar1111117 = o7lVar5;
                        int i31111111111111111117 = i30 >> 6;
                        int i31111111111111111118 = i30 << 12;
                        int i31111111111111111119 = i29 << 6;
                        ut3.O(o7lVar1111117, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111111111117 & 3670016) | (i31111111111111111118 & 234881024) | (i31111111111111111118 & 1879048192), (i31111111111111111119 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111111111117 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111119 & 3670016));
                        float f116 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f116;
                        Function1 function115 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function115;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar1111117;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111110 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map11112 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var11112 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1111118 = o7lVar4;
                        zH = ((((i311111111111111111110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11112) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var11112 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11115 = (hpw) objO0;
                        int i311111111111111111111 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111111111112 = (i20 & 14) | 432;
                        if (((i311111111111111111112 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111111111;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1111118;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11115;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111113 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map11113 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var11113 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1111119 = o7lVar4;
                        zH = ((((i311111111111111111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11113) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var11113 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11116 = (hpw) objO0;
                        int i311111111111111111114 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111111111115 = (i20 & 14) | 432;
                        if (((i311111111111111111115 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111111114;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1111119;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11116;
                    }
                    wceVar.x();
                    o7l o7lVar11111110 = o7lVar5;
                    int i311111111111111111116 = i30 >> 6;
                    int i311111111111111111117 = i30 << 12;
                    int i311111111111111111118 = i29 << 6;
                    ut3.O(o7lVar11111110, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111111116 & 3670016) | (i311111111111111111117 & 234881024) | (i311111111111111111117 & 1879048192), (i311111111111111111118 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111111116 & 57344) | (458752 & (i29 << 9)) | (i311111111111111111118 & 3670016));
                    float f117 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f117;
                    Function1 function116 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function116;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar11111110;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (wceVar.e(f3)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
                ja3Var2 = ja3Var;
            } else {
                ja3Var2 = ja3Var;
                if ((i3 & 1572864) == 0) {
                    if (wceVar.h(ja3Var2)) {
                        i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
            }
            if ((i3 & 12582912) == 0) {
                i6 |= 4194304;
            }
            i18 = i5 & 256;
            if (i18 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (wceVar.i(z)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111119 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map11114 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var11114 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11111111 = o7lVar4;
                        zH = ((((i311111111111111111119 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111119 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11114) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var11114 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11117 = (hpw) objO0;
                        int i3111111111111111111110 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111111111 = (i20 & 14) | 432;
                        if (((i3111111111111111111111 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111111110;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11111111;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11117;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111111111111112 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map11115 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var11115 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar11111112 = o7lVar4;
                        zH = ((((i3111111111111111111112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11115) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var11115 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar11118 = (hpw) objO0;
                        int i3111111111111111111113 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111111114 = (i20 & 14) | 432;
                        if (((i3111111111111111111114 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111111113;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar11111112;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar11118;
                    }
                    wceVar.x();
                    o7l o7lVar11111113 = o7lVar5;
                    int i3111111111111111111115 = i30 >> 6;
                    int i3111111111111111111116 = i30 << 12;
                    int i3111111111111111111117 = i29 << 6;
                    ut3.O(o7lVar11111113, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111111111111115 & 3670016) | (i3111111111111111111116 & 234881024) | (i3111111111111111111116 & 1879048192), (i3111111111111111111117 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111111111111115 & 57344) | (458752 & (i29 << 9)) | (i3111111111111111111117 & 3670016));
                    float f118 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f118;
                    Function1 function117 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function117;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar11111113;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 100663296;
            i20 = i6 | 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar.j(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) == 0) {
                i22 |= 16;
            }
            i24 = i22;
            i25 = i24 | 384;
            if ((i4 & 3072) == 0) {
                i26 = i24 | 1408;
            } else {
                i26 = i25;
            }
            if ((i4 & 24576) != 0) {
                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i20 & 1, z2)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i3111111111111111111118 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map11116 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var11116 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar11111114 = o7lVar4;
                    zH = ((((i3111111111111111111118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11116) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var11116 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar11119 = (hpw) objO0;
                    int i3111111111111111111119 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111110 = (i20 & 14) | 432;
                    if (((i31111111111111111111110 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i3111111111111111111119;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar11111114;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar11119;
                } else {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i31111111111111111111111 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map11117 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var11117 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar11111115 = o7lVar4;
                    zH = ((((i31111111111111111111111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11117) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var11117 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar111110 = (hpw) objO0;
                    int i31111111111111111111112 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111113 = (i20 & 14) | 432;
                    if (((i31111111111111111111113 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i31111111111111111111112;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar11111115;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar111110;
                }
                wceVar.x();
                o7l o7lVar11111116 = o7lVar5;
                int i31111111111111111111114 = i30 >> 6;
                int i31111111111111111111115 = i30 << 12;
                int i31111111111111111111116 = i29 << 6;
                ut3.O(o7lVar11111116, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111111111111114 & 3670016) | (i31111111111111111111115 & 234881024) | (i31111111111111111111115 & 1879048192), (i31111111111111111111116 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111111111111114 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111111116 & 3670016));
                float f119 = f5;
                hpwVar2 = hpwVar3;
                iwoVar3 = iwoVar4;
                z3 = z6;
                i27 = i28;
                ja3Var3 = ja3Var4;
                gjkVar2 = gjkVar3;
                t51Var2 = t51VarA;
                f4 = f119;
                Function1 function118 = function4;
                nvmVar2 = nvmVar3;
                function2 = function118;
                asoVar3 = asoVar4;
                o7lVar3 = o7lVar11111116;
            } else {
                wceVar.w0();
                z3 = z;
                nvmVar2 = nvmVar;
                t51Var2 = t51Var;
                ja3Var3 = ja3Var2;
                o7lVar3 = o7lVar2;
                asoVar3 = asoVar2;
                iwoVar3 = iwoVar2;
                hpwVar2 = hpwVar;
                function2 = function1;
                gjkVar2 = gjkVar;
                f4 = f3;
                i27 = i12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ozo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 384;
        asoVar2 = asoVar;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i3 & 3072) == 0) {
                iwoVar2 = iwoVar;
                if (wceVar.h(iwoVar2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i3 & 24576) == 0) {
                    i12 = i2;
                    if (wceVar.f(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (wceVar.e(f3)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                    ja3Var2 = ja3Var;
                } else {
                    ja3Var2 = ja3Var;
                    if ((i3 & 1572864) == 0) {
                        if (wceVar.h(ja3Var2)) {
                            i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i6 |= 4194304;
                }
                i18 = i5 & 256;
                if (i18 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (wceVar.i(z)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 805306368;
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (wceVar.j(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i22 |= 16;
                    }
                    i24 = i22;
                    i25 = i24 | 384;
                    if ((i4 & 3072) == 0) {
                        i26 = i24 | 1408;
                    } else {
                        i26 = i25;
                    }
                    if ((i4 & 24576) != 0) {
                        i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                    }
                    if ((i20 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i20 & 1, z2)) {
                        wceVar.y0();
                        if ((i3 & 1) != 0) {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i31111111111111111111117 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map11118 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var11118 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar11111117 = o7lVar4;
                            zH = ((((i31111111111111111111117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11118) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var11118 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar111111 = (hpw) objO0;
                            int i31111111111111111111118 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i31111111111111111111119 = (i20 & 14) | 432;
                            if (((i31111111111111111111119 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i31111111111111111111118;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar11111117;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar111111;
                        } else {
                            if (i31 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i7 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if (i9 != 0) {
                                iwoVar4 = vlf.p;
                            } else {
                                iwoVar4 = iwoVar2;
                            }
                            if (i11 != 0) {
                                i12 = 0;
                            }
                            if (i14 != 0) {
                                f3 = 0.0f;
                            }
                            if (i16 != 0) {
                                ja3Var2 = jy9.m;
                            }
                            int i311111111111111111111110 = (i20 & 14) | 196608;
                            yzoVar = new yzo();
                            ch8VarA = hxw.a(wceVar);
                            Map map11119 = hp20.a;
                            qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                            j39 j39Var11119 = (j39) wceVar.n(lm5.h);
                            huhVar = (huh) wceVar.n(lm5.n);
                            o7l o7lVar11111118 = o7lVar4;
                            zH = ((((i311111111111111111111110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var11119) | wceVar.f(huhVar.ordinal());
                            objO0 = wceVar.o0();
                            pk5 pk5Var11119 = qk5.a;
                            if (zH) {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            } else {
                                objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                                wceVar.R0(objO0);
                            }
                            hpw hpwVar111112 = (hpw) objO0;
                            int i311111111111111111111111 = i20 & (-29360129);
                            if (i18 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            lboVar = lbo.Horizontal;
                            int i311111111111111111111112 = (i20 & 14) | 432;
                            if (((i311111111111111111111112 & 14) ^ 6) <= 4) {
                            }
                            objO1 = wceVar.o0();
                            if (z5) {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new wp8(h0pVar, lboVar);
                                wceVar.R0(objO1);
                            }
                            ja3Var4 = ja3Var2;
                            gjkVar3 = gjk.r;
                            t51VarA = uqo.a(wceVar);
                            i28 = i12;
                            i29 = i26 & (-7281);
                            function4 = function3;
                            nvmVar3 = (wp8) objO1;
                            i30 = i311111111111111111111111;
                            asoVar4 = csoVar;
                            o7lVar5 = o7lVar11111118;
                            f5 = f3;
                            z6 = z4;
                            hpwVar3 = hpwVar111112;
                        }
                        wceVar.x();
                        o7l o7lVar11111119 = o7lVar5;
                        int i311111111111111111111113 = i30 >> 6;
                        int i311111111111111111111114 = i30 << 12;
                        int i311111111111111111111115 = i29 << 6;
                        ut3.O(o7lVar11111119, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111111111113 & 3670016) | (i311111111111111111111114 & 234881024) | (i311111111111111111111114 & 1879048192), (i311111111111111111111115 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111111111113 & 57344) | (458752 & (i29 << 9)) | (i311111111111111111111115 & 3670016));
                        float f1110 = f5;
                        hpwVar2 = hpwVar3;
                        iwoVar3 = iwoVar4;
                        z3 = z6;
                        i27 = i28;
                        ja3Var3 = ja3Var4;
                        gjkVar2 = gjkVar3;
                        t51Var2 = t51VarA;
                        f4 = f1110;
                        Function1 function119 = function4;
                        nvmVar2 = nvmVar3;
                        function2 = function119;
                        asoVar3 = asoVar4;
                        o7lVar3 = o7lVar11111119;
                    } else {
                        wceVar.w0();
                        z3 = z;
                        nvmVar2 = nvmVar;
                        t51Var2 = t51Var;
                        ja3Var3 = ja3Var2;
                        o7lVar3 = o7lVar2;
                        asoVar3 = asoVar2;
                        iwoVar3 = iwoVar2;
                        hpwVar2 = hpwVar;
                        function2 = function1;
                        gjkVar2 = gjkVar;
                        f4 = f3;
                        i27 = i12;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ozo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i3 | 1);
                                int iI1 = p45.i0(i4);
                                ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 100663296;
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111111116 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111110 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111110 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar111111110 = o7lVar4;
                        zH = ((((i311111111111111111111116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111110) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111110 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar111113 = (hpw) objO0;
                        int i311111111111111111111117 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111111111111118 = (i20 & 14) | 432;
                        if (((i311111111111111111111118 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111111111117;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar111111110;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar111113;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111111119 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111111 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111111 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar111111111 = o7lVar4;
                        zH = ((((i311111111111111111111119 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111119 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111111) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111111 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar111114 = (hpw) objO0;
                        int i3111111111111111111111110 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111111111111 = (i20 & 14) | 432;
                        if (((i3111111111111111111111111 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111111111110;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar111111111;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar111114;
                    }
                    wceVar.x();
                    o7l o7lVar111111112 = o7lVar5;
                    int i3111111111111111111111112 = i30 >> 6;
                    int i3111111111111111111111113 = i30 << 12;
                    int i3111111111111111111111114 = i29 << 6;
                    ut3.O(o7lVar111111112, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111111111111111112 & 3670016) | (i3111111111111111111111113 & 234881024) | (i3111111111111111111111113 & 1879048192), (i3111111111111111111111114 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111111111111111112 & 57344) | (458752 & (i29 << 9)) | (i3111111111111111111111114 & 3670016));
                    float f1111 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f1111;
                    Function1 function1110 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function1110;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar111111112;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (wceVar.e(f3)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
                ja3Var2 = ja3Var;
            } else {
                ja3Var2 = ja3Var;
                if ((i3 & 1572864) == 0) {
                    if (wceVar.h(ja3Var2)) {
                        i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
            }
            if ((i3 & 12582912) == 0) {
                i6 |= 4194304;
            }
            i18 = i5 & 256;
            if (i18 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (wceVar.i(z)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111111111111111115 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111112 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111112 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar111111113 = o7lVar4;
                        zH = ((((i3111111111111111111111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111112) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111112 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar111115 = (hpw) objO0;
                        int i3111111111111111111111116 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i3111111111111111111111117 = (i20 & 14) | 432;
                        if (((i3111111111111111111111117 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111111111116;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar111111113;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar111115;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i3111111111111111111111118 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111113 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111113 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar111111114 = o7lVar4;
                        zH = ((((i3111111111111111111111118 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111111118 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111113) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111113 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar111116 = (hpw) objO0;
                        int i3111111111111111111111119 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i31111111111111111111111110 = (i20 & 14) | 432;
                        if (((i31111111111111111111111110 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i3111111111111111111111119;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar111111114;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar111116;
                    }
                    wceVar.x();
                    o7l o7lVar111111115 = o7lVar5;
                    int i31111111111111111111111111 = i30 >> 6;
                    int i31111111111111111111111112 = i30 << 12;
                    int i31111111111111111111111113 = i29 << 6;
                    ut3.O(o7lVar111111115, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111111111111111111 & 3670016) | (i31111111111111111111111112 & 234881024) | (i31111111111111111111111112 & 1879048192), (i31111111111111111111111113 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111111111111111111 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111111111113 & 3670016));
                    float f1112 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f1112;
                    Function1 function1111 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function1111;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar111111115;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 100663296;
            i20 = i6 | 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar.j(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) == 0) {
                i22 |= 16;
            }
            i24 = i22;
            i25 = i24 | 384;
            if ((i4 & 3072) == 0) {
                i26 = i24 | 1408;
            } else {
                i26 = i25;
            }
            if ((i4 & 24576) != 0) {
                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i20 & 1, z2)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i31111111111111111111111114 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map111114 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var111114 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar111111116 = o7lVar4;
                    zH = ((((i31111111111111111111111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111114) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var111114 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar111117 = (hpw) objO0;
                    int i31111111111111111111111115 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111111116 = (i20 & 14) | 432;
                    if (((i31111111111111111111111116 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i31111111111111111111111115;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar111111116;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar111117;
                } else {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i31111111111111111111111117 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map111115 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var111115 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar111111117 = o7lVar4;
                    zH = ((((i31111111111111111111111117 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111111117 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111115) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var111115 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar111118 = (hpw) objO0;
                    int i31111111111111111111111118 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111111119 = (i20 & 14) | 432;
                    if (((i31111111111111111111111119 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i31111111111111111111111118;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar111111117;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar111118;
                }
                wceVar.x();
                o7l o7lVar111111118 = o7lVar5;
                int i311111111111111111111111110 = i30 >> 6;
                int i311111111111111111111111111 = i30 << 12;
                int i311111111111111111111111112 = i29 << 6;
                ut3.O(o7lVar111111118, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111111111111110 & 3670016) | (i311111111111111111111111111 & 234881024) | (i311111111111111111111111111 & 1879048192), (i311111111111111111111111112 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111111111111110 & 57344) | (458752 & (i29 << 9)) | (i311111111111111111111111112 & 3670016));
                float f1113 = f5;
                hpwVar2 = hpwVar3;
                iwoVar3 = iwoVar4;
                z3 = z6;
                i27 = i28;
                ja3Var3 = ja3Var4;
                gjkVar2 = gjkVar3;
                t51Var2 = t51VarA;
                f4 = f1113;
                Function1 function1112 = function4;
                nvmVar2 = nvmVar3;
                function2 = function1112;
                asoVar3 = asoVar4;
                o7lVar3 = o7lVar111111118;
            } else {
                wceVar.w0();
                z3 = z;
                nvmVar2 = nvmVar;
                t51Var2 = t51Var;
                ja3Var3 = ja3Var2;
                o7lVar3 = o7lVar2;
                asoVar3 = asoVar2;
                iwoVar3 = iwoVar2;
                hpwVar2 = hpwVar;
                function2 = function1;
                gjkVar2 = gjkVar;
                f4 = f3;
                i27 = i12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ozo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        iwoVar2 = iwoVar;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i3 & 24576) == 0) {
                i12 = i2;
                if (wceVar.f(i12)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i6 |= i13;
            }
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (wceVar.e(f3)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
                ja3Var2 = ja3Var;
            } else {
                ja3Var2 = ja3Var;
                if ((i3 & 1572864) == 0) {
                    if (wceVar.h(ja3Var2)) {
                        i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
            }
            if ((i3 & 12582912) == 0) {
                i6 |= 4194304;
            }
            i18 = i5 & 256;
            if (i18 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (wceVar.i(z)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 805306368;
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (wceVar.j(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) == 0) {
                    i22 |= 16;
                }
                i24 = i22;
                i25 = i24 | 384;
                if ((i4 & 3072) == 0) {
                    i26 = i24 | 1408;
                } else {
                    i26 = i25;
                }
                if ((i4 & 24576) != 0) {
                    i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
                }
                if ((i20 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i20 & 1, z2)) {
                    wceVar.y0();
                    if ((i3 & 1) != 0) {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111111111113 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111116 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111116 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar111111119 = o7lVar4;
                        zH = ((((i311111111111111111111111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111116) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111116 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar111119 = (hpw) objO0;
                        int i311111111111111111111111114 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111111111111111115 = (i20 & 14) | 432;
                        if (((i311111111111111111111111115 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111111111111114;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar111111119;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar111119;
                    } else {
                        if (i31 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if (i9 != 0) {
                            iwoVar4 = vlf.p;
                        } else {
                            iwoVar4 = iwoVar2;
                        }
                        if (i11 != 0) {
                            i12 = 0;
                        }
                        if (i14 != 0) {
                            f3 = 0.0f;
                        }
                        if (i16 != 0) {
                            ja3Var2 = jy9.m;
                        }
                        int i311111111111111111111111116 = (i20 & 14) | 196608;
                        yzoVar = new yzo();
                        ch8VarA = hxw.a(wceVar);
                        Map map111117 = hp20.a;
                        qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                        j39 j39Var111117 = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        o7l o7lVar1111111110 = o7lVar4;
                        zH = ((((i311111111111111111111111116 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111111116 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111117) | wceVar.f(huhVar.ordinal());
                        objO0 = wceVar.o0();
                        pk5 pk5Var111117 = qk5.a;
                        if (zH) {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                            wceVar.R0(objO0);
                        }
                        hpw hpwVar1111110 = (hpw) objO0;
                        int i311111111111111111111111117 = i20 & (-29360129);
                        if (i18 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        lboVar = lbo.Horizontal;
                        int i311111111111111111111111118 = (i20 & 14) | 432;
                        if (((i311111111111111111111111118 & 14) ^ 6) <= 4) {
                        }
                        objO1 = wceVar.o0();
                        if (z5) {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new wp8(h0pVar, lboVar);
                            wceVar.R0(objO1);
                        }
                        ja3Var4 = ja3Var2;
                        gjkVar3 = gjk.r;
                        t51VarA = uqo.a(wceVar);
                        i28 = i12;
                        i29 = i26 & (-7281);
                        function4 = function3;
                        nvmVar3 = (wp8) objO1;
                        i30 = i311111111111111111111111117;
                        asoVar4 = csoVar;
                        o7lVar5 = o7lVar1111111110;
                        f5 = f3;
                        z6 = z4;
                        hpwVar3 = hpwVar1111110;
                    }
                    wceVar.x();
                    o7l o7lVar1111111111 = o7lVar5;
                    int i311111111111111111111111119 = i30 >> 6;
                    int i3111111111111111111111111110 = i30 << 12;
                    int i3111111111111111111111111111 = i29 << 6;
                    ut3.O(o7lVar1111111111, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111111111111119 & 3670016) | (i3111111111111111111111111110 & 234881024) | (i3111111111111111111111111110 & 1879048192), (i3111111111111111111111111111 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111111111111119 & 57344) | (458752 & (i29 << 9)) | (i3111111111111111111111111111 & 3670016));
                    float f1114 = f5;
                    hpwVar2 = hpwVar3;
                    iwoVar3 = iwoVar4;
                    z3 = z6;
                    i27 = i28;
                    ja3Var3 = ja3Var4;
                    gjkVar2 = gjkVar3;
                    t51Var2 = t51VarA;
                    f4 = f1114;
                    Function1 function1113 = function4;
                    nvmVar2 = nvmVar3;
                    function2 = function1113;
                    asoVar3 = asoVar4;
                    o7lVar3 = o7lVar1111111111;
                } else {
                    wceVar.w0();
                    z3 = z;
                    nvmVar2 = nvmVar;
                    t51Var2 = t51Var;
                    ja3Var3 = ja3Var2;
                    o7lVar3 = o7lVar2;
                    asoVar3 = asoVar2;
                    iwoVar3 = iwoVar2;
                    hpwVar2 = hpwVar;
                    function2 = function1;
                    gjkVar2 = gjkVar;
                    f4 = f3;
                    i27 = i12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ozo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i3 | 1);
                            int iI1 = p45.i0(i4);
                            ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 100663296;
            i20 = i6 | 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar.j(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) == 0) {
                i22 |= 16;
            }
            i24 = i22;
            i25 = i24 | 384;
            if ((i4 & 3072) == 0) {
                i26 = i24 | 1408;
            } else {
                i26 = i25;
            }
            if ((i4 & 24576) != 0) {
                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i20 & 1, z2)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i3111111111111111111111111112 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map111118 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var111118 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar1111111112 = o7lVar4;
                    zH = ((((i3111111111111111111111111112 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111111111112 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111118) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var111118 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1111111 = (hpw) objO0;
                    int i3111111111111111111111111113 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i3111111111111111111111111114 = (i20 & 14) | 432;
                    if (((i3111111111111111111111111114 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i3111111111111111111111111113;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar1111111112;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1111111;
                } else {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i3111111111111111111111111115 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map111119 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var111119 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar1111111113 = o7lVar4;
                    zH = ((((i3111111111111111111111111115 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i3111111111111111111111111115 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var111119) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var111119 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1111112 = (hpw) objO0;
                    int i3111111111111111111111111116 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i3111111111111111111111111117 = (i20 & 14) | 432;
                    if (((i3111111111111111111111111117 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i3111111111111111111111111116;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar1111111113;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1111112;
                }
                wceVar.x();
                o7l o7lVar1111111114 = o7lVar5;
                int i3111111111111111111111111118 = i30 >> 6;
                int i3111111111111111111111111119 = i30 << 12;
                int i31111111111111111111111111110 = i29 << 6;
                ut3.O(o7lVar1111111114, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i3111111111111111111111111118 & 3670016) | (i3111111111111111111111111119 & 234881024) | (i3111111111111111111111111119 & 1879048192), (i31111111111111111111111111110 & 896) | ((i30 >> 9) & 14) | 3072 | (i3111111111111111111111111118 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111111111111110 & 3670016));
                float f1115 = f5;
                hpwVar2 = hpwVar3;
                iwoVar3 = iwoVar4;
                z3 = z6;
                i27 = i28;
                ja3Var3 = ja3Var4;
                gjkVar2 = gjkVar3;
                t51Var2 = t51VarA;
                f4 = f1115;
                Function1 function1114 = function4;
                nvmVar2 = nvmVar3;
                function2 = function1114;
                asoVar3 = asoVar4;
                o7lVar3 = o7lVar1111111114;
            } else {
                wceVar.w0();
                z3 = z;
                nvmVar2 = nvmVar;
                t51Var2 = t51Var;
                ja3Var3 = ja3Var2;
                o7lVar3 = o7lVar2;
                asoVar3 = asoVar2;
                iwoVar3 = iwoVar2;
                hpwVar2 = hpwVar;
                function2 = function1;
                gjkVar2 = gjkVar;
                f4 = f3;
                i27 = i12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ozo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 24576;
        i12 = i2;
        i14 = i5 & 32;
        if (i14 != 0) {
            i6 |= 196608;
            f3 = f2;
        } else {
            f3 = f2;
            if ((i3 & 196608) == 0) {
                if (wceVar.e(f3)) {
                    i15 = 131072;
                } else {
                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i15;
            }
        }
        i16 = i5 & 64;
        if (i16 != 0) {
            i6 |= 1572864;
            ja3Var2 = ja3Var;
        } else {
            ja3Var2 = ja3Var;
            if ((i3 & 1572864) == 0) {
                if (wceVar.h(ja3Var2)) {
                    i17 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
        }
        if ((i3 & 12582912) == 0) {
            i6 |= 4194304;
        }
        i18 = i5 & 256;
        if (i18 != 0) {
            if ((i3 & 100663296) == 0) {
                if (wceVar.i(z)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i6 |= i19;
            }
            i20 = i6 | 805306368;
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (wceVar.j(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) == 0) {
                i22 |= 16;
            }
            i24 = i22;
            i25 = i24 | 384;
            if ((i4 & 3072) == 0) {
                i26 = i24 | 1408;
            } else {
                i26 = i25;
            }
            if ((i4 & 24576) != 0) {
                i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i20 & 1, z2)) {
                wceVar.y0();
                if ((i3 & 1) != 0) {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i31111111111111111111111111111 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map1111110 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var1111110 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar1111111115 = o7lVar4;
                    zH = ((((i31111111111111111111111111111 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111111111111 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1111110) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var1111110 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1111113 = (hpw) objO0;
                    int i31111111111111111111111111112 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111111111113 = (i20 & 14) | 432;
                    if (((i31111111111111111111111111113 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i31111111111111111111111111112;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar1111111115;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1111113;
                } else {
                    if (i31 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if (i9 != 0) {
                        iwoVar4 = vlf.p;
                    } else {
                        iwoVar4 = iwoVar2;
                    }
                    if (i11 != 0) {
                        i12 = 0;
                    }
                    if (i14 != 0) {
                        f3 = 0.0f;
                    }
                    if (i16 != 0) {
                        ja3Var2 = jy9.m;
                    }
                    int i31111111111111111111111111114 = (i20 & 14) | 196608;
                    yzoVar = new yzo();
                    ch8VarA = hxw.a(wceVar);
                    Map map1111111 = hp20.a;
                    qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                    j39 j39Var1111111 = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    o7l o7lVar1111111116 = o7lVar4;
                    zH = ((((i31111111111111111111111111114 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i31111111111111111111111111114 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1111111) | wceVar.f(huhVar.ordinal());
                    objO0 = wceVar.o0();
                    pk5 pk5Var1111111 = qk5.a;
                    if (zH) {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                        wceVar.R0(objO0);
                    }
                    hpw hpwVar1111114 = (hpw) objO0;
                    int i31111111111111111111111111115 = i20 & (-29360129);
                    if (i18 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    lboVar = lbo.Horizontal;
                    int i31111111111111111111111111116 = (i20 & 14) | 432;
                    if (((i31111111111111111111111111116 & 14) ^ 6) <= 4) {
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new wp8(h0pVar, lboVar);
                        wceVar.R0(objO1);
                    }
                    ja3Var4 = ja3Var2;
                    gjkVar3 = gjk.r;
                    t51VarA = uqo.a(wceVar);
                    i28 = i12;
                    i29 = i26 & (-7281);
                    function4 = function3;
                    nvmVar3 = (wp8) objO1;
                    i30 = i31111111111111111111111111115;
                    asoVar4 = csoVar;
                    o7lVar5 = o7lVar1111111116;
                    f5 = f3;
                    z6 = z4;
                    hpwVar3 = hpwVar1111114;
                }
                wceVar.x();
                o7l o7lVar1111111117 = o7lVar5;
                int i31111111111111111111111111117 = i30 >> 6;
                int i31111111111111111111111111118 = i30 << 12;
                int i31111111111111111111111111119 = i29 << 6;
                ut3.O(o7lVar1111111117, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i31111111111111111111111111117 & 3670016) | (i31111111111111111111111111118 & 234881024) | (i31111111111111111111111111118 & 1879048192), (i31111111111111111111111111119 & 896) | ((i30 >> 9) & 14) | 3072 | (i31111111111111111111111111117 & 57344) | (458752 & (i29 << 9)) | (i31111111111111111111111111119 & 3670016));
                float f1116 = f5;
                hpwVar2 = hpwVar3;
                iwoVar3 = iwoVar4;
                z3 = z6;
                i27 = i28;
                ja3Var3 = ja3Var4;
                gjkVar2 = gjkVar3;
                t51Var2 = t51VarA;
                f4 = f1116;
                Function1 function1115 = function4;
                nvmVar2 = nvmVar3;
                function2 = function1115;
                asoVar3 = asoVar4;
                o7lVar3 = o7lVar1111111117;
            } else {
                wceVar.w0();
                z3 = z;
                nvmVar2 = nvmVar;
                t51Var2 = t51Var;
                ja3Var3 = ja3Var2;
                o7lVar3 = o7lVar2;
                asoVar3 = asoVar2;
                iwoVar3 = iwoVar2;
                hpwVar2 = hpwVar;
                function2 = function1;
                gjkVar2 = gjkVar;
                f4 = f3;
                i27 = i12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ozo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i3 | 1);
                        int iI1 = p45.i0(i4);
                        ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 100663296;
        i20 = i6 | 805306368;
        i21 = i5 & 1024;
        if (i21 != 0) {
            i22 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (wceVar.j(function1)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i4 | i23;
        } else {
            i22 = i4;
        }
        if ((i4 & 48) == 0) {
            i22 |= 16;
        }
        i24 = i22;
        i25 = i24 | 384;
        if ((i4 & 3072) == 0) {
            i26 = i24 | 1408;
        } else {
            i26 = i25;
        }
        if ((i4 & 24576) != 0) {
            i26 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        if ((i20 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (wceVar.t0(i20 & 1, z2)) {
            wceVar.y0();
            if ((i3 & 1) != 0) {
                if (i31 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    csoVar = asoVar2;
                }
                if (i9 != 0) {
                    iwoVar4 = vlf.p;
                } else {
                    iwoVar4 = iwoVar2;
                }
                if (i11 != 0) {
                    i12 = 0;
                }
                if (i14 != 0) {
                    f3 = 0.0f;
                }
                if (i16 != 0) {
                    ja3Var2 = jy9.m;
                }
                int i311111111111111111111111111110 = (i20 & 14) | 196608;
                yzoVar = new yzo();
                ch8VarA = hxw.a(wceVar);
                Map map1111112 = hp20.a;
                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                j39 j39Var1111112 = (j39) wceVar.n(lm5.h);
                huhVar = (huh) wceVar.n(lm5.n);
                o7l o7lVar1111111118 = o7lVar4;
                zH = ((((i311111111111111111111111111110 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111111111110 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1111112) | wceVar.f(huhVar.ordinal());
                objO0 = wceVar.o0();
                pk5 pk5Var1111112 = qk5.a;
                if (zH) {
                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                    wceVar.R0(objO0);
                } else {
                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                    wceVar.R0(objO0);
                }
                hpw hpwVar1111115 = (hpw) objO0;
                int i311111111111111111111111111111 = i20 & (-29360129);
                if (i18 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i21 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                lboVar = lbo.Horizontal;
                int i311111111111111111111111111112 = (i20 & 14) | 432;
                if (((i311111111111111111111111111112 & 14) ^ 6) <= 4) {
                }
                objO1 = wceVar.o0();
                if (z5) {
                    objO1 = new wp8(h0pVar, lboVar);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new wp8(h0pVar, lboVar);
                    wceVar.R0(objO1);
                }
                ja3Var4 = ja3Var2;
                gjkVar3 = gjk.r;
                t51VarA = uqo.a(wceVar);
                i28 = i12;
                i29 = i26 & (-7281);
                function4 = function3;
                nvmVar3 = (wp8) objO1;
                i30 = i311111111111111111111111111111;
                asoVar4 = csoVar;
                o7lVar5 = o7lVar1111111118;
                f5 = f3;
                z6 = z4;
                hpwVar3 = hpwVar1111115;
            } else {
                if (i31 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    csoVar = asoVar2;
                }
                if (i9 != 0) {
                    iwoVar4 = vlf.p;
                } else {
                    iwoVar4 = iwoVar2;
                }
                if (i11 != 0) {
                    i12 = 0;
                }
                if (i14 != 0) {
                    f3 = 0.0f;
                }
                if (i16 != 0) {
                    ja3Var2 = jy9.m;
                }
                int i311111111111111111111111111113 = (i20 & 14) | 196608;
                yzoVar = new yzo();
                ch8VarA = hxw.a(wceVar);
                Map map1111113 = hp20.a;
                qzwVarB0 = uq50.b0(400.0f, 1, Float.valueOf(1.0f));
                j39 j39Var1111113 = (j39) wceVar.n(lm5.h);
                huhVar = (huh) wceVar.n(lm5.n);
                o7l o7lVar1111111119 = o7lVar4;
                zH = ((((i311111111111111111111111111113 & 14) ^ 6) <= 4 && wceVar.h(h0pVar)) || (i311111111111111111111111111113 & 6) == 4) | wceVar.h(ch8VarA) | wceVar.h(qzwVarB0) | wceVar.h(yzoVar) | wceVar.h(j39Var1111113) | wceVar.f(huhVar.ordinal());
                objO0 = wceVar.o0();
                pk5 pk5Var1111113 = qk5.a;
                if (zH) {
                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                    wceVar.R0(objO0);
                } else {
                    objO0 = x2j.g0(qri.p(new xun(h0pVar, huhVar, (byte) 2), yzoVar, h0pVar), ch8VarA, qzwVarB0);
                    wceVar.R0(objO0);
                }
                hpw hpwVar1111116 = (hpw) objO0;
                int i311111111111111111111111111114 = i20 & (-29360129);
                if (i18 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i21 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                lboVar = lbo.Horizontal;
                int i311111111111111111111111111115 = (i20 & 14) | 432;
                if (((i311111111111111111111111111115 & 14) ^ 6) <= 4) {
                }
                objO1 = wceVar.o0();
                if (z5) {
                    objO1 = new wp8(h0pVar, lboVar);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new wp8(h0pVar, lboVar);
                    wceVar.R0(objO1);
                }
                ja3Var4 = ja3Var2;
                gjkVar3 = gjk.r;
                t51VarA = uqo.a(wceVar);
                i28 = i12;
                i29 = i26 & (-7281);
                function4 = function3;
                nvmVar3 = (wp8) objO1;
                i30 = i311111111111111111111111111114;
                asoVar4 = csoVar;
                o7lVar5 = o7lVar1111111119;
                f5 = f3;
                z6 = z4;
                hpwVar3 = hpwVar1111116;
            }
            wceVar.x();
            o7l o7lVar11111111110 = o7lVar5;
            int i311111111111111111111111111116 = i30 >> 6;
            int i311111111111111111111111111117 = i30 << 12;
            int i311111111111111111111111111118 = i29 << 6;
            ut3.O(o7lVar11111111110, h0pVar, asoVar4, lbo.Horizontal, hpwVar3, z6, t51VarA, i28, f5, iwoVar4, nvmVar3, function4, ja3Var4, gjkVar3, gh5Var, wceVar, ((i30 >> 3) & 14) | 24576 | ((i30 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | ((i30 >> 18) & 7168) | (i311111111111111111111111111116 & 3670016) | (i311111111111111111111111111117 & 234881024) | (i311111111111111111111111111117 & 1879048192), (i311111111111111111111111111118 & 896) | ((i30 >> 9) & 14) | 3072 | (i311111111111111111111111111116 & 57344) | (458752 & (i29 << 9)) | (i311111111111111111111111111118 & 3670016));
            float f1117 = f5;
            hpwVar2 = hpwVar3;
            iwoVar3 = iwoVar4;
            z3 = z6;
            i27 = i28;
            ja3Var3 = ja3Var4;
            gjkVar2 = gjkVar3;
            t51Var2 = t51VarA;
            f4 = f1117;
            Function1 function1116 = function4;
            nvmVar2 = nvmVar3;
            function2 = function1116;
            asoVar3 = asoVar4;
            o7lVar3 = o7lVar11111111110;
        } else {
            wceVar.w0();
            z3 = z;
            nvmVar2 = nvmVar;
            t51Var2 = t51Var;
            ja3Var3 = ja3Var2;
            o7lVar3 = o7lVar2;
            asoVar3 = asoVar2;
            iwoVar3 = iwoVar2;
            hpwVar2 = hpwVar;
            function2 = function1;
            gjkVar2 = gjkVar;
            f4 = f3;
            i27 = i12;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ozo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    ln1.c(h0pVar, o7lVar3, asoVar3, iwoVar3, i27, f4, ja3Var3, hpwVar2, z3, function2, nvmVar2, gjkVar2, t51Var2, gh5Var, (rk5) obj, iI0, iI1, i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean c0() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (c.t(str, "generic", false) || c.t(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        if (StringsKt.L(str2, "google_sdk", false) || StringsKt.L(str2, "Emulator", false) || StringsKt.L(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        str3.getClass();
        if (StringsKt.L(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.BRAND;
        str4.getClass();
        if (c.t(str4, "generic", false)) {
            String str5 = Build.DEVICE;
            str5.getClass();
            if (c.t(str5, "generic", false)) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    public static float d(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static final boolean d0(civ civVar, Resources resources) {
        Object objG = civVar.d.b.g(hiv.a);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        return !b0f.x(civVar) && (civVar.d.d || (civVar.p() && ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) != null || W(civVar) != null || V(civVar, resources) != null || U(civVar))));
    }

    public static final void e(final pow powVar, o7l o7lVar, y3e y3eVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1351125615);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(powVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.j(y3eVar) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            if (i6 != 0) {
                y3eVar = p45.c;
            }
            how howVar = (how) ((nqw) powVar.b).getValue();
            t7 t7Var = (t7) wceVar.n(lm5.a);
            boolean zJ = wceVar.j(howVar) | wceVar.j(t7Var);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new mtv(howVar, t7Var, (Continuation) null, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, howVar, (Function2) objO0);
            b((how) ((nqw) powVar.b).getValue(), o7lVar, y3eVar, wceVar, i4 & 1008);
        } else {
            wceVar.w0();
        }
        final o7l o7lVar2 = o7lVar;
        final y3e y3eVar2 = y3eVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jow
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ln1.e(powVar, o7lVar2, y3eVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final y1x e0(to6 to6Var, CoroutineContext coroutineContext, yo6 yo6Var, Function2 function2) {
        CoroutineContext coroutineContextB = go6.b(to6Var, coroutineContext);
        y1x v1iVar = yo6Var.isLazy() ? new v1i(coroutineContextB, function2) : new y1x(coroutineContextB, true, true);
        yo6Var.invoke(function2, v1iVar, v1iVar);
        return v1iVar;
    }

    public static yrx f() {
        return new yrx(null);
    }

    public static y1x f0(to6 to6Var, CoroutineContext coroutineContext, yo6 yo6Var, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        if ((i2 & 2) != 0) {
            yo6Var = yo6.DEFAULT;
        }
        return e0(to6Var, coroutineContext, yo6Var, function2);
    }

    public static final void g(cil cilVar, n7l n7lVar) {
        cil cilVarA = y0(n7lVar).A();
        int i2 = cilVarA.d - 1;
        Object[] objArr = cilVarA.b;
        if (i2 < objArr.length) {
            while (i2 >= 0) {
                cilVar.c((n7l) ((bvh) objArr[i2]).G.g);
                i2--;
            }
        }
    }

    public static final mtk g0(mtk mtkVar, l8i l8iVar, Function1 function1) {
        l8iVar.getClass();
        mtk mtkVar2 = new mtk();
        mtkVar2.l(mtkVar, new vs6(new bri(mtkVar2, (byte) 0), (byte) 2));
        mtkVar2.e(l8iVar, new wfd(function1, (byte) 1));
        return mtkVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final suh h(n7l n7lVar) {
        if ((n7lVar.d & 2) != 0) {
            if (n7lVar instanceof suh) {
                return (suh) n7lVar;
            }
            if (n7lVar instanceof du8) {
                n7l n7lVar2 = ((du8) n7lVar).q;
                while (n7lVar2 != 0) {
                    if (n7lVar2 instanceof suh) {
                        return (suh) n7lVar2;
                    }
                    n7lVar2 = (!(n7lVar2 instanceof du8) || (n7lVar2.d & 2) == 0) ? n7lVar2.g : ((du8) n7lVar2).q;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (defpackage.y69.g(r0).equals(defpackage.y69.g(r2)) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.udh h0(defpackage.q4e r3, defpackage.lc20 r4) {
        /*
            boolean r0 = defpackage.rzi.K(r3)
            if (r0 != 0) goto L66
            java.util.List r0 = r3.x()
            int r0 = r0.size()
            r1 = 1
            if (r0 == r1) goto L12
            goto L5a
        L12:
            eh8 r0 = r3.h()
            boolean r1 = r0 instanceof defpackage.x9l
            r2 = 0
            if (r1 == 0) goto L1e
            x9l r0 = (defpackage.x9l) r0
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 != 0) goto L22
            goto L5a
        L22:
            java.util.List r3 = r3.x()
            r3.getClass()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.x0(r3)
            lc20 r3 = (defpackage.lc20) r3
            vmh r3 = r3.getType()
            y210 r3 = r3.c0()
            do4 r3 = r3.C()
            boolean r1 = r3 instanceof defpackage.x9l
            if (r1 == 0) goto L42
            r2 = r3
            x9l r2 = (defpackage.x9l) r2
        L42:
            if (r2 != 0) goto L45
            goto L5a
        L45:
            l5r r3 = defpackage.zkh.u(r0)
            if (r3 == 0) goto L5a
            evd r3 = defpackage.y69.g(r0)
            evd r0 = defpackage.y69.g(r2)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L5a
            goto L66
        L5a:
            vmh r3 = r4.getType()
            r3.getClass()
            udh r3 = defpackage.rzi.P(r3)
            return r3
        L66:
            vmh r3 = r4.getType()
            r3.getClass()
            od10 r3 = defpackage.z7j.Q(r3)
            udh r3 = defpackage.rzi.P(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.h0(q4e, lc20):udh");
    }

    public static et8 i(to6 to6Var, CoroutineContext coroutineContext, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        yo6 yo6Var = yo6.DEFAULT;
        CoroutineContext coroutineContextB = go6.b(to6Var, coroutineContext);
        et8 bwhVar = yo6Var.isLazy() ? new bwh(coroutineContextB, function2) : new et8(coroutineContextB, true, true);
        yo6Var.invoke(function2, bwhVar, bwhVar);
        return bwhVar;
    }

    public static final long i0(fhx fhxVar, long j2, gh5 gh5Var) {
        jdq jdqVarS = ((znk) fhxVar.j(hhx.Measure, new gh5(true, 1492294077, new r1i(gh5Var, (byte) 1))).get(0)).S(j2);
        return (((long) jdqVarS.b) << 32) | (((long) jdqVarS.c) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[LOOP:0: B:19:0x004c->B:23:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.swx r7, defpackage.x23 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.wfv
            if (r0 == 0) goto L13
            r0 = r8
            wfv r0 = (defpackage.wfv) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            wfv r0 = new wfv
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            swx r7 = r0.h
            defpackage.hzg.W(r8)
            goto L40
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L30:
            defpackage.hzg.W(r8)
        L33:
            nsq r8 = defpackage.nsq.Main
            r0.h = r7
            r0.j = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L40
            return r1
        L40:
            msq r8 = (defpackage.msq) r8
            java.util.List r2 = r8.a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4c:
            if (r5 >= r4) goto L5e
            java.lang.Object r6 = r2.get(r5)
            ssq r6 = (defpackage.ssq) r6
            boolean r6 = defpackage.a930.r(r6)
            if (r6 != 0) goto L5b
            goto L33
        L5b:
            int r5 = r5 + 1
            goto L4c
        L5e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.j(swx, x23):java.lang.Object");
    }

    public static LinkedHashMap j0(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap2 = ((d33) it.next()).P;
            linkedHashMap2.getClass();
            Object obj = linkedHashMap2.get(iag.SET.getOperationType());
            obj.getClass();
            Map mapC = p310.c(obj);
            mapC.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : mapC.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(new LinkedHashMap(linkedHashMap3));
        }
        return linkedHashMap;
    }

    public static final Object k(wsq wsqVar, ubl ublVar, aky akyVar, Continuation continuation) {
        uwx uwxVar = (uwx) wsqVar;
        uwxVar.getClass();
        Object objJ = bb20.j(wsqVar, new rzh(new pl1(y0(uwxVar).B), ublVar, akyVar, null), continuation);
        return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:20:0x0042, B:31:0x0079, B:33:0x0081, B:35:0x0090, B:37:0x009c, B:28:0x0060), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:20:0x0042, B:31:0x0079, B:33:0x0081, B:35:0x0090, B:37:0x009c, B:28:0x0060), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:20:0x0042, B:31:0x0079, B:33:0x0081, B:35:0x0090, B:37:0x009c, B:28:0x0060), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:54:0x00e7, B:56:0x00ef, B:58:0x00f3, B:60:0x0102, B:62:0x010e, B:50:0x00c0), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010e A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:54:0x00e7, B:56:0x00ef, B:58:0x00f3, B:60:0x0102, B:62:0x010e, B:50:0x00c0), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object k0(swx swxVar, ubl ublVar, pl1 pl1Var, msq msqVar, x23 x23Var) {
        xfv xfvVar;
        mfv mfvVar;
        swx swxVar2;
        zks zksVar;
        List list;
        int size;
        ssq ssqVar;
        List list2;
        int size2;
        ssq ssqVar2;
        mfv mfvVar2 = e3o.o;
        if (x23Var instanceof xfv) {
            xfvVar = (xfv) x23Var;
            int i2 = xfvVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                xfvVar.l = i2 - Level.ALL_INT;
            } else {
                xfvVar = new xfv(x23Var);
            }
        } else {
            xfvVar = new xfv(x23Var);
        }
        Object objJ = xfvVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = xfvVar.l;
        int i4 = 0;
        try {
            try {
                if (i3 == 0) {
                    hzg.W(objJ);
                    ssq ssqVar3 = (ssq) msqVar.a.get(0);
                    if ((msqVar.e & 1) == 0) {
                        int i5 = pl1Var.b;
                        if (i5 != 1) {
                            mfvVar = i5 != 2 ? e3o.q : e3o.p;
                        } else {
                            mfvVar = mfvVar2;
                        }
                        if (ublVar.b(ssqVar3.c, mfvVar, i5)) {
                            zks zksVar2 = new zks();
                            zksVar2.b = !mfvVar.equals(mfvVar2);
                            long j2 = ssqVar3.a;
                            qks qksVar = new qks(ublVar, mfvVar, zksVar2, HttpConstants.CR);
                            xfvVar.h = swxVar;
                            xfvVar.i = ublVar;
                            xfvVar.j = zksVar2;
                            xfvVar.l = 2;
                            objJ = tq9.j(swxVar, j2, qksVar, xfvVar);
                            if (objJ != vo6Var) {
                                swxVar2 = swxVar;
                                zksVar = zksVar2;
                                if (((Boolean) objJ).booleanValue()) {
                                    list2 = swxVar2.g.v.a;
                                    size2 = list2.size();
                                    while (i4 < size2) {
                                        ssqVar2 = (ssq) list2.get(i4);
                                        if (a930.t(ssqVar2)) {
                                            ssqVar2.a();
                                        }
                                        i4++;
                                    }
                                }
                                ublVar.a();
                            }
                            return vo6Var;
                        }
                    } else if (ublVar.i(ssqVar3.c)) {
                        ssqVar3.a();
                        long j3 = ssqVar3.a;
                        kiu kiuVar = new kiu(ublVar, (byte) 14);
                        xfvVar.h = swxVar;
                        xfvVar.i = ublVar;
                        xfvVar.l = 1;
                        objJ = tq9.j(swxVar, j3, kiuVar, xfvVar);
                        if (objJ == vo6Var) {
                            return vo6Var;
                        }
                        if (((Boolean) objJ).booleanValue()) {
                            list = swxVar.g.v.a;
                            size = list.size();
                            while (i4 < size) {
                                ssqVar = (ssq) list.get(i4);
                                if (a930.t(ssqVar)) {
                                    ssqVar.a();
                                }
                                i4++;
                            }
                        }
                        ublVar.a();
                    }
                } else if (i3 == 1) {
                    ublVar = xfvVar.i;
                    swxVar = xfvVar.h;
                    hzg.W(objJ);
                    if (((Boolean) objJ).booleanValue()) {
                        list = swxVar.g.v.a;
                        size = list.size();
                        while (i4 < size) {
                            ssqVar = (ssq) list.get(i4);
                            if (a930.t(ssqVar)) {
                                ssqVar.a();
                            }
                            i4++;
                        }
                    }
                    ublVar.a();
                } else {
                    if (i3 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zksVar = xfvVar.j;
                    ublVar = xfvVar.i;
                    swxVar2 = xfvVar.h;
                    hzg.W(objJ);
                    if (((Boolean) objJ).booleanValue() && zksVar.b) {
                        list2 = swxVar2.g.v.a;
                        size2 = list2.size();
                        while (i4 < size2) {
                            ssqVar2 = (ssq) list2.get(i4);
                            if (a930.t(ssqVar2)) {
                                ssqVar2.a();
                            }
                            i4++;
                        }
                    }
                    ublVar.a();
                }
                return Unit.a;
            } catch (Throwable th) {
                ublVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            ublVar.a();
            throw th2;
        }
    }

    public static String l(int i2, int i3, String str) {
        if (i2 < 0) {
            return mcj.Z("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return mcj.Z("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        k530.l(fbu.f(i3, "negative size: "));
        return null;
    }

    public static final ehn l0(qgn qgnVar) {
        qgnVar.getClass();
        return qgnVar.E(tvu.b).w(tvu.c);
    }

    public static final int m(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final void m0(mgl mglVar, mgl mglVar2, Function2 function2) {
        byte b2 = 1;
        l3j.N(mglVar, new kpi(mglVar2, b2)).f(new vs6(new mq9(function2, b2), (byte) 2));
    }

    public static final int n(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final ehn n0(qgn qgnVar) {
        qgnVar.getClass();
        return qgnVar.w(tvu.e);
    }

    public static final String o(byte[] bArr) {
        bArr.getClass();
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            i2++;
            stringBuffer.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
        }
        String string = stringBuffer.toString();
        string.getClass();
        return string;
    }

    public static final o7l o0(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new h2o(function1, new g5m(function1, (byte) 25)));
    }

    public static final List p(jzh jzhVar, wzh wzhVar, il3 il3Var) {
        IntRange intRange;
        cil cilVar = il3Var.a;
        if (!(cilVar.d != 0) && wzhVar.b.isEmpty()) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        if (il3Var.a.d != 0) {
            int i2 = cilVar.d;
            if (i2 == 0) {
                wg3.r("MutableVector is empty.");
                return null;
            }
            Object[] objArr = cilVar.b;
            int i3 = ((pyh) objArr[0]).a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((pyh) objArr[i4]).a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                jmg.a("negative minIndex");
            }
            int i6 = cilVar.d;
            if (i6 == 0) {
                wg3.r("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = cilVar.b;
            int i7 = ((pyh) objArr2[0]).b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((pyh) objArr2[i8]).b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            intRange = new IntRange(i3, Math.min(i7, jzhVar.a() - 1), 1);
        } else {
            IntRange.f.getClass();
            intRange = IntRange.g;
        }
        int size = wzhVar.b.size();
        for (int i10 = 0; i10 < size; i10++) {
            uzh uzhVar = (uzh) wzhVar.get(i10);
            int iL = cn3.L(uzhVar.c, jzhVar, uzhVar.a);
            int i11 = intRange.b;
            if ((iL > intRange.c || i11 > iL) && iL >= 0 && iL < jzhVar.a()) {
                arrayList.add(Integer.valueOf(iL));
            }
        }
        int i12 = intRange.b;
        int i13 = intRange.c;
        if (i12 <= i13) {
            while (true) {
                arrayList.add(Integer.valueOf(i12));
                if (i12 == i13) {
                    break;
                }
                i12++;
            }
        }
        return arrayList;
    }

    public static final o7l p0(o7l o7lVar, float f2, float f3) {
        return o7lVar.d(new a2o(f2, f3, new b2o(f2, f3, (byte) 0)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable q(ycd ycdVar, add addVar, yk6 yk6Var) throws Throwable {
        eed eedVar;
        els elsVar;
        m7h m7hVar;
        CancellationException cancellationExceptionF;
        if (yk6Var instanceof eed) {
            eedVar = (eed) yk6Var;
            int i2 = eedVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                eedVar.j = i2 - Level.ALL_INT;
            } else {
                eedVar = new eed(yk6Var);
            }
        } else {
            eedVar = new eed(yk6Var);
        }
        Object obj = eedVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = eedVar.j;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            try {
                add s23Var = new s23(addVar, elsVarC, (byte) 2);
                eedVar.h = elsVarC;
                eedVar.j = 1;
                if (ycdVar.collect(s23Var, eedVar) == vo6Var) {
                    return vo6Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                elsVar = elsVarC;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = eedVar.h;
            try {
                hzg.W(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) elsVar.b;
        if ((th3 != null && th3.equals(th)) || ((m7hVar = (m7h) eedVar.getContext().get(hct.j)) != null && m7hVar.isCancelled() && (cancellationExceptionF = m7hVar.f()) != null && cancellationExceptionF.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            lza.a(th3, th);
            throw th3;
        }
        lza.a(th, th3);
        throw th;
    }

    public static o7l q0(o7l o7lVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return p0(o7lVar, f2, f3);
    }

    public static void r(int i2, String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, Integer.valueOf(i2)));
    }

    public static final float r0(float f2, rk5 rk5Var) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).q0(f2);
    }

    public static void s(long j2, String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, Long.valueOf(j2)));
    }

    public static final float s0(rk5 rk5Var, int i2) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).p0(i2);
    }

    public static void t(String str, int i2, int i3, boolean z) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static final n7l t0(cil cilVar) {
        int i2;
        if (cilVar == null || (i2 = cilVar.d) == 0) {
            return null;
        }
        return (n7l) cilVar.n(i2 - 1);
    }

    public static void u(String str, Object obj, boolean z) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, obj));
    }

    public static void u0(nlh nlhVar, Annotation annotation) throws InvocationTargetException {
        Class clsE = vbh.E(vbh.A(annotation));
        llh llhVarA = nlhVar.a(zms.a(clsE), new xms(annotation));
        if (llhVarA != null) {
            v0(llhVarA, annotation, clsE);
        }
    }

    public static void v(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static void v0(llh llhVar, Annotation annotation, Class cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                objInvoke.getClass();
                ckl cklVarE = ckl.e(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    llhVar.m(cklVarE, G((Class) objInvoke));
                } else if (kos.a.contains(enclosingClass)) {
                    llhVar.B(cklVarE, objInvoke);
                } else {
                    List list = zms.a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        enclosingClass.getClass();
                        llhVar.w(cklVarE, zms.a(enclosingClass), ckl.e(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        interfaces.getClass();
                        Class cls2 = (Class) w52.M(interfaces);
                        cls2.getClass();
                        llh llhVarF = llhVar.F(zms.a(cls2), cklVarE);
                        if (llhVarF != null) {
                            v0(llhVarF, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        mlh mlhVarE = llhVar.E(cklVarE);
                        if (mlhVarE != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                jn4 jn4VarA = zms.a(componentType);
                                for (Object obj : (Object[]) objInvoke) {
                                    obj.getClass();
                                    mlhVarE.D(jn4VarA, ckl.e(((Enum) obj).name()));
                                }
                            } else if (componentType.equals(Class.class)) {
                                for (Object obj2 : (Object[]) objInvoke) {
                                    obj2.getClass();
                                    mlhVarE.c0(G((Class) obj2));
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                for (Object obj3 : (Object[]) objInvoke) {
                                    llh llhVarL = mlhVarE.L(zms.a(componentType));
                                    if (llhVarL != null) {
                                        obj3.getClass();
                                        v0(llhVarL, (Annotation) obj3, componentType);
                                    }
                                }
                            } else {
                                for (Object obj4 : (Object[]) objInvoke) {
                                    mlhVarE.R(obj4);
                                }
                            }
                            mlhVarE.l();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        llhVar.l();
    }

    public static void w(boolean z) {
        if (z) {
            return;
        }
        qfu.e();
    }

    public static final w4n w0(wt8 wt8Var, int i2) {
        w4n w4nVar = ((n7l) wt8Var).b.i;
        w4nVar.getClass();
        if (w4nVar.i1() != wt8Var || !y4n.g(i2)) {
            return w4nVar;
        }
        w4n w4nVar2 = w4nVar.q;
        w4nVar2.getClass();
        return w4nVar2;
    }

    public static void x(boolean z, String str, long j2, long j3) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, Long.valueOf(j2), Long.valueOf(j3)));
    }

    public static final w4n x0(wt8 wt8Var) {
        if (!((n7l) wt8Var).b.o) {
            gmg.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        w4n w4nVarW0 = w0(wt8Var, 2);
        if (!w4nVarW0.i1().o) {
            gmg.b("LayoutCoordinates is not attached.");
        }
        return w4nVarW0;
    }

    public static void y(boolean z, String str, Object obj, Comparable comparable) {
        if (z) {
            return;
        }
        k530.l(mcj.Z(str, obj, comparable));
    }

    public static final bvh y0(wt8 wt8Var) {
        w4n w4nVar = ((n7l) wt8Var).b.i;
        if (w4nVar != null) {
            return w4nVar.p;
        }
        throw u.y("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static void z(int i2, int i3) {
        String strZ;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strZ = mcj.Z("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    k530.l(fbu.f(i3, "negative size: "));
                    return;
                }
                strZ = mcj.Z("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZ);
        }
    }

    public static final Owner z0(wt8 wt8Var) {
        Owner owner = y0(wt8Var).o;
        if (owner != null) {
            return owner;
        }
        throw u.y("This node does not have an owner.");
    }
}
