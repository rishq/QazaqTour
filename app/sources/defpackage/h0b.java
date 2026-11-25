package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0b extends i0b {
    public final lba c;
    public final Long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0b(lba lbaVar, Long l) {
        super(true);
        lbaVar.getClass();
        this.c = lbaVar;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0b)) {
            return false;
        }
        h0b h0bVar = (h0b) obj;
        return this.c == h0bVar.c && Intrinsics.f(this.d, h0bVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "TooManyRequests(endpoint=" + this.c + ", retryAfterMs=" + this.d + ")";
    }
}
