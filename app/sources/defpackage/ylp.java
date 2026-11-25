package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ylp {
    public final jhp a;
    public final qnf b;
    public final u6z c;
    public final k9p d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public ylp(jhp jhpVar, qnf qnfVar, u6z u6zVar, k9p k9pVar, boolean z, boolean z2, boolean z3) {
        this.a = jhpVar;
        this.b = qnfVar;
        this.c = u6zVar;
        this.d = k9pVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ylp)) {
            return false;
        }
        ylp ylpVar = (ylp) obj;
        return this.a.equals(ylpVar.a) && this.b.equals(ylpVar.b) && this.c.equals(ylpVar.c) && this.d.equals(ylpVar.d) && this.e == ylpVar.e && this.f == ylpVar.f && this.g == ylpVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + jg3.b(jg3.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParkDataFlowValues(sectionsResult=");
        sb.append(this.a);
        sb.append(", heroImageUrlsResult=");
        sb.append(this.b);
        sb.append(", topSightPhotosResult=");
        sb.append(this.c);
        sb.append(", parkDownload=");
        sb.append(this.d);
        sb.append(", isConnected=");
        cy3.r(", hasAccessParkDownloads=", ", isTripAssistantAvailable=", sb, this.e, this.f);
        return u.m(")", sb, this.g);
    }
}
