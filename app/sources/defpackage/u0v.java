package defpackage;

import android.app.ActivityManager;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u0v implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bal c;

    public /* synthetic */ u0v(bal balVar, byte b) {
        this.b = b;
        this.c = balVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v42, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        lbr lbrVarB;
        LinkedHashMap linkedHashMap;
        ?? arrayList;
        byte b = this.b;
        bal balVar = this.c;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                xsv xsvVar = ((rua) balVar.h()).d.e;
                if (xsvVar == null || (lbrVarB = xsvVar.d) == null) {
                    lbrVarB = ((rua) balVar.h()).a.c.b();
                }
                asv asvVarA = balVar.i().l().a();
                linkedHashMap2.put("emb.session_part_id", asvVarA.b);
                linkedHashMap2.put("emb.user_session_id", asvVarA.a);
                linkedHashMap2.put("emb.state", lbrVarB.getDescription());
                String str = zx10.a(((j8a) ((rua) balVar.h()).a()).n(), null, null, null, null, 15).a;
                if (str != null) {
                }
                l8a l8aVar = (l8a) ((rua) balVar.h()).g.d.getValue();
                synchronized (l8aVar.e) {
                    Map mapA = l8aVar.a();
                    linkedHashMap = new LinkedHashMap(rjk.a(mapA.size()));
                    for (Object obj : mapA.entrySet()) {
                        linkedHashMap.put(((Map.Entry) obj).getKey(), ((k8a) ((Map.Entry) obj).getValue()).a);
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap3.put(baj.f0((String) entry.getKey()), entry.getValue());
                }
                linkedHashMap2.putAll(linkedHashMap3);
                for (Map.Entry entry2 : ((stg) balVar.d().b).c().entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue().toString());
                }
                return linkedHashMap2;
            case 1:
                return (PowerManager) ((qtg) balVar.d().c).a("power");
            case 2:
                return (ActivityManager) ((qtg) balVar.d().c).a(ggz.ACTIVITY);
            case 3:
                return (qll) ((stg) balVar.d().b).b(tos.a.b(qll.class));
            case 4:
                return (kwg) ((g98) ((v2y) balVar.r().d).getValue()).a;
            case 5:
                rej rejVar = (rej) balVar.k().c;
                skd skdVar = rejVar.f;
                yuf yufVar = (yuf) skdVar.d;
                ArrayList<efj> arrayList2 = new ArrayList();
                skd skdVar2 = (skd) yufVar.c;
                efj efjVar = (efj) ((ConcurrentLinkedQueue) skdVar2.c).poll();
                while (efjVar != null) {
                    arrayList2.add(new efj(new uej(a.c(efjVar.a)), efjVar.b));
                    efjVar = arrayList2.size() < 10 ? (efj) ((ConcurrentLinkedQueue) skdVar2.c).poll() : null;
                }
                if (arrayList2.isEmpty()) {
                    arrayList = y9a.b;
                } else {
                    arrayList = new ArrayList(jz4.q(10, arrayList2));
                    for (efj efjVar2 : arrayList2) {
                        arrayList.add(new efj(skdVar.l((uej) efjVar2.a), efjVar2.b));
                    }
                }
                for (efj efjVar3 : (Iterable) arrayList) {
                    boolean z = efjVar3.b;
                    ltp ltpVar = rejVar.e;
                    if (z) {
                        if (ltpVar != null) {
                            ltpVar.c((isa) efjVar3.a);
                        }
                    } else if (ltpVar != null) {
                        ltpVar.c((isa) efjVar3.a);
                    }
                }
                rejVar.g.set(rejVar.c.d());
                rejVar.h.compareAndSet(0L, rejVar.g.get());
                if (!rejVar.b()) {
                    rejVar.h.compareAndSet(0L, rejVar.g.get());
                    long jD = rejVar.c.d();
                    long j = 5000 - (jD - rejVar.h.get());
                    long j2 = 2000 - (jD - rejVar.g.get());
                    ScheduledFuture scheduledFuture = rejVar.i;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    rejVar.i = rejVar.b.a(new z1(rejVar, (byte) 8), Long.min(j, j2), TimeUnit.MILLISECONDS);
                }
                return Unit.a;
            default:
                return zx10.a(((j8a) ((rua) balVar.h()).a()).n(), null, null, null, null, 15).a;
        }
    }
}
