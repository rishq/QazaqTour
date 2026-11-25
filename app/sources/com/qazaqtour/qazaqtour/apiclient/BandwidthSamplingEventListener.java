package com.qazaqtour.qazaqtour.apiclient;

import defpackage.d03;
import defpackage.n1s;
import defpackage.nxm;
import defpackage.pxa;
import defpackage.x42;
import defpackage.xv3;
import defpackage.yqk;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/BandwidthSamplingEventListener;", "Lpxa;", "Ld03;", "bandwidthMonitor", "<init>", "(Ld03;)V", "Lxv3;", "call", "", "responseBodyStart", "(Lxv3;)V", "", "byteCount", "responseBodyEnd", "(Lxv3;J)V", "callEnd", "Ljava/io/IOException;", "ioe", "callFailed", "(Lxv3;Ljava/io/IOException;)V", "Ld03;", "Ljava/util/concurrent/ConcurrentHashMap;", "responseBodyStartTimestamps", "Ljava/util/concurrent/ConcurrentHashMap;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BandwidthSamplingEventListener extends pxa {
    public static final int $stable = 8;
    private final d03 bandwidthMonitor;
    private final ConcurrentHashMap<xv3, Long> responseBodyStartTimestamps;

    public BandwidthSamplingEventListener(d03 d03Var) {
        d03Var.getClass();
        this.bandwidthMonitor = d03Var;
        this.responseBodyStartTimestamps = new ConcurrentHashMap<>();
    }

    @Override // defpackage.pxa
    public void callEnd(xv3 call) {
        call.getClass();
        super.callEnd(call);
        this.responseBodyStartTimestamps.remove(call);
    }

    @Override // defpackage.pxa
    public void callFailed(xv3 call, IOException ioe) {
        call.getClass();
        ioe.getClass();
        super.callFailed(call, ioe);
        if (yqk.y(ioe)) {
            this.bandwidthMonitor.a(ioe instanceof UnknownHostException ? nxm.HostName : nxm.Connection);
        }
        this.responseBodyStartTimestamps.remove(call);
    }

    @Override // defpackage.pxa
    public void responseBodyEnd(xv3 call, long byteCount) {
        call.getClass();
        Long lRemove = this.responseBodyStartTimestamps.remove(call);
        if (lRemove != null) {
            long jNanoTime = (System.nanoTime() - lRemove.longValue()) / 1000000;
            d03 d03Var = this.bandwidthMonitor;
            String strB = ((n1s) call).c.a.b();
            d03Var.getClass();
            if (byteCount <= d03Var.d().h() || jNanoTime <= 0) {
                return;
            }
            double d = (byteCount * 8.0d) / jNanoTime;
            if (d < d03Var.d().f()) {
                return;
            }
            synchronized (d03Var.d) {
                try {
                    d03Var.l.addLast(Double.valueOf(d));
                    x42 x42Var = d03Var.l;
                    if (x42Var.d > 5) {
                        x42Var.removeFirst();
                    }
                    d03Var.b(d, strB);
                    d03Var.f();
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.pxa
    public void responseBodyStart(xv3 call) {
        call.getClass();
        super.responseBodyStart(call);
        this.responseBodyStartTimestamps.put(call, Long.valueOf(System.nanoTime()));
    }
}
