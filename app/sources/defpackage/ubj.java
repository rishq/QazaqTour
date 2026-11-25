package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ubj {
    public long a;
    public double b;
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public long n;
    public String o;
    public String p;
    public Long q;

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationDb{_id=");
        sb.append(this.a);
        sb.append(", lat=");
        sb.append(this.b);
        sb.append(", lng=");
        sb.append(this.c);
        sb.append(", cosLat=");
        sb.append(this.d);
        sb.append(", sinLat=");
        sb.append(this.e);
        sb.append(", cosLng=");
        sb.append(this.f);
        sb.append(", sinLng=");
        sb.append(this.g);
        sb.append(", city='");
        sb.append(this.h);
        sb.append("', region='");
        sb.append(this.i);
        sb.append("', country='");
        sb.append(this.j);
        sb.append("', postalCode='");
        sb.append(this.k);
        sb.append("', addr1='");
        sb.append(this.l);
        sb.append("', addr2='");
        sb.append(this.m);
        sb.append("', mapLocalId=");
        return u.n(sb, this.n, CoreConstants.CURLY_RIGHT);
    }
}
