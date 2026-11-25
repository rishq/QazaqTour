package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.common.a;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zm50 implements om50 {
    public final Context a;
    public final ScheduledExecutorService b;
    public final pp40 c;
    public final boolean d;
    public final boolean e;

    public zm50(onu onuVar, Context context, ScheduledExecutorService scheduledExecutorService, pp40 pp40Var, int i, boolean z, boolean z2) {
        this.a = context;
        this.b = scheduledExecutorService;
        this.c = pp40Var;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.om50
    public final int b() {
        return 40;
    }

    @Override // defpackage.om50
    public final lpi g() {
        sp40 sp40Var = new sp40();
        sp50 sp50Var = ua40.f.a;
        a aVar = a.getInstance();
        Context context = this.a;
        int iIsGooglePlayServicesAvailable = aVar.isGooglePlayServicesAvailable(context, 12451000);
        if (iIsGooglePlayServicesAvailable == 0 || iIsGooglePlayServicesAvailable == 2) {
            qp40.a.execute(new d660(context, sp40Var, (byte) 25));
        }
        a660 a660VarR = a660.r(sp40Var);
        final byte b = 0;
        iz50 iz50Var = new iz50(this) { // from class: ym50
            public final /* synthetic */ zm50 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0049  */
            /* JADX WARN: Code duplicated, block: B:16:0x004d  */
            /* JADX WARN: Code duplicated, block: B:33:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:35:0x005f A[EXC_TOP_SPLITTER, PHI: r5
  0x005f: PHI (r5v1 qb40) = (r5v0 qb40), (r5v2 qb40) binds: [B:17:0x005d, B:13:0x0047] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            @Override // defpackage.iz50
            public final Object apply(Object obj) {
                qa40 qa40Var;
                qb40 qb40Var;
                mx50 mx50VarF;
                String str;
                String packageName;
                long jLongValue;
                boolean z;
                byte b2 = b;
                byte b3 = 3;
                Object obj2 = null;
                zm50 zm50Var = this.b;
                switch (b2) {
                    case 0:
                        mw mwVar = (mw) obj;
                        edj edjVar = new edj((byte) 11);
                        if (!zm50Var.d) {
                            qa40 qa40Var2 = xa40.b3;
                            qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var2)).booleanValue()) {
                                mx50VarF = mx50.f(zm50Var.a);
                                Objects.requireNonNull(mwVar);
                                str = mwVar.a;
                                Objects.requireNonNull(str);
                                packageName = zm50Var.a.getPackageName();
                                jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                z = zm50Var.e;
                                mx50VarF.getClass();
                                synchronized (mx50.class) {
                                    edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                }
                            } else if (zm50Var.d) {
                                qa40Var = xa40.c3;
                                qb40Var = qb40.d;
                                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                    try {
                                        mx50VarF = mx50.f(zm50Var.a);
                                        Objects.requireNonNull(mwVar);
                                        str = mwVar.a;
                                        Objects.requireNonNull(str);
                                        packageName = zm50Var.a.getPackageName();
                                        jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                        z = zm50Var.e;
                                        mx50VarF.getClass();
                                        synchronized (mx50.class) {
                                            edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                        }
                                    } catch (IOException | IllegalArgumentException e) {
                                        g470.A.g.h("AdIdInfoSignalSource.getPaidV1", e);
                                        edjVar = new edj((byte) 11);
                                    }
                                }
                            }
                            break;
                        } else if (zm50Var.d) {
                            qa40Var = xa40.c3;
                            qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                mx50VarF = mx50.f(zm50Var.a);
                                Objects.requireNonNull(mwVar);
                                str = mwVar.a;
                                Objects.requireNonNull(str);
                                packageName = zm50Var.a.getPackageName();
                                jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                z = zm50Var.e;
                                mx50VarF.getClass();
                                synchronized (mx50.class) {
                                    edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                }
                            }
                        }
                        return new bk50(mwVar, obj2, edjVar, b3);
                    default:
                        sp50 sp50Var2 = ua40.f.a;
                        ContentResolver contentResolver = zm50Var.a.getContentResolver();
                        return new bk50(obj2, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new edj((byte) 11), b3);
                }
            }
        };
        pp40 pp40Var = this.c;
        final byte b2 = 1;
        return ha50.b((a660) ha50.i(ha50.g(a660VarR, iz50Var, pp40Var), ((Long) qb40.d.c.a(xa40.V0)).longValue(), TimeUnit.MILLISECONDS, this.b), Throwable.class, new iz50(this) { // from class: ym50
            public final /* synthetic */ zm50 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0049  */
            /* JADX WARN: Code duplicated, block: B:16:0x004d  */
            /* JADX WARN: Code duplicated, block: B:33:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:35:0x005f A[EXC_TOP_SPLITTER, PHI: r5
  0x005f: PHI (r5v1 qb40) = (r5v0 qb40), (r5v2 qb40) binds: [B:17:0x005d, B:13:0x0047] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            @Override // defpackage.iz50
            public final Object apply(Object obj) {
                qa40 qa40Var;
                qb40 qb40Var;
                mx50 mx50VarF;
                String str;
                String packageName;
                long jLongValue;
                boolean z;
                byte b3 = b2;
                byte b4 = 3;
                Object obj2 = null;
                zm50 zm50Var = this.b;
                switch (b3) {
                    case 0:
                        mw mwVar = (mw) obj;
                        edj edjVar = new edj((byte) 11);
                        if (!zm50Var.d) {
                            qa40 qa40Var2 = xa40.b3;
                            qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var2)).booleanValue()) {
                                mx50VarF = mx50.f(zm50Var.a);
                                Objects.requireNonNull(mwVar);
                                str = mwVar.a;
                                Objects.requireNonNull(str);
                                packageName = zm50Var.a.getPackageName();
                                jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                z = zm50Var.e;
                                mx50VarF.getClass();
                                synchronized (mx50.class) {
                                    edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                }
                            } else if (zm50Var.d) {
                                qa40Var = xa40.c3;
                                qb40Var = qb40.d;
                                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                    try {
                                        mx50VarF = mx50.f(zm50Var.a);
                                        Objects.requireNonNull(mwVar);
                                        str = mwVar.a;
                                        Objects.requireNonNull(str);
                                        packageName = zm50Var.a.getPackageName();
                                        jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                        z = zm50Var.e;
                                        mx50VarF.getClass();
                                        synchronized (mx50.class) {
                                            edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                        }
                                    } catch (IOException | IllegalArgumentException e) {
                                        g470.A.g.h("AdIdInfoSignalSource.getPaidV1", e);
                                        edjVar = new edj((byte) 11);
                                    }
                                }
                            }
                            break;
                        } else if (zm50Var.d) {
                            qa40Var = xa40.c3;
                            qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                mx50VarF = mx50.f(zm50Var.a);
                                Objects.requireNonNull(mwVar);
                                str = mwVar.a;
                                Objects.requireNonNull(str);
                                packageName = zm50Var.a.getPackageName();
                                jLongValue = ((Long) qb40Var.c.a(xa40.h3)).longValue();
                                z = zm50Var.e;
                                mx50VarF.getClass();
                                synchronized (mx50.class) {
                                    edjVar = mx50VarF.a(str, jLongValue, packageName, z);
                                }
                            }
                        }
                        return new bk50(mwVar, obj2, edjVar, b4);
                    default:
                        sp50 sp50Var2 = ua40.f.a;
                        ContentResolver contentResolver = zm50Var.a.getContentResolver();
                        return new bk50(obj2, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new edj((byte) 11), b4);
                }
            }
        }, pp40Var);
    }
}
