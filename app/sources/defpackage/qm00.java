package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qm00 {
    public Long A;
    public Long B;
    public Double C;
    public Double D;
    public String E;
    public String F;
    public String G;
    public String H;
    public int I;
    public Boolean J;
    public long a;
    public long b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public double i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public String p;
    public Long q;
    public Long r;
    public Long s;
    public Long t;
    public String u;
    public String v;
    public String w;
    public Double x;
    public Long y;
    public Long z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof qm00) && this.b == ((qm00) obj).b;
    }

    public final int hashCode() {
        long j = this.b;
        return 31 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", slug=");
        sb.append(this.h);
        sb.append(", createdAt=");
        sb.append(this.c);
        sb.append(", updatedAt=");
        sb.append(this.d);
        sb.append(", name=");
        sb.append(this.f);
        sb.append(", overview=");
        sb.append(this.g);
        sb.append(", popularity=");
        sb.append(this.i);
        sb.append(", routeTypeId=");
        sb.append(this.j);
        sb.append(", locationLocalId=");
        sb.append(this.k);
        sb.append(", defaultPhotoId=");
        sb.append(this.l);
        sb.append(", defaultMapLocalId=");
        sb.append(this.m);
        sb.append(", defaultActivityId=");
        return d6e.r(sb, "]", this.o);
    }
}
