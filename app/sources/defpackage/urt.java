package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class urt {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public urt(long j, long j2, long j3, long j4, p2j p2jVar) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "ReviewChangeNotification{reviewLocalId=", ", reviewRemoteId=");
        sbP.append(this.b);
        u.B(this.c, ", trailRemoteId=", ", userRemoteId=", sbP);
        return d6e.r(sbP, "}", this.d);
    }
}
