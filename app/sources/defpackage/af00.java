package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class af00 {
    public long a;
    public long b;
    public long c;
    public String d;
    public String e;
    public String f;
    public String g;
    public long h;
    public long i;
    public String j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;

    public final xd00 a() {
        return new xd00(this.a, this.b, this.d, this.e, this.f, this.g, Long.valueOf(this.h), Long.valueOf(this.i), this.j, Integer.valueOf(this.k), Integer.valueOf(this.l), Boolean.valueOf(this.m), Boolean.valueOf(this.n));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DbTrailPhoto [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", trailLocalId=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", updatedAt=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", description=");
        sb.append(this.g);
        sb.append(", locationLocalId=");
        sb.append(this.h);
        sb.append(", userLocalId=");
        sb.append(this.i);
        sb.append(", localPath=");
        sb.append(this.j);
        sb.append(", likeCount=");
        sb.append(this.k);
        sb.append(", uploadAttemptCount=");
        return d6e.q(sb, "]", this.l);
    }
}
