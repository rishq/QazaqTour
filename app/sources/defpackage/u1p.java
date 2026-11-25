package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u1p extends v1p implements Iterable, efh {
    public final List b;
    public final Object c;
    public final Object d;
    public final int e;
    public final int f;

    static {
        new u1p(y9a.b, null, null, 0, 0);
    }

    public u1p(List list, Object obj, Object obj2, int i, int i2) {
        list.getClass();
        this.b = list;
        this.c = obj;
        this.d = obj2;
        this.e = i;
        this.f = i2;
        if (i != Integer.MIN_VALUE && i < 0) {
            k530.l("itemsBefore cannot be negative");
            throw null;
        }
        if (i2 == Integer.MIN_VALUE || i2 >= 0) {
            return;
        }
        k530.l("itemsAfter cannot be negative");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1p)) {
            return false;
        }
        u1p u1pVar = (u1p) obj;
        return Intrinsics.f(this.b, u1pVar.b) && Intrinsics.f(this.c, u1pVar.c) && Intrinsics.f(this.d, u1pVar.d) && this.e == u1pVar.e && this.f == u1pVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.d;
        return Integer.hashCode(this.f) + d6e.a(this.e, (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31, 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.listIterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadResult.Page(\n                    |   data size: ");
        List list = this.b;
        sb.append(list.size());
        sb.append("\n                    |   first Item: ");
        sb.append(CollectionsKt.firstOrNull(list));
        sb.append("\n                    |   last Item: ");
        sb.append(CollectionsKt.f0(list));
        sb.append("\n                    |   nextKey: ");
        sb.append(this.d);
        sb.append("\n                    |   prevKey: ");
        sb.append(this.c);
        sb.append("\n                    |   itemsBefore: ");
        sb.append(this.e);
        sb.append("\n                    |   itemsAfter: ");
        sb.append(this.f);
        sb.append("\n                    |) ");
        return ndx.d(sb.toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u1p(Object obj, Object obj2, List list) {
        this(list, obj, obj2, Level.ALL_INT, Level.ALL_INT);
        list.getClass();
    }
}
