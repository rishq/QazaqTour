package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vws {
    public final List a;
    public final int b;
    public final boolean c;
    public final rws d;
    public final riy e;
    public final boolean f;
    public final List g;

    public vws(List list, int i, boolean z, rws rwsVar, riy riyVar, boolean z2) {
        list.getClass();
        riyVar.getClass();
        this.a = list;
        this.b = i;
        this.c = z;
        this.d = rwsVar;
        this.e = riyVar;
        this.f = z2;
        this.g = CollectionsKt.F0(i, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vws)) {
            return false;
        }
        vws vwsVar = (vws) obj;
        return Intrinsics.f(this.a, vwsVar.a) && this.b == vwsVar.b && this.c == vwsVar.c && this.d.equals(vwsVar.d) && this.e == vwsVar.e && this.f == vwsVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + jg3.b(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31)) * 31);
    }

    public final String toString() {
        return "RelatedReviewsViewState(reviewItems=" + this.a + ", count=" + this.b + ", includeTopDivider=" + this.c + ", footer=" + this.d + ", headerTextStyle=" + this.e + ", hasOverflowMenu=" + this.f + ")";
    }
}
