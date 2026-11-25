package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class oia {
    public static final nia Companion = new nia();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new qba(14)), null};
    public final List a;
    public final lia b;

    public /* synthetic */ oia(int i, List list, lia liaVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, mia.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = liaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oia)) {
            return false;
        }
        oia oiaVar = (oia) obj;
        return Intrinsics.f(this.a, oiaVar.a) && Intrinsics.f(this.b, oiaVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        lia liaVar = this.b;
        return iHashCode + (liaVar != null ? liaVar.hashCode() : 0);
    }

    public final String toString() {
        return "QuerySuggestionsResponseApiModel(suggestions=" + this.a + ", meta=" + this.b + ")";
    }
}
