package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.internal.ads.zzgyz;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rh60 extends rg60 {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, rh60> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd;
    protected zi60 zzt;

    public rh60() {
        this.zzq = 0;
        this.zzd = -1;
        this.zzt = zi60.f;
    }

    public static ti60 g() {
        return ti60.f;
    }

    public static zh60 h(zh60 zh60Var) {
        int size = zh60Var.size();
        return zh60Var.g(size + size);
    }

    public static Object j(Method method, rh60 rh60Var, Object... objArr) {
        try {
            return method.invoke(rh60Var, objArr);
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

    public static ui60 k(rh60 rh60Var, String str, Object[] objArr) {
        return new ui60(rh60Var, str, objArr);
    }

    public static void m(Class cls, rh60 rh60Var) {
        rh60Var.l();
        zzc.put(cls, rh60Var);
    }

    public static rh60 o(Class cls) {
        rh60 rh60Var = zzc.get(cls);
        if (rh60Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rh60Var = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rh60Var != null) {
            return rh60Var;
        }
        try {
            rh60 rh60Var2 = (rh60) ((rh60) cj60.a.allocateInstance(cls)).v(qh60.zzf, null);
            if (rh60Var2 != null) {
                zzc.put(cls, rh60Var2);
                return rh60Var2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static rh60 q(rh60 rh60Var, bh60 bh60Var, jh60 jh60Var) {
        zq3 zq3VarU = bh60Var.u();
        rh60 rh60VarS = s(rh60Var, zq3VarU, jh60Var);
        zq3VarU.A();
        w(rh60VarS);
        return rh60VarS;
    }

    public static rh60 r(rh60 rh60Var, byte[] bArr, jh60 jh60Var) throws zzgwz {
        rh60 rh60VarX = x(rh60Var, bArr, bArr.length, jh60Var);
        w(rh60VarX);
        return rh60VarX;
    }

    public static rh60 s(rh60 rh60Var, zq3 zq3Var, jh60 jh60Var) throws zzgwz {
        rh60 rh60VarP = rh60Var.p();
        try {
            xi60 xi60VarA = si60.c.a(rh60VarP.getClass());
            m13 m13Var = (m13) zq3Var.b;
            if (m13Var == null) {
                m13Var = new m13(zq3Var);
            }
            xi60VarA.d(rh60VarP, m13Var, jh60Var);
            xi60VarA.a(rh60VarP);
            return rh60VarP;
        } catch (zzgwz e) {
            if (e.b) {
                throw new zzgwz(e.getMessage(), e);
            }
            throw e;
        } catch (zzgyz e2) {
            vf30.j(e2.getMessage());
            return null;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgwz) {
                throw ((zzgwz) e3.getCause());
            }
            throw new zzgwz(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzgwz) {
                throw ((zzgwz) e4.getCause());
            }
            throw e4;
        }
    }

    public static void w(rh60 rh60Var) {
        if (rh60Var == null || y(rh60Var, true)) {
            return;
        }
        vf30.j(new zzgyz().getMessage());
    }

    public static rh60 x(rh60 rh60Var, byte[] bArr, int i, jh60 jh60Var) throws zzgwz {
        if (i == 0) {
            return rh60Var;
        }
        rh60 rh60VarP = rh60Var.p();
        try {
            xi60 xi60VarA = si60.c.a(rh60VarP.getClass());
            xi60VarA.i(rh60VarP, bArr, 0, i, new u42(jh60Var));
            xi60VarA.a(rh60VarP);
            return rh60VarP;
        } catch (zzgwz e) {
            if (e.b) {
                throw new zzgwz(e.getMessage(), e);
            }
            throw e;
        } catch (zzgyz e2) {
            vf30.j(e2.getMessage());
            return null;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgwz) {
                throw ((zzgwz) e3.getCause());
            }
            throw new zzgwz(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    public static final boolean y(rh60 rh60Var, boolean z) {
        byte bByteValue = ((Byte) rh60Var.v(qh60.zza, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zF = si60.c.a(rh60Var.getClass()).f(rh60Var);
        if (z) {
            rh60Var.v(qh60.zzb, true == zF ? rh60Var : null);
        }
        return zF;
    }

    @Override // defpackage.rg60
    public final int a(xi60 xi60Var) {
        int iH;
        int iH2;
        if (u()) {
            if (xi60Var == null) {
                iH2 = si60.c.a(getClass()).h(this);
            } else {
                iH2 = xi60Var.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            k530.f(fbu.f(iH2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (xi60Var == null) {
            iH = si60.c.a(getClass()).h(this);
        } else {
            iH = xi60Var.h(this);
        }
        e(iH);
        return iH;
    }

    public final void e(int i) {
        if (i >= 0) {
            this.zzd = i | (this.zzd & Integer.MIN_VALUE);
        } else {
            k530.f(fbu.f(i, "serialized size must be non-negative, was "));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return si60.c.a(getClass()).j(this, (rh60) obj);
    }

    public final oh60 f() {
        return (oh60) v(qh60.zze, null);
    }

    public final int hashCode() {
        if (u()) {
            return si60.c.a(getClass()).g(this);
        }
        int i = this.zzq;
        if (i != 0) {
            return i;
        }
        int iG = si60.c.a(getClass()).g(this);
        this.zzq = iG;
        return iG;
    }

    public final qi60 i() {
        return (qi60) v(qh60.zzg, null);
    }

    public final void l() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final oh60 n() {
        oh60 oh60Var = (oh60) v(qh60.zze, null);
        if (oh60Var.b.equals(this)) {
            return oh60Var;
        }
        oh60Var.d();
        rh60 rh60Var = oh60Var.c;
        si60.c.a(rh60Var.getClass()).b(rh60Var, this);
        return oh60Var;
    }

    public final rh60 p() {
        return (rh60) v(qh60.zzd, null);
    }

    public final void t(hh60 hh60Var) {
        xi60 xi60VarA = si60.c.a(getClass());
        w030 w030Var = hh60Var.a;
        if (w030Var == null) {
            w030Var = new w030(hh60Var);
        }
        xi60VarA.e(this, w030Var);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = ki60.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        ki60.c(this, sb, 0);
        return sb.toString();
    }

    public final boolean u() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object v(qh60 qh60Var, rh60 rh60Var);
}
