package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qm60 {
    public static final Object g = new Object();
    public static volatile yg60 h;
    public static final AtomicInteger i;
    public final rc2 a;
    public final String b;
    public final Object c;
    public volatile int d = -1;
    public volatile Object e;
    public final /* synthetic */ byte f;

    static {
        new AtomicReference();
        i = new AtomicInteger();
    }

    public qm60(rc2 rc2Var, String str, Object obj, byte b) {
        this.f = b;
        rc2Var.getClass();
        if (((Uri) rc2Var.c) == null) {
            k530.l("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = rc2Var;
        this.b = str;
        this.c = obj;
    }

    public final Object a() {
        int i2 = i.get();
        if (this.d < i2) {
            synchronized (this) {
                try {
                    if (this.d < i2) {
                        yg60 yg60Var = h;
                        zao zaoVar = u0.b;
                        String str = null;
                        if (yg60Var != null) {
                            zaoVar = (zao) yg60Var.b.get();
                            if (zaoVar.b()) {
                                oi60 oi60Var = (oi60) zaoVar.a();
                                rc2 rc2Var = this.a;
                                Uri uri = (Uri) rc2Var.c;
                                String str2 = (String) rc2Var.e;
                                String str3 = this.b;
                                oi60Var.getClass();
                                obw obwVar = uri != null ? (obw) oi60Var.a.get(uri.toString()) : null;
                                if (obwVar != null) {
                                    if (str2 != null) {
                                        str3 = str2 + str3;
                                    }
                                    str = (String) obwVar.get(str3);
                                }
                            }
                        }
                        ln1.E("Must call PhenotypeFlagInitializer.maybeInit() first", yg60Var != null);
                        this.a.getClass();
                        Object objD = d(yg60Var);
                        if (objD == null && (objD = c(yg60Var)) == null) {
                            objD = this.c;
                        }
                        if (zaoVar.b()) {
                            objD = str == null ? this.c : b(str);
                        }
                        this.e = objD;
                        this.d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    public final Object b(Object obj) {
        byte b = this.f;
        String strM = this.b;
        rc2 rc2Var = this.a;
        switch (b) {
            case 0:
                if (obj instanceof Long) {
                    return (Long) obj;
                }
                if (obj instanceof String) {
                    try {
                        return Long.valueOf(Long.parseLong((String) obj));
                    } catch (NumberFormatException unused) {
                    }
                }
                String str = (String) rc2Var.e;
                if (str == null || !str.isEmpty()) {
                    strM = d6e.m(str, strM);
                }
                Log.e("PhenotypeFlag", "Invalid long value for " + strM + ": " + String.valueOf(obj));
                return null;
            case 1:
                if (obj instanceof Double) {
                    return (Double) obj;
                }
                if (obj instanceof Float) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (obj instanceof String) {
                    try {
                        return Double.valueOf(Double.parseDouble((String) obj));
                    } catch (NumberFormatException unused2) {
                    }
                }
                String str2 = (String) rc2Var.e;
                if (str2 == null || !str2.isEmpty()) {
                    strM = d6e.m(str2, strM);
                }
                Log.e("PhenotypeFlag", "Invalid double value for " + strM + ": " + String.valueOf(obj));
                return null;
            case 2:
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    String str3 = (String) obj;
                    if (w960.c.matcher(str3).matches()) {
                        return Boolean.TRUE;
                    }
                    if (w960.d.matcher(str3).matches()) {
                        return Boolean.FALSE;
                    }
                }
                String str4 = (String) rc2Var.e;
                if (str4 == null || !str4.isEmpty()) {
                    strM = d6e.m(str4, strM);
                }
                Log.e("PhenotypeFlag", "Invalid boolean value for " + strM + ": " + String.valueOf(obj));
                return null;
            default:
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
        }
    }

    public final Object c(yg60 yg60Var) {
        zk60 zk60Var;
        String strM;
        if (!this.a.b) {
            Context context = yg60Var.a;
            synchronized (zk60.class) {
                try {
                    zk60Var = zk60.e;
                    if (zk60Var == null) {
                        zk60Var = b3j.t(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zk60(context, (byte) 0) : new zk60((byte) 0);
                        zk60.e = zk60Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            rc2 rc2Var = this.a;
            if (rc2Var.b) {
                strM = null;
            } else {
                String str = (String) rc2Var.d;
                strM = this.b;
                if (str == null || !str.isEmpty()) {
                    strM = d6e.m(str, strM);
                }
            }
            Object objL = zk60Var.l(strM);
            if (objL != null) {
                return b(objL);
            }
        }
        return null;
    }

    public final Object d(yg60 yg60Var) {
        mg60 mg60VarB;
        Uri uri = (Uri) this.a.c;
        if (uri == null) {
            Context context = yg60Var.a;
            j52 j52Var = fn60.b;
            throw null;
        }
        Context context2 = yg60Var.a;
        zao zaoVar = em60.a;
        String authority = uri.getAuthority();
        boolean zBooleanValue = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
        } else if (em60.a.b()) {
            zBooleanValue = ((Boolean) em60.a.a()).booleanValue();
        } else {
            synchronized (em60.b) {
                try {
                    if (em60.a.b()) {
                        zBooleanValue = ((Boolean) em60.a.a()).booleanValue();
                    } else {
                        try {
                            if (!"com.google.android.gms".equals(context2.getPackageName())) {
                                ProviderInfo providerInfoResolveContentProvider = context2.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                                if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                                }
                                em60.a = new o3r(Boolean.valueOf(zBooleanValue));
                                zBooleanValue = ((Boolean) em60.a.a()).booleanValue();
                            }
                            if ((context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                zBooleanValue = true;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        em60.a = new o3r(Boolean.valueOf(zBooleanValue));
                        zBooleanValue = ((Boolean) em60.a.a()).booleanValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (zBooleanValue) {
            this.a.getClass();
            mg60VarB = mg60.b(yg60Var.a.getContentResolver(), (Uri) this.a.c, new hl30((byte) 17));
        } else {
            mg60VarB = null;
        }
        if (mg60VarB != null) {
            String str = (String) this.a.e;
            String strM = this.b;
            if (str == null || !str.isEmpty()) {
                strM = d6e.m(str, strM);
            }
            Object objL = mg60VarB.l(strM);
            if (objL != null) {
                return b(objL);
            }
        }
        return null;
    }
}
