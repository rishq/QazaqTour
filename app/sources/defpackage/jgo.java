package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jgo {
    public static final cgo Companion = new cgo();
    public static final xvh[] g = {null, null, null, null, myh.a(f2i.PUBLICATION, new c3n(25)), null};
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final List e;
    public final igo f;

    public /* synthetic */ jgo(int i, String str, String str2, int i2, String str3, List list, igo igoVar) {
        if (60 != (i & 60)) {
            waj.j0(i, 60, bgo.a.getDescriptor());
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
            this.b = str2;
        }
        this.c = i2;
        this.d = str3;
        this.e = list;
        this.f = igoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgo)) {
            return false;
        }
        jgo jgoVar = (jgo) obj;
        return Intrinsics.f(this.a, jgoVar.a) && Intrinsics.f(this.b, jgoVar.b) && this.c == jgoVar.c && Intrinsics.f(this.d, jgoVar.d) && Intrinsics.f(this.e, jgoVar.e) && Intrinsics.f(this.f, jgoVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f.hashCode() + fbu.b(fbu.a(d6e.a(this.c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RelatedReview(comment=", this.a, ", commentHtml=", this.b, ", rating=");
        jwo.n(this.c, ", date=", this.d, ", chips=", sbW);
        sbW.append(this.e);
        sbW.append(", user=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
