package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class upo extends zpo {
    public static final tpo Companion = new tpo();
    public static final xvh[] f = {null, myh.a(f2i.PUBLICATION, new c3n(29)), null, null};
    public final List b;
    public final List c;
    public final cqo d;
    public final cqo e;

    public upo(int i, List list, List list2, cqo cqoVar, cqo cqoVar2) {
        this.b = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
        if ((i & 4) == 0) {
            this.d = null;
        } else {
            this.d = cqoVar;
        }
        if ((i & 8) == 0) {
            this.e = null;
        } else {
            this.e = cqoVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upo)) {
            return false;
        }
        upo upoVar = (upo) obj;
        return Intrinsics.f(this.b, upoVar.b) && Intrinsics.f(this.c, upoVar.c) && Intrinsics.f(this.d, upoVar.d) && Intrinsics.f(this.e, upoVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        List list = this.c;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        cqo cqoVar = this.d;
        int iHashCode3 = (iHashCode2 + (cqoVar == null ? 0 : cqoVar.hashCode())) * 31;
        cqo cqoVar2 = this.e;
        return iHashCode3 + (cqoVar2 != null ? cqoVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("Gradient(rgb=", ", labels=", ", imperial=", this.b, this.c);
        sbX.append(this.d);
        sbX.append(", metric=");
        sbX.append(this.e);
        sbX.append(")");
        return sbX.toString();
    }
}
