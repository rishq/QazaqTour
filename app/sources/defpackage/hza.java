package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.google.android.filament.utils.Float3;
import com.google.android.filament.utils.Float4;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class hza {
    public static /* synthetic */ int A(jsb jsbVar) {
        if (jsbVar == null) {
            return -1;
        }
        if (jsbVar instanceof isb) {
            return 0;
        }
        if (jsbVar instanceof vrb) {
            return 1;
        }
        return jsbVar instanceof wrb ? 2 : -2;
    }

    public static /* synthetic */ int B(kor korVar) {
        if (korVar == null) {
            return -1;
        }
        if (korVar instanceof jor) {
            return 0;
        }
        if (korVar instanceof ior) {
            return 1;
        }
        if (korVar instanceof gor) {
            return 2;
        }
        return korVar instanceof hor ? 3 : -2;
    }

    public static /* synthetic */ int C(a aVar) {
        if (aVar instanceof a.b) {
            return 0;
        }
        if (aVar instanceof a.d) {
            return 1;
        }
        if (aVar instanceof a.C0030a) {
            return 2;
        }
        return aVar instanceof a.c ? 3 : -2;
    }

    public static /* synthetic */ int D(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof oqb) {
            return 0;
        }
        return obj instanceof kqb ? 1 : -2;
    }

    public static float a(Float3 float3, float f) {
        return Math.abs(f - float3.getX());
    }

    public static float b(Float4 float4, float f) {
        return Math.abs(f - float4.getW());
    }

    public static String c(long j, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    public static String d(wce wceVar, int i, int i2, wce wceVar2, boolean z) {
        wceVar.F0(i);
        String strD0 = uq50.d0(wceVar2, i2);
        wceVar.w(z);
        return strD0;
    }

    public static String e(vie vieVar, String str, String str2) {
        return str + vieVar + str2;
    }

    public static String f(String str, irj irjVar, String str2) {
        return str + irjVar + str2;
    }

    public static StringBuilder g(String str, Long l, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(l);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder h(String str, String str2, String str3, Long l, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(l);
        sb.append(str4);
        return sb;
    }

    public static void i(int i, gh5 gh5Var, wce wceVar, boolean z) {
        gh5Var.invoke(wceVar, Integer.valueOf(i));
        wceVar.w(z);
    }

    public static void j(String str, String str2, String str3, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }

    public static void k(String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
    }

    public static /* synthetic */ boolean l(AtomicReference atomicReference, Throwable th, Throwable th2) {
        while (!atomicReference.compareAndSet(th, th2)) {
            if (atomicReference.get() != th) {
                return false;
            }
        }
        return true;
    }

    public static float m(Float3 float3, float f) {
        return Math.abs(f - float3.getY());
    }

    public static float n(Float4 float4, float f) {
        return Math.abs(f - float4.getX());
    }

    public static float o(Float3 float3, float f) {
        return Math.abs(f - float3.getZ());
    }

    public static float p(Float4 float4, float f) {
        return Math.abs(f - float4.getY());
    }

    public static float q(Float3 float3, float f) {
        return Math.abs(float3.getX() - f);
    }

    public static float r(Float4 float4, float f) {
        return Math.abs(f - float4.getZ());
    }

    public static float s(Float3 float3, float f) {
        return Math.abs(float3.getY() - f);
    }

    public static float t(Float4 float4, float f) {
        return Math.abs(float4.getW() - f);
    }

    public static float u(Float3 float3, float f) {
        return Math.abs(float3.getZ() - f);
    }

    public static float v(Float4 float4, float f) {
        return Math.abs(float4.getX() - f);
    }

    public static float w(Float4 float4, float f) {
        return Math.abs(float4.getY() - f);
    }

    public static float x(Float4 float4, float f) {
        return Math.abs(float4.getZ() - f);
    }

    public static /* synthetic */ int y(bqb bqbVar) {
        if (bqbVar == null) {
            return -1;
        }
        if (bqbVar instanceof aqb) {
            return 0;
        }
        if (bqbVar instanceof zpb) {
            return 1;
        }
        return bqbVar instanceof ypb ? 2 : -2;
    }

    public static /* synthetic */ int z(sqb sqbVar) {
        if (sqbVar == null) {
            return -1;
        }
        if (sqbVar instanceof kqb) {
            return 0;
        }
        return sqbVar instanceof jqb ? 1 : -2;
    }
}
