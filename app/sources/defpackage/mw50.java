package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.ads.zzfnl;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mw50 {
    public static final HashMap f = new HashMap();
    public final Context a;
    public final m45 b;
    public final rc2 c;
    public gi40 d;
    public final Object e = new Object();

    public mw50(Context context, m45 m45Var, rc2 rc2Var, gjk gjkVar) {
        this.a = context;
        this.b = m45Var;
        this.c = rc2Var;
    }

    public final gi40 a() {
        gi40 gi40Var;
        synchronized (this.e) {
            gi40Var = this.d;
        }
        return gi40Var;
    }

    public final boolean b(f2w f2wVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                gi40 gi40Var = new gi40(c(f2wVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.a, "msa-r", f2wVar.N(), null, new Bundle(), 2), f2wVar, this.b, this.c);
                if (!gi40Var.M()) {
                    throw new zzfnl(4000, "init failed");
                }
                int iE = gi40Var.E();
                if (iE != 0) {
                    throw new zzfnl(4001, "ci: " + iE);
                }
                synchronized (this.e) {
                    gi40 gi40Var2 = this.d;
                    if (gi40Var2 != null) {
                        try {
                            gi40Var2.L();
                        } catch (zzfnl e) {
                            this.c.u(e.b, -1L, e);
                        }
                        this.d = gi40Var;
                    } else {
                        this.d = gi40Var;
                    }
                    throw th;
                }
                this.c.v(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzfnl(2004, e2);
            }
        } catch (zzfnl e3) {
            this.c.u(e3.b, System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.c.u(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }

    public final synchronized Class c(f2w f2wVar) {
        try {
            String strH = ((k540) f2wVar.c).H();
            HashMap map = f;
            Class cls = (Class) map.get(strH);
            if (cls != null) {
                return cls;
            }
            try {
                if (!gjk.a1((File) f2wVar.d)) {
                    throw new zzfnl(2026, "VM did not pass signature verification");
                }
                try {
                    File file = (File) f2wVar.e;
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(((File) f2wVar.d).getAbsolutePath(), file.getAbsolutePath(), null, this.a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strH, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzfnl(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zzfnl(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zzfnl(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zzfnl(2026, e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
