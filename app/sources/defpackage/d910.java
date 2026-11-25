package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d910 {
    public final ufy a;
    public final ConcurrentHashMap b;
    public final AtomicReference c;
    public final boolean d;

    public d910(ufy ufyVar, hct hctVar) {
        ufyVar.getClass();
        this.a = ufyVar;
        this.b = new ConcurrentHashMap();
        this.c = new AtomicReference();
        this.d = hctVar.z(29);
    }

    public final void a(int i, long j, x8i x8iVar) {
        sfy sfyVar;
        c910 c910Var = (c910) this.b.get(Integer.valueOf(i));
        if (c910Var == null || (sfyVar = (sfy) c910Var.d.get(x8iVar)) == null) {
            return;
        }
        baj.e0(sfyVar, Long.valueOf(j), 2);
    }

    public final void b(int i, long j, hta htaVar) {
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.b;
        c910 c910Var = (c910) concurrentHashMap.get(numValueOf);
        if (c910Var != null) {
            Collection collectionValues = c910Var.d.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((sfy) obj).a.c()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((sfy) it.next()).b(htaVar, Long.valueOf(j));
            }
            c910Var.c.b(htaVar, Long.valueOf(j));
        }
    }

    public final void c(int i, long j, x8i x8iVar) {
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.b;
        c910 c910Var = (c910) concurrentHashMap.get(numValueOf);
        if (c910Var != null) {
            sfy sfyVar = c910Var.c;
            String str = c910Var.a;
            Map map = c910Var.d;
            if (map.containsKey(x8iVar)) {
                return;
            }
            Map mapI = sjk.i(map, new Pair(x8iVar, zti.U(this.a, x8iVar.spanName(str), j, sfyVar, null, 24)));
            Integer numValueOf2 = Integer.valueOf(i);
            a910 a910Var = c910Var.b;
            a910Var.getClass();
            mapI.getClass();
            concurrentHashMap.put(numValueOf2, new c910(str, a910Var, sfyVar, mapI));
        }
    }

    public final void d(e910 e910Var, int i, String str, long j, boolean z) {
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap.containsKey(numValueOf)) {
            return;
        }
        b910 b910Var = (b910) this.c.getAndSet(new b910(str, i));
        if (b910Var != null) {
            b(b910Var.b, j, gta.e);
        }
        concurrentHashMap.put(Integer.valueOf(i), new c910(str, z ? a910.MANUAL : a910.RESUME, zti.U(this.a, u.j(str, "-", e910Var.getTypeName(), "-time-to-initial-display"), j, null, j4a.c, 20), new ConcurrentHashMap()));
    }

    public final a910 e(int i) {
        c910 c910Var = (c910) this.b.get(Integer.valueOf(i));
        if (c910Var != null) {
            return c910Var.b;
        }
        return null;
    }
}
