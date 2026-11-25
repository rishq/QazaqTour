package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class mu40 extends v140 {
    private static final Map zzb = new ConcurrentHashMap();
    protected ul50 zzc;
    private int zzd;

    public mu40() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ul50.f;
    }

    public static mu40 e(Class cls) {
        Map map = zzb;
        mu40 mu40Var = (mu40) map.get(cls);
        if (mu40Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mu40Var = (mu40) map.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (mu40Var != null) {
            return mu40Var;
        }
        try {
            mu40 mu40Var2 = (mu40) ((mu40) xo50.a.allocateInstance(cls)).c(6, null);
            if (mu40Var2 != null) {
                map.put(cls, mu40Var2);
                return mu40Var2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static ay40 f(ay40 ay40Var) {
        int size = ay40Var.size();
        return ay40Var.m(size == 0 ? 10 : size + size);
    }

    public static Object g(Method method, mu40 mu40Var, Object... objArr) {
        try {
            return method.invoke(mu40Var, objArr);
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

    public static void i(Class cls, mu40 mu40Var) {
        mu40Var.h();
        zzb.put(cls, mu40Var);
    }

    @Override // defpackage.v140
    public final int a(le50 le50Var) {
        if (k()) {
            int iE = le50Var.e(this);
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
        int iE2 = le50Var.e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Level.ALL_INT) | iE2;
            return iE2;
        }
        k530.f(fbu.f(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object c(int i, mu40 mu40Var);

    public final int d() {
        if (k()) {
            int iE = yc50.c.a(getClass()).e(this);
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
        int iE2 = yc50.c.a(getClass()).e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Level.ALL_INT) | iE2;
            return iE2;
        }
        k530.f(fbu.f(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return yc50.c.a(getClass()).g(this, (mu40) obj);
    }

    public final void h() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (k()) {
            return yc50.c.a(getClass()).h(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iH = yc50.c.a(getClass()).h(this);
        this.zza = iH;
        return iH;
    }

    public final void j() {
        this.zzd = (this.zzd & Level.ALL_INT) | Integer.MAX_VALUE;
    }

    public final boolean k() {
        return (this.zzd & Level.ALL_INT) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = y950.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        y950.c(this, sb, 0);
        return sb.toString();
    }
}
