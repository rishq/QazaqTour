package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import androidx.compose.foundation.b;
import androidx.compose.foundation.gestures.AnchoredDragFinishedSignal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.media3.common.util.GlUtil$GlException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j62 {
    public static final z9 a = new z9(24);
    public static final ch8 b = new ch8(new a0t());
    public static final gh5 c = new gh5(false, 1640916872, new rh5(15));
    public static final gh5 d = new gh5(false, 654326962, new yh5(21));
    public static final gh5 e = new gh5(false, 653774692, new gi5(22));
    public static final gh5 f = new gh5(false, 503493039, new gi5(23));
    public static final gh5 g = new gh5(false, 2048844908, new ti5(4));
    public static final gh5 h = new gh5(false, -270115202, new ji5((byte) 24));
    public static final gh5 i = new gh5(false, 106735853, new ti5(5));
    public static final StackTraceElement[] j = new StackTraceElement[0];
    public static final v540 k = new v540((byte) 0);
    public static final byte[] l = new byte[0];
    public static final float m = 70.0f;

    public static List A(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new rzg(0, iArr.length, iArr);
    }

    public static void B(int i2, int i3) throws GlUtil$GlException {
        GLES20.glBindTexture(i2, i3);
        C();
        GLES20.glTexParameteri(i2, 10240, 9729);
        C();
        GLES20.glTexParameteri(i2, 10241, 9729);
        C();
        GLES20.glTexParameteri(i2, 10242, 33071);
        C();
        GLES20.glTexParameteri(i2, 10243, 33071);
        C();
    }

    public static void C() throws GlUtil$GlException {
        StringBuilder sb = new StringBuilder();
        szr.m(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            Integer numValueOf = Integer.valueOf(iGlGetError);
            int i3 = i2 + 1;
            int iF = ifg.f(objArrCopyOf.length, i3);
            if (iF > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
            }
            objArrCopyOf[i2] = numValueOf;
            z = true;
            i2 = i3;
        }
        if (z) {
            throw new GlUtil$GlException(sb.toString(), sfg.r(i2, objArrCopyOf));
        }
    }

    public static void D(String str, boolean z) throws GlUtil$GlException {
        if (z) {
            return;
        }
        ofg ofgVar = sfg.c;
        throw new GlUtil$GlException(str, cqs.f);
    }

    public static int E(long j2) {
        int i2 = (int) j2;
        ln1.s(j2, "Out of range: %s", ((long) i2) == j2);
        return i2;
    }

    public static final evd F(evd evdVar, String str) {
        return evdVar.a(ckl.e(str));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[RETURN] */
    public static final Object G(hm8 hm8Var, float f2, float f3, Function1 function1, Function0 function0) {
        if (Float.isNaN(f2)) {
            k530.l("The offset provided to computeTarget must not be NaN.");
            return null;
        }
        boolean z = Math.abs(f3) > 0.0f;
        boolean z2 = z && f3 > 0.0f;
        if (!z) {
            Object objA = hm8Var.a(f2);
            objA.getClass();
            return objA;
        }
        if (Math.abs(f3) >= Math.abs(((Number) function0.invoke()).floatValue())) {
            Object objB = hm8Var.b(f2, z2);
            objB.getClass();
            return objB;
        }
        Object objB2 = hm8Var.b(f2, false);
        objB2.getClass();
        float fE = hm8Var.e(objB2);
        Object objB3 = hm8Var.b(f2, true);
        objB3.getClass();
        float fE2 = hm8Var.e(objB3);
        float fAbs = Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fE - fE2)))).floatValue());
        if (!z2) {
            fE = fE2;
        }
        boolean z3 = Math.abs(fE - f2) >= fAbs;
        if (z3) {
            if (z2) {
                return objB3;
            }
            return objB2;
        }
        if (z3) {
            k530.a();
            return null;
        }
        if (z2) {
            return objB2;
        }
        return objB3;
    }

    public static FloatBuffer H(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method I(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            method = methodArr[i2];
            if (str.equals(method.getName()) || c.t(method.getName(), str.concat("-"), z)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z2 = z;
                    ?? r12 = z2;
                    for (?? r11 = z2; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i3 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        arrayList.add(Boolean.valueOf(vbh.H(cls).equals(vbh.H(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i3;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (((Boolean) it.next()).booleanValue());
                    }
                    if (method != null) {
                        return method;
                    }
                    throw new NoSuchMethodException(str.concat(" not found"));
                }
                continue;
            }
            i2++;
            z = false;
        }
        method = null;
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static Method J(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i2++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int iCeil = length2 == 0 ? 1 : (int) Math.ceil(((double) length2) / 10.0d);
                Class cls3 = Integer.TYPE;
                IntRange intRangeL = ixr.l(0, iCeil);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, intRangeL));
                Iterator it = intRangeL.iterator();
                while (((oug) it).d) {
                    ((hug) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                lb1 lb1Var = new lb1(3);
                ArrayList arrayList3 = lb1Var.b;
                lb1Var.g(clsArr);
                lb1Var.c(rk5.class);
                lb1Var.g(clsArr2);
                return I(declaredMethods, str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!Intrinsics.f(method.getName(), str)) {
                    if (!c.t(method.getName(), str + CoreConstants.DASH_CHAR, false)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    public static int K(byte b2, byte b3, byte b4, byte b5) {
        return (b2 << 24) | ((b3 & 255) << 16) | ((b4 & 255) << 8) | (b5 & 255);
    }

    public static final int L(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    public static final Long M(PackageInfo packageInfo) {
        packageInfo.getClass();
        return Long.valueOf(packageInfo.getLongVersionCode());
    }

    public static void N(String str, String str2, wce wceVar, Object... objArr) throws Exception {
        try {
            Class<?> cls = Class.forName(str);
            Method methodJ = J(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodJ != null) {
                methodJ.setAccessible(true);
                if (Modifier.isStatic(methodJ.getModifiers())) {
                    O(methodJ, null, wceVar, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    O(methodJ, cls.getConstructor(null).newInstance(null), wceVar, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + CoreConstants.DOT + str2 + " not found");
        } catch (Exception e2) {
            Log.w("PreviewLogger", "Failed to invoke Composable Method '" + str + CoreConstants.DOT + str2 + CoreConstants.SINGLE_QUOTE_CHAR, null);
            throw e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    public static void O(Method method, Object obj, wce wceVar, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        Object objValueOf;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i2 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (Intrinsics.f(parameterTypes[length], rk5.class)) {
                    i2 = length;
                    break;
                } else if (i3 < 0) {
                    break;
                } else {
                    length = i3;
                }
            }
        }
        int i4 = i2 + 1;
        int iCeil = (i2 != 0 ? (int) Math.ceil(((double) ((obj != null ? 1 : 0) + i2)) / 10.0d) : 1) + i4;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iCeil ? (int) Math.ceil(((double) i2) / 31.0d) : 0) + iCeil != length2) {
            k530.f("params don't add up to total params");
            return;
        }
        Object[] objArr2 = new Object[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            if (i5 < 0 || i5 >= i2) {
                if (i5 == i2) {
                    objValueOf = wceVar;
                } else if (i4 <= i5 && i5 < iCeil) {
                    objValueOf = 0;
                } else {
                    if (iCeil > i5 || i5 >= length2) {
                        k530.f("Unexpected index");
                        return;
                    }
                    objValueOf = 2097151;
                }
            } else if (i5 < 0 || i5 >= objArr.length) {
                switch (method.getParameterTypes()[i5].getName()) {
                    case "double":
                        objValueOf = Double.valueOf(0.0d);
                        break;
                    case "int":
                        objValueOf = 0;
                        break;
                    case "byte":
                        objValueOf = (byte) 0;
                        break;
                    case "char":
                        objValueOf = (char) 0;
                        break;
                    case "long":
                        objValueOf = 0L;
                        break;
                    case "boolean":
                        objValueOf = Boolean.FALSE;
                        break;
                    case "float":
                        objValueOf = Float.valueOf(0.0f);
                        break;
                    case "short":
                        objValueOf = (short) 0;
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = objArr[i5];
            }
            objArr2[i5] = objValueOf;
        }
        method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }

    public static boolean P(String str) throws GlUtil$GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        D("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        D("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        throw new GlUtil$GlException("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(iEglGetError), sfg.z(Integer.valueOf(iEglGetError)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Q(yk6 yk6Var, Function0 function0, Function2 function2) {
        g11 g11Var;
        if (yk6Var instanceof g11) {
            g11Var = (g11) yk6Var;
            int i2 = g11Var.i;
            if ((i2 & Level.ALL_INT) != 0) {
                g11Var.i = i2 - Level.ALL_INT;
            } else {
                g11Var = new g11(yk6Var);
            }
        } else {
            g11Var = new g11(yk6Var);
        }
        Object obj = g11Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = g11Var.i;
        Continuation continuation = null;
        byte b2 = 1;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                l11 l11Var = new l11(function0, function2, continuation, b2);
                g11Var.i = 1;
                if (al6.a0(l11Var, g11Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.a;
    }

    public static int R(long j2) {
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j2 < -2147483648L ? Level.ALL_INT : (int) j2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public static final void S(Bundle bundle, Fragment fragment, String str) {
        y parentFragmentManager = fragment.getParentFragmentManager();
        twd twdVar = (twd) parentFragmentManager.n.get(str);
        if (twdVar != null) {
            if (twdVar.b.b().isAtLeast(k7i.STARTED)) {
                twdVar.d(bundle, str);
            } else {
                parentFragmentManager.m.put(str, bundle);
            }
        } else {
            parentFragmentManager.m.put(str, bundle);
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    public static final Object T(e21 e21Var, Object obj, yk6 yk6Var) {
        Object objA = e21Var.a(obj, fil.Default, new m11(4, null, (byte) 0), yk6Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public static Object U(dbg dbgVar, gwn gwnVar) {
        Executor executorB;
        CoroutineContext.Element element = gwnVar.getContext().get(e.m1);
        io6 io6Var = element instanceof io6 ? (io6) element : null;
        if (io6Var != null) {
            l0b l0bVar = io6Var instanceof l0b ? (l0b) io6Var : null;
            if (l0bVar == null || (executorB = l0bVar.getExecutor()) == null) {
                executorB = new ni9(io6Var);
            }
        } else {
            executorB = pg9.b();
            executorB.getClass();
        }
        d74 d74Var = new d74(1, ozg.b(gwnVar));
        d74Var.q();
        els elsVar = new els();
        elsVar.b = new au8(new fbg(elsVar, d74Var));
        d74Var.i(new gbg(elsVar, (byte) 0));
        Object obj = elsVar.b;
        if (obj == null) {
            Intrinsics.l("delegatingCallback");
            throw null;
        }
        dbgVar.G(executorB, (au8) obj);
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final ArrayList V(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qlo qloVar = (qlo) it.next();
            ml0 ml0Var = null;
            switch (thb.a[qloVar.ordinal()]) {
                case 1:
                    ml0Var = ml0.Heatmap;
                    break;
                case 2:
                    ml0Var = ml0.Waypoints;
                    break;
                case 3:
                    ml0Var = ml0.YourWaypoints;
                    break;
                case 4:
                    ml0Var = ml0.CommunityWaypoints;
                    break;
                case 5:
                case 6:
                case 7:
                    ml0Var = ml0.Unknown;
                    break;
                case 8:
                    ml0Var = ml0.Photos;
                    break;
                case 9:
                    ml0Var = ml0.NearbyTrails;
                    break;
                case 10:
                    ml0Var = ml0.SlopeAngle;
                    break;
                case 11:
                    ml0Var = ml0.LidarHillshade;
                    break;
                case 12:
                    ml0Var = ml0.FallFoliage;
                    break;
                case 13:
                    ml0Var = ml0.GroundReports;
                    break;
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    d6e.C("Unknown overlay type: ", qloVar.name(), "ExploreMapOverlayDescriptorAnalyticsConversions");
                    break;
                default:
                    k530.a();
                    return null;
            }
            if (ml0Var != null) {
                arrayList.add(ml0Var);
            }
        }
        return arrayList;
    }

    public static int[] W(Collection collection) {
        if (collection instanceof rzg) {
            rzg rzgVar = (rzg) collection;
            return Arrays.copyOfRange(rzgVar.b, rzgVar.c, rzgVar.d);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = array[i2];
            obj.getClass();
            iArr[i2] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final do6 X(String str) {
        Object next;
        Iterator<E> it = do6.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((do6) next).getApiValue(), str)) {
                return (do6) next;
            }
        }
        next = null;
        return (do6) next;
    }

    public static final Serializable Y(String str, List list) {
        list.getClass();
        try {
            ect ectVar = gct.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objB0 = b0((jgf) it.next(), str);
                if (objB0 instanceof fct) {
                    objB0 = null;
                }
                nef nefVar = (nef) objB0;
                if (nefVar != null) {
                    arrayList.add(nefVar);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final Serializable Z(List list) {
        ?? arrayList;
        try {
            ect ectVar = gct.c;
            if (list != null) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objA0 = a0((igf) it.next());
                    if (objA0 instanceof fct) {
                        objA0 = null;
                    }
                    mef mefVar = (mef) objA0;
                    if (mefVar != null) {
                        arrayList.add(mefVar);
                    }
                }
            } else {
                arrayList = y9a.b;
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No guides present for park");
            }
            return (Serializable) arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final void a(tfg tfgVar, al alVar, jl jlVar, j4y j4yVar, Map map, ycd ycdVar, cl clVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        byte b2;
        ncr ncrVar;
        float f2;
        dfh dfhVar;
        wce wceVar2;
        boolean z;
        boolean z2;
        i1r i1rVar;
        pk5 pk5Var;
        jl jlVar2 = jlVar;
        tfgVar.getClass();
        j4yVar.getClass();
        map.getClass();
        ycdVar.getClass();
        clVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1678874639);
        int i3 = i2 | (wceVar3.h(tfgVar) ? 4 : 2) | (wceVar3.f(alVar == null ? -1 : alVar.ordinal()) ? 32 : 16) | (wceVar3.h(jlVar2) ? 256 : 128) | (wceVar3.h(j4yVar) ? 2048 : 1024) | (wceVar3.h(map) ? 16384 : 8192) | (wceVar3.h(ycdVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.h(clVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 12582912;
        byte b3 = 0;
        byte b4 = 1;
        if (wceVar3.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            pur purVar = j4yVar.a;
            boolean zH = wceVar3.h(purVar);
            Object objO0 = wceVar3.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH || objO0 == pk5Var2) {
                objO0 = new xy4(purVar, b4);
                wceVar3.R0(objO0);
            }
            nvm nvmVar = (nvm) objO0;
            Iterator it = tfgVar.b.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    b2 = b4;
                    i4 = -1;
                    break;
                } else {
                    b2 = b4;
                    if (((d3i) it.next()).b() == alVar) {
                        break;
                    }
                    i4++;
                    b4 = b2;
                }
            }
            byte b5 = (i3 & 7168) == 2048 ? b2 : (byte) 0;
            Object objO1 = wceVar3.o0();
            Continuation continuation = null;
            if (b5 != 0 || objO1 == pk5Var2) {
                objO1 = new hm(j4yVar, continuation, b3);
                wceVar3.R0(objO1);
            }
            int i5 = i3 >> 3;
            isg.k(wceVar3, alVar, (Function2) objO1);
            mcj.p(purVar, j4yVar.a(), ((Boolean) ((nqw) j4yVar.c).getValue()).booleanValue(), wceVar3, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            o7l o7lVarX = p45.X(phw.d(l7lVar, 1.0f), nvmVar, null);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarX);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            int i6 = i4 < 0 ? 0 : i4;
            boolean z3 = !j4yVar.a();
            boolean z4 = jlVar2.a;
            ncr ncrVar2 = jlVar2.b;
            int i7 = i3 & 3670016;
            byte b6 = i7 != 1048576 ? (byte) 0 : b2;
            Object objO2 = wceVar3.o0();
            if (b6 != 0 || objO2 == pk5Var2) {
                objO2 = new w1(clVar, (byte) 7);
                wceVar3.R0(objO2);
            }
            Function1 function1 = (Function1) objO2;
            byte b7 = i7 != 1048576 ? (byte) 0 : b2;
            Object objO3 = wceVar3.o0();
            if (b7 != 0 || objO3 == pk5Var2) {
                ncrVar = ncrVar2;
                f2 = 1.0f;
                dfhVar = null;
                ha haVar = new ha(0, clVar, cl.class, "onNotificationsClick", "onNotificationsClick()V", 0, (byte) 1);
                wceVar3.R0(haVar);
                objO3 = haVar;
            } else {
                ncrVar = ncrVar2;
                f2 = 1.0f;
                dfhVar = null;
            }
            Function0 function0 = (Function0) ((dfh) objO3);
            boolean z5 = i7 == 1048576;
            Object objO4 = wceVar3.o0();
            if (z5 || objO4 == pk5Var2) {
                ha haVar2 = new ha(0, clVar, cl.class, "onProfileClick", "onProfileClick()V", 0, (byte) 2);
                wceVar3.R0(haVar2);
                objO4 = haVar2;
            }
            int i8 = i3 & 14;
            ol.a(tfgVar, i6, z3, z4, ncrVar, purVar, function1, function0, (Function0) ((dfh) objO4), phw.e(r20, f2), wceVar3, i8 | 805306368);
            if (i4 >= 0) {
                wceVar3.F0(-1872090960);
                gn1.a(tfgVar, i4, j4yVar, map, ycdVar, phw.d(l7lVar, f2), wceVar3, i8 | 196608 | (r23 & 896) | (r23 & 7168) | (57344 & i5));
                wceVar2 = wceVar3;
                z = false;
                wceVar2.w(false);
            } else {
                wceVar2 = wceVar3;
                z = false;
                wceVar2.F0(-1871717131);
                wceVar2.w(false);
            }
            wceVar2.w(true);
            jlVar2 = jlVar;
            boolean z6 = jlVar2.c;
            boolean z7 = jlVar2.d;
            boolean z8 = jlVar2.e;
            i1r i1rVar2 = jlVar2.g;
            boolean z9 = i7 != 1048576 ? z : true;
            Object objO5 = wceVar2.o0();
            if (z9 || objO5 == pk5Var2) {
                z2 = z8;
                i1rVar = i1rVar2;
                pk5Var = pk5Var2;
                ha haVar3 = new ha(0, clVar, cl.class, "onMapClick", "onMapClick()V", 0, (byte) 3);
                wceVar2.R0(haVar3);
                objO5 = haVar3;
            } else {
                z2 = z8;
                i1rVar = i1rVar2;
                pk5Var = pk5Var2;
            }
            Function0 function2 = (Function0) ((dfh) objO5);
            boolean z10 = i7 == r2;
            Object objO6 = wceVar2.o0();
            if (z10 || objO6 == pk5Var) {
                objO6 = new ha(0, clVar, cl.class, "onOfflineToastDismiss", "onOfflineToastDismiss()V", 0, (byte) 4);
                wceVar2.R0(objO6);
            }
            Function0 function3 = (Function0) ((dfh) objO6);
            boolean z11 = i7 == r2;
            Object objO7 = wceVar2.o0();
            if (z11 || objO7 == pk5Var) {
                objO7 = new ha(0, clVar, cl.class, "onRetryConnectionClick", "onRetryConnectionClick()V", 0, (byte) 5);
                wceVar2.R0(objO7);
            }
            dfh dfhVar2 = (dfh) objO7;
            if (!jlVar2.f) {
                dfhVar2 = dfhVar;
            }
            Function0 function4 = (Function0) dfhVar2;
            boolean z12 = i7 == 1048576;
            Object objO8 = wceVar2.o0();
            if (z12 || objO8 == pk5Var) {
                objO8 = new z0(1, clVar, cl.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 4);
                wceVar2.R0(objO8);
            }
            ta20.a(z6, z7, z2, i1rVar, function2, function3, function4, (Function1) ((dfh) objO8), wceVar2, 6);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = r20;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(tfgVar, alVar, jlVar2, j4yVar, map, ycdVar, clVar, o7lVar2, i2, (byte) 2);
        }
    }

    public static final Object a0(igf igfVar) {
        igfVar.getClass();
        try {
            ect ectVar = gct.c;
            Long l2 = igfVar.a;
            if (l2 == null) {
                throw new IllegalStateException("Guide ID required");
            }
            long jLongValue = l2.longValue();
            String str = igfVar.c;
            if (str == null) {
                throw new IllegalStateException("Guide formatted name required");
            }
            String str2 = igfVar.d;
            if (str2 == null) {
                throw new IllegalStateException("Base Guide image URL required");
            }
            String str3 = igfVar.f;
            if (str3 == null) {
                throw new IllegalStateException("Guide fallback background color hex required");
            }
            Integer num = igfVar.e;
            if (num != null) {
                return new mef(num.intValue(), jLongValue, str, str2, str3);
            }
            throw new IllegalStateException("Trail count required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final void b(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(901095554);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.s;
            l29 l29Var = l29.d;
            py8 py8Var = py8.d;
            a8g a8gVar = a8g.MEDIUM;
            y7g y7gVar = y7g.b;
            String strD0 = uq50.d0(wceVar, R.string.navigator_map_search_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.navigator_map_search_button_content_description);
            int i5 = ((i4 >> 3) & 14) | ((i4 << 3) & SyslogConstants.LOG_ALERT);
            c9g c9gVar = c9g.b;
            o7lVar2 = l7l.b;
            vlfVar.o(true, ex8Var, strD0, strD1, l29Var, py8Var, a8gVar, c9gVar, y7gVar, o7lVar2, function0, wceVar, 920125446, i5);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i2, (byte) 1);
        }
    }

    public static final Object b0(jgf jgfVar, String str) {
        List list;
        jgfVar.getClass();
        try {
            ect ectVar = gct.c;
            long j2 = jgfVar.a;
            String str2 = jgfVar.c;
            if (str2 == null) {
                str2 = jgfVar.b;
            }
            String str3 = str2;
            String str4 = jgfVar.d;
            String str5 = jgfVar.f;
            if (str5 == null) {
                str5 = "National Park";
            }
            String str6 = str5;
            String str7 = new oeg(str, "areas/" + j2 + "/profile_photo", wdg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
            str7.getClass();
            double d2 = jgfVar.e;
            List list2 = jgfVar.g;
            if (list2 != null) {
                Serializable serializableZ = Z(list2);
                hzg.W(serializableZ);
                list = (List) serializableZ;
            } else {
                list = y9a.b;
            }
            return new nef(j2, str3, str4, str6, str7, d2, list);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final void c(vy1 vy1Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Object obj;
        vlf vlfVar = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1885042155);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? wceVar.h(vy1Var) : wceVar.j(vy1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            tfg tfgVar = vy1Var.a;
            List list = tfgVar.b;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = phw.i(phw.x(l7lVar, 3), 56.0f, 0.0f, 2);
            owt owtVarA = pwt.a(50);
            o7lVarI.getClass();
            o7l o7lVarX = isg.X(o7lVarI, 8.0f, owtVarA, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(yg8.n(o7lVarX, py8.d.d(wceVar), pwt.a(50)), false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.g, false);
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
            float f2 = y29.C;
            o7l o7lVarI0 = ut3.I0(l7lVar, f2, f2, y29.E, f2);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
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
            t(tfgVar, wceVar, 0);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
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
            if (list.size() == 1) {
                wceVar.F0(-1913622331);
                num numVar = (num) CollectionsKt.U(tfgVar);
                vlfVar.y(numVar.b, null, null, null, riy.Size100, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                cpy cpyVar = numVar.d;
                if (cpyVar == null) {
                    wceVar.F0(-1913363420);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1913363419);
                    vlfVar.I(cpyVar, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    Unit unit = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(-1913044057);
                vlfVar.y(dpy.e(R.string.poi_multiple_nearby_description, dpy.f(String.valueOf(list.size()))), null, null, null, riy.Size100, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                wceVar.w(false);
                Unit unit2 = Unit.a;
            }
            jwo.r(wceVar, true, true, true);
            obj = l7lVar;
        } else {
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) vy1Var, (Object) function0, obj, i2, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public static Integer c0(String str) {
        byte b2;
        Long lValueOf;
        byte b3;
        str.getClass();
        if (!str.isEmpty()) {
            int i2 = str.charAt(0) == '-' ? 1 : 0;
            if (i2 != str.length()) {
                int i3 = i2 + 1;
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    b2 = vjj.a[cCharAt];
                } else {
                    byte[] bArr = vjj.a;
                    b2 = -1;
                }
                if (b2 >= 0 && b2 < 10) {
                    long j2 = -b2;
                    while (true) {
                        if (i3 >= str.length()) {
                            if (i2 == 0) {
                                if (j2 != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j2);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j2);
                            break;
                        }
                        int i4 = i3 + 1;
                        char cCharAt2 = str.charAt(i3);
                        if (cCharAt2 < 128) {
                            b3 = vjj.a[cCharAt2];
                        } else {
                            byte[] bArr2 = vjj.a;
                            b3 = -1;
                        }
                        if (b3 >= 0 && b3 < 10 && j2 >= -922337203685477580L) {
                            long j3 = j2 * 10;
                            long j4 = b3;
                            if (j3 >= Long.MIN_VALUE + j4) {
                                j2 = j3 - j4;
                                i3 = i4;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static final void d(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1334817980);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            vlf vlfVar = vlf.j;
            o7l o7lVarP = a930.P(o7lVar, 180.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new y92((byte) 8);
                wceVar.R0(objO0);
            }
            vlfVar.r(bx8.k, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), yhv.c(o7lVarP, false, (Function1) objO0), z, null, null, null, function0, wceVar, ((i3 << 12) & 57344) | 6 | ((i3 << 21) & 234881024), 224);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(z, function0, o7lVar, i2, (byte) 0);
        }
    }

    public static final void e(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1783140040);
        int i3 = i2 | 6;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, 40.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(uq50.m(o7lVarN, 1.5f, py8.d.d(wceVar), pwt.a), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            gh5Var.invoke(fk3.a, wceVar, 54);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(o7lVar, gh5Var, i2, b2);
        }
    }

    public static final void f(tmq tmqVar, String str, o7l o7lVar, rk5 rk5Var, int i2) {
        String str2 = tmqVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(582268509);
        int i3 = i2 | (wceVar.h(tmqVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = wceVar.h(str2);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                pcg pcgVar = new pcg(context);
                pcgVar.c = str2;
                pcgVar.e = new egc();
                objO0 = pcgVar.a();
                wceVar.R0(objO0);
            }
            yh6 yh6Var = ofj.g;
            o7l o7lVarI = hzg.i(phw.n(o7lVar, 40.0f), pwt.a);
            mx8 mx8Var = zfx.a;
            thj.s((rcg) objO0, str, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), null, null, szr.K(1078029568, wceVar, new zf(tmqVar, b2)), null, null, null, yh6Var, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 1572864, 48, 128952);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) tmqVar, (Object) str, (Object) o7lVar, i2, (byte) 11);
        }
    }

    public static final void g(w5x w5xVar, lf7 lf7Var, boolean z, Function2 function2, Function2 function3, rk5 rk5Var, int i2) {
        int i3;
        boolean z2;
        w5xVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-512765548);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(w5xVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(lf7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= wceVar.i(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.R(l7lVar, null, 3), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wceVar.A0(1459514177, "sticky_toast_top_content_key");
            function2.invoke(wceVar, Integer.valueOf((i3 >> 9) & 14));
            wceVar.w(false);
            j740.b(y05.a, z2, phw.e(l7lVar, 1.0f), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-870101626, wceVar, new vr(lf7Var, w5xVar, (byte) 14)), wceVar, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 1600902, 16);
            wceVar.A0(1459578503, "sticky_toast_bottom_content_key");
            function3.invoke(wceVar, Integer.valueOf((i3 >> 12) & 14));
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) w5xVar, (Object) lf7Var, z, (Object) function2, (Object) function3, i2, (byte) 1);
        }
    }

    public static final void h(final boolean z, final gl7 gl7Var, final owy owyVar, final i1r i1rVar, final o7l o7lVar, int i2, Function0 function0, final Function1 function1, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        int i6;
        Function0 function2;
        int i7;
        final int i8;
        final Function0 function3;
        Function0 function4;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1597481647);
        int i9 = (wceVar.i(z) ? 4 : 2) | i3 | (wceVar.h(gl7Var) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i9 |= (i3 & 512) == 0 ? wceVar.h(owyVar) : wceVar.j(owyVar) ? 256 : 128;
        }
        int i10 = i9 | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        int i11 = i4 & 32;
        if (i11 != 0) {
            i6 = i10 | 196608;
            i5 = i2;
        } else {
            i5 = i2;
            i6 = i10 | (wceVar.f(i5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i12 = i4 & 64;
        if (i12 != 0) {
            i7 = i6 | 1572864;
            function2 = function0;
        } else {
            function2 = function0;
            i7 = i6 | (wceVar.j(function2) ? 1048576 : 524288);
        }
        int i13 = i7 | (wceVar.j(function1) ? 8388608 : 4194304);
        if (wceVar.t0(i13 & 1, (4793491 & i13) != 4793490)) {
            if (i11 != 0) {
                i5 = 1;
            }
            pk5 pk5Var = qk5.a;
            if (i12 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new b97((byte) 18);
                    wceVar.R0(objO0);
                }
                function4 = (Function0) objO0;
            } else {
                function4 = function2;
            }
            if (gl7Var instanceof zk7) {
                wceVar.F0(1957291140);
                o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, owyVar.a, 7);
                z2 = (3670016 & i13) == 1048576;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new aj(function4, HttpConstants.CR);
                    wceVar.R0(objO1);
                }
                tsi.h(z, (Function0) objO1, o7lVarJ0, false, i1rVar, null, null, function1, wceVar, (i13 & 14) | ((i13 << 3) & 57344) | (i13 & 29360128), SyslogConstants.LOG_AUDIT);
                wceVar.w(false);
            } else {
                wceVar.F0(1957644044);
                j210 j210VarO0 = uq50.o0(400, 0, null, 6);
                int i14 = 458752 & i13;
                boolean z3 = i14 == 131072;
                Object objO2 = wceVar.o0();
                if (z3 || objO2 == pk5Var) {
                    objO2 = new ng2(i5, (byte) 8);
                    wceVar.R0(objO2);
                }
                ipa ipaVarO = bpa.o(j210VarO0, (Function1) objO2);
                j210 j210VarO1 = uq50.o0(400, 0, null, 6);
                z2 = i14 == 131072;
                Object objO3 = wceVar.o0();
                byte b2 = 9;
                if (z2 || objO3 == pk5Var) {
                    objO3 = new ng2(i5, b2);
                    wceVar.R0(objO3);
                }
                j740.g(z, o7lVar, ipaVarO, bpa.s(j210VarO1, (Function1) objO3), null, szr.K(-1799221555, wceVar, new pk(gl7Var, owyVar, function4, (byte) 14)), wceVar, (i13 & 14) | 196608 | ((i13 >> 9) & SyslogConstants.LOG_ALERT), 16);
                wceVar.w(false);
            }
            int i15 = i5;
            function3 = function4;
            i8 = i15;
        } else {
            wceVar.w0();
            i8 = i5;
            function3 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: pk7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j62.h(z, gl7Var, owyVar, i1rVar, o7lVar, i8, function3, function1, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    public static final void i(o7l o7lVar, long j2, float f2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        final float f3;
        float fB;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1249392198);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i4 | (((i3 & 2) == 0 && wceVar.g(j2)) ? 32 : 16);
        int i7 = i3 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else if ((i2 & 384) == 0) {
            i6 |= wceVar.e(f2) ? 256 : 128;
        }
        int i8 = i6 | 3072;
        if (wceVar.t0(i8 & 1, (i8 & 1171) != 1170)) {
            wceVar.y0();
            int i9 = i2 & 1;
            l7l l7lVar = l7l.b;
            if (i9 == 0 || wceVar.R()) {
                if (i5 != 0) {
                    o7lVar = l7lVar;
                }
                if ((i3 & 2) != 0) {
                    j2 = vz4.c(((t05) wceVar.n(u05.a)).c(), 0.12f);
                }
                if (i7 != 0) {
                    f3 = 1.0f;
                }
                wceVar.x();
                if (fp9.b(f3, 0.0f)) {
                    wceVar.F0(-455979798);
                    fB = 1.0f / ((j39) wceVar.n(lm5.h)).b();
                    wceVar.w(false);
                } else {
                    wceVar.F0(-455913241);
                    wceVar.w(false);
                    fB = f3;
                }
                rj3.a(yg8.n(phw.g(phw.e(o7lVar.d(l7lVar), 1.0f), fB), j2, bb20.k), wceVar, 0);
            } else {
                wceVar.w0();
            }
            f3 = f2;
            wceVar.x();
            if (fp9.b(f3, 0.0f)) {
                wceVar.F0(-455979798);
                fB = 1.0f / ((j39) wceVar.n(lm5.h)).b();
                wceVar.w(false);
            } else {
                wceVar.F0(-455913241);
                wceVar.w(false);
                fB = f3;
            }
            rj3.a(yg8.n(phw.g(phw.e(o7lVar.d(l7lVar), 1.0f), fB), j2, bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
            f3 = f2;
        }
        final o7l o7lVar2 = o7lVar;
        final long j3 = j2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jk9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j62.i(o7lVar2, j3, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final hm8 j(Function1 function1) {
        ir9 ir9Var = new ir9();
        function1.invoke(ir9Var);
        float[] fArr = ir9Var.b;
        ArrayList arrayList = ir9Var.a;
        int size = arrayList.size();
        q52.a(size, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
        fArrCopyOfRange.getClass();
        return new hm8(arrayList, fArrCopyOfRange);
    }

    public static final void k(dk2 dk2Var, Function2 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        dk2Var.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1932440433);
        int i3 = (wceVar.h(dk2Var) ? 4 : 2) | i2 | (wceVar.j(function2) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar.R0(objO0);
            }
            vmd vmdVar = (vmd) objO0;
            Unit unit = Unit.a;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new j32(vmdVar, null, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            q(dk2Var, vmdVar, function2, wceVar, ((i3 << 3) & 896) | (i3 & 14) | 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(dk2Var, function2, o7lVar, i2, (byte) 15);
        }
    }

    public static final void l(int i2, rk5 rk5Var, Function0 function0, boolean z, boolean z2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(4941634);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            jy9.r.E(new bpy(R.string.auth_finish_cta), null, function0, phw.e(l7l.b, 1.0f), null, z2, z, null, null, 0, 0, wceVar, (i3 & 896) | 3120 | ((i3 << 12) & 458752) | ((i3 << 18) & 3670016), 3984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v3a(z, z2, function0, i2);
        }
    }

    public static final void m(String str, boolean z, vmd vmdVar, Function1 function1, rk5 rk5Var, int i2) {
        String str2;
        int i3;
        Function1 function2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-514004203);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (wceVar2.h(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(vmdVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function2 = function1;
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            vlf vlfVar = vlf.v;
            zfx.b.getClass();
            wceVar = wceVar2;
            vlfVar.M(e78.T(p45.H(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.y, 7), vmdVar), "input_first_name"), str2, new bpy(R.string.input_first_name), null, null, null, z, null, new fih(6), null, null, function2, a.c(gw2.PersonFirstName), null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 100663296 | ((i3 << 15) & 3670016), ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 384, 9912);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) str, z, (Object) vmdVar, (b4e) function1, i2, (byte) 5);
        }
    }

    public static final void n(String str, boolean z, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-637084185);
        int i3 = i2 | (wceVar2.h(str) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            vlf vlfVar = vlf.v;
            zfx.b.getClass();
            o7l o7lVarT = e78.T(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.y, 7), "input_last_name");
            boolean z2 = false;
            bpy bpyVar = new bpy(R.string.input_last_name);
            fih fihVar = new fih(7);
            if ((i3 & 7168) == 2048) {
                z2 = true;
            }
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new qk(function0, (byte) 15);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            vlfVar.M(o7lVarT, str, bpyVar, null, null, null, z, null, fihVar, new dih((Function1) objO0, null, null, null, 62), null, function1, a.c(gw2.PersonLastName), null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 100663296 | ((i3 << 15) & 3670016), ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 384, 9400);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(str, z, function1, function0, i2);
        }
    }

    public static go8 o() {
        go8 go8Var = new go8();
        go8Var.a = -1;
        go8Var.c = -1;
        return go8Var;
    }

    public static final void p(owy owyVar, gl7 gl7Var, int i2, Function0 function0, rk5 rk5Var, int i3) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1314037388);
        int i4 = i3 | (wceVar2.j(owyVar) ? 4 : 2) | (wceVar2.h(gl7Var) ? 32 : 16) | (wceVar2.f(i2) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        byte b2 = 1;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            e3o e3oVar = e3o.u;
            iwy iwyVar = iwy.a;
            boolean z = false;
            c39 c39Var = c39.SHORT;
            boolean z2 = gl7Var.e;
            boolean z3 = (i4 & SyslogConstants.LOG_ALERT) == 32;
            if ((i4 & 7168) == 2048) {
                z = true;
            }
            boolean z4 = z3 | z;
            Object objO0 = wceVar2.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new qk7(gl7Var, function0, b2);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            e3oVar.e(iwyVar, (Function0) objO0, null, c39Var, null, null, owyVar, null, z2, null, szr.K(566018559, wceVar2, new ni5(i2, gl7Var, b2)), wceVar, 2124806 | ((i4 << 18) & 3670016), 676);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe(owyVar, gl7Var, i2, function0, i3);
        }
    }

    public static final void q(dk2 dk2Var, vmd vmdVar, Function2 function2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1050286451);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(dk2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(vmdVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function2) ? 256 : 128;
        }
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            String str = dk2Var.g;
            boolean z = dk2Var.b;
            Object[] objArr = {str};
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new r3a(dk2Var, b3);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 0);
            Object[] objArr2 = {dk2Var.h};
            boolean z3 = i4 == 4;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new r3a(dk2Var, b2);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) al6.M0(objArr2, (Function0) objO1, wceVar, 0);
            boolean z4 = (StringsKt.T((String) uhlVar.getValue()) || StringsKt.T((String) uhlVar2.getValue())) ? false : true;
            boolean z5 = !z && z4;
            boolean zH = wceVar.h(uhlVar) | ((i3 & 896) == 256) | wceVar.h(uhlVar2);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new mu(function2, uhlVar, uhlVar2, b2);
                wceVar.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            String str2 = (String) uhlVar.getValue();
            boolean z6 = !z;
            boolean zH2 = wceVar.h(uhlVar);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new vf(uhlVar, (byte) 24);
                wceVar.R0(objO3);
            }
            boolean z7 = z5;
            m(str2, z6, vmdVar, (Function1) objO3, wceVar, (i3 << 3) & 896);
            String str3 = (String) uhlVar2.getValue();
            boolean zH3 = wceVar.h(uhlVar2);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                objO4 = new vf(uhlVar2, (byte) 25);
                wceVar.R0(objO4);
            }
            Function1 function1 = (Function1) objO4;
            boolean zI = wceVar.i(z4) | wceVar.h(function0);
            Object objO5 = wceVar.o0();
            if (zI || objO5 == pk5Var) {
                objO5 = new qu5(z4, function0, (byte) 2);
                wceVar.R0(objO5);
            }
            n(str3, z6, function1, (Function0) objO5, wceVar, 0);
            l(0, wceVar, function0, z, z7);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) dk2Var, (Object) vmdVar, (Object) function2, i2, (byte) 1);
        }
    }

    public static final void r(dl7 dl7Var, owy owyVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(297284175);
        int i3 = (wceVar.h(dl7Var) ? 4 : 2) | i2 | (wceVar.j(owyVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(1565533701, wceVar, new ok7(dl7Var, function0, owyVar)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ok7(dl7Var, owyVar, function0, i2);
        }
    }

    public static final void s(wyw wywVar, rk5 rk5Var, int i2) {
        String str;
        boolean z;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-293056730);
        int i3 = i2 | (wceVar.h(wywVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            if (wywVar instanceof uyw) {
                wceVar.F0(1084667750);
                wceVar.w(false);
                z = true;
            } else {
                if (wywVar instanceof vyw) {
                    wceVar.F0(-734976550);
                    vyw vywVar = (vyw) wywVar;
                    apy apyVarF = dpy.f(vywVar.a);
                    o29 o29Var = o29.d;
                    uiy uiyVar = uiy.Size100;
                    vlfVar.I(apyVarF, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    vlfVar.I(dpy.f(vywVar.b), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar.w(false);
                } else {
                    if (!(wywVar instanceof tyw)) {
                        throw yjx.p(wceVar, 1084667269, false);
                    }
                    wceVar.F0(-734414272);
                    tyw tywVar = (tyw) wywVar;
                    String str2 = tywVar.c;
                    vlfVar.I(dpy.f(tywVar.a), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    p45.c((!szr.D(wceVar) || (str = tywVar.d) == null) ? str2 : str, tywVar.b, phw.g(l7lVar, 16.0f), null, ofj.h, wceVar, 1573248, 4024);
                    wceVar.w(false);
                }
                z = true;
            }
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(wywVar, i2, (byte) 17);
        }
    }

    public static final void t(tfg tfgVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-731185716);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            List listF0 = CollectionsKt.F0(3, tfgVar);
            int size = tfgVar.b.size() - listF0.size();
            idu iduVarA = hdu.a(new j42(-20.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1667588724);
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                e(48, szr.K(-1737874300, wceVar, new uu1((num) it.next(), b2)), wceVar, null);
            }
            wceVar.w(false);
            if (size > 0) {
                wceVar.F0(-155151726);
                e(48, szr.K(-1186192176, wceVar, new vu1(size, b2)), wceVar, null);
                wceVar.w(false);
            } else {
                wceVar.F0(-154375238);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i2, b2);
        }
    }

    public static final void u(gl7 gl7Var, owy owyVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-458705519);
        int i3 = i2 | (wceVar2.h(gl7Var) ? 4 : 2) | (wceVar2.j(owyVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128);
        byte b2 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            boolean z = true;
            x8g x8gVar = gl7Var.b;
            cpy cpyVar = gl7Var.d;
            c39 c39Var = c39.SHORT;
            boolean z2 = gl7Var.e;
            boolean z3 = (i3 & 14) == 4;
            if ((i3 & 896) != 256) {
                z = false;
            }
            boolean z4 = z3 | z;
            Object objO0 = wceVar2.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new qk7(gl7Var, function0, b2);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            e3oVar.g(cpyVar, (Function0) objO0, null, c39Var, x8gVar, null, null, null, owyVar, null, null, z2, wceVar, 134220800 | ((i3 << 21) & 234881024), 0, 1700);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(gl7Var, owyVar, function0, i2, (byte) 5);
        }
    }

    public static o7l v(o7l o7lVar, e21 e21Var, lbo lboVar, boolean z, lgl lglVar, nbd nbdVar, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 32) != 0) {
            nbdVar = null;
        }
        return o7lVar.d(new v01(e21Var, lboVar, z2, lglVar, nbdVar));
    }

    public static final Object w(e21 e21Var, float f2, z11 z11Var, hm8 hm8Var, Object obj, te1 te1Var, lwx lwxVar) {
        Object objP;
        float fE = hm8Var.e(obj);
        bls blsVar = new bls();
        blsVar.b = Float.isNaN(e21Var.e()) ? 0.0f : e21Var.e();
        if (!Float.isNaN(fE)) {
            float f3 = blsVar.b;
            if (f3 != fE && (objP = cn3.p(f3, fE, f2, te1Var, new vc(z11Var, blsVar, (byte) 12), lwxVar)) == vo6.COROUTINE_SUSPENDED) {
                return objP;
            }
        }
        return Unit.a;
    }

    public static Object x(e21 e21Var, Object obj, yk6 yk6Var) {
        j210 j210Var;
        if (e21Var.f()) {
            j210Var = e21Var.d;
            if (j210Var == null) {
                Intrinsics.l("snapAnimationSpec");
                throw null;
            }
        } else {
            j210Var = u01.a;
        }
        Object objA = e21Var.a(obj, fil.Default, new b11(e21Var, j210Var, (Continuation) null), yk6Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object y(e21 e21Var, Object obj, float f2, te1 te1Var, ch8 ch8Var, yk6 yk6Var) {
        c11 c11Var;
        float f3;
        bls blsVar;
        if (yk6Var instanceof c11) {
            c11Var = (c11) yk6Var;
            int i2 = c11Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                c11Var.k = i2 - Level.ALL_INT;
            } else {
                c11Var = new c11(yk6Var);
            }
        } else {
            c11Var = new c11(yk6Var);
        }
        c11 c11Var2 = c11Var;
        Object obj2 = c11Var2.j;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i3 = c11Var2.k;
        if (i3 == 0) {
            hzg.W(obj2);
            bls blsVar2 = new bls();
            blsVar2.b = f2;
            a4e e11Var = new e11(e21Var, f2, te1Var, blsVar2, ch8Var, null);
            c11Var2.i = blsVar2;
            c11Var2.h = f2;
            c11Var2.k = 1;
            if (e21Var.a(obj, fil.Default, e11Var, c11Var2) == obj3) {
                return obj3;
            }
            f3 = f2;
            blsVar = blsVar2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f3 = c11Var2.h;
            blsVar = c11Var2.i;
            hzg.W(obj2);
        }
        return new Float(f3 - blsVar.b);
    }

    public static Object z(e21 e21Var, Object obj, float f2, yk6 yk6Var) {
        j210 j210Var;
        ch8 ch8Var;
        if (e21Var.f()) {
            j210Var = e21Var.d;
            if (j210Var == null) {
                Intrinsics.l("snapAnimationSpec");
                throw null;
            }
        } else {
            j210Var = u01.a;
        }
        j210 j210Var2 = j210Var;
        if (e21Var.f()) {
            ch8Var = e21Var.e;
            if (ch8Var == null) {
                Intrinsics.l("decayAnimationSpec");
                throw null;
            }
        } else {
            ch8Var = u01.c;
        }
        return y(e21Var, obj, f2, j210Var2, ch8Var, yk6Var);
    }
}
