package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ugy {
    public final String a;
    public final cuq b;
    public final cuq c;
    public final String d;

    public ugy(String str, cuq cuqVar, cuq cuqVar2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = cuqVar;
        this.c = cuqVar2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ugy)) {
            return false;
        }
        ugy ugyVar = (ugy) obj;
        return Intrinsics.f(this.a, ugyVar.a) && this.b.equals(ugyVar.b) && this.c.equals(ugyVar.c) && Intrinsics.f(this.d, ugyVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TerrainPolylineSegment(id=" + this.a + ", polyline=" + this.b + ", elevationData=" + this.c + ", color=" + this.d + ")";
    }
}
