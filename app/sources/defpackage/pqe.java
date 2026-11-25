package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pqe {
    public final boolean a;
    public final Long b;
    public final sl0 c;

    public pqe(boolean z, Long l, sl0 sl0Var) {
        this.a = z;
        this.b = l;
        this.c = sl0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqe)) {
            return false;
        }
        pqe pqeVar = (pqe) obj;
        return this.a == pqeVar.a && Intrinsics.f(this.b, pqeVar.b) && this.c == pqeVar.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        sl0 sl0Var = this.c;
        return iHashCode2 + (sl0Var != null ? sl0Var.hashCode() : 0);
    }

    public final String toString() {
        return "MapDownloadAnalyticsAttributes(isDownloaded=" + this.a + ", downloadAgeDays=" + this.b + ", methodOfDownload=" + this.c + ")";
    }
}
