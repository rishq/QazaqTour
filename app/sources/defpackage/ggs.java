package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ggs {
    public final long a;
    public final Long b;
    public final boolean c;

    public ggs(long j, Long l, boolean z) {
        this.a = j;
        this.b = l;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ggs)) {
            return false;
        }
        ggs ggsVar = (ggs) obj;
        return this.a == ggsVar.a && Intrinsics.f(this.b, ggsVar.b) && this.c == ggsVar.c;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return coi.m(d6e.u("RecordingId(localId=", this.a, ", remoteId=", this.b), ", isDownload=", this.c, ")");
    }
}
