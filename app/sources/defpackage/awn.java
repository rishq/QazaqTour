package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class awn {
    public static final zvn Companion = new zvn();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new c3n(11)), null};
    public final List a;
    public final fuo b;

    public /* synthetic */ awn(int i, List list, fuo fuoVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fuoVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awn)) {
            return false;
        }
        awn awnVar = (awn) obj;
        return Intrinsics.f(this.a, awnVar.a) && Intrinsics.f(this.b, awnVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        fuo fuoVar = this.b;
        return iHashCode + (fuoVar != null ? fuoVar.hashCode() : 0);
    }

    public final String toString() {
        return "ObservationsApiResponse(observations=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
