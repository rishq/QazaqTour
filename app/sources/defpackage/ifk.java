package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ifk implements Callable {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ifk(phm phmVar, boolean z, Long l, gfw gfwVar) {
        this.d = phmVar;
        this.c = z;
        this.e = l;
        this.f = gfwVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object fdwVar;
        switch (this.b) {
            case 0:
                els elsVar = (els) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                sfk sfkVar = (sfk) this.f;
                boolean z = this.c;
                hvp hvpVar = new hvp("MapWorker", "getMapsByRemoteIds");
                elsVar.b = hvpVar;
                hvpVar.e(arrayList.size() + " maps to retrieve");
                ArrayList arrayListV = ((v78) sfkVar.s).v(arrayList, z);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    long jLongValue = ((Number) obj).longValue();
                    if (!arrayListV.isEmpty()) {
                        Iterator it = arrayListV.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (((b40) it.next()).getRemoteId() != jLongValue);
                    }
                    arrayList2.add(obj);
                }
                Object obj2 = elsVar.b;
                if (obj2 == null) {
                    Intrinsics.l("performanceMonitor");
                    throw null;
                }
                ((hvp) obj2).e(arrayListV.size() + " maps retrieved locally, " + arrayList2 + " maps to retrieve");
                return new Pair(arrayListV, arrayList2);
            default:
                phm phmVar = (phm) this.d;
                boolean z2 = this.c;
                Long l = (Long) this.e;
                gfw gfwVar = (gfw) this.f;
                synchronized (phmVar.c) {
                    if (z2) {
                        try {
                            ((LinkedHashMap) phmVar.d).put(l, new fdw(gfwVar));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    fdwVar = (ddw) ((LinkedHashMap) phmVar.d).get(l);
                    if (fdwVar == null) {
                        fdwVar = new fdw(gfwVar);
                    }
                    ((LinkedHashMap) phmVar.d).putIfAbsent(l, fdwVar);
                }
                return fdwVar;
        }
    }

    public /* synthetic */ ifk(els elsVar, ArrayList arrayList, sfk sfkVar, boolean z) {
        this.d = elsVar;
        this.e = arrayList;
        this.f = sfkVar;
        this.c = z;
    }
}
