package defpackage;

import android.os.SystemClock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c250 extends x0 {
    public final ScheduledExecutorService d;
    public final vl8 e;
    public long f;
    public long g;
    public long h;
    public long i;
    public boolean j;
    public ScheduledFuture k;
    public ScheduledFuture l;

    public c250(ScheduledExecutorService scheduledExecutorService, vl8 vl8Var) {
        super(Collections.EMPTY_SET);
        this.f = -1L;
        this.g = -1L;
        this.h = -1L;
        this.i = -1L;
        this.j = false;
        this.d = scheduledExecutorService;
        this.e = vl8Var;
    }

    public final synchronized void V1(int i) {
        zvz.N("In scheduleRefresh: " + i);
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.j) {
                long j = this.h;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.h = millis;
                return;
            }
            this.e.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.Nc)).booleanValue();
            long j2 = this.f;
            if (zBooleanValue) {
                if (jElapsedRealtime >= j2 || j2 - jElapsedRealtime > millis) {
                    X1(millis);
                }
            } else if (jElapsedRealtime > j2 || j2 - jElapsedRealtime > millis) {
                X1(millis);
            }
        }
    }

    public final synchronized void W1(int i) {
        zvz.N("In scheduleShowRefreshedAd: " + i);
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.j) {
                long j = this.i;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.i = millis;
                return;
            }
            this.e.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.Nc)).booleanValue();
            long j2 = this.g;
            if (zBooleanValue) {
                if (jElapsedRealtime == j2) {
                    zvz.N("In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs");
                }
                long j3 = this.g;
                if (jElapsedRealtime >= j3 || j3 - jElapsedRealtime > millis) {
                    Y1(millis);
                }
            } else if (jElapsedRealtime > j2 || j2 - jElapsedRealtime > millis) {
                Y1(millis);
            }
        }
    }

    public final synchronized void X1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.k;
            byte b = 0;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.k.cancel(false);
            }
            this.e.getClass();
            this.f = SystemClock.elapsedRealtime() + j;
            this.k = this.d.schedule(new b250(this, b), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void Y1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.l;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.l.cancel(false);
            }
            this.e.getClass();
            this.g = SystemClock.elapsedRealtime() + j;
            this.l = this.d.schedule(new b250(this, (byte) 1), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i() {
        this.j = false;
        X1(0L);
    }
}
