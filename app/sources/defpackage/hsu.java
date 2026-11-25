package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hsu {
    public final List a;
    public final uo9 b;
    public final wo9 c;

    public hsu(List list, uo9 uo9Var, wo9 wo9Var) {
        list.getClass();
        uo9Var.getClass();
        wo9Var.getClass();
        this.a = list;
        this.b = uo9Var;
        this.c = wo9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hsu)) {
            return false;
        }
        hsu hsuVar = (hsu) obj;
        return Intrinsics.f(this.a, hsuVar.a) && this.b == hsuVar.b && this.c == hsuVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FilteredDownloads(downloads=" + this.a + ", selectedFilter=" + this.b + ", selectedSort=" + this.c + ")";
    }
}
