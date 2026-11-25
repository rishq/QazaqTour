package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nn30 implements OnCompleteListener {
    public final o1f b;
    public final int c;
    public final ti1 d;
    public final long e;
    public final long f;

    public nn30(o1f o1fVar, int i, ti1 ti1Var, long j, long j2) {
        this.b = o1fVar;
        this.c = i;
        this.d = ti1Var;
        this.e = j;
        this.f = j2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    public static nn30 a(o1f o1fVar, int i, ti1 ti1Var) {
        if (!o1fVar.f()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = zvt.a().a;
        boolean z = true;
        if (rootTelemetryConfiguration != null) {
            if (!rootTelemetryConfiguration.c) {
                return null;
            }
            boolean z2 = rootTelemetryConfiguration.d;
            hn30 hn30Var = (hn30) o1fVar.k.get(ti1Var);
            if (hn30Var != null) {
                Object obj = hn30Var.c;
                if (!(obj instanceof m33)) {
                    return null;
                }
                m33 m33Var = (m33) obj;
                if (!m33Var.hasConnectionInfo() || m33Var.isConnecting()) {
                    z = z2;
                } else {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(hn30Var, m33Var, i);
                    if (connectionTelemetryConfigurationB == null) {
                        return null;
                    }
                    hn30Var.m++;
                    z = connectionTelemetryConfigurationB.d;
                }
            } else {
                z = z2;
            }
        }
        return new nn30(o1fVar, i, ti1Var, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
    }

    public static ConnectionTelemetryConfiguration b(hn30 hn30Var, m33 m33Var, int i) {
        ConnectionTelemetryConfiguration telemetryConfiguration = m33Var.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.c) {
            return null;
        }
        int[] iArr = telemetryConfiguration.e;
        int i2 = 0;
        if (iArr != null) {
            while (i2 < iArr.length) {
                if (iArr[i2] != i) {
                    i2++;
                }
            }
            return null;
        }
        int[] iArr2 = telemetryConfiguration.g;
        if (iArr2 != null) {
            while (i2 < iArr2.length) {
                if (iArr2[i2] == i) {
                    return null;
                }
                i2++;
            }
        }
        if (hn30Var.m < telemetryConfiguration.f) {
            return telemetryConfiguration;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        long j2;
        o1f o1fVar = this.b;
        if (o1fVar.f()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = zvt.a().a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.c) {
                hn30 hn30Var = (hn30) o1fVar.k.get(this.d);
                if (hn30Var != null) {
                    Object obj = hn30Var.c;
                    if (obj instanceof m33) {
                        m33 m33Var = (m33) obj;
                        long j3 = this.e;
                        boolean z = j3 > 0;
                        int gCoreServiceId = m33Var.getGCoreServiceId();
                        if (rootTelemetryConfiguration != null) {
                            z &= rootTelemetryConfiguration.d;
                            int i7 = rootTelemetryConfiguration.e;
                            int i8 = rootTelemetryConfiguration.f;
                            i = rootTelemetryConfiguration.b;
                            if (m33Var.hasConnectionInfo() && !m33Var.isConnecting()) {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(hn30Var, m33Var, this.c);
                                if (connectionTelemetryConfigurationB == null) {
                                    return;
                                }
                                boolean z2 = connectionTelemetryConfigurationB.d && j3 > 0;
                                i8 = connectionTelemetryConfigurationB.f;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        int iElapsedRealtime = -1;
                        if (task.isSuccessful()) {
                            i6 = 0;
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i5 = -1;
                            i6 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof ApiException) {
                                Status status = ((ApiException) exception).b;
                                i4 = status.b;
                                ConnectionResult connectionResult = status.e;
                                if (connectionResult != null) {
                                    i5 = connectionResult.c;
                                }
                                i6 = i4;
                            } else {
                                i4 = 101;
                            }
                            i5 = -1;
                            i6 = i4;
                        }
                        if (z) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f);
                            j = j3;
                            j2 = jCurrentTimeMillis;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        on30 on30Var = new on30(new MethodInvocation(this.c, i6, i5, j, j2, null, null, gCoreServiceId, iElapsedRealtime), i, i3, i2);
                        ap30 ap30Var = o1fVar.o;
                        ap30Var.sendMessage(ap30Var.obtainMessage(18, on30Var));
                    }
                }
            }
        }
    }
}
