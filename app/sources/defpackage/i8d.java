package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i8d implements l7d, cad {
    public final tfg a;
    public final boolean b;
    public final ouq c;

    public i8d(tfg tfgVar, ouq ouqVar, boolean z) {
        tfgVar.getClass();
        ouqVar.getClass();
        this.a = tfgVar;
        this.b = z;
        this.c = ouqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8d)) {
            return false;
        }
        i8d i8dVar = (i8d) obj;
        return Intrinsics.f(this.a, i8dVar.a) && this.b == i8dVar.b && this.c == i8dVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.b.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "UpdatePolyline(polylines=" + this.a + ", shouldAnimateLastSegment=" + this.b + ", variant=" + this.c + ")";
    }
}
