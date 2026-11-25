package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rod {
    public final wq10 a;
    public final Integer b;
    public final j36 c;

    public rod(wq10 wq10Var, Integer num, j36 j36Var) {
        wq10Var.getClass();
        this.a = wq10Var;
        this.b = num;
        this.c = j36Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rod)) {
            return false;
        }
        rod rodVar = (rod) obj;
        return Intrinsics.f(this.a, rodVar.a) && Intrinsics.f(this.b, rodVar.b) && this.c.equals(rodVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "HeaderUpdate(user=" + this.a + ", mutualConnectionsTotalCount=" + this.b + ", connectionsCount=" + this.c + ")";
    }
}
