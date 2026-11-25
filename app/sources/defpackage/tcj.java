package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tcj {
    public final UUID a;
    public final long b;

    public tcj(long j) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.a = uuidRandomUUID;
        this.b = j;
    }

    public final UUID a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tcj)) {
            return false;
        }
        tcj tcjVar = (tcj) obj;
        return this.a.equals(tcjVar.a) && this.b == tcjVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + u.b(this.a.hashCode() * 31, 31, 0L);
    }

    public final String toString() {
        return "BundleDownloadAttempt(attemptId=" + this.a + ", bundleId=0, startTimestampMs=" + this.b + ")";
    }
}
