package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i3b {
    public final int a;
    public final zis b;
    public final mug c;

    public i3b(int i, zis zisVar, mug mugVar) {
        this.a = i;
        this.b = zisVar;
        this.c = mugVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3b)) {
            return false;
        }
        i3b i3bVar = (i3b) obj;
        return this.a == i3bVar.a && Intrinsics.f(this.b, i3bVar.b) && Intrinsics.f(this.c, i3bVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        zis zisVar = this.b;
        int iHashCode2 = (iHashCode + (zisVar == null ? 0 : zisVar.hashCode())) * 31;
        mug mugVar = this.c;
        return iHashCode2 + (mugVar != null ? Long.hashCode(mugVar.a) : 0);
    }

    public final String toString() {
        return "MeasuredLayoutResult(maxLines=" + this.a + ", lastVisibleRect=" + this.b + ", expandButtonOffset=" + this.c + ")";
    }
}
