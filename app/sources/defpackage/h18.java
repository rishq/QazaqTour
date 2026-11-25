package defpackage;

import android.os.SystemClock;
import com.mapbox.bindgen.RecordUtils;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.concurrent.DefaultPromise;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h18 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, obj2, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != obj2) {
                return false;
            }
        }
        return true;
    }

    public static dor B(p28 p28Var, int i) {
        return gdw.a(new o28(p28Var, i));
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, DefaultAttributeMap defaultAttributeMap, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(defaultAttributeMap, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(defaultAttributeMap) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int D(nn9 nn9Var) {
        if (nn9Var == null) {
            return -1;
        }
        if (nn9Var instanceof mn9) {
            return 0;
        }
        if (nn9Var instanceof ln9) {
            return 1;
        }
        if (nn9Var instanceof fn9) {
            return 2;
        }
        if (nn9Var instanceof kn9) {
            return 3;
        }
        if (nn9Var instanceof in9) {
            return 4;
        }
        return nn9Var instanceof gn9 ? 5 : -2;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return (f * f2 * f3) + f4;
    }

    public static int b(int i, float f, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(ufx ufxVar, int i, int i2) {
        return (ufxVar.hashCode() + i) * i2;
    }

    public static dor d(p28 p28Var, int i) {
        return il9.b(new o28(p28Var, i));
    }

    public static dor e(p28 p28Var, tx7 tx7Var, l38 l38Var, int i) {
        return gdw.a(new kx7(p28Var, tx7Var, l38Var, i, (byte) 16));
    }

    public static dor f(p28 p28Var, qy7 qy7Var, yy7 yy7Var, int i) {
        return il9.b(new kx7(p28Var, qy7Var, yy7Var, i, (byte) 9));
    }

    public static dor g(p28 p28Var, j18 j18Var, int i) {
        return gdw.a(new e08(p28Var, j18Var, i, (byte) 9));
    }

    public static dor h(p28 p28Var, m18 m18Var, int i) {
        return gdw.a(new e08(p28Var, m18Var, i, (byte) 10));
    }

    public static dor i(p28 p28Var, q18 q18Var, int i) {
        return il9.b(new e08(p28Var, q18Var, i, (byte) 16));
    }

    public static dor j(p28 p28Var, w18 w18Var, int i) {
        return gdw.a(new e08(p28Var, w18Var, i, (byte) 18));
    }

    public static dor k(p28 p28Var, c38 c38Var, int i) {
        return gdw.a(new k28(p28Var, c38Var, i, (byte) 14));
    }

    public static dor l(p28 p28Var, pl40 pl40Var, sx7 sx7Var, int i) {
        return gdw.a(new kx7(p28Var, pl40Var, sx7Var, i, (byte) 11));
    }

    public static String m(StringBuilder sb, Long l, String str) {
        sb.append(l);
        sb.append(str);
        return sb.toString();
    }

    public static LinkedHashSet n(LinkedHashMap linkedHashMap, String str, o5y o5yVar) {
        linkedHashMap.put(str, o5yVar);
        return new LinkedHashSet();
    }

    public static void o(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void p(long j, q8v q8vVar, String str) {
        q8vVar.b(SystemClock.elapsedRealtime() - j, str);
    }

    public static void q(ofu ofuVar, ofu ofuVar2, String str, ofu ofuVar3, String str2) {
        ofuVar.getClass();
        p2j.K(ofuVar2, str);
        p2j.K(ofuVar3, str2);
    }

    public static void r(StringBuilder sb, Integer num, String str, String str2, String str3) {
        sb.append(num);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void s(StringBuilder sb, Long l, String str, String str2, String str3) {
        sb.append(l);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void t(StringBuilder sb, String str, long j) {
        sb.append(RecordUtils.fieldToString(Long.valueOf(j)));
        sb.append(str);
    }

    public static void u(StringBuilder sb, String str, String str2, Integer num, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(num);
        sb.append(str3);
    }

    public static void v(ArrayList arrayList, List list, List list2) {
        list.getClass();
        arrayList.add(new vi8(list2));
    }

    public static /* synthetic */ boolean w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, DefaultChannelConfig defaultChannelConfig, Object obj, WriteBufferWaterMark writeBufferWaterMark) {
        while (!atomicReferenceFieldUpdater.compareAndSet(defaultChannelConfig, obj, writeBufferWaterMark)) {
            if (atomicReferenceFieldUpdater.get(defaultChannelConfig) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, DefaultChannelPipeline defaultChannelPipeline, MessageSizeEstimator.Handle handle) {
        while (!atomicReferenceFieldUpdater.compareAndSet(defaultChannelPipeline, null, handle)) {
            if (atomicReferenceFieldUpdater.get(defaultChannelPipeline) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, DefaultAttributeMap defaultAttributeMap, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(defaultAttributeMap, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(defaultAttributeMap) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, DefaultPromise defaultPromise, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(defaultPromise, null, obj)) {
            if (atomicReferenceFieldUpdater.get(defaultPromise) != null) {
                return false;
            }
        }
        return true;
    }
}
