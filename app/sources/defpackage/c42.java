package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c42 {
    public long a;
    public long b;
    public String c;
    public String d;
    public int e;
    public long f;
    public long g;
    public String h;
    public long i;
    public long j;
    public long k;
    public long l;
    public String m;
    public boolean n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof c42) && this.b == ((c42) obj).b;
    }

    public final int hashCode() {
        long j = this.b;
        return (((int) (j ^ (j >>> 32))) + 31) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AreaDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, name=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", locationLocalId=");
        sb.append(this.f);
        sb.append(", boundsLocalId=");
        sb.append(this.g);
        sb.append(", pointsData=");
        sb.append(this.h);
        sb.append(", perimeter=");
        sb.append(this.i);
        sb.append(", area=");
        sb.append(this.j);
        sb.append(", mapLocalId=");
        sb.append(this.l);
        sb.append(", layerUid=");
        sb.append(this.m);
        sb.append(", isMarkedForModification=");
        return u.m("]", sb, this.n);
    }
}
