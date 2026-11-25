package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vek {
    public final b40 a;
    public final List b;

    public vek(List list, b40 b40Var) {
        b40Var.getClass();
        list.getClass();
        this.a = b40Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vek)) {
            return false;
        }
        vek vekVar = (vek) obj;
        return Intrinsics.f(this.a, vekVar.a) && Intrinsics.f(this.b, vekVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapWithTaggedPets(map=" + this.a + ", taggedPets=" + this.b + ")";
    }
}
