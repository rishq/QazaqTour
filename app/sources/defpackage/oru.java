package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oru {
    public final int a;
    public final bpy b;
    public final bpy c;
    public final i1r d;
    public final nru e;

    public oru(int i, bpy bpyVar, bpy bpyVar2, i1r i1rVar, nru nruVar) {
        this.a = i;
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = i1rVar;
        this.e = nruVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oru)) {
            return false;
        }
        oru oruVar = (oru) obj;
        return this.a == oruVar.a && this.b.equals(oruVar.b) && this.c.equals(oruVar.c) && this.d == oruVar.d && Intrinsics.f(this.e, oruVar.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c.a, d6e.a(this.b.a, Integer.hashCode(this.a) * 31, 31), 31);
        i1r i1rVar = this.d;
        int iHashCode = (iA + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31;
        nru nruVar = this.e;
        return iHashCode + (nruVar != null ? nruVar.hashCode() : 0);
    }

    public final String toString() {
        return "SavedTabDownloadsEmptyStateViewState(image=" + this.a + ", title=" + this.b + ", description=" + this.c + ", premiumBadge=" + this.d + ", cta=" + this.e + ")";
    }
}
