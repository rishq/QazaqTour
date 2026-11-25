package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class edi {
    public static final cdi Companion = new cdi();
    public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new alg(27)), null};
    public final String a;
    public final String b;
    public final List c;
    public final Boolean d;

    public /* synthetic */ edi(int i, String str, String str2, List list, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof edi)) {
            return false;
        }
        edi ediVar = (edi) obj;
        return Intrinsics.f(this.a, ediVar.a) && Intrinsics.f(this.b, ediVar.b) && Intrinsics.f(this.c, ediVar.c) && Intrinsics.f(this.d, ediVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.d;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Link(spanId=", this.a, ", traceId=", this.b, ", attributes=");
        sbW.append(this.c);
        sbW.append(", isRemote=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }

    public edi(String str, String str2, ArrayList arrayList, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = bool;
    }
}
