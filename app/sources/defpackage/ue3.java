package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ue3 {
    public static final ue3 b = new ue3(new HashSet(0));
    public final HashSet a;

    public ue3(HashSet hashSet) {
        this.a = hashSet;
    }

    public final boolean a(Collection collection) {
        HashSet hashSetK0 = !(collection instanceof HashSet) ? CollectionsKt.K0(collection) : (HashSet) collection;
        HashSet hashSet = this.a;
        if (hashSet.isEmpty()) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetK0.contains(Long.valueOf(((h0t) it.next()).a))) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(long j) {
        return this.a.contains(new h0t(j));
    }
}
