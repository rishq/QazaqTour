package defpackage;

import com.google.android.filament.utils.Float3;
import com.google.android.filament.utils.Float4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class coi {
    public static float A(Float4 float4, float f, float f2) {
        return (float4.getZ() * f) + f2;
    }

    public static /* synthetic */ int B(on9 on9Var) {
        if (on9Var == null) {
            return -1;
        }
        if (on9Var instanceof jn9) {
            return 0;
        }
        return on9Var instanceof en9 ? 1 : -2;
    }

    public static /* synthetic */ int C(goi goiVar) {
        if (goiVar == null) {
            return -1;
        }
        if (goiVar instanceof doi) {
            return 0;
        }
        if (goiVar instanceof foi) {
            return 1;
        }
        return goiVar instanceof eoi ? 2 : -2;
    }

    public static float a(Float3 float3, float f, float f2) {
        return (float3.getY() * f) + f2;
    }

    public static float b(Float4 float4, float f, float f2) {
        return (float4.getW() * f) + f2;
    }

    public static int c(int i, int i2, int i3) {
        return ls4.h(i) + i2 + i3;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return ls4.i(i) + i2 + i3 + i4;
    }

    public static int e(Long l, int i, int i2) {
        return (l.hashCode() + i) * i2;
    }

    public static String f(Long l, String str, String str2) {
        return str + l + str2;
    }

    public static String g(String str, int i, String str2, String str3) {
        return str + i + str2 + str3;
    }

    public static String h(String str, String str2, String str3, List list, String str4) {
        return str + str2 + str3 + list + str4;
    }

    public static String i(String str, String str2, String str3, List list, List list2) {
        return str + list + str2 + list2 + str3;
    }

    public static String j(String str, String str2, ArrayList arrayList) {
        return str + arrayList + str2;
    }

    public static String k(StringBuilder sb, Object obj, char c) {
        sb.append(obj);
        sb.append(c);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, double d, String str2) {
        sb.append(str);
        sb.append(d);
        sb.append(str2);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, boolean z, String str2) {
        sb.append(str);
        sb.append(z);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder n(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ void o(gcj gcjVar) {
        if (gcjVar != null) {
            return;
        }
        rbc.f();
    }

    public static /* synthetic */ void p(hcj hcjVar, jcj jcjVar, jcj jcjVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hcj.a;
        while (!atomicReferenceFieldUpdater.compareAndSet(hcjVar, jcjVar, jcjVar2) && atomicReferenceFieldUpdater.get(hcjVar) == jcjVar) {
        }
    }

    public static /* synthetic */ void q(jcj jcjVar, jcj jcjVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jcj.e;
        while (!atomicReferenceFieldUpdater.compareAndSet(jcjVar, null, jcjVar2) && atomicReferenceFieldUpdater.get(jcjVar) == null) {
        }
    }

    public static void r(String str, String str2, Map map, Set set) {
        str.getClass();
        str2.getClass();
        map.getClass();
        set.getClass();
    }

    public static void s(StringBuilder sb, Boolean bool, String str, Boolean bool2, String str2) {
        sb.append(bool);
        sb.append(str);
        sb.append(bool2);
        sb.append(str2);
    }

    public static void t(StringBuilder sb, Long l, String str, Long l2, String str2) {
        sb.append(l);
        sb.append(str);
        sb.append(l2);
        sb.append(str2);
    }

    public static void u(StringBuilder sb, String str, long j) {
        sb.append((Object) vz4.i(j));
        sb.append(str);
    }

    public static boolean v(int i, a20 a20Var) {
        return yqk.s(a20Var, new w10(i));
    }

    public static /* synthetic */ boolean w(gcj gcjVar, gcj gcjVar2, gcj gcjVar3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gcj.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(gcjVar, gcjVar2, gcjVar3)) {
            if (atomicReferenceFieldUpdater.get(gcjVar) != gcjVar2) {
                return false;
            }
        }
        return true;
    }

    public static float x(Float3 float3, float f, float f2) {
        return (float3.getZ() * f) + f2;
    }

    public static float y(Float4 float4, float f, float f2) {
        return (float4.getY() * f) + f2;
    }

    public static /* synthetic */ boolean z(gcj gcjVar, gcj gcjVar2, gcj gcjVar3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gcj.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(gcjVar, gcjVar2, gcjVar3)) {
            if (atomicReferenceFieldUpdater.get(gcjVar) != gcjVar2) {
                return false;
            }
        }
        return true;
    }
}
