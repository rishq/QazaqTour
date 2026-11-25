package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l3x implements o3x {
    public final x8g a;
    public final fp9 b;

    public l3x(x8g x8gVar, fp9 fp9Var) {
        x8gVar.getClass();
        this.a = x8gVar;
        this.b = fp9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3x)) {
            return false;
        }
        l3x l3xVar = (l3x) obj;
        return Intrinsics.f(this.a, l3xVar.a) && Intrinsics.f(this.b, l3xVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        fp9 fp9Var = this.b;
        return (iHashCode + (fp9Var == null ? 0 : Float.hashCode(fp9Var.b))) * 31;
    }

    public final String toString() {
        return "Icon(iconSource=" + this.a + ", roundedCornerShape=" + this.b + ", contentDescription=null)";
    }
}
