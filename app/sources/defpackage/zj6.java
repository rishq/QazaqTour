package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zj6 implements ek6 {
    public final cpy a;
    public final cpy b;

    public zj6(cpy cpyVar, cpy cpyVar2) {
        this.a = cpyVar;
        this.b = cpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return Intrinsics.f(this.a, zj6Var.a) && Intrinsics.f(this.b, zj6Var.b);
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        int iHashCode = (cpyVar == null ? 0 : cpyVar.hashCode()) * 961;
        cpy cpyVar2 = this.b;
        return (iHashCode + (cpyVar2 != null ? cpyVar2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "DescriptorItem(title=" + this.a + ", subtitle=null, description=" + this.b + ", details=null)";
    }
}
