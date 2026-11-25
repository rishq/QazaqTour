package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cpc extends xpc {
    public final long b;
    public final String c;
    public final ArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpc(long j, String str, ArrayList arrayList) {
        super(j);
        str.getClass();
        this.b = j;
        this.c = str;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cpc)) {
            return false;
        }
        cpc cpcVar = (cpc) obj;
        return this.b == cpcVar.b && Intrinsics.f(this.c, cpcVar.c) && this.d.equals(cpcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "FeedSuggestionCarouselModel(id=", ", title=", this.c);
        sbS.append(", followSuggestions=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
