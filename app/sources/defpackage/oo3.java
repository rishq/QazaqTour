package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oo3 implements tl6 {
    public static final f6o b = new f6o(3);
    public static final o230 c = new o230(0.31006f, 0.31616f);
    public static final o230 d = new o230(0.34567f, 0.3585f);
    public static final o230 e = new o230(0.32168f, 0.33767f);
    public static final o230 f = new o230(0.31271f, 0.32902f);
    public static final float[] g = {0.964212f, 1.0f, 0.825188f};
    public static final boolean[] h = new boolean[3];
    public static final zl8 i = new zl8("opentelemetry-trace-span-key");

    public static void A(int i2) {
        if (i2 >= 0) {
            return;
        }
        qfu.e();
    }

    public static void B(x86 x86Var, xci xciVar, w86 w86Var) {
        w86Var.p = -1;
        j76 j76Var = w86Var.N;
        j76 j76Var2 = w86Var.M;
        j76 j76Var3 = w86Var.K;
        j76 j76Var4 = w86Var.L;
        j76 j76Var5 = w86Var.J;
        w86Var.q = -1;
        v86 v86Var = x86Var.U[0];
        v86 v86Var2 = v86.WRAP_CONTENT;
        if (v86Var != v86Var2 && w86Var.U[0] == v86.MATCH_PARENT) {
            int i2 = j76Var5.g;
            int iS = x86Var.s() - j76Var4.g;
            j76Var5.i = xciVar.k(j76Var5);
            j76Var4.i = xciVar.k(j76Var4);
            xciVar.d(j76Var5.i, i2);
            xciVar.d(j76Var4.i, iS);
            w86Var.p = 2;
            w86Var.a0 = i2;
            int i3 = iS - i2;
            w86Var.W = i3;
            int i4 = w86Var.d0;
            if (i3 < i4) {
                w86Var.W = i4;
            }
        }
        if (x86Var.U[1] == v86Var2 || w86Var.U[1] != v86.MATCH_PARENT) {
            return;
        }
        int i5 = j76Var3.g;
        int iM = x86Var.m() - j76Var2.g;
        j76Var3.i = xciVar.k(j76Var3);
        j76Var2.i = xciVar.k(j76Var2);
        xciVar.d(j76Var3.i, i5);
        xciVar.d(j76Var2.i, iM);
        if (w86Var.c0 > 0 || w86Var.i0 == 8) {
            zrw zrwVarK = xciVar.k(j76Var);
            j76Var.i = zrwVarK;
            xciVar.d(zrwVarK, w86Var.c0 + i5);
        }
        w86Var.q = 2;
        w86Var.b0 = i5;
        int i6 = iM - i5;
        w86Var.X = i6;
        int i7 = w86Var.e0;
        if (i6 < i7) {
            w86Var.X = i7;
        }
    }

    public static void C(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void D(String str, boolean z) {
        if (z) {
            return;
        }
        k530.f(str);
    }

    public static float[] E(int i2) {
        return new float[]{(i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255, ((i2 >> 24) & 255) / 255.0f};
    }

    public static final b470 F(ycd ycdVar) {
        ch4.i0.getClass();
        int i2 = bh4.b;
        if (1 >= i2) {
            i2 = 1;
        }
        int i3 = i2 - 1;
        if (ycdVar instanceof gh4) {
            gh4 gh4Var = (gh4) ycdVar;
            im3 im3Var = gh4Var.d;
            ycd ycdVarI = gh4Var.i();
            if (ycdVarI != null) {
                int i4 = gh4Var.c;
                if (i4 != -3 && i4 != -2 && i4 != 0) {
                    i3 = i4;
                } else if (im3Var != im3.SUSPEND || i4 == 0) {
                    i3 = 0;
                }
                return new b470(i3, im3Var, ycdVarI, gh4Var.b);
            }
        }
        return new b470(i3, im3.SUSPEND, ycdVar, h.b);
    }

    public static kuk G(String str, Iterable iterable) {
        juk jukVar;
        iterable.getClass();
        ymw ymwVar = new ymw();
        Iterator it = iterable.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            jukVar = juk.b;
            if (!zHasNext) {
                break;
            }
            kuk kukVar = (kuk) it.next();
            if (kukVar != jukVar) {
                if (kukVar instanceof dd4) {
                    oz4.x(ymwVar, ((dd4) kukVar).c);
                } else {
                    ymwVar.add(kukVar);
                }
            }
        }
        int i2 = ymwVar.b;
        if (i2 != 0) {
            return i2 != 1 ? new dd4(str, (kuk[]) ymwVar.toArray(new kuk[0])) : (kuk) ymwVar.get(0);
        }
        return jukVar;
    }

    public static final boolean H(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static final boolean I(long j, long j2) {
        return j == j2;
    }

    public static final io6 J(Executor executor) {
        io6 io6Var;
        ni9 ni9Var = executor instanceof ni9 ? (ni9) executor : null;
        return (ni9Var == null || (io6Var = ni9Var.b) == null) ? new m0b(executor) : io6Var;
    }

    public static final Float K(Object obj, Map map) {
        Object next;
        Iterator it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    public static Object L(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return q6c.f(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final int M(o52 o52Var, Object obj, int i2) {
        int i3 = o52Var.d;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iM = ln1.m(i3, i2, o52Var.b);
            if (iM < 0 || Intrinsics.f(obj, o52Var.c[iM])) {
                return iM;
            }
            int i4 = iM + 1;
            while (i4 < i3 && o52Var.b[i4] == i2) {
                if (Intrinsics.f(obj, o52Var.c[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iM - 1; i5 >= 0 && o52Var.b[i5] == i2; i5--) {
                if (Intrinsics.f(obj, o52Var.c[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            b31.c();
            return 0;
        }
    }

    public static mos N(fw3 fw3Var, Function0 function0) {
        if (function0 != null) {
            return new mos(fw3Var, function0);
        }
        k530.l("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
        return null;
    }

    public static final n7l O(wt8 wt8Var, int i2) {
        n7l n7lVar = ((n7l) wt8Var).b.g;
        if (n7lVar == null || (n7lVar.e & i2) == 0) {
            return null;
        }
        while (n7lVar != null) {
            int i3 = n7lVar.d;
            if ((i3 & 2) != 0) {
                return null;
            }
            if ((i3 & i2) != 0) {
                return n7lVar;
            }
            n7lVar = n7lVar.g;
        }
        return null;
    }

    public static final uhl P(rk5 rk5Var, Object obj, Function2 function2) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(obj, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        Unit unit = Unit.a;
        boolean zJ = wceVar.j(function2);
        Object objO1 = wceVar.o0();
        if (zJ || objO1 == pk5Var) {
            objO1 = new qqw(function2, uhlVar, null, (byte) 0);
            wceVar.R0(objO1);
        }
        isg.k(wceVar, unit, (Function2) objO1);
        return uhlVar;
    }

    public static v2l R(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            k530.n("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j2; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    v2l v2lVar = new v2l();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    v2lVar.e = byteBufferDuplicate;
                    v2lVar.b = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    v2lVar.c = i7;
                    v2lVar.d = ((ByteBuffer) v2lVar.e).getShort(i7);
                    return v2lVar;
                }
            }
        }
        k530.n("Cannot read metadata.");
        return null;
    }

    public static final rew S(CoroutineContext coroutineContext, Function2 function2) {
        if (coroutineContext.get(hct.j) == null) {
            return new rew(new ueu(coroutineContext, function2), (byte) 0);
        }
        bwm.s(coroutineContext, "Single context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had ");
        return null;
    }

    public static final e1s T(ycd ycdVar, to6 to6Var, j5w j5wVar) {
        b470 b470VarF = F(ycdVar);
        m4w m4wVarB = cn1.b(1, b470VarF.a, (im3) b470VarF.c);
        return new e1s(m4wVarB, ln1.e0(to6Var, (CoroutineContext) b470VarF.d, Intrinsics.f(j5wVar, i5w.a) ? yo6.DEFAULT : yo6.UNDISPATCHED, new ffd(j5wVar, (ycd) b470VarF.b, m4wVarB, cn1.i, null)));
    }

    public static final g1s U(ycd ycdVar, to6 to6Var, j5w j5wVar, Object obj) {
        b470 b470VarF = F(ycdVar);
        e6x e6xVarO = al6.O(obj);
        return new g1s(e6xVarO, ln1.e0(to6Var, (CoroutineContext) b470VarF.d, Intrinsics.f(j5wVar, i5w.a) ? yo6.DEFAULT : yo6.UNDISPATCHED, new ffd(j5wVar, (ycd) b470VarF.b, e6xVarO, obj, null)));
    }

    public static final Bitmap.Config V(int i2) {
        if (i2 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i2 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i2 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i2 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i2 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static String W(long j) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3)) {
            return "CornerRadius.circular(" + eg4.W(Float.intBitsToFloat(i2)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        return "CornerRadius.elliptical(" + eg4.W(Float.intBitsToFloat(i2)) + ", " + eg4.W(Float.intBitsToFloat(i3)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public static final void a(pp00 pp00Var, o7l o7lVar, Function1 function1, zy zyVar, Function1 function2, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        Function1 function3;
        wce wceVar;
        qc1 qc1Var;
        SnapshotStateList snapshotStateList;
        qc1 qc1Var2;
        cp00 cp00VarN;
        pp00 pp00Var2 = pp00Var;
        Function1 function4 = function1;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(511725103);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(pp00Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(zyVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        gh5 gh5Var2 = gh5Var;
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(gh5Var2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            huh huhVar = (huh) wceVar2.n(lm5.n);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new qc1(pp00Var2, zyVar, huhVar);
                wceVar2.R0(objO0);
            }
            qc1 qc1Var3 = (qc1) objO0;
            boolean z2 = i4 == 4;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = al6.u0(pp00Var2.a.j0());
                wceVar2.R0(objO1);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objO1;
            boolean z3 = i4 == 4;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                long[] jArr = juu.a;
                objO2 = new nhl();
                wceVar2.R0(objO2);
            }
            nhl nhlVar = (nhl) objO2;
            df1 df1Var = pp00Var2.a;
            uhl uhlVar = pp00Var2.d;
            if (!snapshotStateList2.contains(df1Var.j0())) {
                snapshotStateList2.clear();
                snapshotStateList2.add(df1Var.j0());
            }
            nqw nqwVar = (nqw) uhlVar;
            if (Intrinsics.f(df1Var.j0(), nqwVar.getValue())) {
                if (snapshotStateList2.size() != 1 || !Intrinsics.f(snapshotStateList2.get(0), df1Var.j0())) {
                    snapshotStateList2.clear();
                    snapshotStateList2.add(df1Var.j0());
                }
                if (nhlVar.e != 1 || nhlVar.c(df1Var.j0())) {
                    nhlVar.a();
                }
                qc1Var3.b = zyVar;
                qc1Var3.c = huhVar;
            }
            if (!Intrinsics.f(df1Var.j0(), nqwVar.getValue()) && !snapshotStateList2.contains(nqwVar.getValue())) {
                ListIterator listIterator = snapshotStateList2.listIterator();
                int i5 = 0;
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!ueiVar.hasNext()) {
                        i5 = -1;
                        break;
                    } else {
                        if (Intrinsics.f(function2.invoke(ueiVar.next()), function2.invoke(nqwVar.getValue()))) {
                            break;
                        }
                        i5++;
                        listIterator = listIterator2;
                    }
                }
                if (i5 == -1) {
                    snapshotStateList2.add(nqwVar.getValue());
                } else {
                    snapshotStateList2.set(i5, nqwVar.getValue());
                }
            }
            if (nhlVar.c(nqwVar.getValue()) && nhlVar.c(df1Var.j0())) {
                wceVar2.F0(1968995539);
                wceVar2.C();
                function3 = function4;
                qc1Var = qc1Var3;
            } else {
                wceVar2.F0(1966410449);
                nhlVar.a();
                int size = snapshotStateList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = snapshotStateList2.get(i6);
                    qc1 qc1Var4 = qc1Var3;
                    nhlVar.l(obj, szr.K(-23915175, wceVar2, new ec1(pp00Var2, obj, function4, qc1Var4, snapshotStateList2, gh5Var2)));
                    qc1Var3 = qc1Var4;
                    i6++;
                    function4 = function4;
                    pp00Var2 = pp00Var;
                    gh5Var2 = gh5Var;
                }
                function3 = function4;
                qc1Var = qc1Var3;
                wceVar2.C();
            }
            boolean zH = wceVar2.h(pp00Var.f()) | wceVar2.h(qc1Var);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = (ei6) function3.invoke(qc1Var);
                wceVar2.R0(objO3);
            }
            ei6 ei6Var = (ei6) objO3;
            pp00 pp00Var3 = qc1Var.a;
            boolean zH2 = wceVar2.h(qc1Var);
            Object objO4 = wceVar2.o0();
            if (zH2 || objO4 == pk5Var) {
                objO4 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            uhl uhlVarN0 = al6.N0(ei6Var.d, wceVar2);
            if (Intrinsics.f(pp00Var3.a.j0(), ((nqw) pp00Var3.d).getValue())) {
                uhlVar2.setValue(Boolean.FALSE);
            } else if (uhlVarN0.getValue() != null) {
                uhlVar2.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
            o7l o7lVarJ = l7l.b;
            if (zBooleanValue) {
                wceVar2.F0(1353077497);
                qc1 qc1Var5 = qc1Var;
                snapshotStateList = snapshotStateList2;
                wceVar = wceVar2;
                qc1Var2 = qc1Var5;
                cp00VarN = hzg.n(qc1Var5.a, szr.l, null, wceVar, 0, 2);
                boolean zH3 = wceVar.h(cp00VarN);
                Object objO5 = wceVar.o0();
                if (zH3 || objO5 == pk5Var) {
                    thw thwVar = (thw) uhlVarN0.getValue();
                    if (thwVar == null || thwVar.a) {
                        o7lVarJ = hzg.j(o7lVarJ);
                    }
                    wceVar.R0(o7lVarJ);
                    objO5 = o7lVarJ;
                }
                o7lVarJ = (o7l) objO5;
                wceVar.C();
            } else {
                snapshotStateList = snapshotStateList2;
                wceVar = wceVar2;
                qc1Var2 = qc1Var;
                wceVar.F0(1353343539);
                wceVar.C();
                cp00VarN = null;
                qc1Var2.f = null;
            }
            o7l o7lVarD = o7lVar.d(o7lVarJ.d(new kc1(cp00VarN, uhlVarN0, qc1Var2)));
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new hc1(qc1Var2);
                wceVar.R0(objO6);
            }
            hc1 hc1Var = (hc1) objO6;
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, hc1Var, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-860173498);
            int size2 = snapshotStateList.size();
            int i7 = 0;
            while (i7 < size2) {
                SnapshotStateList snapshotStateList3 = snapshotStateList;
                Object obj2 = snapshotStateList3.get(i7);
                wceVar.A0(-2026002954, function2.invoke(obj2));
                Function2 function5 = (Function2) nhlVar.g(obj2);
                if (function5 == null) {
                    wceVar.F0(1618454323);
                    wceVar.C();
                } else {
                    wceVar.F0(-2026001778);
                    function5.invoke(wceVar, 0);
                    wceVar.C();
                }
                wceVar.y();
                i7++;
                snapshotStateList = snapshotStateList3;
            }
            wceVar.C();
            wceVar.z();
        } else {
            function3 = function4;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fc1(pp00Var, o7lVar, function3, zyVar, function2, gh5Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void b(Object obj, o7l o7lVar, Function1 function1, zy zyVar, String str, Function1 function2, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        Function1 function3;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        int i11;
        boolean z;
        zy zyVar2;
        Function1 function4;
        o7l o7lVar3;
        Function1 function5;
        String str3;
        f6s f6sVarE;
        o7l o7lVar4;
        pk5 pk5Var;
        Function1 function6;
        Function1 function7;
        Object objO0;
        Object objO1;
        int i12;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1501828832);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i13 = i3 & 2;
        if (i13 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function3 = function1;
                    if (wceVar.j(function3)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 3072;
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        str2 = str;
                        if (wceVar.h(str2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i7 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(function2)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i7 |= i11;
                        }
                        if ((1572864 & i2) == 0) {
                            if (wceVar.j(gh5Var)) {
                                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i12 = 524288;
                            }
                            i7 |= i12;
                        }
                        if ((599187 & i7) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i7 & 1, z)) {
                            if (i13 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            pk5Var = qk5.a;
                            if (i5 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = qa0.u;
                                    wceVar.R0(objO1);
                                }
                                function6 = (Function1) objO1;
                            } else {
                                function6 = function3;
                            }
                            ka3 ka3Var = jy9.c;
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = qa0.v;
                                    wceVar.R0(objO0);
                                }
                                function7 = (Function1) objO0;
                            } else {
                                function7 = function2;
                            }
                            int i14 = i7 >> 3;
                            Function1 function8 = function7;
                            a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var, function8, gh5Var, wceVar, (i7 & 8176) | (57344 & i14) | (i14 & 458752));
                            o7lVar3 = o7lVar4;
                            function5 = function6;
                            zyVar2 = ka3Var;
                            function4 = function8;
                        } else {
                            wceVar.w0();
                            zyVar2 = zyVar;
                            function4 = function2;
                            o7lVar3 = o7lVar2;
                            function5 = function3;
                        }
                        str3 = str2;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                        }
                    }
                    i7 |= 196608;
                    if ((1572864 & i2) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i7 |= i12;
                    }
                    if ((599187 & i7) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i7 & 1, z)) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = qa0.u;
                                wceVar.R0(objO1);
                            }
                            function6 = (Function1) objO1;
                        } else {
                            function6 = function3;
                        }
                        ka3 ka3Var2 = jy9.c;
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qa0.v;
                                wceVar.R0(objO0);
                            }
                            function7 = (Function1) objO0;
                        } else {
                            function7 = function2;
                        }
                        int i15 = i7 >> 3;
                        Function1 function9 = function7;
                        a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var2, function9, gh5Var, wceVar, (i7 & 8176) | (57344 & i15) | (i15 & 458752));
                        o7lVar3 = o7lVar4;
                        function5 = function6;
                        zyVar2 = ka3Var2;
                        function4 = function9;
                    } else {
                        wceVar.w0();
                        zyVar2 = zyVar;
                        function4 = function2;
                        o7lVar3 = o7lVar2;
                        function5 = function3;
                    }
                    str3 = str2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                    }
                }
                i7 = i4 | 27648;
                str2 = str;
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i7 |= i11;
                    }
                    if ((1572864 & i2) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i7 |= i12;
                    }
                    if ((599187 & i7) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i7 & 1, z)) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = qa0.u;
                                wceVar.R0(objO1);
                            }
                            function6 = (Function1) objO1;
                        } else {
                            function6 = function3;
                        }
                        ka3 ka3Var3 = jy9.c;
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qa0.v;
                                wceVar.R0(objO0);
                            }
                            function7 = (Function1) objO0;
                        } else {
                            function7 = function2;
                        }
                        int i16 = i7 >> 3;
                        Function1 function10 = function7;
                        a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var3, function10, gh5Var, wceVar, (i7 & 8176) | (57344 & i16) | (i16 & 458752));
                        o7lVar3 = o7lVar4;
                        function5 = function6;
                        zyVar2 = ka3Var3;
                        function4 = function10;
                    } else {
                        wceVar.w0();
                        zyVar2 = zyVar;
                        function4 = function2;
                        o7lVar3 = o7lVar2;
                        function5 = function3;
                    }
                    str3 = str2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                    }
                }
                i7 |= 196608;
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var4 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i17 = i7 >> 3;
                    Function1 function11 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var4, function11, gh5Var, wceVar, (i7 & 8176) | (57344 & i17) | (i17 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var4;
                    function4 = function11;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i4 |= 384;
            function3 = function1;
            i7 = i4 | 3072;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    str2 = str;
                    if (wceVar.h(str2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i7 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i7 |= i11;
                    }
                    if ((1572864 & i2) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i7 |= i12;
                    }
                    if ((599187 & i7) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i7 & 1, z)) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = qa0.u;
                                wceVar.R0(objO1);
                            }
                            function6 = (Function1) objO1;
                        } else {
                            function6 = function3;
                        }
                        ka3 ka3Var5 = jy9.c;
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qa0.v;
                                wceVar.R0(objO0);
                            }
                            function7 = (Function1) objO0;
                        } else {
                            function7 = function2;
                        }
                        int i18 = i7 >> 3;
                        Function1 function12 = function7;
                        a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var5, function12, gh5Var, wceVar, (i7 & 8176) | (57344 & i18) | (i18 & 458752));
                        o7lVar3 = o7lVar4;
                        function5 = function6;
                        zyVar2 = ka3Var5;
                        function4 = function12;
                    } else {
                        wceVar.w0();
                        zyVar2 = zyVar;
                        function4 = function2;
                        o7lVar3 = o7lVar2;
                        function5 = function3;
                    }
                    str3 = str2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                    }
                }
                i7 |= 196608;
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var6 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i19 = i7 >> 3;
                    Function1 function13 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var6, function13, gh5Var, wceVar, (i7 & 8176) | (57344 & i19) | (i19 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var6;
                    function4 = function13;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i7 = i4 | 27648;
            str2 = str;
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i11;
                }
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var7 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i110 = i7 >> 3;
                    Function1 function14 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var7, function14, gh5Var, wceVar, (i7 & 8176) | (57344 & i110) | (i110 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var7;
                    function4 = function14;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i7 |= 196608;
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i7 |= i12;
            }
            if ((599187 & i7) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = qa0.u;
                        wceVar.R0(objO1);
                    }
                    function6 = (Function1) objO1;
                } else {
                    function6 = function3;
                }
                ka3 ka3Var8 = jy9.c;
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qa0.v;
                        wceVar.R0(objO0);
                    }
                    function7 = (Function1) objO0;
                } else {
                    function7 = function2;
                }
                int i111 = i7 >> 3;
                Function1 function15 = function7;
                a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var8, function15, gh5Var, wceVar, (i7 & 8176) | (57344 & i111) | (i111 & 458752));
                o7lVar3 = o7lVar4;
                function5 = function6;
                zyVar2 = ka3Var8;
                function4 = function15;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                function4 = function2;
                o7lVar3 = o7lVar2;
                function5 = function3;
            }
            str3 = str2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function3 = function1;
                if (wceVar.j(function3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i4 | 3072;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    str2 = str;
                    if (wceVar.h(str2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i7 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function2)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i7 |= i11;
                    }
                    if ((1572864 & i2) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i7 |= i12;
                    }
                    if ((599187 & i7) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i7 & 1, z)) {
                        if (i13 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = qa0.u;
                                wceVar.R0(objO1);
                            }
                            function6 = (Function1) objO1;
                        } else {
                            function6 = function3;
                        }
                        ka3 ka3Var9 = jy9.c;
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qa0.v;
                                wceVar.R0(objO0);
                            }
                            function7 = (Function1) objO0;
                        } else {
                            function7 = function2;
                        }
                        int i112 = i7 >> 3;
                        Function1 function16 = function7;
                        a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var9, function16, gh5Var, wceVar, (i7 & 8176) | (57344 & i112) | (i112 & 458752));
                        o7lVar3 = o7lVar4;
                        function5 = function6;
                        zyVar2 = ka3Var9;
                        function4 = function16;
                    } else {
                        wceVar.w0();
                        zyVar2 = zyVar;
                        function4 = function2;
                        o7lVar3 = o7lVar2;
                        function5 = function3;
                    }
                    str3 = str2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                    }
                }
                i7 |= 196608;
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var10 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i113 = i7 >> 3;
                    Function1 function17 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var10, function17, gh5Var, wceVar, (i7 & 8176) | (57344 & i113) | (i113 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var10;
                    function4 = function17;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i7 = i4 | 27648;
            str2 = str;
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i11;
                }
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var11 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i114 = i7 >> 3;
                    Function1 function18 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var11, function18, gh5Var, wceVar, (i7 & 8176) | (57344 & i114) | (i114 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var11;
                    function4 = function18;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i7 |= 196608;
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i7 |= i12;
            }
            if ((599187 & i7) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = qa0.u;
                        wceVar.R0(objO1);
                    }
                    function6 = (Function1) objO1;
                } else {
                    function6 = function3;
                }
                ka3 ka3Var12 = jy9.c;
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qa0.v;
                        wceVar.R0(objO0);
                    }
                    function7 = (Function1) objO0;
                } else {
                    function7 = function2;
                }
                int i115 = i7 >> 3;
                Function1 function19 = function7;
                a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var12, function19, gh5Var, wceVar, (i7 & 8176) | (57344 & i115) | (i115 & 458752));
                o7lVar3 = o7lVar4;
                function5 = function6;
                zyVar2 = ka3Var12;
                function4 = function19;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                function4 = function2;
                o7lVar3 = o7lVar2;
                function5 = function3;
            }
            str3 = str2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
            }
        }
        i4 |= 384;
        function3 = function1;
        i7 = i4 | 3072;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                str2 = str;
                if (wceVar.h(str2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i7 |= i9;
            }
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i11;
                }
                if ((1572864 & i2) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i7 |= i12;
                }
                if ((599187 & i7) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i13 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = qa0.u;
                            wceVar.R0(objO1);
                        }
                        function6 = (Function1) objO1;
                    } else {
                        function6 = function3;
                    }
                    ka3 ka3Var13 = jy9.c;
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qa0.v;
                            wceVar.R0(objO0);
                        }
                        function7 = (Function1) objO0;
                    } else {
                        function7 = function2;
                    }
                    int i116 = i7 >> 3;
                    Function1 function110 = function7;
                    a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var13, function110, gh5Var, wceVar, (i7 & 8176) | (57344 & i116) | (i116 & 458752));
                    o7lVar3 = o7lVar4;
                    function5 = function6;
                    zyVar2 = ka3Var13;
                    function4 = function110;
                } else {
                    wceVar.w0();
                    zyVar2 = zyVar;
                    function4 = function2;
                    o7lVar3 = o7lVar2;
                    function5 = function3;
                }
                str3 = str2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
                }
            }
            i7 |= 196608;
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i7 |= i12;
            }
            if ((599187 & i7) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = qa0.u;
                        wceVar.R0(objO1);
                    }
                    function6 = (Function1) objO1;
                } else {
                    function6 = function3;
                }
                ka3 ka3Var14 = jy9.c;
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qa0.v;
                        wceVar.R0(objO0);
                    }
                    function7 = (Function1) objO0;
                } else {
                    function7 = function2;
                }
                int i117 = i7 >> 3;
                Function1 function111 = function7;
                a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var14, function111, gh5Var, wceVar, (i7 & 8176) | (57344 & i117) | (i117 & 458752));
                o7lVar3 = o7lVar4;
                function5 = function6;
                zyVar2 = ka3Var14;
                function4 = function111;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                function4 = function2;
                o7lVar3 = o7lVar2;
                function5 = function3;
            }
            str3 = str2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
            }
        }
        i7 = i4 | 27648;
        str2 = str;
        i10 = i3 & 32;
        if (i10 != 0) {
            if ((196608 & i2) == 0) {
                if (wceVar.j(function2)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i11;
            }
            if ((1572864 & i2) == 0) {
                if (wceVar.j(gh5Var)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i7 |= i12;
            }
            if ((599187 & i7) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i13 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = qa0.u;
                        wceVar.R0(objO1);
                    }
                    function6 = (Function1) objO1;
                } else {
                    function6 = function3;
                }
                ka3 ka3Var15 = jy9.c;
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qa0.v;
                        wceVar.R0(objO0);
                    }
                    function7 = (Function1) objO0;
                } else {
                    function7 = function2;
                }
                int i118 = i7 >> 3;
                Function1 function112 = function7;
                a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var15, function112, gh5Var, wceVar, (i7 & 8176) | (57344 & i118) | (i118 & 458752));
                o7lVar3 = o7lVar4;
                function5 = function6;
                zyVar2 = ka3Var15;
                function4 = function112;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                function4 = function2;
                o7lVar3 = o7lVar2;
                function5 = function3;
            }
            str3 = str2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
            }
        }
        i7 |= 196608;
        if ((1572864 & i2) == 0) {
            if (wceVar.j(gh5Var)) {
                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i12 = 524288;
            }
            i7 |= i12;
        }
        if ((599187 & i7) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            if (i13 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            pk5Var = qk5.a;
            if (i5 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = qa0.u;
                    wceVar.R0(objO1);
                }
                function6 = (Function1) objO1;
            } else {
                function6 = function3;
            }
            ka3 ka3Var16 = jy9.c;
            if (i8 != 0) {
                str2 = "AnimatedContent";
            }
            if (i10 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qa0.v;
                    wceVar.R0(objO0);
                }
                function7 = (Function1) objO0;
            } else {
                function7 = function2;
            }
            int i119 = i7 >> 3;
            Function1 function113 = function7;
            a(hzg.f0(obj, str2, wceVar, (i7 & 14) | ((i7 >> 9) & SyslogConstants.LOG_ALERT), 0), o7lVar4, function6, ka3Var16, function113, gh5Var, wceVar, (i7 & 8176) | (57344 & i119) | (i119 & 458752));
            o7lVar3 = o7lVar4;
            function5 = function6;
            zyVar2 = ka3Var16;
            function4 = function113;
        } else {
            wceVar.w0();
            zyVar2 = zyVar;
            function4 = function2;
            o7lVar3 = o7lVar2;
            function5 = function3;
        }
        str3 = str2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zb1(obj, o7lVar3, function5, zyVar2, str3, function4, gh5Var, i2, i3);
        }
    }

    public static final void c(nf5 nf5Var, final SnapshotStateList snapshotStateList, final int i2, o7l o7lVar, rk5 rk5Var, int i3) {
        int i4;
        snapshotStateList.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(346591211);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(nf5Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.h(snapshotStateList) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.f(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            final boolean zContains = snapshotStateList.contains(Integer.valueOf(i2));
            boolean zI = ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.i(zContains) | ((i4 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new Function0() { // from class: df5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        SnapshotStateList snapshotStateList2 = snapshotStateList;
                        boolean z = zContains;
                        int i5 = i2;
                        if (z) {
                            snapshotStateList2.remove(Integer.valueOf(i5));
                        } else {
                            snapshotStateList2.add(Integer.valueOf(i5));
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            d(nf5Var, zContains, (Function0) objO0, o7lVar, wceVar, i4 & 7182);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2((byte) 1, i2, i3, o7lVar, (Object) nf5Var, (Object) snapshotStateList);
        }
    }

    public static final void d(nf5 nf5Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        boolean z2;
        Function0 function1;
        nf5Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1390525039);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(nf5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            z2 = z;
            i3 |= wceVar.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int iX = jg3.x(nf5Var);
            if (iX == 0) {
                wceVar.F0(-559723751);
                o7l o7lVarT = e78.T(o7lVar, "CompletedBadge.Root");
                owt owtVar = pwt.a;
                zsr zsrVar = new zsr(50.0f);
                o7l o7lVarN = yg8.n(o7lVarT, py8.d.d(wceVar), new owt(zsrVar, zsrVar, zsrVar, zsrVar));
                if (function0 != null) {
                    wceVar.F0(-909899264);
                    wceVar.F0(346268793);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar = (lgl) objO0;
                    if (function0 == null) {
                        wceVar.F0(-817612441);
                        Object objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = bw2.e;
                            wceVar.R0(objO1);
                        }
                        wceVar.C();
                        function1 = (Function0) objO1;
                    } else {
                        wceVar.F0(2051835046);
                        wceVar.C();
                        function1 = function0;
                    }
                    o7lVarN = androidx.compose.foundation.b.b(o7lVarN, lglVar, null, false, null, null, function1, 28);
                    wceVar.C();
                    wceVar.C();
                } else {
                    wceVar.F0(-909878525);
                    wceVar.C();
                }
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.N());
                q2q q2qVarP = wceVar.P();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                ofj.p.o(new w8g(((lf5) nf5Var).getIcon()), "Completed Badge Icon", ut3.F0(l7l.b, 8.0f), m8g.Small, l29.d, wceVar, 28080, 0);
                j740.f(z2, null, bpa.b(null, 13).a(bpa.f(null, 3)), bpa.i(null, 13).a(bpa.g(null, 3)), null, szr.K(-1933227171, wceVar, new uu1(nf5Var, (byte) 8)), wceVar, 1600518 | (i3 & SyslogConstants.LOG_ALERT), 18);
                wceVar.z();
                wceVar.C();
            } else {
                if (iX != 1) {
                    wceVar.F0(-559726091);
                    wceVar.C();
                    k530.a();
                    return;
                }
                wceVar.F0(-559651883);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cf5(nf5Var, z, function0, o7lVar, i2, (byte) 0);
        }
    }

    public static final void e(pd9 pd9Var, rk5 rk5Var, int i2) {
        SnapshotStateList snapshotStateList;
        pd9 pd9Var2 = pd9Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(294589392);
        byte b2 = 3;
        if ((((wceVar.j(pd9Var2) ? 4 : 2) | i2) & 3) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            fju fjuVarO = e78.O(wceVar);
            uhl uhlVarD0 = ut3.d0(pd9Var2.b().e, wceVar, 0);
            Object obj = (Collection) ((List) uhlVarD0.getValue());
            boolean zBooleanValue = ((Boolean) wceVar.n(jog.a)).booleanValue();
            boolean zH = wceVar.h(obj);
            Object objO0 = wceVar.o0();
            Object obj2 = qk5.a;
            Object obj3 = objO0;
            if (zH || objO0 == obj2) {
                SnapshotStateList snapshotStateList2 = new SnapshotStateList();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) obj) {
                    if (zBooleanValue ? true : ((nml) obj4).i.e().d.isAtLeast(k7i.STARTED)) {
                        arrayList.add(obj4);
                    }
                }
                snapshotStateList2.addAll(arrayList);
                wceVar.R0(snapshotStateList2);
                obj3 = snapshotStateList2;
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj3;
            l(snapshotStateList3, (List) uhlVarD0.getValue(), wceVar, 0);
            uhl uhlVarD1 = ut3.d0(pd9Var2.b().f, wceVar, 0);
            Object objO1 = wceVar.o0();
            if (objO1 == obj2) {
                objO1 = new SnapshotStateList();
                wceVar.R0(objO1);
            }
            SnapshotStateList snapshotStateList4 = (SnapshotStateList) objO1;
            wceVar.F0(-367418626);
            ListIterator listIterator = snapshotStateList3.listIterator();
            while (true) {
                uei ueiVar = (uei) listIterator;
                if (!ueiVar.hasNext()) {
                    break;
                }
                nml nmlVar = (nml) ueiVar.next();
                enl enlVar = nmlVar.c;
                enlVar.getClass();
                od9 od9Var = (od9) enlVar;
                boolean zJ = wceVar.j(pd9Var2) | wceVar.j(nmlVar);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == obj2) {
                    objO2 = new sb1(pd9Var2, nmlVar, b2);
                    wceVar.R0(objO2);
                }
                dl5.j((Function0) objO2, od9Var.p(), szr.K(1129586364, wceVar, new ld9(nmlVar, pd9Var2, fjuVarO, snapshotStateList4, od9Var)), wceVar, 384, 0);
                pd9Var2 = pd9Var2;
                fjuVarO = fjuVarO;
                snapshotStateList4 = snapshotStateList4;
            }
            pd9 pd9Var3 = pd9Var2;
            SnapshotStateList snapshotStateList5 = snapshotStateList4;
            wceVar.C();
            Set set = (Set) uhlVarD1.getValue();
            boolean zH2 = wceVar.h(uhlVarD1) | wceVar.j(pd9Var3);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == obj2) {
                pd9Var2 = pd9Var3;
                snapshotStateList = snapshotStateList5;
                Object md9Var = new md9(uhlVarD1, pd9Var2, snapshotStateList, null, (byte) 0);
                wceVar.R0(md9Var);
                objO3 = md9Var;
            } else {
                pd9Var2 = pd9Var3;
                snapshotStateList = snapshotStateList5;
            }
            isg.m(set, snapshotStateList, (Function2) objO3, wceVar);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zi5(pd9Var2, i2);
        }
    }

    public static final /* synthetic */ GesturesSettings f(y31 y31Var) {
        gle gleVar = new gle();
        y31Var.invoke(gleVar);
        return gleVar.a();
    }

    public static final void g(reg regVar, String str, o7l o7lVar, ee3 ee3Var, rk5 rk5Var, int i2, int i3) {
        ka3 ka3Var = jy9.g;
        yh6 yh6Var = ofj.h;
        if ((i3 & 64) != 0) {
            ee3Var = null;
        }
        h(lpy.c(regVar, rk5Var), str, o7lVar, ka3Var, yh6Var, 1.0f, ee3Var, rk5Var, (i2 & SyslogConstants.LOG_ALERT) | 8 | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2), 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0106  */
    /* JADX WARN: Code duplicated, block: B:101:0x0108  */
    /* JADX WARN: Code duplicated, block: B:104:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0111  */
    /* JADX WARN: Code duplicated, block: B:107:0x0124  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0170  */
    /* JADX WARN: Code duplicated, block: B:116:0x0199  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00df  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:98:0x00fa  */
    public static final void h(final b2p b2pVar, final String str, o7l o7lVar, zy zyVar, zh6 zh6Var, float f2, wz4 wz4Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        zy zyVar2;
        int i6;
        int i7;
        zh6 zh6Var2;
        int i8;
        int i9;
        float f3;
        int i10;
        int i11;
        wz4 wz4Var2;
        int i12;
        int i13;
        byte b2;
        boolean z;
        final o7l o7lVar3;
        final zy zyVar3;
        final zh6 zh6Var3;
        final float f4;
        final wz4 wz4Var3;
        f6s f6sVarE;
        o7l o7lVarC;
        o7l o7lVar4;
        zh6 zh6Var4;
        float f5;
        wz4 wz4Var4;
        pk5 pk5Var;
        Object objO0;
        vuh vuhVar;
        boolean z2;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1142754848);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(b2pVar) : wceVar.j(b2pVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        int i14 = i3 & 4;
        if (i14 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    zyVar2 = zyVar;
                    if (wceVar.h(zyVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        zh6Var2 = zh6Var;
                        if (wceVar.h(zh6Var2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            f3 = f2;
                            if (wceVar.e(f3)) {
                                i10 = 131072;
                            } else {
                                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 64;
                        if (i11 != 0) {
                            if ((1572864 & i2) == 0) {
                                wz4Var2 = wz4Var;
                                if (wceVar.h(wz4Var2)) {
                                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i12 = 524288;
                                }
                                i4 |= i12;
                            }
                            i13 = i4;
                            b2 = 1;
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i13 & 1, z)) {
                                o7lVarC = l7l.b;
                                if (i14 != 0) {
                                    o7lVar4 = o7lVarC;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                if (i5 != 0) {
                                    zyVar2 = jy9.g;
                                }
                                if (i7 != 0) {
                                    zh6Var4 = ofj.h;
                                } else {
                                    zh6Var4 = zh6Var2;
                                }
                                if (i9 != 0) {
                                    f5 = 1.0f;
                                } else {
                                    f5 = f3;
                                }
                                if (i11 != 0) {
                                    wz4Var4 = null;
                                } else {
                                    wz4Var4 = wz4Var2;
                                }
                                pk5Var = qk5.a;
                                if (str != null) {
                                    wceVar.F0(1899222916);
                                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    objO1 = wceVar.o0();
                                    if (z2 || objO1 == pk5Var) {
                                        objO1 = new to4(str, b2);
                                        wceVar.R0(objO1);
                                    }
                                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                    wceVar.C();
                                } else {
                                    wceVar.F0(1899381698);
                                    wceVar.C();
                                }
                                o7l o7lVarJ = hzg.j(o7lVar4.d(o7lVarC));
                                o7l o7lVar5 = o7lVar4;
                                zy zyVar4 = zyVar2;
                                o7l o7lVarW0 = al6.w0(o7lVarJ, b2pVar, zyVar4, zh6Var4, f5, wz4Var4, 2);
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = qj3.f;
                                    wceVar.R0(objO0);
                                }
                                mok mokVar = (mok) objO0;
                                int iHashCode = Long.hashCode(wceVar.N());
                                o7l o7lVarF = e78.F(wceVar, o7lVarW0);
                                q2q q2qVarP = wceVar.P();
                                jk5.j0.getClass();
                                vuhVar = ik5.b;
                                wceVar.J0();
                                if (wceVar.U()) {
                                    wceVar.o(vuhVar);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, mokVar, ik5.g);
                                h7z.f(wceVar, q2qVarP, ik5.f);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF, ik5.d);
                                h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                                wceVar.z();
                                f4 = f5;
                                wz4Var3 = wz4Var4;
                                zyVar3 = zyVar4;
                                zh6Var3 = zh6Var4;
                                o7lVar3 = o7lVar5;
                            } else {
                                wceVar.w0();
                                o7lVar3 = o7lVar2;
                                zyVar3 = zyVar2;
                                zh6Var3 = zh6Var2;
                                f4 = f3;
                                wz4Var3 = wz4Var2;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new Function2() { // from class: ubg
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                        return Unit.a;
                                    }
                                };
                            }
                        }
                        i4 |= 1572864;
                        wz4Var2 = wz4Var;
                        i13 = i4;
                        b2 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i13 & 1, z)) {
                            o7lVarC = l7l.b;
                            if (i14 != 0) {
                                o7lVar4 = o7lVarC;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                zyVar2 = jy9.g;
                            }
                            if (i7 != 0) {
                                zh6Var4 = ofj.h;
                            } else {
                                zh6Var4 = zh6Var2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                wz4Var4 = null;
                            } else {
                                wz4Var4 = wz4Var2;
                            }
                            pk5Var = qk5.a;
                            if (str != null) {
                                wceVar.F0(1899222916);
                                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO1 = wceVar.o0();
                                if (z2) {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                }
                                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                wceVar.C();
                            } else {
                                wceVar.F0(1899381698);
                                wceVar.C();
                            }
                            o7l o7lVarJ2 = hzg.j(o7lVar4.d(o7lVarC));
                            o7l o7lVar6 = o7lVar4;
                            zy zyVar5 = zyVar2;
                            o7l o7lVarW1 = al6.w0(o7lVarJ2, b2pVar, zyVar5, zh6Var4, f5, wz4Var4, 2);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qj3.f;
                                wceVar.R0(objO0);
                            }
                            mok mokVar2 = (mok) objO0;
                            int iHashCode2 = Long.hashCode(wceVar.N());
                            o7l o7lVarF2 = e78.F(wceVar, o7lVarW1);
                            q2q q2qVarP2 = wceVar.P();
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVar2, ik5.g);
                            h7z.f(wceVar, q2qVarP2, ik5.f);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF2, ik5.d);
                            h7z.f(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                            wceVar.z();
                            f4 = f5;
                            wz4Var3 = wz4Var4;
                            zyVar3 = zyVar5;
                            zh6Var3 = zh6Var4;
                            o7lVar3 = o7lVar6;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            zyVar3 = zyVar2;
                            zh6Var3 = zh6Var2;
                            f4 = f3;
                            wz4Var3 = wz4Var2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ubg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 196608;
                    f3 = f2;
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            wz4Var2 = wz4Var;
                            if (wceVar.h(wz4Var2)) {
                                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        b2 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i13 & 1, z)) {
                            o7lVarC = l7l.b;
                            if (i14 != 0) {
                                o7lVar4 = o7lVarC;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                zyVar2 = jy9.g;
                            }
                            if (i7 != 0) {
                                zh6Var4 = ofj.h;
                            } else {
                                zh6Var4 = zh6Var2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                wz4Var4 = null;
                            } else {
                                wz4Var4 = wz4Var2;
                            }
                            pk5Var = qk5.a;
                            if (str != null) {
                                wceVar.F0(1899222916);
                                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO1 = wceVar.o0();
                                if (z2) {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                }
                                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                wceVar.C();
                            } else {
                                wceVar.F0(1899381698);
                                wceVar.C();
                            }
                            o7l o7lVarJ3 = hzg.j(o7lVar4.d(o7lVarC));
                            o7l o7lVar7 = o7lVar4;
                            zy zyVar6 = zyVar2;
                            o7l o7lVarW2 = al6.w0(o7lVarJ3, b2pVar, zyVar6, zh6Var4, f5, wz4Var4, 2);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qj3.f;
                                wceVar.R0(objO0);
                            }
                            mok mokVar3 = (mok) objO0;
                            int iHashCode3 = Long.hashCode(wceVar.N());
                            o7l o7lVarF3 = e78.F(wceVar, o7lVarW2);
                            q2q q2qVarP3 = wceVar.P();
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVar3, ik5.g);
                            h7z.f(wceVar, q2qVarP3, ik5.f);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF3, ik5.d);
                            h7z.f(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                            wceVar.z();
                            f4 = f5;
                            wz4Var3 = wz4Var4;
                            zyVar3 = zyVar6;
                            zh6Var3 = zh6Var4;
                            o7lVar3 = o7lVar7;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            zyVar3 = zyVar2;
                            zh6Var3 = zh6Var2;
                            f4 = f3;
                            wz4Var3 = wz4Var2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ubg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    wz4Var2 = wz4Var;
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ4 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar8 = o7lVar4;
                        zy zyVar7 = zyVar2;
                        o7l o7lVarW3 = al6.w0(o7lVarJ4, b2pVar, zyVar7, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar4 = (mok) objO0;
                        int iHashCode4 = Long.hashCode(wceVar.N());
                        o7l o7lVarF4 = e78.F(wceVar, o7lVarW3);
                        q2q q2qVarP4 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar4, ik5.g);
                        h7z.f(wceVar, q2qVarP4, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF4, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar7;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar8;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                zh6Var2 = zh6Var;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (wceVar.e(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            wz4Var2 = wz4Var;
                            if (wceVar.h(wz4Var2)) {
                                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        b2 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i13 & 1, z)) {
                            o7lVarC = l7l.b;
                            if (i14 != 0) {
                                o7lVar4 = o7lVarC;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                zyVar2 = jy9.g;
                            }
                            if (i7 != 0) {
                                zh6Var4 = ofj.h;
                            } else {
                                zh6Var4 = zh6Var2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                wz4Var4 = null;
                            } else {
                                wz4Var4 = wz4Var2;
                            }
                            pk5Var = qk5.a;
                            if (str != null) {
                                wceVar.F0(1899222916);
                                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO1 = wceVar.o0();
                                if (z2) {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                }
                                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                wceVar.C();
                            } else {
                                wceVar.F0(1899381698);
                                wceVar.C();
                            }
                            o7l o7lVarJ5 = hzg.j(o7lVar4.d(o7lVarC));
                            o7l o7lVar9 = o7lVar4;
                            zy zyVar8 = zyVar2;
                            o7l o7lVarW4 = al6.w0(o7lVarJ5, b2pVar, zyVar8, zh6Var4, f5, wz4Var4, 2);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qj3.f;
                                wceVar.R0(objO0);
                            }
                            mok mokVar5 = (mok) objO0;
                            int iHashCode5 = Long.hashCode(wceVar.N());
                            o7l o7lVarF5 = e78.F(wceVar, o7lVarW4);
                            q2q q2qVarP5 = wceVar.P();
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVar5, ik5.g);
                            h7z.f(wceVar, q2qVarP5, ik5.f);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF5, ik5.d);
                            h7z.f(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                            wceVar.z();
                            f4 = f5;
                            wz4Var3 = wz4Var4;
                            zyVar3 = zyVar8;
                            zh6Var3 = zh6Var4;
                            o7lVar3 = o7lVar9;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            zyVar3 = zyVar2;
                            zh6Var3 = zh6Var2;
                            f4 = f3;
                            wz4Var3 = wz4Var2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ubg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    wz4Var2 = wz4Var;
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ6 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar10 = o7lVar4;
                        zy zyVar9 = zyVar2;
                        o7l o7lVarW5 = al6.w0(o7lVarJ6, b2pVar, zyVar9, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar6 = (mok) objO0;
                        int iHashCode6 = Long.hashCode(wceVar.N());
                        o7l o7lVarF6 = e78.F(wceVar, o7lVarW5);
                        q2q q2qVarP6 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar6, ik5.g);
                        h7z.f(wceVar, q2qVarP6, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF6, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar9;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar10;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ7 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar11 = o7lVar4;
                        zy zyVar10 = zyVar2;
                        o7l o7lVarW6 = al6.w0(o7lVarJ7, b2pVar, zyVar10, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar7 = (mok) objO0;
                        int iHashCode7 = Long.hashCode(wceVar.N());
                        o7l o7lVarF7 = e78.F(wceVar, o7lVarW6);
                        q2q q2qVarP7 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar7, ik5.g);
                        h7z.f(wceVar, q2qVarP7, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF7, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar10;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar11;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ8 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar12 = o7lVar4;
                    zy zyVar11 = zyVar2;
                    o7l o7lVarW7 = al6.w0(o7lVarJ8, b2pVar, zyVar11, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar8 = (mok) objO0;
                    int iHashCode8 = Long.hashCode(wceVar.N());
                    o7l o7lVarF8 = e78.F(wceVar, o7lVarW7);
                    q2q q2qVarP8 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar8, ik5.g);
                    h7z.f(wceVar, q2qVarP8, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF8, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode8), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar11;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar12;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            zyVar2 = zyVar;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    zh6Var2 = zh6Var;
                    if (wceVar.h(zh6Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (wceVar.e(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            wz4Var2 = wz4Var;
                            if (wceVar.h(wz4Var2)) {
                                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        b2 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i13 & 1, z)) {
                            o7lVarC = l7l.b;
                            if (i14 != 0) {
                                o7lVar4 = o7lVarC;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                zyVar2 = jy9.g;
                            }
                            if (i7 != 0) {
                                zh6Var4 = ofj.h;
                            } else {
                                zh6Var4 = zh6Var2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                wz4Var4 = null;
                            } else {
                                wz4Var4 = wz4Var2;
                            }
                            pk5Var = qk5.a;
                            if (str != null) {
                                wceVar.F0(1899222916);
                                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO1 = wceVar.o0();
                                if (z2) {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                }
                                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                wceVar.C();
                            } else {
                                wceVar.F0(1899381698);
                                wceVar.C();
                            }
                            o7l o7lVarJ9 = hzg.j(o7lVar4.d(o7lVarC));
                            o7l o7lVar13 = o7lVar4;
                            zy zyVar12 = zyVar2;
                            o7l o7lVarW8 = al6.w0(o7lVarJ9, b2pVar, zyVar12, zh6Var4, f5, wz4Var4, 2);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qj3.f;
                                wceVar.R0(objO0);
                            }
                            mok mokVar9 = (mok) objO0;
                            int iHashCode9 = Long.hashCode(wceVar.N());
                            o7l o7lVarF9 = e78.F(wceVar, o7lVarW8);
                            q2q q2qVarP9 = wceVar.P();
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVar9, ik5.g);
                            h7z.f(wceVar, q2qVarP9, ik5.f);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF9, ik5.d);
                            h7z.f(wceVar, Integer.valueOf(iHashCode9), ik5.j);
                            wceVar.z();
                            f4 = f5;
                            wz4Var3 = wz4Var4;
                            zyVar3 = zyVar12;
                            zh6Var3 = zh6Var4;
                            o7lVar3 = o7lVar13;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            zyVar3 = zyVar2;
                            zh6Var3 = zh6Var2;
                            f4 = f3;
                            wz4Var3 = wz4Var2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ubg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    wz4Var2 = wz4Var;
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ10 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar14 = o7lVar4;
                        zy zyVar13 = zyVar2;
                        o7l o7lVarW9 = al6.w0(o7lVarJ10, b2pVar, zyVar13, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar10 = (mok) objO0;
                        int iHashCode10 = Long.hashCode(wceVar.N());
                        o7l o7lVarF10 = e78.F(wceVar, o7lVarW9);
                        q2q q2qVarP10 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar10, ik5.g);
                        h7z.f(wceVar, q2qVarP10, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF10, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode10), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar13;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar14;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ11 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar15 = o7lVar4;
                        zy zyVar14 = zyVar2;
                        o7l o7lVarW10 = al6.w0(o7lVarJ11, b2pVar, zyVar14, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar11 = (mok) objO0;
                        int iHashCode11 = Long.hashCode(wceVar.N());
                        o7l o7lVarF11 = e78.F(wceVar, o7lVarW10);
                        q2q q2qVarP11 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar11, ik5.g);
                        h7z.f(wceVar, q2qVarP11, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF11, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode11), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar14;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar15;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ12 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar16 = o7lVar4;
                    zy zyVar15 = zyVar2;
                    o7l o7lVarW11 = al6.w0(o7lVarJ12, b2pVar, zyVar15, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar12 = (mok) objO0;
                    int iHashCode12 = Long.hashCode(wceVar.N());
                    o7l o7lVarF12 = e78.F(wceVar, o7lVarW11);
                    q2q q2qVarP12 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar12, ik5.g);
                    h7z.f(wceVar, q2qVarP12, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF12, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode12), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar15;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar16;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            zh6Var2 = zh6Var;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (wceVar.e(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ13 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar17 = o7lVar4;
                        zy zyVar16 = zyVar2;
                        o7l o7lVarW12 = al6.w0(o7lVarJ13, b2pVar, zyVar16, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar13 = (mok) objO0;
                        int iHashCode13 = Long.hashCode(wceVar.N());
                        o7l o7lVarF13 = e78.F(wceVar, o7lVarW12);
                        q2q q2qVarP13 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar13, ik5.g);
                        h7z.f(wceVar, q2qVarP13, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF13, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode13), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar16;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar17;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ14 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar18 = o7lVar4;
                    zy zyVar17 = zyVar2;
                    o7l o7lVarW13 = al6.w0(o7lVarJ14, b2pVar, zyVar17, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar14 = (mok) objO0;
                    int iHashCode14 = Long.hashCode(wceVar.N());
                    o7l o7lVarF14 = e78.F(wceVar, o7lVarW13);
                    q2q q2qVarP14 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar14, ik5.g);
                    h7z.f(wceVar, q2qVarP14, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF14, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode14), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar17;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar18;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    wz4Var2 = wz4Var;
                    if (wceVar.h(wz4Var2)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ15 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar19 = o7lVar4;
                    zy zyVar18 = zyVar2;
                    o7l o7lVarW14 = al6.w0(o7lVarJ15, b2pVar, zyVar18, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar15 = (mok) objO0;
                    int iHashCode15 = Long.hashCode(wceVar.N());
                    o7l o7lVarF15 = e78.F(wceVar, o7lVarW14);
                    q2q q2qVarP15 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar15, ik5.g);
                    h7z.f(wceVar, q2qVarP15, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF15, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode15), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar18;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar19;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            wz4Var2 = wz4Var;
            i13 = i4;
            b2 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i13 & 1, z)) {
                o7lVarC = l7l.b;
                if (i14 != 0) {
                    o7lVar4 = o7lVarC;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    zyVar2 = jy9.g;
                }
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    wz4Var4 = null;
                } else {
                    wz4Var4 = wz4Var2;
                }
                pk5Var = qk5.a;
                if (str != null) {
                    wceVar.F0(1899222916);
                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    }
                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                    wceVar.C();
                } else {
                    wceVar.F0(1899381698);
                    wceVar.C();
                }
                o7l o7lVarJ16 = hzg.j(o7lVar4.d(o7lVarC));
                o7l o7lVar110 = o7lVar4;
                zy zyVar19 = zyVar2;
                o7l o7lVarW15 = al6.w0(o7lVarJ16, b2pVar, zyVar19, zh6Var4, f5, wz4Var4, 2);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qj3.f;
                    wceVar.R0(objO0);
                }
                mok mokVar16 = (mok) objO0;
                int iHashCode16 = Long.hashCode(wceVar.N());
                o7l o7lVarF16 = e78.F(wceVar, o7lVarW15);
                q2q q2qVarP16 = wceVar.P();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar16, ik5.g);
                h7z.f(wceVar, q2qVarP16, ik5.f);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF16, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode16), ik5.j);
                wceVar.z();
                f4 = f5;
                wz4Var3 = wz4Var4;
                zyVar3 = zyVar19;
                zh6Var3 = zh6Var4;
                o7lVar3 = o7lVar110;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f4 = f3;
                wz4Var3 = wz4Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ubg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                zyVar2 = zyVar;
                if (wceVar.h(zyVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    zh6Var2 = zh6Var;
                    if (wceVar.h(zh6Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (wceVar.e(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            wz4Var2 = wz4Var;
                            if (wceVar.h(wz4Var2)) {
                                i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        b2 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i13 & 1, z)) {
                            o7lVarC = l7l.b;
                            if (i14 != 0) {
                                o7lVar4 = o7lVarC;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                zyVar2 = jy9.g;
                            }
                            if (i7 != 0) {
                                zh6Var4 = ofj.h;
                            } else {
                                zh6Var4 = zh6Var2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                wz4Var4 = null;
                            } else {
                                wz4Var4 = wz4Var2;
                            }
                            pk5Var = qk5.a;
                            if (str != null) {
                                wceVar.F0(1899222916);
                                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO1 = wceVar.o0();
                                if (z2) {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                } else {
                                    objO1 = new to4(str, b2);
                                    wceVar.R0(objO1);
                                }
                                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                                wceVar.C();
                            } else {
                                wceVar.F0(1899381698);
                                wceVar.C();
                            }
                            o7l o7lVarJ17 = hzg.j(o7lVar4.d(o7lVarC));
                            o7l o7lVar111 = o7lVar4;
                            zy zyVar110 = zyVar2;
                            o7l o7lVarW16 = al6.w0(o7lVarJ17, b2pVar, zyVar110, zh6Var4, f5, wz4Var4, 2);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = qj3.f;
                                wceVar.R0(objO0);
                            }
                            mok mokVar17 = (mok) objO0;
                            int iHashCode17 = Long.hashCode(wceVar.N());
                            o7l o7lVarF17 = e78.F(wceVar, o7lVarW16);
                            q2q q2qVarP17 = wceVar.P();
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVar17, ik5.g);
                            h7z.f(wceVar, q2qVarP17, ik5.f);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF17, ik5.d);
                            h7z.f(wceVar, Integer.valueOf(iHashCode17), ik5.j);
                            wceVar.z();
                            f4 = f5;
                            wz4Var3 = wz4Var4;
                            zyVar3 = zyVar110;
                            zh6Var3 = zh6Var4;
                            o7lVar3 = o7lVar111;
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            zyVar3 = zyVar2;
                            zh6Var3 = zh6Var2;
                            f4 = f3;
                            wz4Var3 = wz4Var2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: ubg
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    wz4Var2 = wz4Var;
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ18 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar112 = o7lVar4;
                        zy zyVar111 = zyVar2;
                        o7l o7lVarW17 = al6.w0(o7lVarJ18, b2pVar, zyVar111, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar18 = (mok) objO0;
                        int iHashCode18 = Long.hashCode(wceVar.N());
                        o7l o7lVarF18 = e78.F(wceVar, o7lVarW17);
                        q2q q2qVarP18 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar18, ik5.g);
                        h7z.f(wceVar, q2qVarP18, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF18, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode18), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar111;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar112;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ19 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar113 = o7lVar4;
                        zy zyVar112 = zyVar2;
                        o7l o7lVarW18 = al6.w0(o7lVarJ19, b2pVar, zyVar112, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar19 = (mok) objO0;
                        int iHashCode19 = Long.hashCode(wceVar.N());
                        o7l o7lVarF19 = e78.F(wceVar, o7lVarW18);
                        q2q q2qVarP19 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar19, ik5.g);
                        h7z.f(wceVar, q2qVarP19, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF19, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode19), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar112;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar113;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ110 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar114 = o7lVar4;
                    zy zyVar113 = zyVar2;
                    o7l o7lVarW19 = al6.w0(o7lVarJ110, b2pVar, zyVar113, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar110 = (mok) objO0;
                    int iHashCode110 = Long.hashCode(wceVar.N());
                    o7l o7lVarF110 = e78.F(wceVar, o7lVarW19);
                    q2q q2qVarP110 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar110, ik5.g);
                    h7z.f(wceVar, q2qVarP110, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF110, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode110), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar113;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar114;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            zh6Var2 = zh6Var;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (wceVar.e(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ111 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar115 = o7lVar4;
                        zy zyVar114 = zyVar2;
                        o7l o7lVarW110 = al6.w0(o7lVarJ111, b2pVar, zyVar114, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar111 = (mok) objO0;
                        int iHashCode111 = Long.hashCode(wceVar.N());
                        o7l o7lVarF111 = e78.F(wceVar, o7lVarW110);
                        q2q q2qVarP111 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar111, ik5.g);
                        h7z.f(wceVar, q2qVarP111, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode111), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar114;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar115;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ112 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar116 = o7lVar4;
                    zy zyVar115 = zyVar2;
                    o7l o7lVarW111 = al6.w0(o7lVarJ112, b2pVar, zyVar115, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar112 = (mok) objO0;
                    int iHashCode112 = Long.hashCode(wceVar.N());
                    o7l o7lVarF112 = e78.F(wceVar, o7lVarW111);
                    q2q q2qVarP112 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar112, ik5.g);
                    h7z.f(wceVar, q2qVarP112, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF112, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode112), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar115;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar116;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    wz4Var2 = wz4Var;
                    if (wceVar.h(wz4Var2)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ113 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar117 = o7lVar4;
                    zy zyVar116 = zyVar2;
                    o7l o7lVarW112 = al6.w0(o7lVarJ113, b2pVar, zyVar116, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar113 = (mok) objO0;
                    int iHashCode113 = Long.hashCode(wceVar.N());
                    o7l o7lVarF113 = e78.F(wceVar, o7lVarW112);
                    q2q q2qVarP113 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar113, ik5.g);
                    h7z.f(wceVar, q2qVarP113, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF113, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode113), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar116;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar117;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            wz4Var2 = wz4Var;
            i13 = i4;
            b2 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i13 & 1, z)) {
                o7lVarC = l7l.b;
                if (i14 != 0) {
                    o7lVar4 = o7lVarC;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    zyVar2 = jy9.g;
                }
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    wz4Var4 = null;
                } else {
                    wz4Var4 = wz4Var2;
                }
                pk5Var = qk5.a;
                if (str != null) {
                    wceVar.F0(1899222916);
                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    }
                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                    wceVar.C();
                } else {
                    wceVar.F0(1899381698);
                    wceVar.C();
                }
                o7l o7lVarJ114 = hzg.j(o7lVar4.d(o7lVarC));
                o7l o7lVar118 = o7lVar4;
                zy zyVar117 = zyVar2;
                o7l o7lVarW113 = al6.w0(o7lVarJ114, b2pVar, zyVar117, zh6Var4, f5, wz4Var4, 2);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qj3.f;
                    wceVar.R0(objO0);
                }
                mok mokVar114 = (mok) objO0;
                int iHashCode114 = Long.hashCode(wceVar.N());
                o7l o7lVarF114 = e78.F(wceVar, o7lVarW113);
                q2q q2qVarP114 = wceVar.P();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar114, ik5.g);
                h7z.f(wceVar, q2qVarP114, ik5.f);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF114, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode114), ik5.j);
                wceVar.z();
                f4 = f5;
                wz4Var3 = wz4Var4;
                zyVar3 = zyVar117;
                zh6Var3 = zh6Var4;
                o7lVar3 = o7lVar118;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f4 = f3;
                wz4Var3 = wz4Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ubg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        zyVar2 = zyVar;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                zh6Var2 = zh6Var;
                if (wceVar.h(zh6Var2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (wceVar.e(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        wz4Var2 = wz4Var;
                        if (wceVar.h(wz4Var2)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    b2 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i13 & 1, z)) {
                        o7lVarC = l7l.b;
                        if (i14 != 0) {
                            o7lVar4 = o7lVarC;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            zyVar2 = jy9.g;
                        }
                        if (i7 != 0) {
                            zh6Var4 = ofj.h;
                        } else {
                            zh6Var4 = zh6Var2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            wz4Var4 = null;
                        } else {
                            wz4Var4 = wz4Var2;
                        }
                        pk5Var = qk5.a;
                        if (str != null) {
                            wceVar.F0(1899222916);
                            if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z2) {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new to4(str, b2);
                                wceVar.R0(objO1);
                            }
                            o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                            wceVar.C();
                        } else {
                            wceVar.F0(1899381698);
                            wceVar.C();
                        }
                        o7l o7lVarJ115 = hzg.j(o7lVar4.d(o7lVarC));
                        o7l o7lVar119 = o7lVar4;
                        zy zyVar118 = zyVar2;
                        o7l o7lVarW114 = al6.w0(o7lVarJ115, b2pVar, zyVar118, zh6Var4, f5, wz4Var4, 2);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = qj3.f;
                            wceVar.R0(objO0);
                        }
                        mok mokVar115 = (mok) objO0;
                        int iHashCode115 = Long.hashCode(wceVar.N());
                        o7l o7lVarF115 = e78.F(wceVar, o7lVarW114);
                        q2q q2qVarP115 = wceVar.P();
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVar115, ik5.g);
                        h7z.f(wceVar, q2qVarP115, ik5.f);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF115, ik5.d);
                        h7z.f(wceVar, Integer.valueOf(iHashCode115), ik5.j);
                        wceVar.z();
                        f4 = f5;
                        wz4Var3 = wz4Var4;
                        zyVar3 = zyVar118;
                        zh6Var3 = zh6Var4;
                        o7lVar3 = o7lVar119;
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        zyVar3 = zyVar2;
                        zh6Var3 = zh6Var2;
                        f4 = f3;
                        wz4Var3 = wz4Var2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ubg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                wz4Var2 = wz4Var;
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ116 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar1110 = o7lVar4;
                    zy zyVar119 = zyVar2;
                    o7l o7lVarW115 = al6.w0(o7lVarJ116, b2pVar, zyVar119, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar116 = (mok) objO0;
                    int iHashCode116 = Long.hashCode(wceVar.N());
                    o7l o7lVarF116 = e78.F(wceVar, o7lVarW115);
                    q2q q2qVarP116 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar116, ik5.g);
                    h7z.f(wceVar, q2qVarP116, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF116, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode116), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar119;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar1110;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    wz4Var2 = wz4Var;
                    if (wceVar.h(wz4Var2)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ117 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar1111 = o7lVar4;
                    zy zyVar1110 = zyVar2;
                    o7l o7lVarW116 = al6.w0(o7lVarJ117, b2pVar, zyVar1110, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar117 = (mok) objO0;
                    int iHashCode117 = Long.hashCode(wceVar.N());
                    o7l o7lVarF117 = e78.F(wceVar, o7lVarW116);
                    q2q q2qVarP117 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar117, ik5.g);
                    h7z.f(wceVar, q2qVarP117, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF117, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode117), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar1110;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar1111;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            wz4Var2 = wz4Var;
            i13 = i4;
            b2 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i13 & 1, z)) {
                o7lVarC = l7l.b;
                if (i14 != 0) {
                    o7lVar4 = o7lVarC;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    zyVar2 = jy9.g;
                }
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    wz4Var4 = null;
                } else {
                    wz4Var4 = wz4Var2;
                }
                pk5Var = qk5.a;
                if (str != null) {
                    wceVar.F0(1899222916);
                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    }
                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                    wceVar.C();
                } else {
                    wceVar.F0(1899381698);
                    wceVar.C();
                }
                o7l o7lVarJ118 = hzg.j(o7lVar4.d(o7lVarC));
                o7l o7lVar1112 = o7lVar4;
                zy zyVar1111 = zyVar2;
                o7l o7lVarW117 = al6.w0(o7lVarJ118, b2pVar, zyVar1111, zh6Var4, f5, wz4Var4, 2);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qj3.f;
                    wceVar.R0(objO0);
                }
                mok mokVar118 = (mok) objO0;
                int iHashCode118 = Long.hashCode(wceVar.N());
                o7l o7lVarF118 = e78.F(wceVar, o7lVarW117);
                q2q q2qVarP118 = wceVar.P();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar118, ik5.g);
                h7z.f(wceVar, q2qVarP118, ik5.f);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF118, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode118), ik5.j);
                wceVar.z();
                f4 = f5;
                wz4Var3 = wz4Var4;
                zyVar3 = zyVar1111;
                zh6Var3 = zh6Var4;
                o7lVar3 = o7lVar1112;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f4 = f3;
                wz4Var3 = wz4Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ubg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 24576;
        zh6Var2 = zh6Var;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f2;
                if (wceVar.e(f3)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    wz4Var2 = wz4Var;
                    if (wceVar.h(wz4Var2)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                b2 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i13 & 1, z)) {
                    o7lVarC = l7l.b;
                    if (i14 != 0) {
                        o7lVar4 = o7lVarC;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        zyVar2 = jy9.g;
                    }
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        wz4Var4 = null;
                    } else {
                        wz4Var4 = wz4Var2;
                    }
                    pk5Var = qk5.a;
                    if (str != null) {
                        wceVar.F0(1899222916);
                        if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z2) {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new to4(str, b2);
                            wceVar.R0(objO1);
                        }
                        o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                        wceVar.C();
                    } else {
                        wceVar.F0(1899381698);
                        wceVar.C();
                    }
                    o7l o7lVarJ119 = hzg.j(o7lVar4.d(o7lVarC));
                    o7l o7lVar1113 = o7lVar4;
                    zy zyVar1112 = zyVar2;
                    o7l o7lVarW118 = al6.w0(o7lVarJ119, b2pVar, zyVar1112, zh6Var4, f5, wz4Var4, 2);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = qj3.f;
                        wceVar.R0(objO0);
                    }
                    mok mokVar119 = (mok) objO0;
                    int iHashCode119 = Long.hashCode(wceVar.N());
                    o7l o7lVarF119 = e78.F(wceVar, o7lVarW118);
                    q2q q2qVarP119 = wceVar.P();
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar119, ik5.g);
                    h7z.f(wceVar, q2qVarP119, ik5.f);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF119, ik5.d);
                    h7z.f(wceVar, Integer.valueOf(iHashCode119), ik5.j);
                    wceVar.z();
                    f4 = f5;
                    wz4Var3 = wz4Var4;
                    zyVar3 = zyVar1112;
                    zh6Var3 = zh6Var4;
                    o7lVar3 = o7lVar1113;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    zyVar3 = zyVar2;
                    zh6Var3 = zh6Var2;
                    f4 = f3;
                    wz4Var3 = wz4Var2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ubg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            wz4Var2 = wz4Var;
            i13 = i4;
            b2 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i13 & 1, z)) {
                o7lVarC = l7l.b;
                if (i14 != 0) {
                    o7lVar4 = o7lVarC;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    zyVar2 = jy9.g;
                }
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    wz4Var4 = null;
                } else {
                    wz4Var4 = wz4Var2;
                }
                pk5Var = qk5.a;
                if (str != null) {
                    wceVar.F0(1899222916);
                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    }
                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                    wceVar.C();
                } else {
                    wceVar.F0(1899381698);
                    wceVar.C();
                }
                o7l o7lVarJ1110 = hzg.j(o7lVar4.d(o7lVarC));
                o7l o7lVar1114 = o7lVar4;
                zy zyVar1113 = zyVar2;
                o7l o7lVarW119 = al6.w0(o7lVarJ1110, b2pVar, zyVar1113, zh6Var4, f5, wz4Var4, 2);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qj3.f;
                    wceVar.R0(objO0);
                }
                mok mokVar1110 = (mok) objO0;
                int iHashCode1110 = Long.hashCode(wceVar.N());
                o7l o7lVarF1110 = e78.F(wceVar, o7lVarW119);
                q2q q2qVarP1110 = wceVar.P();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar1110, ik5.g);
                h7z.f(wceVar, q2qVarP1110, ik5.f);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF1110, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode1110), ik5.j);
                wceVar.z();
                f4 = f5;
                wz4Var3 = wz4Var4;
                zyVar3 = zyVar1113;
                zh6Var3 = zh6Var4;
                o7lVar3 = o7lVar1114;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f4 = f3;
                wz4Var3 = wz4Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ubg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 196608;
        f3 = f2;
        i11 = i3 & 64;
        if (i11 != 0) {
            if ((1572864 & i2) == 0) {
                wz4Var2 = wz4Var;
                if (wceVar.h(wz4Var2)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i4;
            b2 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i13 & 1, z)) {
                o7lVarC = l7l.b;
                if (i14 != 0) {
                    o7lVar4 = o7lVarC;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    zyVar2 = jy9.g;
                }
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    wz4Var4 = null;
                } else {
                    wz4Var4 = wz4Var2;
                }
                pk5Var = qk5.a;
                if (str != null) {
                    wceVar.F0(1899222916);
                    if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z2) {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new to4(str, b2);
                        wceVar.R0(objO1);
                    }
                    o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                    wceVar.C();
                } else {
                    wceVar.F0(1899381698);
                    wceVar.C();
                }
                o7l o7lVarJ1111 = hzg.j(o7lVar4.d(o7lVarC));
                o7l o7lVar1115 = o7lVar4;
                zy zyVar1114 = zyVar2;
                o7l o7lVarW1110 = al6.w0(o7lVarJ1111, b2pVar, zyVar1114, zh6Var4, f5, wz4Var4, 2);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = qj3.f;
                    wceVar.R0(objO0);
                }
                mok mokVar1111 = (mok) objO0;
                int iHashCode1111 = Long.hashCode(wceVar.N());
                o7l o7lVarF1111 = e78.F(wceVar, o7lVarW1110);
                q2q q2qVarP1111 = wceVar.P();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar1111, ik5.g);
                h7z.f(wceVar, q2qVarP1111, ik5.f);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF1111, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode1111), ik5.j);
                wceVar.z();
                f4 = f5;
                wz4Var3 = wz4Var4;
                zyVar3 = zyVar1114;
                zh6Var3 = zh6Var4;
                o7lVar3 = o7lVar1115;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f4 = f3;
                wz4Var3 = wz4Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ubg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        wz4Var2 = wz4Var;
        i13 = i4;
        b2 = 1;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i13 & 1, z)) {
            o7lVarC = l7l.b;
            if (i14 != 0) {
                o7lVar4 = o7lVarC;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                zyVar2 = jy9.g;
            }
            if (i7 != 0) {
                zh6Var4 = ofj.h;
            } else {
                zh6Var4 = zh6Var2;
            }
            if (i9 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f3;
            }
            if (i11 != 0) {
                wz4Var4 = null;
            } else {
                wz4Var4 = wz4Var2;
            }
            pk5Var = qk5.a;
            if (str != null) {
                wceVar.F0(1899222916);
                if ((i13 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO1 = wceVar.o0();
                if (z2) {
                    objO1 = new to4(str, b2);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new to4(str, b2);
                    wceVar.R0(objO1);
                }
                o7lVarC = yhv.c(o7lVarC, false, (Function1) objO1);
                wceVar.C();
            } else {
                wceVar.F0(1899381698);
                wceVar.C();
            }
            o7l o7lVarJ1112 = hzg.j(o7lVar4.d(o7lVarC));
            o7l o7lVar1116 = o7lVar4;
            zy zyVar1115 = zyVar2;
            o7l o7lVarW1111 = al6.w0(o7lVarJ1112, b2pVar, zyVar1115, zh6Var4, f5, wz4Var4, 2);
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = qj3.f;
                wceVar.R0(objO0);
            }
            mok mokVar1112 = (mok) objO0;
            int iHashCode1112 = Long.hashCode(wceVar.N());
            o7l o7lVarF1112 = e78.F(wceVar, o7lVarW1111);
            q2q q2qVarP1112 = wceVar.P();
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar1112, ik5.g);
            h7z.f(wceVar, q2qVarP1112, ik5.f);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF1112, ik5.d);
            h7z.f(wceVar, Integer.valueOf(iHashCode1112), ik5.j);
            wceVar.z();
            f4 = f5;
            wz4Var3 = wz4Var4;
            zyVar3 = zyVar1115;
            zh6Var3 = zh6Var4;
            o7lVar3 = o7lVar1116;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            zyVar3 = zyVar2;
            zh6Var3 = zh6Var2;
            f4 = f3;
            wz4Var3 = wz4Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ubg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    oo3.h(b2pVar, str, o7lVar3, zyVar3, zh6Var3, f4, wz4Var3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(l61 l61Var, String str, o7l o7lVar, zh6 zh6Var, rk5 rk5Var, int i2) {
        ka3 ka3Var = jy9.g;
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(l61Var);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = a930.b(l61Var, 1);
            wceVar.R0(objO0);
        }
        h((wc3) objO0, str, o7lVar, ka3Var, zh6Var, 1.0f, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 8 | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2), 0);
    }

    public static final void j(Function0 function0, o7l o7lVar, zzh zzhVar, lzh lzhVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1055276397);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.h(zzhVar) ? 256 : 128) | (wceVar.h(lzhVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            e78.a(szr.K(-933153643, wceVar, new kzh((Object) zzhVar, (Object) o7lVar, (Object) lzhVar, (Object) al6.N0(function0, wceVar), (byte) 0)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) function0, o7lVar, (Object) zzhVar, (Object) lzhVar, i2, (byte) 11);
        }
    }

    public static q71 k(String str, ioy ioyVar, long j, j39 j39Var, fqd fqdVar, y9a y9aVar, int i2, int i3) {
        if ((i3 & 32) != 0) {
            y9aVar = y9a.b;
        }
        return new q71(new u71(str, ioyVar, y9aVar, y9a.b, fqdVar, j39Var), i2, 1, j);
    }

    public static final void l(final List list, Collection collection, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1537894851);
        if ((((wceVar.j(list) ? 4 : 2) | i2 | (wceVar.j(collection) ? 32 : 16)) & 19) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            final boolean zBooleanValue = ((Boolean) wceVar.n(jog.a)).booleanValue();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                final nml nmlVar = (nml) it.next();
                p8i p8iVarE = nmlVar.i.e();
                boolean zI = wceVar.i(zBooleanValue) | wceVar.j(list) | wceVar.j(nmlVar);
                Object objO0 = wceVar.o0();
                if (zI || objO0 == qk5.a) {
                    objO0 = new Function1() { // from class: id9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            final nml nmlVar2 = nmlVar;
                            final List list2 = list;
                            final boolean z = zBooleanValue;
                            f8i f8iVar = new f8i() { // from class: kd9
                                @Override // defpackage.f8i
                                public final void z4(l8i l8iVar, j7i j7iVar) {
                                    boolean z2 = z;
                                    List list3 = list2;
                                    nml nmlVar3 = nmlVar2;
                                    if (z2 && !list3.contains(nmlVar3)) {
                                        list3.add(nmlVar3);
                                    }
                                    if (j7iVar == j7i.ON_START && !list3.contains(nmlVar3)) {
                                        list3.add(nmlVar3);
                                    }
                                    if (j7iVar == j7i.ON_STOP) {
                                        list3.remove(nmlVar3);
                                    }
                                }
                            };
                            nmlVar2.i.e().a(f8iVar);
                            return new wx2(nmlVar2, f8iVar, (byte) 1);
                        }
                    };
                    wceVar.R0(objO0);
                }
                isg.f(p8iVarE, (Function1) objO0, wceVar);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jd9(list, collection, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final civ m(bvh bvhVar, boolean z) {
        n7l n7lVar = (n7l) bvhVar.G.g;
        Object obj = null;
        if ((n7lVar.e & 8) != 0) {
            loop0: while (n7lVar != null) {
                if ((n7lVar.d & 8) == 0) {
                    if ((n7lVar.e & 8) != 0) {
                        break;
                        break;
                    }
                    n7lVar = n7lVar.g;
                } else {
                    n7l n7lVarT0 = n7lVar;
                    cil cilVar = null;
                    while (n7lVarT0 != null) {
                        if (n7lVarT0 instanceof zhv) {
                            obj = n7lVarT0;
                            break loop0;
                        }
                        if ((n7lVarT0.d & 8) != 0 && (n7lVarT0 instanceof du8)) {
                            int i2 = 0;
                            for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                if ((n7lVar2.d & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        n7lVarT0 = n7lVar2;
                                    } else {
                                        if (cilVar == null) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (n7lVarT0 != null) {
                                            cilVar.c(n7lVarT0);
                                            n7lVarT0 = null;
                                        }
                                        cilVar.c(n7lVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        n7lVarT0 = ln1.t0(cilVar);
                    }
                    if ((n7lVar.e & 8) != 0) {
                        break;
                    }
                    n7lVar = n7lVar.g;
                }
            }
        }
        obj.getClass();
        n7l n7lVar3 = ((n7l) ((zhv) obj)).b;
        whv whvVarY = bvhVar.y();
        if (whvVarY == null) {
            whvVarY = new whv();
        }
        return new civ(n7lVar3, z, bvhVar, whvVarY);
    }

    public static final void n(o52 o52Var, int i2) {
        o52Var.b = new int[i2];
        o52Var.c = new Object[i2];
    }

    public static final Bitmap o(l61 l61Var) {
        if (l61Var instanceof l61) {
            return l61Var.a;
        }
        k530.o("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final h9h p(xh8 xh8Var) {
        xh8Var.getClass();
        h9h h9hVar = xh8Var instanceof h9h ? (h9h) xh8Var : null;
        if (h9hVar != null) {
            return h9hVar;
        }
        k530.f(fbu.g(tos.a, xh8Var.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
        return null;
    }

    public static final q9h q(taa taaVar) {
        taaVar.getClass();
        q9h q9hVar = taaVar instanceof q9h ? (q9h) taaVar : null;
        if (q9hVar != null) {
            return q9hVar;
        }
        k530.f(fbu.g(tos.a, taaVar.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
        return null;
    }

    public static final e1s r(rhl rhlVar) {
        return new e1s(rhlVar, null);
    }

    public static final g1s s(vhl vhlVar) {
        return new g1s(vhlVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object t(m7i m7iVar, yk6 yk6Var) throws Throwable {
        c cVar;
        m7i m7iVar2;
        els elsVar;
        Throwable th;
        k8i k8iVar;
        k8i k8iVar2;
        if (yk6Var instanceof c) {
            cVar = (c) yk6Var;
            int i2 = cVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                cVar.k = i2 - Level.ALL_INT;
            } else {
                cVar = new c(yk6Var);
            }
        } else {
            cVar = new c(yk6Var);
        }
        Object obj = cVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = cVar.k;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = cVar.i;
            m7iVar2 = cVar.h;
            try {
                hzg.W(obj);
                k8iVar2 = (k8i) elsVar.b;
                if (k8iVar2 != null) {
                    m7iVar2.c(k8iVar2);
                }
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                k8iVar = (k8i) elsVar.b;
                if (k8iVar != null) {
                    m7iVar2.c(k8iVar);
                }
                throw th;
            }
        }
        hzg.W(obj);
        if (m7iVar.b().isAtLeast(k7i.STARTED)) {
            return Unit.a;
        }
        els elsVar2 = new els();
        try {
            cVar.h = m7iVar;
            cVar.i = elsVar2;
            cVar.k = 1;
            d74 d74Var = new d74(1, ozg.b(cVar));
            d74Var.q();
            d dVar = new d(d74Var, (byte) 0);
            elsVar2.b = dVar;
            m7iVar.a(dVar);
            if (d74Var.o() == vo6Var) {
                return vo6Var;
            }
            m7iVar2 = m7iVar;
            elsVar = elsVar2;
            k8iVar2 = (k8i) elsVar.b;
            if (k8iVar2 != null) {
                m7iVar2.c(k8iVar2);
            }
            return Unit.a;
        } catch (Throwable th3) {
            m7iVar2 = m7iVar;
            elsVar = elsVar2;
            th = th3;
            k8iVar = (k8i) elsVar.b;
            if (k8iVar != null) {
                m7iVar2.c(k8iVar);
            }
            throw th;
        }
    }

    public static ArrayList u(float[] fArr) {
        return iz4.f(new Value("rgba"), new Value(fArr[0]), new Value(fArr[1]), new Value(fArr[2]), new Value(fArr[3]));
    }

    public static ke9 v(ie9 ie9Var, boolean z) {
        int[] iArr;
        int[] iArr2;
        int i2;
        ne9 ne9Var;
        int i3;
        me9 me9Var;
        je9 je9Var;
        int i4;
        ne9 ne9Var2;
        ne9 ne9Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int oldListSize = ie9Var.getOldListSize();
        int newListSize = ie9Var.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        me9 me9Var2 = new me9();
        int i12 = 0;
        me9Var2.a = 0;
        me9Var2.b = oldListSize;
        me9Var2.c = 0;
        me9Var2.d = newListSize;
        arrayList2.add(me9Var2);
        int i13 = oldListSize + newListSize;
        int i14 = 1;
        int i15 = (((i13 + 1) / 2) * 2) + 1;
        int[] iArr3 = new int[i15];
        int i16 = i15 / 2;
        int[] iArr4 = new int[i15];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            me9 me9Var3 = (me9) arrayList2.remove(arrayList2.size() - i14);
            if (me9Var3.b() >= i14 && me9Var3.a() >= i14) {
                int iA = ((me9Var3.a() + me9Var3.b()) + i14) / 2;
                int i17 = i14 + i16;
                iArr3[i17] = me9Var3.a;
                iArr4[i17] = me9Var3.b;
                int i18 = i12;
                while (true) {
                    if (i18 >= iA) {
                        iArr = iArr4;
                        iArr2 = iArr3;
                        i2 = i16;
                        ne9Var = null;
                        break;
                    }
                    int i19 = Math.abs(me9Var3.b() - me9Var3.a()) % 2 == i14 ? i14 : i12;
                    int iB = me9Var3.b() - me9Var3.a();
                    int i20 = -i18;
                    int i21 = i20;
                    while (true) {
                        if (i21 > i18) {
                            iArr = iArr4;
                            iArr2 = iArr3;
                            i4 = i12;
                            i2 = i16;
                            ne9Var2 = null;
                            break;
                        }
                        if (i21 == i20 || (i21 != i18 && iArr3[i21 + 1 + i16] > iArr3[(i21 - 1) + i16])) {
                            i9 = iArr3[i21 + 1 + i16];
                            i10 = i9;
                        } else {
                            i9 = iArr3[(i21 - 1) + i16];
                            i10 = i9 + 1;
                        }
                        iArr = iArr4;
                        int i22 = ((i10 - me9Var3.a) + me9Var3.c) - i21;
                        if (i18 != 0 && i10 == i9) {
                            i22--;
                        }
                        iArr2 = iArr3;
                        int i23 = i10;
                        int i24 = i22;
                        i2 = i16;
                        while (i23 < me9Var3.b && i24 < me9Var3.d && ie9Var.areItemsTheSame(i23, i24)) {
                            i23++;
                            i24++;
                        }
                        iArr2[i21 + i2] = i23;
                        if (i19 != 0) {
                            int i25 = iB - i21;
                            i11 = i21;
                            if (i25 >= i20 + 1 && i25 <= i18 - 1 && iArr[i25 + i2] <= i23) {
                                ne9Var2 = new ne9();
                                ne9Var2.a = i9;
                                ne9Var2.b = i22;
                                ne9Var2.c = i23;
                                ne9Var2.d = i24;
                                i4 = 0;
                                ne9Var2.e = false;
                                break;
                            }
                        } else {
                            i11 = i21;
                        }
                        i21 = i11 + 2;
                        i12 = 0;
                        iArr4 = iArr;
                        iArr3 = iArr2;
                        i16 = i2;
                    }
                    if (ne9Var2 != null) {
                        ne9Var = ne9Var2;
                        break;
                    }
                    int i26 = (me9Var3.b() - me9Var3.a()) % 2 == 0 ? 1 : i4;
                    int iB2 = me9Var3.b() - me9Var3.a();
                    int i27 = i20;
                    while (true) {
                        if (i27 > i18) {
                            ne9Var3 = null;
                            break;
                        }
                        if (i27 == i20 || (i27 != i18 && iArr[i27 + 1 + i2] < iArr[(i27 - 1) + i2])) {
                            i5 = iArr[i27 + 1 + i2];
                            i6 = i5;
                        } else {
                            i5 = iArr[(i27 - 1) + i2];
                            i6 = i5 - 1;
                        }
                        int i28 = me9Var3.d - ((me9Var3.b - i6) - i27);
                        int i29 = (i18 == 0 || i6 != i5) ? i28 : i28 + 1;
                        while (true) {
                            if (i6 > me9Var3.a && i28 > me9Var3.c) {
                                i7 = i26;
                                if (!ie9Var.areItemsTheSame(i6 - 1, i28 - 1)) {
                                    break;
                                }
                                i6--;
                                i28--;
                                i26 = i7;
                            } else {
                                i7 = i26;
                                break;
                            }
                        }
                        iArr[i27 + i2] = i6;
                        if (i7 != 0 && (i8 = iB2 - i27) >= i20 && i8 <= i18 && iArr2[i8 + i2] >= i6) {
                            ne9Var3 = new ne9();
                            ne9Var3.a = i6;
                            ne9Var3.b = i28;
                            ne9Var3.c = i5;
                            ne9Var3.d = i29;
                            ne9Var3.e = true;
                            break;
                        }
                        i27 += 2;
                        i26 = i7;
                    }
                    if (ne9Var3 != null) {
                        ne9Var = ne9Var3;
                        break;
                    }
                    i18++;
                    iArr4 = iArr;
                    iArr3 = iArr2;
                    i16 = i2;
                    i14 = 1;
                    i12 = 0;
                }
            } else {
                iArr = iArr4;
                iArr2 = iArr3;
                i2 = i16;
                ne9Var = null;
                break;
            }
            if (ne9Var != null) {
                if (ne9Var.a() > 0) {
                    int i30 = ne9Var.d;
                    int i31 = ne9Var.b;
                    int i32 = i30 - i31;
                    int i33 = ne9Var.c;
                    int i34 = ne9Var.a;
                    int i35 = i33 - i34;
                    if (i32 == i35) {
                        je9Var = new je9(i34, i31, i35);
                    } else if (ne9Var.e) {
                        je9Var = new je9(i34, i31, ne9Var.a());
                    } else {
                        je9Var = i32 > i35 ? new je9(i34, i31 + 1, ne9Var.a()) : new je9(i34 + 1, i31, ne9Var.a());
                    }
                    arrayList.add(je9Var);
                }
                if (arrayList3.isEmpty()) {
                    me9Var = new me9();
                    i3 = 1;
                } else {
                    i3 = 1;
                    me9Var = (me9) arrayList3.remove(arrayList3.size() - 1);
                }
                me9Var.a = me9Var3.a;
                me9Var.c = me9Var3.c;
                me9Var.b = ne9Var.a;
                me9Var.d = ne9Var.b;
                arrayList2.add(me9Var);
                me9Var3.b = me9Var3.b;
                me9Var3.d = me9Var3.d;
                me9Var3.a = ne9Var.c;
                me9Var3.c = ne9Var.d;
                arrayList2.add(me9Var3);
            } else {
                i3 = 1;
                arrayList3.add(me9Var3);
            }
            iArr4 = iArr;
            i14 = i3;
            iArr3 = iArr2;
            i16 = i2;
            i12 = 0;
        }
        int[] iArr5 = iArr4;
        Collections.sort(arrayList, b);
        return new ke9(ie9Var, arrayList, iArr3, iArr5, z);
    }

    public static void w(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static void x(boolean z) {
        if (z) {
            return;
        }
        qfu.e();
    }

    public static void y(int i2, int i3, int i4, String str) {
        if (i2 < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i2 <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    public static void z(long j, String str) {
        if (j < 0) {
            Locale locale = Locale.US;
            k530.l(str.concat(" is out of range of [0, 9223372036854775807] (too low)"));
        } else {
            if (j <= Long.MAX_VALUE) {
                return;
            }
            Locale locale2 = Locale.US;
            k530.l(str.concat(" is out of range of [0, 9223372036854775807] (too high)"));
        }
    }
}
