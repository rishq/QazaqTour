package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qb60 {
    public static qb60 d;
    public static final Duration e = Duration.ofMinutes(30);
    public final ln60 a;
    public final gp30 b;
    public final AtomicLong c = new AtomicLong(-1);

    public qb60(Context context, ln60 ln60Var) {
        this.b = new gp30(context, null, gp30.b, new wfy("measurement:api"), j1f.c);
        this.a = ln60Var;
    }

    public final synchronized void a(long j, int i, int i2, long j2) {
        this.a.o.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.c.get() != -1 && jElapsedRealtime - this.c.get() <= e.toMillis()) {
            return;
        }
        Task taskC = this.b.c(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i, 0, j, j2, null, null, 0, i2))));
        edj edjVar = new edj();
        edjVar.c = this;
        edjVar.b = jElapsedRealtime;
        taskC.addOnFailureListener(edjVar);
    }
}
