package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a9k implements b9k {
    public final df00 a;
    public final int b;
    public final ArrayList c;

    public a9k(df00 df00Var, int i) {
        this.a = df00Var;
        this.b = i;
        List list = df00Var.p;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new e900(((r30) it.next()).a));
        }
        List list2 = this.a.q;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new f900(((v30) it2.next()).a));
        }
        this.c = CollectionsKt.s0(arrayList, arrayList2);
    }

    @Override // defpackage.b9k
    public final gf00 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9k)) {
            return false;
        }
        a9k a9kVar = (a9k) obj;
        return this.a.equals(a9kVar.a) && this.b == a9kVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailHead(trailPin=" + this.a + ", selectedEntryIndex=" + this.b + ")";
    }
}
