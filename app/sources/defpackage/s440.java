package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s440 extends d540 {
    public static final dhh l = new dhh((byte) 1);
    public final x140 i;
    public final Context j;
    public final a340 k;

    public s440(k440 k440Var, z140 z140Var, int i, Context context, x140 x140Var, a340 a340Var) {
        super(k440Var, "Ve21h85y8zyXmD7mYX40CbhQPgnShWjzbHE4yCJKJ6FL+RV7KGtw6p1aNaOQtQCP", "DdaQauG5oPDgpLWEm8FjS9mWezFUY9FDIRvqk+aVXxI=", z140Var, i, 27);
        this.j = context;
        this.i = x140Var;
        this.k = a340Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0070 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[Catch: all -> 0x0024, InterruptedException | ExecutionException -> 0x00bd, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009b A[Catch: all -> 0x0024, InterruptedException | ExecutionException -> 0x00bd, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1 A[Catch: all -> 0x0024, InterruptedException | ExecutionException -> 0x00bd, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6 A[Catch: all -> 0x0024, InterruptedException | ExecutionException -> 0x00bd, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:16:0x002a, B:18:0x0034, B:64:0x00ea, B:65:0x00f0, B:20:0x003e, B:22:0x0042, B:63:0x00e7, B:23:0x0048, B:25:0x0070, B:27:0x0076, B:29:0x007c, B:32:0x0084, B:38:0x0090, B:39:0x0092, B:41:0x0096, B:45:0x00a1, B:47:0x00a8, B:46:0x00a6, B:48:0x00ab, B:50:0x00b1, B:52:0x00b7, B:42:0x009b, B:55:0x00be, B:57:0x00d5, B:61:0x00de), top: B:79:0x000d }] */
    @Override // defpackage.d540
    public final void a() {
        qb40 qb40Var;
        Boolean bool;
        String strR0;
        x240 x240Var;
        String str;
        x240 x240VarC;
        boolean z;
        k440 k440Var;
        qvy qvyVar;
        Object obj;
        m240 m240VarB;
        Future future;
        x240 x240Var2;
        AtomicReference atomicReferenceB = l.b(this.j.getPackageName());
        synchronized (atomicReferenceB) {
            try {
                x240 x240Var3 = (x240) atomicReferenceB.get();
                if (x240Var3 == null) {
                    if (this.k != null) {
                        x240VarC = c();
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(!this.i.B());
                        qa40 qa40Var = xa40.s2;
                        qb40Var = qb40.d;
                        bool = (Boolean) qb40Var.c.a(qa40Var);
                        if (((Boolean) qb40Var.c.a(xa40.r2)).booleanValue()) {
                            strR0 = b();
                        } else {
                            strR0 = null;
                        }
                        if (bool.booleanValue() && this.b.l) {
                            if (strR0 != null || strR0.isEmpty()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                k440Var = this.b;
                                try {
                                    qvyVar = k440Var.j;
                                    if (qvyVar != null) {
                                        obj = (r660) qvyVar.c;
                                    } else {
                                        obj = k440Var.i;
                                    }
                                    if (obj != null) {
                                        if (qvyVar != null) {
                                            future = (r660) qvyVar.c;
                                        } else {
                                            future = k440Var.i;
                                        }
                                        future.get();
                                    }
                                    m240VarB = k440Var.b();
                                    if (m240VarB == null && m240VarB.f0()) {
                                        strR0 = m240VarB.r0();
                                    } else {
                                        strR0 = null;
                                    }
                                } catch (InterruptedException | ExecutionException unused) {
                                }
                            }
                        }
                        x240Var = new x240((String) this.f.invoke(null, this.j, boolValueOf, strR0));
                        str = x240Var.d;
                        if (!(str != null || str.isEmpty())) {
                            x240Var.d.equals("E");
                        }
                        x240VarC = x240Var;
                    }
                    atomicReferenceB.set(x240VarC);
                } else {
                    String str2 = x240Var3.d;
                    if ((str2 == null || str2.isEmpty()) || x240Var3.d.equals("E") || x240Var3.d.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                        if (this.k != null) {
                            x240VarC = c();
                        } else {
                            Boolean boolValueOf2 = Boolean.valueOf(!this.i.B());
                            qa40 qa40Var2 = xa40.s2;
                            qb40Var = qb40.d;
                            bool = (Boolean) qb40Var.c.a(qa40Var2);
                            if (((Boolean) qb40Var.c.a(xa40.r2)).booleanValue()) {
                                strR0 = b();
                            } else {
                                strR0 = null;
                            }
                            if (bool.booleanValue()) {
                                if (strR0 != null) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    k440Var = this.b;
                                    qvyVar = k440Var.j;
                                    if (qvyVar != null) {
                                        obj = (r660) qvyVar.c;
                                    } else {
                                        obj = k440Var.i;
                                    }
                                    if (obj != null) {
                                        if (qvyVar != null) {
                                            future = (r660) qvyVar.c;
                                        } else {
                                            future = k440Var.i;
                                        }
                                        future.get();
                                    }
                                    m240VarB = k440Var.b();
                                    if (m240VarB == null) {
                                        strR0 = null;
                                    } else {
                                        strR0 = null;
                                    }
                                }
                            }
                            x240Var = new x240((String) this.f.invoke(null, this.j, boolValueOf2, strR0));
                            str = x240Var.d;
                            if (!(str != null || str.isEmpty())) {
                                x240Var.d.equals("E");
                            }
                            x240VarC = x240Var;
                        }
                        atomicReferenceB.set(x240VarC);
                    }
                }
                x240Var2 = (x240) atomicReferenceB.get();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.e) {
            if (x240Var2 != null) {
                try {
                    z140 z140Var = this.e;
                    String str3 = x240Var2.d;
                    z140Var.d();
                    m240.B((m240) z140Var.c, str3);
                    z140 z140Var2 = this.e;
                    long j = x240Var2.e;
                    z140Var2.d();
                    m240.c0((m240) z140Var2.c, j);
                    z140 z140Var3 = this.e;
                    String str4 = x240Var2.f;
                    z140Var3.d();
                    m240.e0((m240) z140Var3.c, str4);
                    z140 z140Var4 = this.e;
                    String str5 = x240Var2.g;
                    z140Var4.d();
                    m240.A0((m240) z140Var4.c, str5);
                    z140 z140Var5 = this.e;
                    String str6 = x240Var2.h;
                    z140Var5.d();
                    m240.A((m240) z140Var5.c, str6);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final String b() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            qa40 qa40Var = xa40.t2;
            qb40 qb40Var = qb40.d;
            byte[] bArrK = nn1.K((String) qb40Var.c.a(qa40Var));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrK)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(nn1.K((String) qb40Var.c.a(xa40.u2)))));
            }
            Context context = this.j;
            String packageName = context.getPackageName();
            ExecutorService executorService = this.b.b;
            if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
                return null;
            }
            n660 n660Var = new n660();
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new z240(n660Var));
            return (String) n660Var.get();
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    public final x240 c() {
        String str;
        r660 r660Var;
        qa40 qa40Var = xa40.E2;
        qb40 qb40Var = qb40.d;
        int iIntValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue() ? ((Integer) qb40Var.c.a(xa40.J2)).intValue() : this.i.z();
        x240 x240Var = new x240((String) this.f.invoke(null, this.j, Boolean.FALSE, ""));
        a340 a340Var = this.k;
        if (a340Var == null || (r660Var = a340Var.a) == null) {
            str = "E";
        } else {
            try {
                str = (String) r660Var.get(iIntValue, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        x240Var.d = str;
        return x240Var;
    }
}
