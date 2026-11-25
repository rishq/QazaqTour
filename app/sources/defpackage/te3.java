package defpackage;

import android.os.Debug;
import android.os.Looper;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class te3 {
    public final vy2 a;
    public final cr4 b;
    public final xxg c;
    public final zqy d;
    public final long e;
    public final int f;
    public final se3 g;
    public final AtomicBoolean h;
    public final AtomicBoolean i;
    public final AtomicLong j;
    public final AtomicLong k;
    public ScheduledFuture l;

    public te3(vy2 vy2Var, cr4 cr4Var, Looper looper, xxg xxgVar, zqy zqyVar, long j, int i) {
        vy2Var.getClass();
        looper.getClass();
        zqyVar.getClass();
        this.a = vy2Var;
        this.b = cr4Var;
        this.c = xxgVar;
        this.d = zqyVar;
        this.e = j;
        this.f = i;
        this.g = new se3(looper, vy2Var, cr4Var, new z0(1, this, te3.class, "onTargetThreadProcessedMessage", "onTargetThreadProcessedMessage(J)V", 0, (byte) 24));
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicLong(cr4Var.d());
        this.k = new AtomicLong(cr4Var.d());
    }

    public final void a(long j) {
        if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
            return;
        }
        AtomicLong atomicLong = this.j;
        long j2 = j - atomicLong.get();
        AtomicLong atomicLong2 = this.k;
        long j3 = j - atomicLong2.get();
        zqy zqyVar = this.d;
        AtomicBoolean atomicBoolean = this.i;
        cr4 cr4Var = this.b;
        if (j2 > 60000) {
            long jD = cr4Var.d();
            atomicLong2.set(jD);
            atomicLong.set(jD);
        } else if (j3 > this.f && !atomicBoolean.getAndSet(true)) {
            zqyVar.d(rqy.BLOCKED, atomicLong2.get());
        }
        if (atomicBoolean.get() && j - atomicLong.get() > this.e * 0.5d) {
            zqyVar.d(rqy.BLOCKED_INTERVAL, j);
        }
        atomicLong.set(cr4Var.d());
    }

    public final void b() {
        if (this.h.getAndSet(true)) {
            return;
        }
        this.i.set(false);
        AtomicLong atomicLong = this.j;
        cr4 cr4Var = this.b;
        atomicLong.set(cr4Var.d());
        this.k.set(cr4Var.d());
        a7 a7Var = new a7(this, HttpConstants.CR);
        try {
            ect ectVar = gct.c;
            vy2 vy2Var = this.a;
            long j = this.e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            vy2Var.getClass();
            timeUnit.getClass();
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = vy2Var.a.scheduleAtFixedRate(a7Var, 0L, j, timeUnit);
            scheduledFutureScheduleAtFixedRate.getClass();
            this.l = scheduledFutureScheduleAtFixedRate;
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    public final void c() {
        ScheduledFuture scheduledFuture;
        if (this.h.getAndSet(false) && (scheduledFuture = this.l) != null && scheduledFuture.cancel(false)) {
            this.l = null;
        }
    }
}
