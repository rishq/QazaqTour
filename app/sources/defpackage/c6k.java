package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c6k implements d6k {
    public final ntk a;
    public final long b;

    public c6k(long j, ntk ntkVar) {
        ntkVar.getClass();
        this.a = ntkVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6k)) {
            return false;
        }
        c6k c6kVar = (c6k) obj;
        return Intrinsics.f(this.a, c6kVar.a) && q6p.b(this.b, c6kVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "ShowParkDownloadDeleteDialog(downloadSizeMb=" + this.a + ", parkId=" + q6p.d(this.b) + ")";
    }
}
