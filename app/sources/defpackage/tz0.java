package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tz0 implements ivw {
    public final String a;
    public final sy0 b;

    public tz0(sy0 sy0Var) {
        this.a = sy0Var.c();
        this.b = sy0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tz0) && this.b.equals(((tz0) obj).b);
    }

    @Override // defpackage.ivw
    public String getName() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "AnalyticsEventOfficial(event=" + this.b + ")";
    }
}
