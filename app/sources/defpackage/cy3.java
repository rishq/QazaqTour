package defpackage;

import com.mapbox.bindgen.RecordUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class cy3 implements uw3 {
    public static /* synthetic */ int A(v13 v13Var) {
        if (v13Var instanceof ne2) {
            return 0;
        }
        return v13Var instanceof kf2 ? 1 : -2;
    }

    public static /* synthetic */ int B(v13 v13Var) {
        if (v13Var instanceof gf2) {
            return 0;
        }
        if (v13Var instanceof pe2) {
            return 1;
        }
        if (v13Var instanceof ve2) {
            return 2;
        }
        return v13Var instanceof df2 ? 3 : -2;
    }

    public static /* synthetic */ int C(v13 v13Var) {
        if (v13Var instanceof jf2) {
            return 0;
        }
        if (v13Var instanceof re2) {
            return 1;
        }
        return v13Var instanceof kf2 ? 2 : -2;
    }

    public static /* synthetic */ int D(v13 v13Var) {
        if (v13Var instanceof oe2) {
            return 0;
        }
        if (v13Var instanceof re2) {
            return 1;
        }
        if (v13Var instanceof ue2) {
            return 2;
        }
        if (v13Var instanceof xe2) {
            return 3;
        }
        if (v13Var instanceof qe2) {
            return 4;
        }
        if (v13Var instanceof pe2) {
            return 5;
        }
        if (v13Var instanceof gf2) {
            return 6;
        }
        if (v13Var instanceof se2) {
            return 7;
        }
        if (v13Var instanceof ve2) {
            return 8;
        }
        if (v13Var instanceof ye2) {
            return 9;
        }
        return v13Var instanceof ze2 ? 10 : -2;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int b(int i, int i2, CharSequence charSequence) {
        return (charSequence.hashCode() + i) * i2;
    }

    public static int c(Boolean bool, int i, int i2) {
        return (bool.hashCode() + i) * i2;
    }

    public static int d(Integer num, f2s f2sVar, i72 i72Var) {
        int iIntValue = num.intValue();
        f2sVar.getClass();
        i72Var.getClass();
        return iIntValue;
    }

    public static euw e(fw6 fw6Var, ll20 ll20Var, zpu zpuVar, fw6 fw6Var2) {
        fw6Var.getClass();
        return new euw(ll20Var, zpuVar, fw6Var2);
    }

    public static bpy f(wce wceVar, o7l o7lVar, wa1 wa1Var, int i) {
        h7z.f(wceVar, o7lVar, wa1Var);
        return new bpy(i);
    }

    public static String g(float f, String str, StringBuilder sb) {
        sb.append(f);
        sb.append(str);
        return sb.toString();
    }

    public static String h(int i, int i2, wce wceVar) {
        return new bpy(i).c(wceVar, i2);
    }

    public static String i(long j, String str, String str2, String str3) {
        return str + j + str2 + str3;
    }

    public static String j(tfg tfgVar, String str, String str2) {
        return str + tfgVar + str2;
    }

    public static String k(String str, c6d c6dVar, String str2) {
        return str + c6dVar + str2;
    }

    public static String l(String str, Object obj, char c) {
        return str + obj + c;
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, Object obj) {
        sb.append(obj);
        sb.append(str);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(RecordUtils.fieldToString(str));
        sb.append(str2);
        return sb.toString();
    }

    public static void p(int i, int i2, int i3, int i4, int i5) {
        va20.L(i);
        va20.L(i2);
        va20.L(i3);
        va20.L(i4);
        va20.L(i5);
    }

    public static void q(int i, String str, String str2) {
        sm30.I(str2, str + i);
    }

    public static void r(String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static void s(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean t(AtomicReference atomicReference, iza izaVar) {
        while (!atomicReference.compareAndSet(null, izaVar)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(AtomicReference atomicReference, Throwable th) {
        while (!atomicReference.compareAndSet(null, th)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int w(pu puVar) {
        if (puVar instanceof pu.c) {
            return 0;
        }
        return puVar instanceof pu.b ? 1 : -2;
    }

    public static /* synthetic */ int x(nm2 nm2Var) {
        if (nm2Var == null) {
            return -1;
        }
        if (nm2Var instanceof jm2) {
            return 0;
        }
        return nm2Var instanceof mm2 ? 1 : -2;
    }

    public static /* synthetic */ int y(v13 v13Var) {
        if (v13Var instanceof cf2) {
            return 0;
        }
        if (v13Var instanceof ye2) {
            return 1;
        }
        if (v13Var instanceof ze2) {
            return 2;
        }
        if (v13Var instanceof if2) {
            return 3;
        }
        if (v13Var instanceof ff2) {
            return 4;
        }
        return v13Var instanceof hf2 ? 5 : -2;
    }

    public static /* synthetic */ int z(v13 v13Var) {
        if (v13Var instanceof jf2) {
            return 0;
        }
        if (v13Var instanceof re2) {
            return 1;
        }
        if (v13Var instanceof kf2) {
            return 2;
        }
        return v13Var instanceof af2 ? 3 : -2;
    }
}
