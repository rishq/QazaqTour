package defpackage;

import android.text.TextUtils;
import ch.qos.logback.core.joran.action.Action;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qo8 {
    public static final cqs q;
    public final tuy a;
    public final suy b;
    public final m13 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final xfg n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        ofg ofgVar = sfg.c;
        Object[] objArr = {Action.FILE_ATTRIBUTE, "content", "data", "android.resource", "rawresource", "asset"};
        ut3.b0(6, objArr);
        q = sfg.r(6, objArr);
    }

    public qo8(m13 m13Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a("bufferForPlaybackMs", i5, 0, "0");
        a("bufferForPlaybackForLocalPlaybackMs", i6, 0, "0");
        a("bufferForPlaybackAfterRebufferMs", i7, 0, "0");
        a("bufferForPlaybackAfterRebufferForLocalPlaybackMs", i8, 0, "0");
        a("minBufferMs", i, i5, "bufferForPlaybackMs");
        a("minBufferForLocalPlaybackMs", i2, i6, "bufferForPlaybackForLocalPlaybackMs");
        a("minBufferMs", i, i7, "bufferForPlaybackAfterRebufferMs");
        a("minBufferForLocalPlaybackMs", i2, i8, "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a("maxBufferMs", i3, i, "minBufferMs");
        a("maxBufferForLocalPlaybackMs", i4, i2, "minBufferForLocalPlaybackMs");
        a("backBufferDurationMs", 0, 0, "0");
        this.a = new tuy();
        this.b = new suy();
        this.c = m13Var;
        this.d = va20.Q(i);
        this.e = va20.Q(i2);
        this.f = va20.Q(i3);
        this.g = va20.Q(i4);
        this.h = va20.Q(i5);
        this.i = va20.Q(i6);
        this.j = va20.Q(i7);
        this.k = va20.Q(i8);
        this.l = z;
        this.m = va20.Q(0L);
        this.o = new ConcurrentHashMap();
        this.n = xfg.b(map);
        this.p = -1L;
    }

    public static void a(String str, int i, int i2, String str2) {
        ln1.y(i >= i2, "%s cannot be less than %s", str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    public final boolean b(tzi tziVar) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        tiq tiqVar = tziVar.a;
        po8 po8Var = (po8) this.o.get(tiqVar);
        po8Var.getClass();
        po8 po8Var2 = (po8) this.o.get(tiqVar);
        po8Var2.getClass();
        synchronized (po8Var2) {
            i = po8Var2.d;
        }
        this.c.getClass();
        int i3 = i * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        po8 po8Var3 = (po8) this.o.get(tiqVar);
        po8Var3.getClass();
        boolean z3 = i3 >= po8Var3.c;
        if (tiqVar.equals(tiq.c)) {
            return !z3;
        }
        avy avyVar = tziVar.b;
        eqk eqkVar = avyVar.m(avyVar.g(tziVar.c.a, this.b).c, this.a, 0L).b.b;
        if (eqkVar == null) {
            z = false;
        } else {
            String scheme = eqkVar.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
            } else {
                z = false;
            }
        }
        long jMin = z ? this.e : this.d;
        long j = z ? this.g : this.f;
        float f = tziVar.e;
        if (f > 1.0f) {
            jMin = Math.min(va20.C(jMin, f), j);
        }
        long jMax = Math.max(jMin, 500000L);
        boolean z4 = z3;
        long j2 = tziVar.d;
        if (j2 < jMax) {
            boolean z5 = z ? this.l : false;
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            if (runtime.totalMemory() >= jMaxMemory) {
                long jFreeMemory = runtime.freeMemory();
                m13 m13Var = this.c;
                synchronized (m13Var) {
                    i2 = m13Var.c * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                if (jFreeMemory + ((long) i2) >= jMaxMemory / 25) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            boolean z6 = (z5 && z2) || !z4;
            po8Var.b = z6;
            if (!z6 && z5 && !z2) {
                sm30.y("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!po8Var.b && tziVar.d < 500000) {
                sm30.I("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || z4) {
            po8Var.b = false;
        }
        return po8Var.b;
    }

    public final void c() {
        boolean zIsEmpty = this.o.isEmpty();
        m13 m13Var = this.c;
        int i = 0;
        if (zIsEmpty) {
            synchronized (m13Var) {
                m13Var.g(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((po8) it.next()).c;
            }
            m13Var.g(i);
        }
    }
}
