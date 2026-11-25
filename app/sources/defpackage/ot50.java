package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ot50 extends lb50 {
    private static final Map zzb = new ConcurrentHashMap();
    protected fm60 zzc;
    private int zzd;

    public ot50() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = fm60.f;
    }

    public static final boolean d(ot50 ot50Var, boolean z) {
        byte bByteValue = ((Byte) ot50Var.e(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = jf60.c.b(ot50Var.getClass()).d(ot50Var);
        if (z) {
            ot50Var.e(2);
        }
        return zD;
    }

    public static ot50 j(Class cls) {
        Map map = zzb;
        ot50 ot50Var = (ot50) map.get(cls);
        if (ot50Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ot50Var = (ot50) map.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ot50Var != null) {
            return ot50Var;
        }
        try {
            ot50 ot50Var2 = (ot50) ((ot50) tm60.a.allocateInstance(cls)).e(6);
            if (ot50Var2 != null) {
                map.put(cls, ot50Var2);
                return ot50Var2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static ag60 l() {
        return ag60.f;
    }

    public static Object m(Method method, ot50 ot50Var, Object... objArr) {
        try {
            return method.invoke(ot50Var, objArr);
        } catch (IllegalAccessException e) {
            rbc.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            rbc.i("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static kg60 n(ot50 ot50Var, String str, Object[] objArr) {
        return new kg60(ot50Var, str, objArr);
    }

    public static void q(Class cls, ot50 ot50Var) {
        ot50Var.p();
        zzb.put(cls, ot50Var);
    }

    @Override // defpackage.lb50
    public final int b(zg60 zg60Var) {
        if (s()) {
            int iE = zg60Var.e(this);
            if (iE >= 0) {
                return iE;
            }
            k530.f(fbu.f(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = zg60Var.e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Level.ALL_INT) | iE2;
            return iE2;
        }
        k530.f(fbu.f(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object e(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return jf60.c.b(getClass()).f(this, (ot50) obj);
    }

    public final int f() {
        if (s()) {
            int iE = jf60.c.b(getClass()).e(this);
            if (iE >= 0) {
                return iE;
            }
            k530.f(fbu.f(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = jf60.c.b(getClass()).e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Level.ALL_INT) | iE2;
            return iE2;
        }
        k530.f(fbu.f(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean g() {
        return d(this, true);
    }

    public final rr50 h() {
        return (rr50) e(5);
    }

    public final int hashCode() {
        if (s()) {
            return jf60.c.b(getClass()).i(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int i2 = jf60.c.b(getClass()).i(this);
        this.zza = i2;
        return i2;
    }

    public final rr50 i() {
        rr50 rr50Var = (rr50) e(5);
        if (!rr50Var.b.equals(this)) {
            if (!rr50Var.c.s()) {
                ot50 ot50VarK = rr50Var.b.k();
                jf60.a().b(ot50VarK.getClass()).b(ot50VarK, rr50Var.c);
                rr50Var.c = ot50VarK;
            }
            ot50 ot50Var = rr50Var.c;
            jf60.a().b(ot50Var.getClass()).b(ot50Var, this);
        }
        return rr50Var;
    }

    public final ot50 k() {
        return (ot50) e(4);
    }

    public final void o() {
        jf60.c.b(getClass()).a(this);
        p();
    }

    public final void p() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void r() {
        this.zzd = (this.zzd & Level.ALL_INT) | Integer.MAX_VALUE;
    }

    public final boolean s() {
        return (this.zzd & Level.ALL_INT) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = dc60.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        dc60.c(this, sb, 0);
        return sb.toString();
    }
}
