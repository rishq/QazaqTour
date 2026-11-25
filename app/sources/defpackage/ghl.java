package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ghl {
    public final LinkedHashMap a;
    public final z340 b;

    public ghl(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new z340(z);
    }

    public final Map a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                pair = new Pair(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.b, pair.c);
        }
        return oie.A(linkedHashMap);
    }

    public final void b() {
        if (this.b.u()) {
            k530.f("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(d0r d0rVar) {
        d0rVar.getClass();
        Object obj = this.a.get(d0rVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final Object d(d0r d0rVar) {
        d0rVar.getClass();
        b();
        return this.a.remove(d0rVar);
    }

    public final void e(d0r d0rVar, Object obj) {
        d0rVar.getClass();
        f(d0rVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zF;
        if (obj instanceof ghl) {
            LinkedHashMap linkedHashMap = ((ghl) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zF = Intrinsics.f(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zF = true;
                                } else {
                                    zF = false;
                                }
                            } else {
                                zF = false;
                            }
                            if (!zF) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(d0r d0rVar, Object obj) {
        d0rVar.getClass();
        b();
        if (obj == null) {
            d(d0rVar);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            linkedHashMap.put(d0rVar, oie.z((Set) obj));
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(d0rVar, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(d0rVar, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return CollectionsKt.b0(this.a.entrySet(), ",\n", "{\n", "\n}", new t9l((byte) 2), 24);
    }

    public /* synthetic */ ghl(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
