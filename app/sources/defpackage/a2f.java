package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a2f {
    public static a2f c;
    public final Context a;
    public volatile String b;

    public a2f(Context context) {
        this.a = context.getApplicationContext();
    }

    public static a2f a(Context context) {
        a2f a2fVar;
        cn1.x(context);
        synchronized (a2f.class) {
            try {
                a2fVar = c;
                if (a2fVar == null) {
                    sx60.a(context);
                    a2fVar = new a2f(context);
                    c = a2fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a2fVar;
    }

    public static final boolean c(PackageInfo packageInfo, boolean z) {
        fx30 fx30VarQ;
        if (packageInfo != null) {
            if (z && (a.GOOGLE_PLAY_STORE_PACKAGE.equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                fx30 fx30Var = z ? qv60.c : qv60.b;
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    fx30VarQ = yv30.q();
                } else {
                    gt30 gt30Var = yv30.c;
                    an5 an5Var = new an5();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        an5Var.d(signature.toByteArray());
                    }
                    fx30VarQ = an5Var.e();
                }
                if (fx30VarQ.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                yv30 yv30VarN = fx30VarQ.n();
                int size = yv30VarN.size();
                int i = 0;
                while (i < size) {
                    byte[] bArr = (byte[]) yv30VarN.get(i);
                    gt30 gt30VarT = fx30Var.listIterator(0);
                    do {
                        int i2 = i + 1;
                        if (!gt30VarT.hasNext()) {
                            i = i2;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) gt30VarT.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? d(packageInfo, qv60.a) : d(packageInfo, qv60.a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static pp60 d(PackageInfo packageInfo, pp60... pp60VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            cs60 cs60Var = new cs60(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < pp60VarArr.length; i++) {
                if (pp60VarArr[i].equals(cs60Var)) {
                    return pp60VarArr[i];
                }
            }
        }
        return null;
    }

    public final boolean b(int i) {
        wgw wgwVarY;
        wgw wgwVarY2;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            wgwVarY = wgw.y("no pkgs");
        } else {
            wgwVarY = null;
            for (String str : packagesForUid) {
                if (str == null) {
                    wgwVarY = wgw.y("null pkg");
                } else if (str.equals(this.b)) {
                    wgwVarY = wgw.g;
                } else {
                    up50 up50Var = sx60.a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            sx60.b();
                            boolean zE3 = ((lr30) sx60.c).E3();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zE3) {
                                xd50 xd50Var = new xd50((byte) 10);
                                xd50Var.d(str);
                                xd50Var.h(p1f.a(this.a));
                                xd50Var.j();
                                wgwVarY2 = sx60.c(xd50Var.l());
                            } else {
                                try {
                                    PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, 134217792);
                                    boolean zA = p1f.a(this.a);
                                    if (packageInfo == null) {
                                        wgwVarY2 = wgw.y("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            wgwVarY2 = wgw.y("single cert required");
                                        } else {
                                            cs60 cs60Var = new cs60(packageInfo.signatures[0].toByteArray());
                                            String str2 = packageInfo.packageName;
                                            wgw wgwVarD = sx60.d(str2, cs60Var, zA, false);
                                            wgwVarY2 = (!wgwVarD.c || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !sx60.d(str2, cs60Var, false, true).c) ? wgwVarD : wgw.y("debuggable release cert app rejected");
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException e) {
                                    wgwVarY = wgw.A("no pkg ".concat(str), e);
                                }
                            }
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    } catch (RemoteException | DynamiteModule$LoadingException e2) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (wgwVarY2.c) {
                        this.b = str;
                    }
                    wgwVarY = wgwVarY2;
                }
                if (!wgwVarY.c) {
                }
            }
            cn1.x(wgwVarY);
        }
        wgwVarY.C();
        return wgwVarY.c;
    }
}
