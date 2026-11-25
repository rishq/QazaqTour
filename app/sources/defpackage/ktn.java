package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ktn implements utn {
    public final knn a;
    public final boolean b;

    public ktn(knn knnVar, boolean z) {
        knnVar.getClass();
        this.a = knnVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ktn)) {
            return false;
        }
        ktn ktnVar = (ktn) obj;
        return Intrinsics.f(this.a, ktnVar.a) && this.b == ktnVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Description(description=" + this.a + ", showCompleteDescription=" + this.b + ")";
    }
}
