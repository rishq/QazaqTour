package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dr60 extends vn60 {
    private static Map<Class<?>, dr60> zzc = new ConcurrentHashMap();
    protected dv60 zzb;
    private int zzd;

    public dr60() {
        this.zza = 0;
        this.zzd = -1;
        this.zzb = dv60.f;
    }

    public static Object d(Method method, dr60 dr60Var, Object... objArr) {
        try {
            return method.invoke(dr60Var, objArr);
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

    public static dr60 e(Class cls) {
        dr60 dr60Var = zzc.get(cls);
        if (dr60Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dr60Var = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dr60Var != null) {
            return dr60Var;
        }
        try {
            dr60 dr60Var2 = (dr60) ((dr60) fv60.a.allocateInstance(cls)).c(6);
            if (dr60Var2 != null) {
                zzc.put(cls, dr60Var2);
                return dr60Var2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static void f(Class cls, dr60 dr60Var) {
        dr60Var.k();
        zzc.put(cls, dr60Var);
    }

    @Override // defpackage.vn60
    public final int a(qu60 qu60Var) {
        int iG;
        int iG2;
        if (l()) {
            if (qu60Var == null) {
                lu60 lu60Var = lu60.c;
                lu60Var.getClass();
                iG2 = lu60Var.a(getClass()).g(this);
            } else {
                iG2 = qu60Var.g(this);
            }
            if (iG2 >= 0) {
                return iG2;
            }
            k530.f(fbu.f(iG2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (qu60Var == null) {
            lu60 lu60Var2 = lu60.c;
            lu60Var2.getClass();
            iG = lu60Var2.a(getClass()).g(this);
        } else {
            iG = qu60Var.g(this);
        }
        g(iG);
        return iG;
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        lu60 lu60Var = lu60.c;
        lu60Var.getClass();
        return lu60Var.a(getClass()).c(this, (dr60) obj);
    }

    public final void g(int i) {
        if (i < 0) {
            k530.f(fbu.f(i, "serialized size must be non-negative, was "));
        } else {
            this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & Level.ALL_INT);
        }
    }

    public final cr60 h() {
        return (cr60) c(5);
    }

    public final int hashCode() {
        if (l()) {
            lu60 lu60Var = lu60.c;
            lu60Var.getClass();
            return lu60Var.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        lu60 lu60Var2 = lu60.c;
        lu60Var2.getClass();
        int iF = lu60Var2.a(getClass()).f(this);
        this.zza = iF;
        return iF;
    }

    public final cr60 i() {
        cr60 cr60Var = (cr60) c(5);
        cr60Var.a(this);
        return cr60Var;
    }

    public final void j() {
        lu60 lu60Var = lu60.c;
        lu60Var.getClass();
        lu60Var.a(getClass()).d(this);
        k();
    }

    public final void k() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean l() {
        return (this.zzd & Level.ALL_INT) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = vt60.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        vt60.c(this, sb, 0);
        return sb.toString();
    }
}
