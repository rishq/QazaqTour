package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.foundation.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentContainerView;
import androidx.media3.common.ParserException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.maps.plugin.DistanceUnits;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.LockSupport;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.g;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gn1 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final gh5 b = new gh5(false, 1801578616, new qh5(9));
    public static final gh5 c = new gh5(false, 1790260486, new yh5(20));
    public static final gh5 d = new gh5(false, -648423272, new hi5(HttpConstants.CR));
    public static final gh5 e = new gh5(false, 1652924523, new ji5((byte) 23));
    public static final StackTraceElement[] f = new StackTraceElement[0];
    public static final int[] g = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static final lq50 h = new lq50(8);
    public static final float i = 262.0f;

    public static final List A(u4u u4uVar, int i2, int i3, ArrayList arrayList, igl iglVar, int i4, int i5, int i6, Function1 function1) {
        int i7;
        igl iglVarC;
        long j;
        long j2;
        int i8;
        Object obj;
        int i9;
        if (u4uVar == null || arrayList.isEmpty() || (i7 = iglVar.b) == 0) {
            return y9a.b;
        }
        int i10 = -1;
        if (i3 - i2 < 0 || i7 == 0) {
            iglVarC = iug.a;
        } else {
            IntRange intRangeL = ixr.l(0, i7);
            int i11 = intRangeL.b;
            int i12 = intRangeL.c;
            int iE = -1;
            if (i11 <= i12) {
                while (iglVar.e(i11) <= i2) {
                    iE = iglVar.e(i11);
                    if (i11 == i12) {
                        break;
                    }
                    i11++;
                }
            }
            iglVarC = iE == -1 ? iug.a : iug.c(iE);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj2 = arrayList.get(i13);
            int index = ((nzh) obj2).getIndex();
            int[] iArr = iglVar.a;
            int i14 = iglVar.b;
            for (int i15 = 0; i15 < i14; i15++) {
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
            }
        }
        int[] iArr2 = iglVarC.a;
        int i16 = iglVarC.b;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i19 = i10;
                    break;
                }
                if (((nzh) it.next()).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            nzh nzhVar = i19 == i10 ? (nzh) function1.invoke(Integer.valueOf(i18)) : (nzh) arrayList.remove(i19);
            int iF = nzhVar.f();
            if (i19 == i10) {
                j = 4294967295L;
                i8 = Level.ALL_INT;
            } else {
                long jI = nzhVar.i(0);
                if (nzhVar.d()) {
                    j = 4294967295L;
                    j2 = jI & 4294967295L;
                } else {
                    j = 4294967295L;
                    j2 = jI >> 32;
                }
                i8 = (int) j2;
            }
            int size2 = arrayList3.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i20);
                if (((nzh) obj).getIndex() != i18) {
                    break;
                }
                i20++;
            }
            nzh nzhVar2 = (nzh) obj;
            if (nzhVar2 != null) {
                long jI2 = nzhVar2.i(0);
                i9 = (int) (nzhVar2.d() ? jI2 & j : jI2 >> 32);
            } else {
                i9 = Level.ALL_INT;
            }
            int iMax = i8 == Integer.MIN_VALUE ? -i4 : Math.max(-i4, i8);
            if (i9 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i9 - iF);
            }
            nzhVar.h();
            nzhVar.e(iMax, 0, i5, i6);
            arrayList2.add(nzhVar);
            i17++;
            i10 = -1;
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object B(Collection collection, yk6 yk6Var) {
        if (collection.isEmpty()) {
            return y9a.b;
        }
        dt8[] dt8VarArr = (dt8[]) collection.toArray(new dt8[0]);
        fx2 fx2Var = new fx2(dt8VarArr);
        d74 d74Var = new d74(1, ozg.b(yk6Var));
        d74Var.q();
        int length = dt8VarArr.length;
        dx2[] dx2VarArr = new dx2[length];
        for (int i2 = 0; i2 < length; i2++) {
            ffu ffuVar = dt8VarArr[i2];
            ffuVar.start();
            dx2 dx2Var = new dx2(fx2Var, d74Var);
            dx2Var.i = cn3.b0(ffuVar, dx2Var);
            Unit unit = Unit.a;
            dx2VarArr[i2] = dx2Var;
        }
        ex2 ex2Var = new ex2(dx2VarArr);
        for (int i3 = 0; i3 < length; i3++) {
            dx2 dx2Var2 = dx2VarArr[i3];
            dx2Var2.getClass();
            rp.a.putObjectVolatile(dx2Var2, dx2.k, ex2Var);
        }
        if (d74Var.u()) {
            ex2Var.b();
        } else {
            d74Var.t(ex2Var);
        }
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final float C(wce wceVar) {
        float fL = mwr.L(wceVar);
        WeakHashMap weakHashMap = p530.x;
        gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
        return (((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp - fL) + gogVarJ.a() + gogVarJ.d();
    }

    public static Object D(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            k530.l(fbu.f(i2, "must be power of 2 between 2^1 and 2^30: "));
            return null;
        }
        if (i2 <= 256) {
            return new byte[i2];
        }
        return i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static final boolean E(a8k a8kVar, a8k a8kVar2) {
        a8kVar.getClass();
        a8kVar2.getClass();
        long localId = a8kVar.getLocalId();
        long remoteId = a8kVar.getRemoteId();
        return (localId != 0 && localId == a8kVar2.getLocalId()) || (remoteId != 0 && remoteId == a8kVar2.getRemoteId());
    }

    public static final boolean F(pd00 pd00Var, pd00 pd00Var2) {
        pd00Var.getClass();
        pd00Var2.getClass();
        long localId = pd00Var.getLocalId();
        long remoteId = pd00Var.getRemoteId();
        return (localId != 0 && localId == pd00Var2.getLocalId()) || (remoteId != 0 && remoteId == pd00Var2.getRemoteId());
    }

    public static final String G(vie vieVar) {
        vieVar.getClass();
        double d2 = vieVar.b;
        Locale locale = Locale.US;
        return d6e.B(String.format(locale, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)), ", ", String.format(locale, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(vieVar.c)}, 1)));
    }

    public static void H(int i2, lop lopVar) {
        lopVar.J(7);
        byte[] bArr = lopVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public static ol8 I() {
        return (ol8) ol8.f.getValue();
    }

    public static kt5 J(w830 w830Var) {
        if (w830Var == null) {
            wg3.l(d6e.B("WorkManagerInitializer: ", tos.a.b(w830.class).A(), " must not be null! Make sure that WorkManager.getInstance(context) isn't being called before Dagger initialization is complete!"));
            return null;
        }
        s0f s0fVar = new s0f((byte) 22, false);
        s0fVar.c = w830Var;
        return new kt5(s0fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object K(List list, yk6 yk6Var) {
        kx2 kx2Var;
        Iterator it;
        int i2;
        if (yk6Var instanceof kx2) {
            kx2Var = (kx2) yk6Var;
            int i3 = kx2Var.k;
            if ((i3 & Level.ALL_INT) != 0) {
                kx2Var.k = i3 - Level.ALL_INT;
            } else {
                kx2Var = new kx2(yk6Var);
            }
        } else {
            kx2Var = new kx2(yk6Var);
        }
        Object obj = kx2Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = kx2Var.k;
        if (i4 == 0) {
            hzg.W(obj);
            it = list.iterator();
            i2 = 0;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = kx2Var.i;
            it = kx2Var.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            m7h m7hVar = (m7h) it.next();
            kx2Var.h = it;
            kx2Var.i = i2;
            kx2Var.k = 1;
            if (m7hVar.w(kx2Var) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    public static int L(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }

    public static WindowInsets M(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, FragmentContainerView fragmentContainerView, WindowInsets windowInsets) {
        onApplyWindowInsetsListener.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(fragmentContainerView, windowInsets);
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static t6 N(xb4 xb4Var) {
        int i2;
        int i3;
        int iG = xb4Var.g(16);
        int iG2 = xb4Var.g(16);
        if (iG2 == 65535) {
            iG2 = xb4Var.g(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i4 = iG2 + i2;
        if (iG == 44097) {
            i4 += 2;
        }
        if (xb4Var.g(2) == 3) {
            do {
                xb4Var.g(2);
            } while (xb4Var.f());
        }
        int iG3 = xb4Var.g(10);
        if (xb4Var.f() && xb4Var.g(3) > 0) {
            xb4Var.o(2);
        }
        int i5 = xb4Var.f() ? 48000 : 44100;
        int iG4 = xb4Var.g(4);
        int[] iArr = a;
        if (i5 == 44100 && iG4 == 13) {
            i3 = iArr[iG4];
        } else if (i5 != 48000 || iG4 >= 14) {
            i3 = 0;
        } else {
            int i6 = iArr[iG4];
            int i7 = iG3 % 5;
            if (i7 == 1) {
                if (iG4 != 3 || iG4 == 8) {
                    i3 = i6 + 1;
                } else {
                    i3 = i6;
                }
            } else if (i7 != 2) {
                if (i7 == 3) {
                    if (iG4 != 3) {
                    }
                    i3 = i6 + 1;
                } else if (i7 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                    i3 = i6 + 1;
                } else {
                    i3 = i6;
                }
            } else if (iG4 == 8 || iG4 == 11) {
                i3 = i6 + 1;
            } else {
                i3 = i6;
            }
        }
        return new t6(i5, i4, i3);
    }

    public static void O(xb4 xb4Var, s6 s6Var) throws ParserException {
        int iG = xb4Var.g(5);
        xb4Var.o(2);
        if (xb4Var.f()) {
            xb4Var.o(5);
        }
        if (iG >= 7 && iG <= 10) {
            xb4Var.n();
        }
        if (xb4Var.f()) {
            int iG2 = xb4Var.g(3);
            if (s6Var.b == -1 && iG >= 0 && iG <= 15 && (iG2 == 0 || iG2 == 1)) {
                s6Var.b = iG;
            }
            if (xb4Var.f()) {
                W(xb4Var);
            }
        }
    }

    public static void P(xb4 xb4Var, s6 s6Var) throws ParserException {
        xb4Var.o(2);
        boolean zF = xb4Var.f();
        int iG = xb4Var.g(8);
        for (int i2 = 0; i2 < iG; i2++) {
            xb4Var.o(2);
            if (xb4Var.f()) {
                xb4Var.o(5);
            }
            if (zF) {
                xb4Var.o(24);
            } else {
                if (xb4Var.f()) {
                    if (!xb4Var.f()) {
                        xb4Var.o(4);
                    }
                    s6Var.c = xb4Var.g(6) + 1;
                }
                xb4Var.o(4);
            }
        }
        if (xb4Var.f()) {
            xb4Var.o(3);
            if (xb4Var.f()) {
                W(xb4Var);
            }
        }
    }

    public static final synchronized void Q(y6 y6Var, srv srvVar) {
        if (qp6.a.contains(gn1.class)) {
            return;
        }
        try {
            j2q j2qVarC0 = cn1.c0();
            j2qVarC0.a(y6Var, srvVar.c());
            cn1.f0(j2qVarC0);
        } catch (Throwable th) {
            qp6.a(gn1.class, th);
        }
    }

    public static final synchronized void R(an1 an1Var) {
        srv srvVar;
        if (qp6.a.contains(gn1.class)) {
            return;
        }
        try {
            an1Var.getClass();
            j2q j2qVarC0 = cn1.c0();
            for (y6 y6Var : an1Var.d()) {
                synchronized (an1Var) {
                    y6Var.getClass();
                    srvVar = (srv) an1Var.a.get(y6Var);
                }
                if (srvVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                j2qVarC0.a(y6Var, srvVar.c());
            }
            cn1.f0(j2qVarC0);
        } catch (Throwable th) {
            qp6.a(gn1.class, th);
        }
    }

    public static int S(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iU = hzg.U(obj);
        int i3 = iU & i2;
        int iX = X(i3, obj3);
        if (iX != 0) {
            int i4 = ~i2;
            int i5 = iU & i4;
            int i6 = -1;
            while (true) {
                int i7 = iX - 1;
                int i8 = iArr[i7];
                if ((i8 & i4) == i5 && z7j.C(obj, objArr[i7]) && (objArr2 == null || z7j.C(obj2, objArr2[i7]))) {
                    int i9 = i8 & i2;
                    if (i6 == -1) {
                        Y(i3, i9, obj3);
                        return i7;
                    }
                    iArr[i6] = L(iArr[i6], i9, i2);
                    return i7;
                }
                int i10 = i8 & i2;
                if (i10 == 0) {
                    break;
                }
                i6 = i7;
                iX = i10;
            }
        }
        return -1;
    }

    public static final qug T(zis zisVar) {
        return new qug(Math.round(zisVar.a), Math.round(zisVar.b), Math.round(zisVar.c), Math.round(zisVar.d));
    }

    public static final Object U(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        sxa sxaVarA;
        CoroutineContext coroutineContextA;
        long jG;
        g gVar = e.m1;
        if (((e) coroutineContext.get(gVar)) == null) {
            sxaVarA = mry.a();
            coroutineContextA = go6.a(h.b, coroutineContext.plus(sxaVarA), true);
            jq8 jq8Var = pi9.b;
            if (coroutineContextA != jq8Var && coroutineContextA.get(gVar) == null) {
                coroutineContextA = coroutineContextA.plus(jq8Var);
            }
        } else {
            sxaVarA = (sxa) mry.a.get();
            coroutineContextA = go6.a(h.b, coroutineContext, true);
            jq8 jq8Var2 = pi9.b;
            if (coroutineContextA != jq8Var2 && coroutineContextA.get(gVar) == null) {
                coroutineContextA = coroutineContextA.plus(jq8Var2);
            }
        }
        af3 af3Var = new af3(coroutineContextA, Thread.currentThread(), sxaVarA);
        yo6.DEFAULT.invoke(function2, af3Var, af3Var);
        sxa sxaVar = af3Var.g;
        if (sxaVar != null) {
            int i2 = sxa.e;
            sxaVar.E(false);
        }
        while (true) {
            if (sxaVar != null) {
                try {
                    jG = sxaVar.G();
                } catch (Throwable th) {
                    if (sxaVar != null) {
                        int i3 = sxa.e;
                        sxaVar.r(false);
                    }
                    throw th;
                }
            } else {
                jG = Long.MAX_VALUE;
            }
            if (af3Var.isCompleted()) {
                break;
            }
            LockSupport.parkNanos(af3Var, jG);
            if (Thread.interrupted()) {
                af3Var.t(new InterruptedException());
            }
        }
        if (sxaVar != null) {
            int i4 = sxa.e;
            sxaVar.r(false);
        }
        Object objY0 = al6.Y0(af3Var.M());
        gf5 gf5Var = objY0 instanceof gf5 ? (gf5) objY0 : null;
        if (gf5Var == null) {
            return objY0;
        }
        throw gf5Var.a;
    }

    public static Object V(Function2 function2) {
        return U(h.b, function2);
    }

    public static void W(xb4 xb4Var) throws ParserException {
        int iG = xb4Var.g(6);
        if (iG < 2 || iG > 42) {
            throw ParserException.d(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iG)));
        }
        xb4Var.o(iG * 8);
    }

    public static int X(int i2, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i2] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static void Y(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    public static final zis Z(qug qugVar) {
        return new zis(qugVar.a, qugVar.b, qugVar.c, qugVar.d);
    }

    public static final void a(tfg tfgVar, int i2, j4y j4yVar, Map map, ycd ycdVar, o7l o7lVar, rk5 rk5Var, int i3) {
        int i4;
        j4y j4yVar2;
        wce wceVar;
        byte b2;
        tfgVar.getClass();
        List list = tfgVar.b;
        j4yVar.getClass();
        map.getClass();
        ycdVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2025532457);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.h(tfgVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            j4yVar2 = j4yVar;
            i4 |= wceVar2.h(j4yVar2) ? 256 : 128;
        } else {
            j4yVar2 = j4yVar;
        }
        if ((i3 & 3072) == 0) {
            i4 |= (i3 & 4096) == 0 ? wceVar2.h(map) : wceVar2.j(map) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= (32768 & i3) == 0 ? wceVar2.h(ycdVar) : wceVar2.j(ycdVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i5 = i4;
        byte b3 = 0;
        if (wceVar2.t0(i5 & 1, (74899 & i5) != 74898)) {
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new vl(tfgVar, b3);
                wceVar2.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(i2, (i5 >> 3) & 14, 2, wceVar2, (Function0) objO0);
            Object[] objArr = new Object[0];
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new u6((byte) 4);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO1, wceVar2, 48);
            String strName = ((d3i) list.get(i2)).b().name();
            boolean zH = wceVar2.h(uhlVar) | wceVar2.h(strName);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new pb(strName, uhlVar, (byte) 1);
                wceVar2.R0(objO2);
            }
            wceVar2.l0((Function0) objO2);
            Integer numValueOf = Integer.valueOf(i2);
            boolean zH2 = ((i5 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.h(yp8VarB);
            Object objO3 = wceVar2.o0();
            if (zH2 || objO3 == pk5Var) {
                b2 = 1;
                objO3 = new qb(yp8VarB, i2, null, b2);
                wceVar2.R0(objO3);
            } else {
                b2 = 1;
            }
            isg.k(wceVar2, numValueOf, (Function2) objO3);
            int size = list.size() - b2;
            int i7 = size < 0 ? 0 : size;
            if (i6 != 4) {
                b2 = 0;
            }
            Object objO4 = wceVar2.o0();
            if (b2 != 0 || objO4 == pk5Var) {
                objO4 = new wl(tfgVar, (byte) 0);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            ln1.c(yp8VarB, o7lVar, null, null, i7, 0.0f, null, null, false, (Function1) objO4, null, null, null, szr.K(1883813512, wceVar2, new xl(tfgVar, strName, ycdVar, j4yVar2, i2, map, uhlVar)), wceVar, ((i5 >> 12) & SyslogConstants.LOG_ALERT) | 100663296, 24576, 15084);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yl((byte) 0, i2, i3, tfgVar, j4yVar, map, ycdVar, o7lVar);
        }
    }

    public static List a0() {
        return iz4.j(DistanceUnits.d, DistanceUnits.e, DistanceUnits.f);
    }

    public static final void b(p90 p90Var, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        p90Var.getClass();
        r2m r2mVar = p90Var.f;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1963468670);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(p90Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = r2mVar instanceof n2m;
            com.alltrails.shared.premium.upsell.ui.embedded.e eVar = com.alltrails.shared.premium.upsell.ui.embedded.e.a;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-1402738747);
                eVar.a((n2m) r2mVar, szr.K(-625447046, wceVar, new r0(p90Var, b2)), wceVar, ((i4 >> 6) & SyslogConstants.LOG_ALERT) | 3456);
                wceVar.w(false);
            } else if (Intrinsics.f(r2mVar, p2m.a)) {
                wceVar.F0(-1402722874);
                wceVar.w(false);
            } else if (r2mVar instanceof o2m) {
                wceVar.F0(-1402719325);
                eVar.b(szr.K(489370743, wceVar, new pk(p90Var, function1, function0)), wceVar, 54);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(r2mVar, q2m.a)) {
                    throw yjx.p(wceVar, -1402741644, false);
                }
                wceVar.F0(-1402704140);
                boolean z2 = p90Var.e;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new u6((byte) 15);
                    wceVar.R0(objO0);
                }
                int i5 = i4 << 3;
                pjf.b(p90Var, z2, function1, function0, (Function0) objO0, l7lVar, wceVar, (i4 & 14) | 24576 | (i5 & 896) | (i5 & 7168) | ((i4 << 6) & 458752));
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((byte) 1, i2, (Object) p90Var, (Object) function0, (Object) o7lVar2, function1);
        }
    }

    public static vs30 b0(ds30 ds30Var, boolean z, boolean z2) {
        vs30 vs30Var;
        int i2;
        int i3;
        int[] iArr;
        long jK = ds30Var.k();
        long j = -1;
        long j2 = 4096;
        if (jK != -1 && jK <= 4096) {
            j2 = jK;
        }
        rd50 rd50Var = new rd50(64);
        int i4 = (int) j2;
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        while (true) {
            if (i6 < i4) {
                rd50Var.g(8);
                if (ds30Var.B(rd50Var.a, i5, 8, true)) {
                    long jB = rd50Var.B();
                    int iO = rd50Var.o();
                    if (jB == 1) {
                        j = j;
                        ds30Var.F(rd50Var.a, 8, 8);
                        i2 = 16;
                        rd50Var.i(16);
                        jB = rd50Var.A();
                    } else {
                        j = j;
                        if (jB == 0) {
                            long jK2 = ds30Var.k();
                            if (jK2 != j) {
                                jB = (jK2 - ds30Var.c()) + 8;
                            }
                        }
                        i2 = 8;
                    }
                    long j3 = jB;
                    vs30Var = null;
                    long j4 = i2;
                    byte b2 = 12;
                    if (j3 < j4) {
                        return new dbu(b2);
                    }
                    i6 += i2;
                    if (iO == 1836019574) {
                        i4 += (int) j3;
                        if (jK != -1 && i4 > jK) {
                            i4 = (int) jK;
                        }
                        i5 = 0;
                    } else {
                        if (iO == 1836019558 || iO == 1836475768) {
                            i5 = 1;
                            break;
                        }
                        z3 |= !(iO != 1835295092);
                        long j5 = jK;
                        if ((((long) i6) + j3) - j4 >= i4) {
                            i5 = 0;
                            break;
                        }
                        int i7 = (int) (j3 - j4);
                        i6 += i7;
                        if (iO != 1718909296) {
                            i3 = 0;
                            if (i7 != 0) {
                                ds30Var.y(i7);
                            }
                        } else {
                            if (i7 < 8) {
                                return new dbu(b2);
                            }
                            rd50Var.g(i7);
                            i3 = 0;
                            ds30Var.F(rd50Var.a, 0, i7);
                            boolean zC0 = c0(rd50Var.o(), z2) | z3;
                            rd50Var.k(4);
                            int iN = rd50Var.n() / 4;
                            if (zC0 || iN <= 0) {
                                iArr = null;
                            } else {
                                iArr = new int[iN];
                                for (int i8 = 0; i8 < iN; i8++) {
                                    int iO2 = rd50Var.o();
                                    iArr[i8] = iO2;
                                    if (c0(iO2, z2)) {
                                        zC0 = true;
                                        break;
                                    }
                                }
                            }
                            if (!zC0) {
                                igu iguVar = new igu(b2);
                                if (iArr != null) {
                                    Arrays.copyOf(iArr, iArr.length);
                                }
                                return iguVar;
                            }
                            z3 = zC0;
                        }
                        i5 = i3;
                        jK = j5;
                    }
                }
            }
            vs30Var = null;
            break;
        }
        if (!z3) {
            return s2l.w;
        }
        if (z != i5) {
            return i5 != 0 ? evg.x : evg.y;
        }
        return vs30Var;
    }

    public static final void c(String str, riy riyVar, xfx xfxVar, int i2, rk5 rk5Var, int i3) {
        int i4;
        str.getClass();
        riyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2139657291);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(riyVar.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(xfxVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.f(i2) ? 2048 : 1024;
        }
        boolean z = false;
        boolean z2 = true;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new SnapshotStateList();
                wceVar.R0(objO0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO0;
            boolean z3 = (i4 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new yj7(str, snapshotStateList, null);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, str, (Function2) objO1);
            idu iduVarA = hdu.a(al6.b, jy9.n, wceVar, 48);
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
            wceVar.F0(-1491159427);
            ListIterator listIterator = snapshotStateList.listIterator();
            while (true) {
                uei ueiVar = (uei) listIterator;
                if (!ueiVar.hasNext()) {
                    break;
                }
                String str2 = (String) ueiVar.next();
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new ys6((byte) 25);
                    wceVar.R0(objO2);
                }
                oo3.b(str2, null, (Function1) objO2, null, null, null, szr.K(-940495617, wceVar, new xj7(xfxVar, riyVar, i2)), wceVar, 1573248, 58);
                z = z;
                pk5Var = pk5Var;
                z2 = true;
            }
            wceVar.w(z);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2(str, riyVar, xfxVar, i2, i3);
        }
    }

    public static boolean c0(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579) {
            if (z) {
                return true;
            }
            i2 = 1751476579;
        }
        for (int i3 = 0; i3 < 29; i3++) {
            if (g[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static final void d(boolean z, os1 os1Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        os1Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-275349870);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(os1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1987382434, wceVar, new dy(function1, z, os1Var)), wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1(z, (Object) os1Var, (Object) function1, o7lVar, i2, (byte) 1);
        }
    }

    public static final void e(kf4 kf4Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1265451563);
        int i3 = i2 | (wceVar.h(kf4Var) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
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
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            float f2 = y29.G;
            x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), ia3Var, wceVar, 48);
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
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = kf4Var.a;
            pcgVar.m = Boolean.FALSE;
            p45.c(pcgVar.a(), null, null, null, null, wceVar, 48, 4092);
            vlf.u.y(new bpy(R.string.challenges_share_challenge_completed), null, new uhy(3), f29.d, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            iaj.E(48, 0, wceVar, phw.g(ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), y29.E), true);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(kf4Var, i2, (byte) 16);
        }
    }

    public static final void f(ag7 ag7Var, w5x w5xVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        ag7 ag7Var2 = ag7Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2082945731);
        int i3 = i2 | (wceVar.h(ag7Var2) ? 4 : 2) | (wceVar.h(w5xVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new u03(w5xVar, (byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarT = phw.t(ln1.Z(o7lVar, (Function1) objO0), 74.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.track);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f2));
            o7l o7lVarC = b.c(l7lVar, ((ll7) w5xVar.getValue()).j, uq50.d0(wceVar, R.string.accessibility_custom_routes_activity_selector_button_onclicklabel), new put(0), function0, 8);
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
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
            ofj ofjVar = ofj.p;
            ag7Var2 = ag7Var;
            ofjVar.o(ag7Var2.e, null, null, m8g.Medium, null, wceVar, 3120, 20);
            ofjVar.o(bx8.x, null, null, null, null, wceVar, 54, 28);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) ag7Var2, (Object) w5xVar, (Object) function0, (Object) o7lVar, i2, (byte) 26);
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
    public static final void g(rj7 rj7Var, uj7 uj7Var, f8x f8xVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        xfx xfxVar;
        boolean z;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(104769528);
        int i3 = i2 | (wceVar2.h(rj7Var) ? 4 : 2) | (wceVar2.h(uj7Var) ? 32 : 16) | (wceVar2.f(f8xVar.ordinal()) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (rj7Var.j) {
                mx8 mx8Var = zfx.a;
                xfxVar = c29.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                xfxVar = l29.d;
            }
            float f2 = y29.A;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar2, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            xfx xfxVar2 = xfxVar;
            bpy bpyVar = uj7Var.a;
            cpy cpyVar = uj7Var.c;
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size50, 2, 1, null, null, null, wceVar2, 1794048, 0, 902);
            boolean zIsStacked = f8xVar.isStacked();
            l7l l7lVar = l7l.b;
            if (zIsStacked) {
                wceVar2.F0(1342327342);
                x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar2, 6);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, x05VarA2, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                y(uj7Var, f8xVar, xfxVar2, wceVar2, (i3 >> 3) & 126);
                wceVar2.F0(530472784);
                vlfVar.J(cpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 2.0f, 7), null, xfxVar2, f8xVar.getLabelStyle(), f8xVar.m408getOverflowgIe3tQ8(), 1, null, null, null, wceVar2, 1572912, 900);
                wceVar = wceVar2;
                Unit unit = Unit.a;
                jwo.r(wceVar, false, true, false);
                z = true;
            } else {
                wceVar2.F0(1342957045);
                idu iduVarA = hdu.a(al6.b, jy9.n, wceVar2, 48);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, wa1Var);
                h7z.f(wceVar2, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF3, wa1Var4);
                y(uj7Var, f8xVar, xfxVar2, wceVar2, (i3 >> 3) & 126);
                wceVar2.F0(1251528458);
                e78.d(wceVar2, phw.r(l7lVar, f2));
                z = true;
                vlfVar.J(cpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 2.0f, 7), null, xfxVar2, f8xVar.getLabelStyle(), f8xVar.m408getOverflowgIe3tQ8(), 1, null, null, null, wceVar2, 1572912, 900);
                wceVar = wceVar2;
                Unit unit2 = Unit.a;
                jwo.r(wceVar, false, true, false);
            }
            wceVar.w(z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) rj7Var, (Object) uj7Var, (Object) f8xVar, (Object) o7lVar, i2, (byte) 28);
        }
    }

    public static final void h(rj7 rj7Var, w5x w5xVar, lf7 lf7Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        rj7Var.getClass();
        w5xVar.getClass();
        lf7Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1793601021);
        int i3 = (wceVar.h(rj7Var) ? 4 : 2) | i2 | (wceVar.h(w5xVar) ? 32 : 16) | (wceVar.h(lf7Var) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ag7 ag7Var = rj7Var.a;
            int i4 = i3 << 3;
            int i5 = 196608 | (i4 & 57344) | (i3 & 14) | (i4 & 896) | (i4 & 7168);
            o7lVar2 = l7l.b;
            i(rj7Var, ag7Var, w5xVar, lf7Var, function1, o7lVar2, wceVar, i5);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(rj7Var, w5xVar, lf7Var, function1, o7lVar2, i2, (byte) 7);
        }
    }

    public static final void i(rj7 rj7Var, ag7 ag7Var, w5x w5xVar, lf7 lf7Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        w5x w5xVar2;
        rj7 rj7Var2;
        ag7 ag7Var2;
        wce wceVar;
        pk5 pk5Var;
        Object ui7Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(817858568);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(rj7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(ag7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            w5xVar2 = w5xVar;
            i3 |= wceVar2.h(w5xVar2) ? 256 : 128;
        } else {
            w5xVar2 = w5xVar;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(lf7Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = androidx.compose.runtime.b.d(new uug(0L), vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            uug uugVar = (uug) uhlVar.getValue();
            long j = uugVar.a;
            Integer numValueOf = Integer.valueOf(hqwVar.g());
            boolean z = (57344 & i3) == 16384;
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var2) {
                zj7 zj7Var = new zj7(function1, hqwVar, uhlVar, null, (byte) 0);
                wceVar2.R0(zj7Var);
                objO2 = zj7Var;
            }
            isg.m(uugVar, numValueOf, (Function2) objO2, wceVar2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            boolean z2 = (i3 & 7168) == 2048;
            Object objO3 = wceVar2.o0();
            if (z2 || objO3 == pk5Var2) {
                pk5Var = pk5Var2;
                ui7Var = new ui7(0, lf7Var, lf7.class, "onChangeRouteInfoClick", "onChangeRouteInfoClick()V", 0, HttpConstants.CR);
                wceVar2.R0(ui7Var);
            } else {
                ui7Var = objO3;
                pk5Var = pk5Var2;
            }
            pk5 pk5Var3 = pk5Var;
            wceVar = wceVar2;
            k(ag7Var, w5xVar2, (Function0) ((dfh) ui7Var), null, wceVar, (i3 >> 3) & 126);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var3) {
                objO4 = new vf(uhlVar, (byte) 18);
                wceVar.R0(objO4);
            }
            ag7Var2 = ag7Var;
            rj7Var2 = rj7Var;
            j(szr.K(2650788, wceVar, new kzh((Object) ag7Var, (Object) w5xVar, (Object) lf7Var, (Object) rj7Var, (byte) 7)), szr.K(-783475196, wceVar, new pk(ag7Var2, rj7Var2, hqwVar, HttpConstants.CR)), null, eo1.F(l7l.b, (Function1) objO4), wceVar, 3126);
            wceVar.w(true);
        } else {
            rj7Var2 = rj7Var;
            ag7Var2 = ag7Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) rj7Var2, (Object) ag7Var2, (Object) w5xVar, (Object) lf7Var, (Object) function1, (Object) o7lVar, i2, (byte) 4);
        }
    }

    public static final void j(gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, o7l o7lVar2, rk5 rk5Var, int i2) {
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(844935120);
        int i3 = i2 | 384;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            wceVar.F0(-1003410150);
            wceVar.F0(212064437);
            wceVar.w(false);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xok(j39Var);
                wceVar.R0(objO0);
            }
            xok xokVar = (xok) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new x76();
                wceVar.R0(objO1);
            }
            x76 x76Var = (x76) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new n86(x76Var);
                wceVar.R0(objO3);
            }
            n86 n86Var = (n86) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = androidx.compose.runtime.b.d(Unit.a, jy9.B);
                wceVar.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            boolean zJ = wceVar.j(xokVar) | wceVar.f(257);
            Object objO5 = wceVar.o0();
            if (zJ || objO5 == pk5Var) {
                objO5 = new bk7(uhlVar2, xokVar, n86Var, uhlVar, (byte) 0);
                wceVar.R0(objO5);
            }
            mok mokVar = (mok) objO5;
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new ck7(uhlVar, n86Var, b2);
                wceVar.R0(objO6);
            }
            Function0 function0 = (Function0) objO6;
            boolean zJ2 = wceVar.j(xokVar);
            Object objO7 = wceVar.o0();
            if (zJ2 || objO7 == pk5Var) {
                objO7 = new dk7(xokVar, b2);
                wceVar.R0(objO7);
            }
            bb20.e(yhv.c(o7lVarE, false, (Function1) objO7), szr.K(1200550679, wceVar, new fd1(uhlVar2, x76Var, function0, o7lVar2, gh5Var, gh5Var2)), mokVar, wceVar, 48);
            wceVar.w(false);
            o7lVar3 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa(gh5Var, gh5Var2, o7lVar3, o7lVar2, i2);
        }
    }

    public static final void k(ag7 ag7Var, w5x w5xVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        l7l l7lVar;
        wa1 wa1Var;
        Object ui7Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1544170317);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ag7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(w5xVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new rd1(w5xVar, (byte) 12));
                wceVar.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) ((w5x) objO0).getValue()).booleanValue();
            l7l l7lVar2 = l7l.b;
            if (zBooleanValue) {
                wceVar.F0(1017256665);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = pqw.b(new rd1(w5xVar, HttpConstants.CR));
                    wceVar.R0(objO1);
                }
                w5x w5xVar2 = (w5x) objO1;
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new gk7(w5xVar2, b2);
                    wceVar.R0(objO2);
                }
                mok mokVar = (mok) objO2;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, l7lVar2);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var2 = ik5.g;
                h7z.f(wceVar, mokVar, wa1Var2);
                wa1 wa1Var3 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var4 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var4);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var5 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var5);
                boolean z = (i4 & SyslogConstants.LOG_ALERT) == 32;
                Object objO3 = wceVar.o0();
                if (z || objO3 == pk5Var) {
                    objO3 = new u03(w5xVar, (byte) 8);
                    wceVar.R0(objO3);
                }
                o7l o7lVarZ = ln1.Z(l7lVar2, (Function1) objO3);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarZ);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, wa1Var2);
                h7z.f(wceVar, q2qVarP2, wa1Var3);
                u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var5);
                h42 h42Var = al6.b;
                ja3 ja3Var = jy9.m;
                boolean z2 = (i4 & 896) == 256;
                Object objO4 = wceVar.o0();
                if (z2 || objO4 == pk5Var) {
                    wa1Var = wa1Var4;
                    ui7Var = new ui7(0, function0, Function0.class, "invoke", "invoke()Ljava/lang/Object;", 0, (byte) 16);
                    wceVar.R0(ui7Var);
                } else {
                    ui7Var = objO4;
                    wa1Var = wa1Var4;
                }
                o7l o7lVarC = u2j.C(b.c(l7lVar2, false, null, null, (Function0) ((dfh) ui7Var), 15), "custom_route_name_edit", wceVar);
                idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarC);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var2);
                h7z.f(wceVar, q2qVarP3, wa1Var3);
                u.A(iHashCode3, wceVar, wa1Var, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var5);
                vlf vlfVar = vlf.u;
                l7lVar = l7lVar2;
                vlfVar.y(ag7Var.a, new uvh(1.0f, false), null, null, riy.Size300, null, null, 2, 1, null, wceVar, 113270784, 0, 620);
                wceVar = wceVar;
                float f2 = y29.C;
                e78.d(wceVar, phw.r(l7lVar, f2));
                ofj ofjVar = ofj.p;
                mx8 mx8Var = mx8.a;
                dx8 dx8Var = dx8.t;
                m8g m8gVar = m8g.Medium;
                mx8 mx8Var2 = zfx.a;
                ofjVar.o(dx8Var, "Change route name", null, m8gVar, l29.d, wceVar, 3120, 4);
                wceVar.w(true);
                String str = ag7Var.b;
                if (str == null) {
                    wceVar.F0(-286297386);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-286297385);
                    e78.d(wceVar, phw.g(l7lVar, f2));
                    vlfVar.I(new apy(str), null, null, null, uiy.Size200, 2, 2, null, null, null, wceVar, 1794048, 0, 910);
                    wceVar = wceVar;
                    Unit unit = Unit.a;
                    wceVar.w(false);
                }
                e78.d(wceVar, phw.g(l7lVar, y29.G));
                wceVar.w(true);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar.F0(1019830223);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) ag7Var, (Object) w5xVar, (Object) function0, (Object) o7lVar2, i2, (byte) 12);
        }
    }

    public static final void l(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1140462657);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            ka3 ka3Var = jy9.d;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.gallery_end_of_content);
            riy riyVar = riy.Size200;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            zfx.b.getClass();
            vlfVar.y(bpyVar, ut3.J0(l7l.b, 0.0f, y29.I, 0.0f, 0.0f, 13), null, o29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 996);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0364  */
    public static final void m(final Function0 function0, final uad uadVar, final q3c q3cVar, final String str, final t7k t7kVar, final ofy ofyVar, final un8 un8Var, final acb acbVar, final ybb ybbVar, final z7b z7bVar, final Function1 function1, final boolean z, final w5x w5xVar, final Function1 function2, final Function1 function3, final Function0 function4, final Function1 function5, final Function1 function6, final Function1 function7, final Function1 function8, rk5 rk5Var, final int i2) {
        int i3;
        zkb zkbVar;
        byte b2;
        vlf vlfVar = vlf.t;
        function0.getClass();
        uadVar.getClass();
        q3cVar.getClass();
        ofyVar.getClass();
        function1.getClass();
        w5xVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function8.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1285609602);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(uadVar) : wceVar.j(uadVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(q3cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(str) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(t7kVar) ? 16384 : 8192;
        }
        int i4 = i2 & 196608;
        int i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i4 == 0) {
            i3 |= (i2 & 262144) == 0 ? wceVar.h(ofyVar) : wceVar.j(ofyVar) ? 131072 : 65536;
        }
        int i6 = i2 & 1572864;
        int i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
        if (i6 == 0) {
            i3 |= (i2 & 2097152) == 0 ? wceVar.h(un8Var) : wceVar.j(un8Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar.h("ExploreFragment") ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.j(acbVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar.j(ybbVar) ? 536870912 : 268435456;
        }
        int i8 = i3;
        int i9 = 805306368 | (wceVar.j(z7bVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.h(w5xVar) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        if (wceVar.j(function3)) {
            i5 = 131072;
        }
        int i10 = i9 | i5;
        if (!wceVar.j(function4)) {
            i7 = 524288;
        }
        int i11 = i10 | i7 | (wceVar.j(function5) ? 8388608 : 4194304) | (wceVar.j(function6) ? 67108864 : 33554432);
        if (wceVar.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (i11 & 306783379) == 306783378) ? false : true)) {
            final uhl uhlVarU = hvo.u(uadVar.c.a, wceVar, 0);
            final uhl uhlVarT = hvo.t(uadVar.h.g, "", null, null, null, wceVar, 48, 14);
            boolean zH = wceVar.h(((mek) uhlVarU.getValue()).f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                k50 k50Var = y50.Companion;
                String layerUid = ((mek) uhlVarU.getValue()).f.a.getLayerUid();
                k50Var.getClass();
                objO0 = androidx.compose.runtime.b.d(k50.b(layerUid), vlfVar);
                wceVar.R0(objO0);
            }
            final uhl uhlVar = (uhl) objO0;
            final bgb bgbVar = (bgb) hvo.u(q3cVar.H1.f, wceVar, 0).getValue();
            agb agbVarV = ta20.v(bgbVar);
            if (agbVarV == null || (zkbVar = agbVarV.c) == null) {
                zkbVar = zkb.c;
            }
            y50 y50Var = (y50) uhlVar.getValue();
            boolean zF = wceVar.f(y50Var == null ? -1 : y50Var.ordinal()) | wceVar.h(zkbVar);
            Object objO1 = wceVar.o0();
            if (zF || objO1 == pk5Var) {
                tfg tfgVar = zkbVar.b;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((nuq) it.next()).b);
                }
                tfg tfgVarC0 = isg.c0(arrayList);
                nuq nuqVar = zkbVar.a;
                cuq cuqVar = nuqVar != null ? nuqVar.b : null;
                y50 y50Var2 = (y50) uhlVar.getValue();
                y50 y50Var3 = y50.Satellite;
                objO1 = androidx.compose.runtime.b.d(new w6d(tfgVarC0, cuqVar, ((y50) uhlVar.getValue()) == y50Var3 ? ouq.POI_FOCUS_STATE_ROUTE_LINE_SATELLITE : ouq.POI_FOCUS_STATE_ROUTE_LINE, y50Var2 == y50Var3), vlfVar);
                wceVar.R0(objO1);
            }
            final uhl uhlVar2 = (uhl) objO1;
            final l8i l8iVar = (l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                b2 = 0;
                objO2 = pqw.b(new hhb(q3cVar, b2));
                wceVar.R0(objO2);
            } else {
                b2 = 0;
            }
            final w5x w5xVar2 = (w5x) objO2;
            final uhl uhlVarU2 = hvo.u((g1s) q3cVar.c.e, wceVar, b2);
            final uhl uhlVarU3 = hvo.u(q3cVar.i.e, wceVar, b2);
            final uhl uhlVarU4 = hvo.u(q3cVar.S2, wceVar, b2);
            final uhl uhlVarU5 = hvo.u(q3cVar.g.j4(), wceVar, b2);
            h5n h5nVar = (h5n) hvo.u(q3cVar.w2, wceVar, b2).getValue();
            rie rieVar = h5nVar != null ? h5nVar.a : null;
            boolean zH2 = wceVar.h(((qv20) uhlVarU5.getValue()).g) | wceVar.h(rieVar);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                tfg tfgVar2 = ((qv20) uhlVarU5.getValue()).g;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = tfgVar2.b.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = it2;
                    Object next = it3.next();
                    it20 it20Var = (it20) next;
                    if (it20Var.e) {
                        arrayList2.add(next);
                    } else {
                        if (rieVar != null ? rieVar.b(it20Var.b) : true) {
                            arrayList2.add(next);
                        }
                    }
                    it2 = it3;
                }
                objO3 = isg.c0(arrayList2);
                wceVar.R0(objO3);
            }
            final tfg tfgVar3 = (tfg) objO3;
            boolean zH3 = wceVar.h(((qv20) uhlVarU5.getValue()).e);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                tfg tfgVar4 = ((qv20) uhlVarU5.getValue()).e;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar4));
                Iterator it4 = tfgVar4.b.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(Long.valueOf(((h50) it4.next()).b));
                }
                objO4 = isg.d0(arrayList3);
                wceVar.R0(objO4);
            }
            final bgg bggVar = (bgg) objO4;
            boolean zH4 = wceVar.h((Set) uhlVarU2.getValue());
            Object objO5 = wceVar.o0();
            if (zH4 || objO5 == pk5Var) {
                objO5 = ec5.c((Set) uhlVarU2.getValue());
                wceVar.R0(objO5);
            }
            final bgg bggVar2 = (bgg) objO5;
            int i12 = uad.t;
            tsi.i(q3cVar, uadVar, wceVar, ((i8 >> 6) & 14) | 64 | (i8 & SyslogConstants.LOG_ALERT));
            Function2 function9 = new Function2() { // from class: khb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    q3c q3cVar2;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    boolean z2 = false;
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        gh5 gh5VarK = szr.K(125218872, wceVar2, new g71(uhlVar2, (byte) 3, z2));
                        final uad uadVar2 = uadVar;
                        jad jadVar = uadVar2.g;
                        final uhl uhlVarT2 = hvo.t(jadVar.d, null, null, null, null, wceVar2, 48, 14);
                        final uhl uhlVarT3 = hvo.t(jadVar.f, nac.e.a, null, null, null, wceVar2, 0, 14);
                        qac qacVarZ = p510.Z(wceVar2);
                        final uhl uhlVarU6 = hvo.u(qacVarZ.g, wceVar2, 0);
                        final uhl uhlVarU7 = hvo.u(qacVarZ.e, wceVar2, 0);
                        final uhl uhlVarT4 = hvo.t(jadVar.e, new cmf(), null, null, null, wceVar2, 0, 14);
                        final uhl uhlVar3 = uhlVarU;
                        boolean z3 = ((mek) uhlVar3.getValue()).e.e;
                        final uhl uhlVar4 = uhlVarU2;
                        final w5x w5xVar3 = uhlVarU3;
                        uhl uhlVarT5 = null;
                        if (z3) {
                            wceVar2.F0(958803867);
                            Set set = (Set) uhlVar4.getValue();
                            bgg bggVar3 = ((ioh) w5xVar3.getValue()).b;
                            uac uacVar = (uac) uhlVarT2.getValue();
                            gko gkoVar = new gko(set, bggVar3, uacVar != null ? Integer.valueOf(uacVar.a) : null, (cmf) uhlVarT4.getValue());
                            int i13 = uad.t;
                            x9j.i(gkoVar, uadVar2, wceVar2, 72);
                            uhlVarT5 = hvo.t(uadVar2.x(), y9a.b, null, null, null, wceVar2, 48, 14);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(959287343);
                            wceVar2.w(false);
                        }
                        final uhl uhlVar5 = uhlVarT5;
                        boolean zJ = wceVar2.j(uadVar2);
                        Object objO6 = wceVar2.o0();
                        pk5 pk5Var2 = qk5.a;
                        Object obj3 = objO6;
                        if (zJ || objO6 == pk5Var2) {
                            ihb ihbVar = new ihb(uadVar2, (byte) 1);
                            wceVar2.R0(ihbVar);
                            obj3 = ihbVar;
                        }
                        final Function2 function10 = (Function2) obj3;
                        final String str2 = str;
                        final t7k t7kVar2 = t7kVar;
                        final ofy ofyVar2 = ofyVar;
                        final Function1 function11 = function6;
                        final Function1 function12 = function7;
                        final Function1 function13 = function8;
                        final uhl uhlVar6 = uhlVar;
                        gh5 gh5VarK2 = szr.K(-163395339, wceVar2, new Function2() { // from class: nhb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                boolean z4;
                                uhl uhlVar7;
                                rk5 rk5Var3 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    w5x w5xVar4 = uhlVar5;
                                    String str3 = str2;
                                    t7k t7kVar3 = t7kVar2;
                                    ofy ofyVar3 = ofyVar2;
                                    Function1 function14 = function11;
                                    Function1 function15 = function12;
                                    Function1 function16 = function13;
                                    w5x w5xVar5 = w5xVar3;
                                    uhl uhlVar8 = uhlVar6;
                                    w5x w5xVar6 = uhlVarT2;
                                    w5x w5xVar7 = uhlVarT3;
                                    w5x w5xVar8 = uhlVarU6;
                                    w5x w5xVar9 = uhlVarU7;
                                    pk5 pk5Var3 = qk5.a;
                                    if (w5xVar4 != null) {
                                        wceVar3.F0(-1512512839);
                                        boolean zH5 = wceVar3.h(((ioh) w5xVar5.getValue()).a);
                                        Object objO7 = wceVar3.o0();
                                        if (zH5 || objO7 == pk5Var3) {
                                            tfg tfgVar5 = ((ioh) w5xVar5.getValue()).a;
                                            ArrayList arrayList4 = new ArrayList(jz4.q(10, tfgVar5));
                                            Iterator it5 = tfgVar5.b.iterator();
                                            while (it5.hasNext()) {
                                                joh johVar = (joh) it5.next();
                                                arrayList4.add(new wor(johVar.a, johVar.c));
                                                it5 = it5;
                                                uhlVar8 = uhlVar8;
                                            }
                                            uhlVar7 = uhlVar8;
                                            objO7 = isg.c0(arrayList4);
                                            wceVar3.R0(objO7);
                                        } else {
                                            uhlVar7 = uhlVar8;
                                        }
                                        baj.m((List) w5xVar4.getValue(), new zko(str3, t7kVar3, ((y50) uhlVar7.getValue()) == y50.Satellite, ofyVar3, (tfg) objO7, new mac((uac) w5xVar6.getValue(), (List) w5xVar7.getValue(), (t9c) w5xVar8.getValue(), (Long) w5xVar9.getValue()), function14, function15, function16, function10), wceVar3, 0);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(-1511045423);
                                        Set set2 = (Set) uhlVar4.getValue();
                                        y50 y50Var4 = (y50) uhlVar8.getValue();
                                        tfg tfgVar6 = ((ioh) w5xVar5.getValue()).f;
                                        mac macVar = new mac((uac) w5xVar6.getValue(), (List) w5xVar7.getValue(), (t9c) w5xVar8.getValue(), (Long) w5xVar9.getValue());
                                        cmf cmfVar = (cmf) uhlVarT4.getValue();
                                        uad uadVar3 = uadVar2;
                                        boolean zJ2 = wceVar3.j(uadVar3);
                                        Object objO8 = wceVar3.o0();
                                        if (zJ2 || objO8 == pk5Var3) {
                                            z4 = false;
                                            objO8 = new ihb(uadVar3, (byte) 0);
                                            wceVar3.R0(objO8);
                                        } else {
                                            z4 = false;
                                        }
                                        zfj.h(set2, y50Var4, str3, t7kVar3, ofyVar3, function16, (Function2) objO8, tfgVar6, function14, function15, macVar, cmfVar, wceVar3, 0);
                                        wceVar3.w(z4);
                                    }
                                } else {
                                    wceVar3.w0();
                                }
                                return Unit.a;
                            }
                        });
                        String str3 = (String) uhlVarT.getValue();
                        jhk jhkVar = uadVar2.n;
                        cik cikVar = uadVar2.p;
                        boolean zJ2 = wceVar2.j(uadVar2) | wceVar2.h("ExploreFragment");
                        l8i l8iVar2 = l8iVar;
                        boolean zJ3 = zJ2 | wceVar2.j(l8iVar2);
                        q3c q3cVar3 = q3cVar;
                        boolean zH5 = zJ3 | wceVar2.h(q3cVar3);
                        z7b z7bVar2 = z7bVar;
                        boolean zH6 = zH5 | wceVar2.h(z7bVar2);
                        acb acbVar2 = acbVar;
                        boolean zH7 = zH6 | wceVar2.h(acbVar2);
                        un8 un8Var2 = un8Var;
                        boolean zJ4 = zH7 | wceVar2.j(un8Var2);
                        Object objO7 = wceVar2.o0();
                        if (zJ4 || objO7 == pk5Var2) {
                            objO7 = new z92(uadVar2, l8iVar2, q3cVar3, z7bVar2, acbVar2, un8Var2);
                            q3cVar2 = q3cVar3;
                            wceVar2.R0(objO7);
                        } else {
                            q3cVar2 = q3cVar3;
                        }
                        Function0 function14 = (Function0) objO7;
                        boolean zH8 = wceVar2.h(q3cVar2);
                        Object objO8 = wceVar2.o0();
                        Object obj4 = objO8;
                        if (zH8 || objO8 == pk5Var2) {
                            ohb ohbVar = new ohb(q3cVar2, (byte) 0);
                            wceVar2.R0(ohbVar);
                            obj4 = ohbVar;
                        }
                        Function1 function15 = (Function1) obj4;
                        final bgb bgbVar2 = bgbVar;
                        boolean zH9 = wceVar2.h(bgbVar2) | wceVar2.h(uhlVar6);
                        Object objO9 = wceVar2.o0();
                        if (zH9 || objO9 == pk5Var2) {
                            mb mbVar = new mb((Object) bgbVar2, (Object) uhlVar6, (Object) w5xVar2, (Object) gh5VarK2, (Object) gh5VarK, (byte) 15);
                            wceVar2.R0(mbVar);
                            objO9 = mbVar;
                        }
                        final boolean z4 = z;
                        final bgg bggVar4 = bggVar;
                        final bgg bggVar5 = bggVar2;
                        final Function1 function16 = function3;
                        final tfg tfgVar5 = tfgVar3;
                        final ybb ybbVar2 = ybbVar;
                        final w5x w5xVar4 = uhlVarU4;
                        final uhl uhlVar7 = uhlVarU5;
                        final q3c q3cVar4 = q3cVar2;
                        uhj.b(uhlVar3, function0, str3, jhkVar, function14, function1, function15, (Function2) objO9, null, cikVar, function2, null, null, szr.K(1925163844, wceVar2, new Function2() { // from class: phb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                dj3 dj3Var;
                                rk5 rk5Var3 = (rk5) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    q3c q3cVar5 = q3cVar4;
                                    uhl uhlVarU8 = hvo.u(q3cVar5.d.d, wceVar3, 0);
                                    agb agbVarV2 = ta20.v((bgb) hvo.u(q3cVar5.H1.f, wceVar3, 0).getValue());
                                    Continuation continuation = null;
                                    gj3 data = (agbVarV2 == null || (dj3Var = agbVarV2.b) == null) ? null : dj3Var.getData();
                                    ofy ofyVar3 = ofyVar2;
                                    pk5 pk5Var3 = qk5.a;
                                    if (data == null) {
                                        wceVar3.F0(1858042755);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(1858042756);
                                        boolean zJ5 = wceVar3.j(ofyVar3) | wceVar3.h("ExploreFragment");
                                        Object objO10 = wceVar3.o0();
                                        if (zJ5 || objO10 == pk5Var3) {
                                            objO10 = new jhb(ofyVar3, (byte) 0);
                                            wceVar3.R0(objO10);
                                        }
                                        eg4.b(data, (Function1) objO10, wceVar3, 0);
                                        wceVar3.w(false);
                                    }
                                    uhl uhlVar8 = uhlVar3;
                                    boolean z5 = ((mek) uhlVar8.getValue()).d.a;
                                    mf00 mf00Var = ((r3c) uhlVarU8.getValue()).y.c;
                                    bgb bgbVar3 = bgbVar2;
                                    gn1.o(bgbVar3, z5, mf00Var, ofyVar3, wceVar3, 0);
                                    if (z4 && ((Set) uhlVar4.getValue()).contains(qlo.CommunityWaypointsOverlay)) {
                                        wceVar3.F0(1858769210);
                                        ec5.a(str2, ((mek) uhlVar8.getValue()).f.b, bggVar4, bggVar5, function16, wceVar3, 0);
                                        wceVar3 = wceVar3;
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(1859234334);
                                        wceVar3.w(false);
                                    }
                                    gn1.p(((Boolean) w5xVar4.getValue()).booleanValue(), tfgVar5, ((qv20) uhlVar7.getValue()).h, q3cVar5, wceVar3, 0);
                                    se8 se8Var = ((r3c) uhlVarU8.getValue()).y.a;
                                    if (se8Var == null) {
                                        wceVar3.F0(1859603512);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(1859603513);
                                        z0v.h(se8Var, wceVar3, 0);
                                        wceVar3.w(false);
                                    }
                                    if (((r3c) uhlVarU8.getValue()).y.b) {
                                        wceVar3.F0(1859745307);
                                        Object objO11 = wceVar3.o0();
                                        if (objO11 == pk5Var3) {
                                            objO11 = new b7a((byte) 15);
                                            wceVar3.R0(objO11);
                                        }
                                        tfg tfgVarJ = ta20.J(bgbVar3, (Function1) objO11);
                                        ArrayList arrayList4 = new ArrayList(jz4.q(10, tfgVarJ));
                                        Iterator it5 = tfgVarJ.b.iterator();
                                        while (it5.hasNext()) {
                                            arrayList4.add(((gf00) it5.next()).b());
                                        }
                                        e250.g(isg.c0(arrayList4), wceVar3, 0);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(1859932702);
                                        wceVar3.w(false);
                                    }
                                    Object[] objArr = new Object[0];
                                    ybb ybbVar3 = ybbVar2;
                                    boolean zH10 = wceVar3.h(ybbVar3);
                                    Object objO12 = wceVar3.o0();
                                    if (zH10 || objO12 == pk5Var3) {
                                        objO12 = new fd((Object) ybbVar3, continuation, (byte) 12);
                                        wceVar3.R0(objO12);
                                    }
                                    f6j.d(objArr, (y3e) objO12, wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar2, 32774);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            };
            wceVar = wceVar;
            int i13 = i11 >> 15;
            eg4.i(w5xVar, function4, function5, szr.K(753176023, wceVar, function9), wceVar, ((i11 >> 9) & 14) | 3072 | (i13 & SyslogConstants.LOG_ALERT) | (i13 & 896));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mhb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    gn1.m(function0, uadVar, q3cVar, str, t7kVar, ofyVar, un8Var, acbVar, ybbVar, z7bVar, function1, z, w5xVar, function2, function3, function4, function5, function6, function7, function8, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(w6d w6dVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1503801354);
        int i3 = (wceVar.j(w6dVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            s7j.q(w6dVar.a, w6dVar.c, null, false, null, null, wceVar, 3072, 52);
            cuq cuqVar = w6dVar.b;
            s7j.q(cuqVar != null ? isg.G(cuqVar) : isg.H(new cuq[0]), ouq.ROUTE_LINE, osh.Selected.getId(), w6dVar.d, null, null, wceVar, 48, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(w6dVar, i2, (byte) 14);
        }
    }

    public static final void o(bgb bgbVar, boolean z, mf00 mf00Var, ofy ofyVar, rk5 rk5Var, int i2) {
        Object next;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1551764270);
        byte b2 = 16;
        int i3 = i2 | (wceVar.h(bgbVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(mf00Var) ? 256 : 128) | (wceVar.h(ofyVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new b7a(b2);
                wceVar.R0(objO0);
            }
            tfg tfgVarJ = ta20.J(bgbVar, (Function1) objO0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : tfgVarJ.b) {
                if (!((gf00) obj).e()) {
                    arrayList.add(obj);
                }
            }
            Object obj2 = null;
            z0v.e(isg.c0(arrayList), mf00Var != null ? mf00Var.a : null, ofyVar, wceVar, (i3 >> 3) & 896);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new b7a((byte) 17);
                wceVar.R0(objO1);
            }
            tfg tfgVarJ2 = ta20.J(bgbVar, (Function1) objO1);
            y9a y9aVar = y9a.b;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new b7a((byte) 18);
                wceVar.R0(objO2);
            }
            Iterator it = ta20.J(bgbVar, (Function1) objO2).b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((joq) next).m);
            bti.l(y9aVar, tfgVarJ2, (joq) next, true, false, null, wceVar, 27654, 32);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new b7a((byte) 19);
                wceVar.R0(objO3);
            }
            tfg tfgVarJ3 = ta20.J(bgbVar, (Function1) objO3);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new b7a((byte) 20);
                wceVar.R0(objO4);
            }
            for (Object obj3 : ta20.J(bgbVar, (Function1) objO4).b) {
                if (((gf00) obj3).e()) {
                    obj2 = obj3;
                    break;
                }
            }
            wcq wcqVar = wcq.Dynamic;
            int i4 = ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 27648;
            int i5 = i3 << 12;
            chj.y(tfgVarJ3, ofyVar, (gf00) obj2, false, wcqVar, z, mf00Var, wceVar, i4 | (458752 & i5) | (i5 & 3670016), 0);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) bgbVar, z, (Object) mf00Var, (Object) ofyVar, i2, (byte) 11);
        }
    }

    public static final void p(final boolean z, final tfg tfgVar, final it20 it20Var, final fu20 fu20Var, rk5 rk5Var, final int i2) {
        final tfg tfgVar2;
        final it20 it20Var2;
        final fu20 fu20Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-809125666);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(it20Var) ? 256 : 128) | (wceVar.h(fu20Var) ? 2048 : 1024);
        if (!wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            tfgVar2 = tfgVar;
            it20Var2 = it20Var;
            fu20Var2 = fu20Var;
            wceVar.w0();
        } else {
            if (!z) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b2 = 0;
                    f6sVarE.d = new Function2(z, tfgVar, it20Var, fu20Var, i2, b2) { // from class: lhb
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ boolean c;
                        public final /* synthetic */ tfg d;
                        public final /* synthetic */ it20 e;
                        public final /* synthetic */ fu20 f;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.b) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(1);
                                    gn1.p(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iI1 = p45.i0(1);
                                    gn1.p(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            it20Var2 = it20Var;
            tfgVar2 = tfgVar;
            boolean z2 = false;
            fu20Var2 = fu20Var;
            boolean z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                Iterator it = tfgVar2.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(isi.X((it20) it.next()));
                }
                objO0 = isg.c0(arrayList);
                wceVar.R0(objO0);
            }
            tfg tfgVar3 = (tfg) objO0;
            if ((i3 & 896) == 256) {
                z2 = true;
            }
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = it20Var2 != null ? new n9g(isi.X(it20Var2).i) : null;
                wceVar.R0(objO1);
            }
            swi.r(tfgVar3, (n9g) objO1, fu20Var2, wceVar, ((i3 >> 3) & 896) | 3072);
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b3 = 1;
            f6sVarE2.d = new Function2(z, tfgVar2, it20Var2, fu20Var2, i2, b3) { // from class: lhb
                public final /* synthetic */ byte b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ tfg d;
                public final /* synthetic */ it20 e;
                public final /* synthetic */ fu20 f;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            gn1.p(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            gn1.p(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(String str, String str2, String str3, String str4, boolean z, tfg tfgVar, Function0 function0, a4e a4eVar, rk5 rk5Var, int i2) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        a4eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1627831705);
        int i3 = i2 | (wceVar.h(str) ? 32 : 16) | (wceVar.h(str2) ? 256 : 128) | (wceVar.h(str3) ? 2048 : 1024) | (wceVar.h(str4) ? 16384 : 8192) | (wceVar.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(tfgVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function0) ? 8388608 : 4194304) | (wceVar.j(a4eVar) ? 67108864 : 33554432);
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            v(str, str2, str3, str4, z, function0, wceVar, (524286 & i3) | ((i3 >> 3) & 3670016));
            j740.b(y05.a, z, null, bpa.e(uq50.o0(400, 0, null, 6), null, 14).a(bpa.f(uq50.o0(400, 200, null, 4), 2)), bpa.l(uq50.o0(500, 0, null, 6), null, 14).a(bpa.g(uq50.o0(200, 0, null, 6), 2)), null, szr.K(1779266315, wceVar, new sbe(tfgVar, a4eVar, (byte) 2)), wceVar, 1600518 | ((i3 >> 12) & SyslogConstants.LOG_ALERT), 18);
            wceVar = wceVar;
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(str, str2, str3, str4, z, tfgVar, function0, a4eVar, i2);
        }
    }

    public static final void r(x8g x8gVar, ufx ufxVar, rk5 rk5Var, int i2) {
        x8g x8gVar2;
        ufx ufxVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2087382981);
        int i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2 | (wceVar.h(ufxVar) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(l7l.b, vy8.d.d(wceVar), pwt.a), y29.D);
            mok mokVarC = rj3.c(jy9.g, false);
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
            x8gVar2 = x8gVar;
            ufxVar2 = ufxVar;
            ofj.p.o(x8gVar2, null, null, m8g.Medium, ufxVar2, wceVar, (i3 & 14) | 3120 | ((i3 << 9) & 57344), 4);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            ufxVar2 = ufxVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new khh(x8gVar2, ufxVar2, i2, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void s(pl10 pl10Var, nnx nnxVar, rk5 rk5Var, int i2) {
        nnxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1865693029);
        int i3 = (wceVar.h(pl10Var) ? 4 : 2) | i2 | (wceVar.h(nnxVar) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ufx ufxVarI = syi.I(nnxVar);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1275673696);
            for (ol10 ol10Var : pl10Var.a.b) {
                float f2 = y29.C;
                o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f2, i5);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
                jk5.j0.getClass();
                Function0 function1 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(function1);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                r(ol10Var.a, ufxVarI, wceVar, i4);
                e78.d(wceVar, phw.r(l7lVar, f2));
                boolean z = i5;
                vlf.u.J(ol10Var.b, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
                wceVar.w(z);
                i4 = 0;
                i5 = z ? 1 : 0;
                ufxVarI = ufxVarI;
                l7lVar = l7lVar;
            }
            wceVar.w(i4);
            wceVar.w(i5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(pl10Var, nnxVar, i2, (byte) 28);
        }
    }

    public static final void t(uj7 uj7Var, f8x f8xVar, rk5 rk5Var, int i2) {
        uj7 uj7Var2;
        byte b2;
        boolean z;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(248559567);
        int i3 = i2 | (wceVar.h(uj7Var) ? 4 : 2) | (wceVar.f(f8xVar.ordinal()) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            float f2 = y29.A;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (f8xVar.isStacked()) {
                wceVar.F0(792168075);
                x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 6);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                u(uj7Var, f8xVar, wceVar, i3 & 126);
                cpy cpyVar = uj7Var.c;
                wceVar.F0(1038755684);
                vlfVar.J(cpyVar, null, null, null, f8xVar.getLabelStyle(), 0, 1, null, null, null, wceVar, 1572864, 942);
                jwo.r(wceVar, false, true, false);
                b2 = 0;
                z = true;
                uj7Var2 = uj7Var;
            } else {
                wceVar.F0(792586575);
                idu iduVarA = hdu.a(al6.b, jy9.n, wceVar, 48);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, l7lVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                uj7Var2 = uj7Var;
                u(uj7Var2, f8xVar, wceVar, i3 & 126);
                cpy cpyVar2 = uj7Var2.c;
                wceVar.F0(1009014363);
                e78.d(wceVar, phw.r(l7lVar, f2));
                vlfVar.J(cpyVar2, null, null, null, f8xVar.getLabelStyle(), 0, 1, null, null, null, wceVar, 1572864, 942);
                z = true;
                b2 = 0;
                jwo.r(wceVar, false, true, false);
            }
            wceVar.w(z);
        } else {
            uj7Var2 = uj7Var;
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wj7(uj7Var2, f8xVar, i2, b2);
        }
    }

    public static final void u(uj7 uj7Var, f8x f8xVar, rk5 rk5Var, int i2) {
        String strC;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2046285540);
        int i3 = (wceVar.h(uj7Var) ? 4 : 2) | i2 | (wceVar.f(f8xVar.ordinal()) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            st7 st7Var = uj7Var.b;
            if (st7Var instanceof qt7) {
                wceVar.F0(-1873099249);
                qt7 qt7Var = (qt7) st7Var;
                String strC2 = qt7Var.a.c(wceVar, 0);
                String strC3 = qt7Var.b.c(wceVar, 0);
                strC = strC2 + qt7Var.c + strC3;
                wceVar.w(false);
            } else {
                if (!(st7Var instanceof rt7)) {
                    throw yjx.p(wceVar, -614613716, false);
                }
                wceVar.F0(-614605259);
                strC = ((rt7) st7Var).a.c(wceVar, 0);
                wceVar.w(false);
            }
            vlf.u.y(dpy.f(strC), null, null, null, f8xVar.getValueStyle(), null, null, 0, 1, null, wceVar, 100663296, 0, 750);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wj7(uj7Var, f8xVar, i2, (byte) 1);
        }
    }

    public static final void v(String str, String str2, String str3, String str4, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        Function0 function1;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-414057800);
        int i3 = i2 | (wceVar2.h(str) ? 32 : 16) | (wceVar2.h(str2) ? 256 : 128) | (wceVar2.h(str3) ? 2048 : 1024) | (wceVar2.h(str4) ? 16384 : 8192) | (wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if ((i2 & 1572864) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function1 = function0;
        }
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar2);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(b.b(l7lVar, (lgl) objO0, null, false, null, null, function1, 28), 24.0f, 16.0f);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar2, 48);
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
            o7l o7lVarN = phw.n(hzg.i(l7lVar, pwt.a), 48.0f);
            pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str4;
            p45.c(pcgVar.a(), null, o7lVarN, null, ofj.g, wceVar2, 1572912, 4024);
            o7l o7lVarE = phw.e(ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
            idu iduVarA2 = hdu.a(al6.h, jy9.l, wceVar2, 6);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            w(sh5.c(wceVar2, o7lVarF2, wa1Var4, 0.7f, true), str, str2, str3, wceVar2, i3 & 8176);
            w5x w5xVarB = ub1.b(z ? 45.0f : 0.0f, uq50.o0(600, 0, null, 6), null, wceVar2, 48, 28);
            tf20 tf20Var = new tf20(ja3Var);
            boolean zH = wceVar2.h(w5xVarB);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new u03(w5xVarB, HttpConstants.CR);
                wceVar2.R0(objO1);
            }
            o7l o7lVarZ = ln1.Z(tf20Var, (Function1) objO1);
            b2p b2pVarO0 = cn3.o0(R.drawable.ic_denali_plus, wceVar2, 0);
            mx8 mx8Var = zfx.a;
            oo3.h(b2pVarO0, null, o7lVarZ, null, null, 0.0f, new ee3(o29.d.d(wceVar2), 5), wceVar2, 56, 56);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) str, (Object) str2, (Object) str3, (Object) str4, z, (Object) function0, i2, (byte) 8);
        }
    }

    public static final void w(uvh uvhVar, String str, String str2, String str3, rk5 rk5Var, int i2) {
        wce wceVar;
        String str4 = str3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-716832384);
        int i3 = i2 | (wceVar2.h(uvhVar) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.h(str2) ? 256 : 128) | (wceVar2.h(str4) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarJ0 = ut3.J0(uvhVar, 0.0f, 0.0f, 8.0f, 0.0f, 11);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(str);
            riy riyVar = riy.Size400;
            mx8 mx8Var = zfx.a;
            vlfVar.y(apyVarF, null, null, l29.d, riyVar, null, null, 2, 2, null, wceVar2, 113270784, 0, 614);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7l.b);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            apy apyVarF2 = dpy.f(str2);
            uiy uiyVar = uiy.Size100;
            o29 o29Var = o29.d;
            vlfVar.I(apyVarF2, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            vlfVar.I(new apy(" • "), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            str4 = str3;
            vlfVar.I(new apy(str4), null, null, o29Var, uiyVar, 2, 1, null, null, null, wceVar2, 1794048, 0, 902);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) uvhVar, (Object) str, (Object) str2, (Object) str4, i2, (byte) 27);
        }
    }

    public static final void x(boolean z, w5x w5xVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        Pair pair;
        Object ui7Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-565371884);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.h(w5xVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new rd1(w5xVar, (byte) 14));
                wceVar.R0(objO0);
            }
            w5x w5xVar2 = (w5x) objO0;
            if (z) {
                mx8 mx8Var = zfx.a;
                pair = new Pair(yx8.d, b29.d);
            } else if (z) {
                k530.a();
                return;
            } else {
                mx8 mx8Var2 = zfx.a;
                pair = new Pair(ey8.d, c29.d);
            }
            Pair pair2 = pair;
            bpy bpyVar = new bpy(R.string.button_save);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new u03(w5xVar, (byte) 9);
                wceVar.R0(objO1);
            }
            o7l o7lVarG0 = ut3.G0(yg8.n(ln1.Z(o7lVar, (Function1) objO1), ((ufx) pair2.b).a(wceVar, 0).a, pwt.a), y29.E, y29.D);
            boolean z3 = z && ((Boolean) w5xVar2.getValue()).booleanValue();
            boolean z4 = (i3 & 896) == 256;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var) {
                ui7Var = new ui7(0, function0, Function0.class, "invoke", "invoke()Ljava/lang/Object;", 0, (byte) 17);
                wceVar.R0(ui7Var);
            } else {
                ui7Var = objO2;
            }
            o7l o7lVarC = b.c(o7lVarG0, z3, null, null, (Function0) ((dfh) ui7Var), 14);
            boolean zH = wceVar.h(bpyVar);
            Object obj = pair2.c;
            boolean zJ = zH | wceVar.j(obj);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new hk3(bpyVar, obj, (byte) 29);
                wceVar.R0(objO3);
            }
            jq6.k(o7lVarC, (Function2) objO3, wceVar, 0, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, (Object) w5xVar, (Object) function0, (Object) o7lVar, i2, (byte) 4);
        }
    }

    public static final void y(uj7 uj7Var, f8x f8xVar, xfx xfxVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1522609430);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(uj7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(f8xVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(xfxVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            st7 st7Var = uj7Var.b;
            if (st7Var instanceof qt7) {
                wceVar.F0(-907691725);
                idu iduVarA = hdu.a(al6.b, jy9.n, wceVar, 48);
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
                qt7 qt7Var = (qt7) st7Var;
                int i4 = i3 & 896;
                c(qt7Var.a.c(wceVar, 0), f8xVar.getValueStyle(), xfxVar, f8xVar.m408getOverflowgIe3tQ8(), wceVar, i4);
                vlf.u.y(dpy.f(String.valueOf(qt7Var.c)), null, null, xfxVar, f8xVar.getValueStyle(), null, null, 0, 0, null, wceVar, (i3 << 3) & 7168, 0, 998);
                wceVar = wceVar;
                c(qt7Var.b.c(wceVar, 0), f8xVar.getValueStyle(), xfxVar, f8xVar.m408getOverflowgIe3tQ8(), wceVar, i4);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                int i5 = i3;
                if (!(st7Var instanceof rt7)) {
                    throw yjx.p(wceVar, 1356191333, false);
                }
                wceVar.F0(-906852896);
                c(((rt7) st7Var).a.c(wceVar, 0), f8xVar.getValueStyle(), xfxVar, f8xVar.m408getOverflowgIe3tQ8(), wceVar, i5 & 896);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) uj7Var, (Object) f8xVar, (Object) xfxVar, i2, (byte) 24);
        }
    }

    public static final void z(Function1 function1, tfg tfgVar, rj7 rj7Var, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1594421824);
        int i3 = (wceVar.h(tfgVar) ? 32 : 16) | i2 | (wceVar.h(rj7Var) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new x87(tfgVar, function1, rj7Var, (byte) 3);
                wceVar.R0(objO0);
            }
            jq6.k(o7lVar, (Function2) objO0, wceVar, 6, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) function1, (Object) tfgVar, (Object) rj7Var, (Object) o7lVar, i2, (byte) 27);
        }
    }
}
