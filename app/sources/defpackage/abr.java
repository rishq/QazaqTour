package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class abr {
    public final j8j a;
    public final j8j b;

    public abr(j8j j8jVar, j8j j8jVar2) {
        j8jVar2.getClass();
        this.a = j8jVar;
        this.b = j8jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof abr)) {
            return false;
        }
        abr abrVar = (abr) obj;
        return this.a.equals(abrVar.a) && Intrinsics.f(this.b, abrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LocationPair(locationA=" + this.a + ", locationB=" + this.b + ")";
    }
}
