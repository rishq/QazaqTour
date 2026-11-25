package defpackage;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wf6 extends kg6 {
    public final c6x b;
    public final bf6 c;
    public final oy5 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public wf6(g1s g1sVar, bf6 bf6Var, oy5 oy5Var) {
        g1sVar.getClass();
        bf6Var.getClass();
        byte[] bytes = "filter-sort-bar".getBytes(Charsets.UTF_8);
        bytes.getClass();
        super(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
        this.b = g1sVar;
        this.c = bf6Var;
        this.d = oy5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf6)) {
            return false;
        }
        wf6 wf6Var = (wf6) obj;
        return Intrinsics.f(this.b, wf6Var.b) && Intrinsics.f(this.c, wf6Var.c) && this.d.equals(wf6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FilterSortBar(searchBoxViewStateFlow=" + this.b + ", searchBoxCallbacks=" + this.c + ", onFilterSortButtonClicked=" + this.d + ")";
    }
}
