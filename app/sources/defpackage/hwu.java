package defpackage;

import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hwu implements dwu {
    public static final Set q = w52.a0(new Class[]{UnknownHostException.class, ConnectException.class, SSLException.class, NoRouteToHostException.class});
    public final zxm b;
    public final h3o c;
    public final vy2 d;
    public final vy2 e;
    public final cr4 f;
    public final xxg g;
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public final zt9 i;
    public final Set j;
    public final Set k;
    public final ConcurrentHashMap l;
    public final AtomicBoolean m;
    public final ConcurrentHashMap n;
    public final AtomicBoolean o;
    public final zt9 p;

    public hwu(zxm zxmVar, h3o h3oVar, vy2 vy2Var, vy2 vy2Var2, cr4 cr4Var, xxg xxgVar) {
        this.b = zxmVar;
        this.c = h3oVar;
        this.d = vy2Var;
        this.e = vy2Var2;
        this.f = cr4Var;
        this.g = xxgVar;
        this.i = new zt9(cr4Var);
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.j = setNewSetFromMap;
        Set setNewSetFromMap2 = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap2.getClass();
        this.k = setNewSetFromMap2;
        this.l = new ConcurrentHashMap();
        this.m = new AtomicBoolean(false);
        this.n = new ConcurrentHashMap();
        this.o = new AtomicBoolean(false);
        this.p = new zt9(cr4Var, new fru(0, this, hwu.class, "queueDeliveryAttempt", "queueDeliveryAttempt()V", 0, (byte) 15), vy2Var);
    }

    public static boolean a(i0b i0bVar) {
        if (!(i0bVar instanceof c0b)) {
            return false;
        }
        Set set = q;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(((c0b) i0bVar).c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.exm
    public final void b(k66 k66Var) {
        k66Var.getClass();
        boolean zA = k66Var.a();
        zt9 zt9Var = this.i;
        byte b = 0;
        if (((AtomicBoolean) zt9Var.e).getAndSet(zA)) {
            zA = false;
        }
        if (zA || (zt9Var.C() && k66Var.a())) {
            this.d.a.submit(new fwu(this, b)).getClass();
        }
    }

    public final void c() {
        ebx ebxVarD;
        cr4 cr4Var = this.f;
        zt9 zt9Var = this.i;
        try {
            long jD = cr4Var.d();
            boolean zC = zt9Var.C();
            AtomicLong atomicLong = (AtomicLong) zt9Var.d;
            if (zC && jD >= atomicLong.get()) {
                while (true) {
                    long j = atomicLong.get();
                    if (j == 0) {
                        break;
                    } else if (atomicLong.compareAndSet(j, 0L)) {
                        ((Set) zt9Var.f).clear();
                        break;
                    }
                }
            }
            byte b = 1;
            if (!(((AtomicBoolean) zt9Var.e).get() && !zt9Var.C()) || (ebxVarD = d()) == null) {
                return;
            }
            vsx vsxVar = ebxVarD.d;
            lba endpoint = vsxVar.getEndpoint();
            ConcurrentHashMap concurrentHashMap = this.h;
            Long l = (Long) concurrentHashMap.get(endpoint);
            if (l != null && l.longValue() <= cr4Var.d()) {
                concurrentHashMap.remove(endpoint);
            }
            this.n.put(vsxVar, ebxVarD);
            this.j.add(ebxVarD);
            this.e.a.submit(new ewu(this, ebxVarD, b)).getClass();
        } catch (Throwable th) {
            ((zxg) this.g).c(rwg.d, th);
        }
    }

    public final ebx d() {
        CopyOnWriteArraySet copyOnWriteArraySetG = ((uy2) this.b.d).g();
        copyOnWriteArraySetG.getClass();
        ArrayList arrayList = new ArrayList(copyOnWriteArraySetG);
        ne6 ne6Var = uwm.i;
        List listB0 = CollectionsKt.B0(arrayList, ne6Var);
        ConcurrentHashMap concurrentHashMap = this.l;
        boolean zIsEmpty = concurrentHashMap.isEmpty();
        ConcurrentHashMap concurrentHashMap2 = this.n;
        if (!zIsEmpty) {
            HashSet hashSetK0 = CollectionsKt.K0(listB0);
            Set setKeySet = concurrentHashMap.keySet();
            ArrayList<ebx> arrayList2 = new ArrayList();
            for (Object obj : setKeySet) {
                if (!hashSetK0.contains((ebx) obj)) {
                    arrayList2.add(obj);
                }
            }
            for (ebx ebxVar : arrayList2) {
                concurrentHashMap.remove(ebxVar);
                concurrentHashMap2.remove(ebxVar.d, ebxVar);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listB0) {
            ebx ebxVar2 = (ebx) obj2;
            zt9 zt9Var = this.i;
            zt9Var.getClass();
            ebxVar2.getClass();
            if (!((Set) zt9Var.f).contains(ebxVar2) || !zt9Var.C()) {
                if (!this.j.contains(ebxVar2) && !this.k.contains(ebxVar2)) {
                    vsx vsxVar = ebxVar2.d;
                    Long l = (Long) this.h.get(vsxVar.getEndpoint());
                    cr4 cr4Var = this.f;
                    if (l == null || l.longValue() <= cr4Var.d()) {
                        if (vsxVar == vsx.CRASH || this.m.get()) {
                            ebx ebxVar3 = (ebx) concurrentHashMap2.get(vsxVar);
                            if (ebxVar3 == null || ebxVar3.equals(ebxVar2)) {
                                gwu gwuVar = (gwu) concurrentHashMap.get(ebxVar2);
                                if (gwuVar == null || cr4Var.d() >= gwuVar.b) {
                                    arrayList3.add(obj2);
                                }
                            }
                        }
                    }
                }
            }
        }
        return (ebx) CollectionsKt.firstOrNull(CollectionsKt.B0(arrayList3, ne6Var));
    }

    public final void e(long j) {
        if (j <= this.f.d()) {
            this.d.a.submit(new fwu(this, (byte) 1)).getClass();
            return;
        }
        zt9 zt9Var = this.p;
        Long l = (Long) zt9Var.f;
        if (l == null || j < l.longValue()) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) zt9Var.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            zt9Var.g = ((vy2) zt9Var.e).a(new vke(zt9Var, (byte) 22), j - ((cr4) zt9Var.c).d(), TimeUnit.MILLISECONDS);
            zt9Var.f = Long.valueOf(j);
        }
    }
}
