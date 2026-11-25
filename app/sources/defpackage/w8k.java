package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w8k {
    public long a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public String g;
    public String h;
    public long i;
    public long j;
    public String k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;

    public final String toString() {
        StringBuilder sb = new StringBuilder("DbMapPhoto [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", remoteOuterId=");
        sb.append(this.c);
        sb.append(", mapLocalId=");
        sb.append(this.d);
        sb.append(", createdAt=");
        sb.append(this.e);
        sb.append(", updatedAt=");
        sb.append(this.f);
        sb.append(", title=");
        sb.append(this.g);
        sb.append(", description=");
        sb.append(this.h);
        sb.append(", locationLocalId=");
        sb.append(this.i);
        sb.append(", userLocalId=");
        sb.append(this.j);
        sb.append(", localPath=");
        sb.append(this.k);
        sb.append(", likeCount=");
        sb.append(this.l);
        sb.append(", uploadAttemptCount=");
        return d6e.q(sb, "]", this.m);
    }
}
