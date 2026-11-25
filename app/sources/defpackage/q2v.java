package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q2v implements thy {
    public final String b;
    public final String c;
    public final String d;

    public q2v(String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2v)) {
            return false;
        }
        q2v q2vVar = (q2v) obj;
        return Intrinsics.f(this.b, q2vVar.b) && Intrinsics.f(this.c, q2vVar.c) && this.d.equals(q2vVar.d);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "searchbox_component";
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return u.p(rr4.w("SearchBoxTestTagParams(contentDescription=", this.b, ", onClickLabel=", this.c, ", additionalContext="), this.d, ")");
    }
}
