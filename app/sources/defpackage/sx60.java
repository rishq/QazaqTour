package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sx60 {
    public static final up50 a;
    public static final up50 b;
    public static volatile ls30 c;
    public static final Object d;
    public static Context e;

    static {
        new t350(pp60.E3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), (byte) 0);
        new t350(pp60.E3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), (byte) 1);
        new up50(pp60.E3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), (byte) 0);
        new up50(pp60.E3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), (byte) 1);
        a = new up50(pp60.E3("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), (byte) 2);
        b = new up50(pp60.E3("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), (byte) 3);
        d = new Object();
    }

    public static synchronized void a(Context context) {
        if (e != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            e = context.getApplicationContext();
        }
    }

    public static void b() {
        ls30 lr30Var;
        if (c != null) {
            return;
        }
        cn1.x(e);
        synchronized (d) {
            try {
                if (c == null) {
                    IBinder iBinderB = nx9.c(e, nx9.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = xr30.c;
                    if (iBinderB == null) {
                        lr30Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        lr30Var = iInterfaceQueryLocalInterface instanceof ls30 ? (ls30) iInterfaceQueryLocalInterface : new lr30(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", (byte) 0);
                    }
                    c = lr30Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static wgw c(kl40 kl40Var) {
        wgw wgwVarA;
        zzr zzrVar;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            cn1.x(e);
            try {
                b();
                cn1.x(e);
                zzp zzpVar = new zzp((String) kl40Var.b, kl40Var.c, false, new ngn(e), false, true, false);
                try {
                    boolean z = true;
                    char c2 = 1;
                    char c3 = 1;
                    boolean z2 = false;
                    if (kl40Var.d) {
                        lr30 lr30Var = (lr30) c;
                        Parcel parcelE1 = lr30Var.E1();
                        int i = pq40.a;
                        parcelE1.writeInt(1);
                        zzpVar.writeToParcel(parcelE1, 0);
                        Parcel parcelL0 = lr30Var.l0(6, parcelE1);
                        zzrVar = (zzr) pq40.a(parcelL0, zzr.CREATOR);
                        parcelL0.recycle();
                    } else {
                        lr30 lr30Var2 = (lr30) c;
                        Parcel parcelE2 = lr30Var2.E1();
                        int i2 = pq40.a;
                        parcelE2.writeInt(1);
                        zzpVar.writeToParcel(parcelE2, 0);
                        Parcel parcelL1 = lr30Var2.l0(8, parcelE2);
                        zzrVar = (zzr) pq40.a(parcelL1, zzr.CREATOR);
                        parcelL1.recycle();
                    }
                    PackageManager.NameNotFoundException nameNotFoundException = null;
                    if (zzrVar.b) {
                        doy.g(zzrVar.e);
                        wgwVarA = new wgw(z, nameNotFoundException, nameNotFoundException, c3 == true ? 1 : 0);
                    } else {
                        String str = zzrVar.c;
                        nameNotFoundException = dz40.a(zzrVar.d) == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (str == null) {
                            str = "error checking package certificate";
                        }
                        doy.g(zzrVar.e);
                        dz40.a(zzrVar.d);
                        wgwVarA = new wgw(z2, str, nameNotFoundException, c2 == true ? 1 : 0);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    wgwVarA = wgw.A("module call", e2);
                }
            } catch (DynamiteModule$LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                wgwVarA = wgw.A("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return wgwVarA;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static wgw d(String str, cs60 cs60Var, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, cs60Var, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static String e(boolean z, String str, cs60 cs60Var) {
        MessageDigest messageDigest;
        String str2 = (z || !f(str, cs60Var, true, false).c) ? "not allowed" : "debug cert rejected";
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    cn1.x(messageDigest);
                    return coi.m(rr4.w(str2, ": pkg=", str, ", sha256=", eo1.j(messageDigest.digest(cs60Var.e))), ", atk=", z, ", ver=12451000.false");
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        messageDigest = null;
        cn1.x(messageDigest);
        return coi.m(rr4.w(str2, ": pkg=", str, ", sha256=", eo1.j(messageDigest.digest(cs60Var.e))), ", atk=", z, ", ver=12451000.false");
    }

    public static wgw f(String str, cs60 cs60Var, boolean z, boolean z2) {
        try {
            b();
            cn1.x(e);
            zzt zztVar = new zzt(str, cs60Var, z, z2);
            try {
                ls30 ls30Var = c;
                ngn ngnVar = new ngn(e.getPackageManager());
                lr30 lr30Var = (lr30) ls30Var;
                Parcel parcelE1 = lr30Var.E1();
                int i = pq40.a;
                boolean z3 = true;
                parcelE1.writeInt(1);
                zztVar.writeToParcel(parcelE1, 0);
                pq40.b(parcelE1, ngnVar);
                Parcel parcelL0 = lr30Var.l0(5, parcelE1);
                if (parcelL0.readInt() == 0) {
                    z3 = false;
                }
                parcelL0.recycle();
                return z3 ? wgw.g : new p570(new ot60(z, str, cs60Var));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return wgw.A("module call", e2);
            }
        } catch (DynamiteModule$LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return wgw.A("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
