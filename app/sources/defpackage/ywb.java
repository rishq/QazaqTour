package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ywb {
    public final String a;
    public final xwb b;
    public final List c;
    public final boolean d;
    public final byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public ywb(String str, xwb xwbVar, List list, boolean z, int i) {
        list.getClass();
        this.a = str;
        this.b = xwbVar;
        this.c = list;
        this.d = z;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ywb)) {
            return false;
        }
        ywb ywbVar = (ywb) obj;
        return Intrinsics.f(this.a, ywbVar.a) && Intrinsics.f(this.b, ywbVar.b) && Intrinsics.f(this.c, ywbVar.c) && this.d == ywbVar.d && this.e == ywbVar.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        xwb xwbVar = this.b;
        return Integer.hashCode(this.e) + jg3.b(fbu.b((iHashCode + (xwbVar != null ? xwbVar.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreSuggestionsRequest(query=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", recordTypesToReturn=");
        sb.append(this.c);
        sb.append(", includeCuratedLists=");
        sb.append(this.d);
        sb.append(", limit=");
        return d6e.q(sb, ")", this.e);
    }
}
