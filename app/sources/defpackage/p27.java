package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p27 implements n27 {
    public final xp30 a;
    public final g8a b;
    public final euw c;
    public final b9o d;
    public final b9o e;
    public final b9o f;
    public final swf g;
    public final b9o h;
    public final b9o i;
    public final Object j = new Object();
    public volatile boolean k;
    public volatile o27 l;
    public volatile e7a m;

    public p27(xp30 xp30Var, g8a g8aVar, euw euwVar, b9o b9oVar, b9o b9oVar2, b9o b9oVar3, swf swfVar, b9o b9oVar4, b9o b9oVar5) {
        this.a = xp30Var;
        this.b = g8aVar;
        this.c = euwVar;
        this.d = b9oVar;
        this.e = b9oVar2;
        this.f = b9oVar3;
        this.g = swfVar;
        this.h = b9oVar4;
        this.i = b9oVar5;
    }

    public static Map a(o27 o27Var) {
        bqj bqjVar = o27Var.h;
        if (bqjVar != null) {
            return bqjVar;
        }
        z7a z7aVar = o27Var.a;
        bqj bqjVar2 = new bqj();
        String str = (String) z7aVar.o.get("emb.session_part_id");
        if (str != null) {
        }
        String str2 = (String) z7aVar.o.get("emb.user_session_id");
        if (str2 != null) {
            bqjVar2.put("emb.user_session_id", str2);
        }
        bqj bqjVarB = bqjVar2.b();
        if (bqjVarB.containsKey("emb.user_session_id")) {
            o27Var.h = bqjVarB;
        }
        return bqjVarB;
    }

    public final boolean b(AtomicInteger atomicInteger, int i, String str) {
        if (atomicInteger.get() < i) {
            return atomicInteger.getAndIncrement() < i;
        }
        this.b.c(str, vq1.DROP);
        return false;
    }

    public final List c(boolean z, mp1 mp1Var) {
        List list;
        ArrayList arrayList;
        synchronized (this.j) {
            o27 o27Var = this.l;
            if (o27Var == null) {
                return y9a.b;
            }
            z7a z7aVar = o27Var.a;
            if (z7aVar.c()) {
                for (Map.Entry entry : this.b.a().entrySet()) {
                    z7aVar.q((String) entry.getKey(), (String) entry.getValue());
                }
                if (mp1Var == null) {
                    j740.V(z7aVar, null, null, 3);
                    auw auwVarA = z7aVar.a();
                    this.m = auwVarA != null ? new e7a(auwVarA, a(o27Var)) : null;
                    Iterator it = ((ConcurrentHashMap) this.c.c).values().iterator();
                    while (it.hasNext()) {
                        if (!((s7a) it.next()).c()) {
                            it.remove();
                        }
                    }
                    this.l = z ? d(this.a.E() / 1000000) : null;
                } else {
                    long jE = this.a.E() / 1000000;
                    this.c.c(jE);
                    z7aVar.b("emb.termination_cause", "crash");
                    z7aVar.m(gta.c, Long.valueOf(jE));
                }
                euw euwVar = this.c;
                synchronized (euwVar.f) {
                    int size = ((ConcurrentLinkedQueue) euwVar.e).size();
                    arrayList = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        xtw xtwVar = (xtw) ((ConcurrentLinkedQueue) euwVar.e).poll();
                        if (xtwVar != null) {
                            arrayList.add(xtwVar);
                        }
                    }
                }
                list = arrayList;
            } else {
                list = y9a.b;
            }
            return list;
        }
    }

    public final o27 d(long j) {
        String strA = this.g.A();
        z7a z7aVar = new z7a(new cf7("session", z4a.c, true, false, (paz) this.d.invoke(), null, null, null, null, (y8o) this.e.invoke(), 480), (k3l) this.f.c.p.c);
        z7aVar.k(Long.valueOf(j));
        z7aVar.b("emb.session_part_id", strA);
        e7a e7aVar = this.m;
        if (e7aVar != null) {
            z7aVar.i(e7aVar.a, vdi.e, e7aVar.b);
        }
        return new o27(z7aVar, strA);
    }
}
