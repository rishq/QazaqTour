package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lwe implements mwe {
    public final vie a;
    public final List b;

    public lwe(vie vieVar, List list) {
        list.getClass();
        this.a = vieVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwe)) {
            return false;
        }
        lwe lweVar = (lwe) obj;
        return Intrinsics.f(this.a, lweVar.a) && Intrinsics.f(this.b, lweVar.b);
    }

    public final int hashCode() {
        vie vieVar = this.a;
        return this.b.hashCode() + ((vieVar == null ? 0 : vieVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Success(snappedCoordinate=" + this.a + ", alerts=" + this.b + ")";
    }
}
