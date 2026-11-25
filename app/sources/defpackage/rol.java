package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class rol implements Iterable<oul>, efh {
    public static final qol Companion = new qol();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new guk(18))};
    public final List b;

    public /* synthetic */ rol(int i, List list) {
        if (1 == (i & 1)) {
            this.b = list;
        } else {
            waj.j0(i, 1, pol.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rol) && Intrinsics.f(this.b, ((rol) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<oul> iterator() {
        return this.b.iterator();
    }

    public final String toString() {
        return yjx.j("NavStack(stack=", ")", this.b);
    }

    public rol(List list) {
        list.getClass();
        this.b = list;
    }
}
