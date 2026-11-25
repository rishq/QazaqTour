package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w2v {
    public final u2v a;
    public final psb b;
    public final List c;

    public w2v(u2v u2vVar, psb psbVar, List list) {
        list.getClass();
        this.a = u2vVar;
        this.b = psbVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2v)) {
            return false;
        }
        w2v w2vVar = (w2v) obj;
        return Intrinsics.f(this.a, w2vVar.a) && this.b == w2vVar.b && Intrinsics.f(this.c, w2vVar.c);
    }

    public final int hashCode() {
        u2v u2vVar = this.a;
        int iHashCode = (u2vVar == null ? 0 : u2vVar.hashCode()) * 31;
        psb psbVar = this.b;
        return this.c.hashCode() + ((iHashCode + (psbVar != null ? psbVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchConfig(filters=");
        sb.append(this.a);
        sb.append(", sort=");
        sb.append(this.b);
        sb.append(", recordTypesToReturn=");
        return u.l(")", sb, this.c);
    }
}
