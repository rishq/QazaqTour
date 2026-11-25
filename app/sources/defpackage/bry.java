package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bry implements ary {
    public final te3 b;
    public final zqy c;
    public final cxr d;
    public final cr4 e;
    public final obr f;
    public final ufy g;
    public ScheduledFuture h;

    public bry(qtg qtgVar, te3 te3Var, vy2 vy2Var, zqy zqyVar) {
        bxr bxrVar = cxr.b;
        te3Var.getClass();
        vy2Var.getClass();
        zqyVar.getClass();
        bxrVar.getClass();
        this.b = te3Var;
        this.c = zqyVar;
        this.d = bxrVar;
        this.e = qtgVar.d;
        obr obrVar = qtgVar.k;
        this.f = obrVar;
        this.g = qtgVar.b;
        if (obrVar.c.b() == lbr.BACKGROUND) {
            this.h = vy2Var.a(new ovx(this, (byte) 6), 10L, TimeUnit.SECONDS);
        }
    }

    @Override // defpackage.rsv
    public final void a() {
        this.c.a();
    }

    @Override // defpackage.mbr
    public final void b() {
        ScheduledFuture scheduledFuture = this.h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.h = null;
        this.b.b();
    }

    @Override // defpackage.mbr
    public final void c() {
        this.b.c();
    }

    @Override // defpackage.rp6
    public final void d(String str) {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public final void e() {
        ?? arrayList;
        Map mapS;
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-anr-record");
        }
        try {
            for (sqy sqyVar : this.c.b()) {
                LinkedHashMap linkedHashMapS = scj.S(scj.E(sqyVar));
                List list = sqyVar.d;
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        juw juwVarF = scj.F((wqy) it.next());
                        Long l = juwVarF.b;
                        long jLongValue = l != null ? l.longValue() : 0L;
                        List list3 = juwVarF.c;
                        if (list3 != null) {
                            mapS = scj.S(list3);
                        } else {
                            mapS = aaa.b;
                            mapS.getClass();
                        }
                        arrayList.add(new nuw("perf.thread_blockage_sample", mapS, jLongValue));
                    }
                } else {
                    arrayList = y9a.b;
                }
                ?? r15 = arrayList;
                ufy ufyVar = this.g;
                long j = sqyVar.a;
                Long l2 = sqyVar.c;
                zti.K(ufyVar, "thread-blockage", j, l2 != null ? l2.longValue() : this.e.d(), null, null, i4a.c, linkedHashMapS, r15, 216);
            }
            Unit unit = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final ArrayList f() {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-anr-snapshot");
        }
        try {
            ArrayList arrayListB = this.c.b();
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListB));
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                arrayList.add(scj.D((sqy) it.next(), this.e, this.d));
            }
            if (z) {
                Trace.endSection();
            }
            return arrayList;
        } catch (Throwable th) {
            if (z) {
                Trace.endSection();
            }
            throw th;
        }
    }
}
