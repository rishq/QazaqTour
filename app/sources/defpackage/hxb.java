package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class hxb {
    public static final axb Companion = new axb();
    public static final xvh[] h;
    public final String a;
    public final gxb b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final int g;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        h = new xvh[]{null, null, myh.a(f2iVar, new g4b((byte) 23)), myh.a(f2iVar, new g4b((byte) 24)), myh.a(f2iVar, new g4b((byte) 25)), myh.a(f2iVar, new g4b((byte) 26)), null};
    }

    public /* synthetic */ hxb(int i, String str, gxb gxbVar, List list, List list2, List list3, List list4, int i2) {
        if (124 != (i & 124)) {
            waj.j0(i, 124, zwb.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = gxbVar;
        }
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list4;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hxb)) {
            return false;
        }
        hxb hxbVar = (hxb) obj;
        return Intrinsics.f(this.a, hxbVar.a) && Intrinsics.f(this.b, hxbVar.b) && Intrinsics.f(this.c, hxbVar.c) && Intrinsics.f(this.d, hxbVar.d) && Intrinsics.f(this.e, hxbVar.e) && Intrinsics.f(this.f, hxbVar.f) && this.g == hxbVar.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        gxb gxbVar = this.b;
        return Integer.hashCode(this.g) + fbu.b(fbu.b(fbu.b(fbu.b((iHashCode + (gxbVar != null ? gxbVar.a.hashCode() : 0)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreSuggestionsRequestApiModel(query=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", recordTypesToReturn=");
        rr4.C(sb, this.c, ", recordAttributesToRetrieve=", this.d, ", resultsToInclude=");
        rr4.C(sb, this.e, ", analyticsTags=", this.f, ", limit=");
        return d6e.q(sb, ")", this.g);
    }

    public hxb(String str, gxb gxbVar, List list, List list2, List list3, List list4, int i) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = str;
        this.b = gxbVar;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list4;
        this.g = i;
    }
}
