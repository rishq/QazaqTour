package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u6a {
    public final hrm a;
    public final hrm b;
    public volatile int d;
    public volatile AtomicLong e;
    public volatile ArrayList c = a();
    public final ConcurrentHashMap f = new ConcurrentHashMap();

    public u6a(hrm hrmVar, hrm hrmVar2) {
        this.a = hrmVar;
        this.b = hrmVar2;
        this.d = ((Number) hrmVar.invoke()).intValue();
        this.e = k9i.a(this.d);
    }

    public final ArrayList a() {
        List<Map.Entry> listB0 = CollectionsKt.B0(((Map) this.b.invoke()).entrySet(), new ms7((byte) 10));
        ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
        for (Map.Entry entry : listB0) {
            arrayList.add(new t6a((String) entry.getKey(), k9i.a(((Number) entry.getValue()).intValue())));
        }
        return arrayList;
    }

    public final boolean b(String str) {
        if (q0n.a.matcher(str).find()) {
            return k9i.b(this.e);
        }
        for (t6a t6aVar : this.c) {
            if (c.m(str, t6aVar.a, false)) {
                return k9i.b(t6aVar.b);
            }
        }
        k9i k9iVar = (k9i) this.f.get(str);
        AtomicLong atomicLongA = k9iVar != null ? k9iVar.a : null;
        if (atomicLongA == null) {
            atomicLongA = k9i.a(this.d);
            k9i k9iVar2 = (k9i) this.f.putIfAbsent(str, new k9i(atomicLongA));
            AtomicLong atomicLong = k9iVar2 != null ? k9iVar2.a : null;
            if (atomicLong != null) {
                atomicLongA = atomicLong;
            }
        }
        return k9i.b(atomicLongA);
    }
}
