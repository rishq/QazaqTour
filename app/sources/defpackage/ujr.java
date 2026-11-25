package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ujr implements vjr {
    public final long a;
    public final ntk b;

    public ujr(long j, ntk ntkVar) {
        ntkVar.getClass();
        this.a = j;
        this.b = ntkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ujr)) {
            return false;
        }
        ujr ujrVar = (ujr) obj;
        return q6p.b(this.a, ujrVar.a) && Intrinsics.f(this.b, ujrVar.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b.a) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ParkDownloaded(parkId=" + q6p.d(this.a) + ", downloadSizeMb=" + this.b + ")";
    }
}
