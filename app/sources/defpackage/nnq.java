package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nnq implements qnq {
    public final List a;
    public final int b;
    public final boolean c;

    public nnq(List list, boolean z, int i) {
        this.a = list;
        this.b = i;
        this.c = z;
    }

    public static nnq a(nnq nnqVar, int i) {
        List list = nnqVar.a;
        boolean z = nnqVar.c;
        list.getClass();
        return new nnq(list, z, i);
    }

    public final vws b() {
        List list = this.a;
        return new vws(list, this.b, this.c, list.size() > this.b ? new ows() : qws.a, riy.Size400, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nnq)) {
            return false;
        }
        nnq nnqVar = (nnq) obj;
        return Intrinsics.f(this.a, nnqVar.a) && this.b == nnqVar.b && this.c == nnqVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelatedReviews(reviewItems=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", includeTopDivider=");
        return u.m(")", sb, this.c);
    }

    public /* synthetic */ nnq(ArrayList arrayList) {
        this(arrayList, true, 3);
    }
}
