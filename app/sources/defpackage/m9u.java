package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class m9u {
    public static final l9u Companion = new l9u();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new o4u(16)), null};
    public final List a;
    public final p9u b;

    public /* synthetic */ m9u(int i, List list, p9u p9uVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = p9uVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9u)) {
            return false;
        }
        m9u m9uVar = (m9u) obj;
        return Intrinsics.f(this.a, m9uVar.a) && Intrinsics.f(this.b, m9uVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        p9u p9uVar = this.b;
        return iHashCode + (p9uVar != null ? p9uVar.hashCode() : 0);
    }

    public final String toString() {
        return "MapMatchedRoute(paths=" + this.a + ", error=" + this.b + ")";
    }
}
