package defpackage;

import android.os.Build;
import android.os.Trace;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip1 implements ep1 {
    public final cr4 b;
    public final p37 c;
    public final ufy d;
    public final hct e;
    public final xxg f;
    public final b92 g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentHashMap i;
    public final boolean j;
    public final boolean k;
    public final AtomicReference l;
    public final AtomicBoolean m;
    public final gp1 n;
    public final Long o;
    public volatile Long p;
    public volatile Long q;
    public volatile String r;
    public volatile Long s;
    public volatile Long t;
    public volatile Long u;
    public volatile Long v;
    public volatile Long w;
    public volatile Long x;
    public volatile ycv y;

    public ip1(cr4 cr4Var, p37 p37Var, ufy ufyVar, hct hctVar, xxg xxgVar, b92 b92Var, boolean z, par parVar) {
        int i;
        cr4Var.getClass();
        ufyVar.getClass();
        xxgVar.getClass();
        b92Var.getClass();
        this.b = cr4Var;
        this.c = p37Var;
        this.d = ufyVar;
        this.e = hctVar;
        this.f = xxgVar;
        this.g = b92Var;
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentHashMap();
        boolean z2 = hctVar.z(23);
        this.j = z2;
        this.k = (!hctVar.z(29) || (i = Build.VERSION.SDK_INT) == 31 || i == 32) ? false : true;
        this.l = new AtomicReference(null);
        this.m = new AtomicBoolean(false);
        this.n = z ? gp1.READY : z2 ? gp1.RENDERED : gp1.RESUMED;
        this.o = parVar.a();
    }

    public final void a(Long l) {
        if (l == null) {
            l = Long.valueOf(this.b.d());
        }
        this.p = l;
    }

    @Override // defpackage.mbr
    public final void c() {
        d(this.b.d(), false);
    }

    public final void d(long j, boolean z) {
        if (this.m.getAndSet(true)) {
            return;
        }
        a4a a4aVar = a4a.a;
        boolean z2 = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-record-startup");
        }
        try {
            f(j, z);
            Unit unit = Unit.a;
            if (z2) {
                Trace.endSection();
            }
            ycv ycvVar = this.y;
            if (ycvVar != null) {
                ycvVar.invoke();
            }
        } catch (Throwable th) {
            if (z2) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public final boolean e() {
        return ((y4x) this.g.a.get()) == y4x.COLD;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    public final void f(long j, boolean z) {
        Long l;
        sfy sfyVar;
        Map mapA;
        sfy sfyVar2;
        w4x w4xVar = (w4x) ((gw7) this.c.c).c;
        if (w4xVar == null || (l = w4xVar.d) == null || (sfyVar = (sfy) this.l.get()) == null) {
            return;
        }
        Long l2 = this.j ? this.x : this.w;
        Long l3 = this.t;
        if (l3 == null) {
            l3 = this.u;
        }
        if (l2 != null && (l3 == null || l3.longValue() > l2.longValue())) {
            l3 = l2;
        }
        Long l4 = this.v;
        if (l2 != null && (l4 == null || l4.longValue() > l2.longValue())) {
            l4 = l2;
        }
        Long l5 = e() ? this.q : null;
        Long l6 = e() ? w4xVar.c : null;
        if (!e()) {
            l = null;
        }
        if (e()) {
            mapA = w4xVar.a();
        } else {
            mapA = aaa.b;
            mapA.getClass();
        }
        Long l7 = this.s;
        sfy sfyVar3 = (sfy) this.l.get();
        if (sfyVar3 != null) {
            if (!sfyVar3.a.c()) {
                sfyVar3 = null;
            }
            if (sfyVar3 != null) {
                for (Map.Entry entry : this.i.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    str.getClass();
                    str2.getClass();
                    sfyVar3.a.q(str, str2);
                }
                String str3 = this.r;
                if (str3 != null) {
                    sfyVar3.a("emb.startup_activity", str3);
                }
                sfyVar3.b(!z ? gta.e : null, Long.valueOf(j));
                Long lG = sfyVar3.a.g();
                if (lG != null) {
                    long jLongValue = lG.longValue();
                    if (l5 != null) {
                        sfyVar2 = sfyVar3;
                        zti.K(this.d, "process-init", jLongValue, l5.longValue(), null, sfyVar2, null, null, null, 1000);
                    } else {
                        sfyVar2 = sfyVar3;
                    }
                } else {
                    sfyVar2 = sfyVar3;
                }
                if (l6 != null && l != null) {
                    w4x w4xVar2 = (w4x) ((gw7) this.c.c).c;
                    Integer num = w4xVar2 != null ? (Integer) w4xVar2.b.getValue() : null;
                    bqj bqjVar = new bqj(mapA.size() + 1);
                    if (num != null) {
                        bqjVar.put("emb.app.version_startup_counter", String.valueOf(num.intValue()));
                    }
                    bqjVar.putAll(mapA);
                    zti.K(this.d, "embrace-init", l6.longValue(), l.longValue(), null, sfyVar2, null, bqjVar.b(), null, 744);
                }
                if (l5 == null) {
                    l5 = l;
                }
                if (l5 != null && l7 != null) {
                    zti.K(this.d, "activity-init-delay", l5.longValue(), l7.longValue(), null, sfyVar2, null, null, null, 1000);
                }
                if (l3 != null && l4 != null) {
                    zti.K(this.d, "activity-init", l3.longValue(), l4.longValue(), null, sfyVar2, null, null, null, 1000);
                }
                if (l4 != null && l2 != null) {
                    zti.K(this.d, this.j ? this.k ? "activity-render" : "activity-first-draw" : "activity-load", l4.longValue(), l2.longValue(), null, sfyVar2, null, null, null, 1000);
                }
                if (this.n == gp1.READY && l2 != null && z) {
                    zti.K(this.d, "app-ready", l2.longValue(), j, null, sfyVar2, null, null, null, 1000);
                }
            }
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.h;
        do {
            hp1 hp1Var = (hp1) concurrentLinkedQueue.poll();
            if (hp1Var != null) {
                zti.K(this.d, hp1Var.a, hp1Var.b, hp1Var.c, hp1Var.f, sfyVar, null, hp1Var.d, hp1Var.e, SyslogConstants.LOG_LOCAL4);
            }
        } while (!concurrentLinkedQueue.isEmpty());
    }

    @Override // defpackage.mbr
    public final void b() {
    }
}
