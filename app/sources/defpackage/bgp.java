package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bgp implements cgp {
    public final List a;
    public final qnf b;
    public final u6z c;
    public final k9p d;
    public final g2l e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public bgp(List list, qnf qnfVar, u6z u6zVar, k9p k9pVar, g2l g2lVar, boolean z, boolean z2, boolean z3) {
        this.a = list;
        this.b = qnfVar;
        this.c = u6zVar;
        this.d = k9pVar;
        this.e = g2lVar;
        this.f = z;
        this.g = z2;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgp)) {
            return false;
        }
        bgp bgpVar = (bgp) obj;
        return this.a.equals(bgpVar.a) && this.b.equals(bgpVar.b) && this.c.equals(bgpVar.c) && this.d.equals(bgpVar.d) && this.e.equals(bgpVar.e) && this.f == bgpVar.f && this.g == bgpVar.g && this.h == bgpVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b(jg3.b((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(sections=");
        sb.append(this.a);
        sb.append(", heroCarouselPhotosResult=");
        sb.append(this.b);
        sb.append(", topSightsPhotosResult=");
        sb.append(this.c);
        sb.append(", parkDownload=");
        sb.append(this.d);
        sb.append(", metadata=");
        sb.append(this.e);
        sb.append(", isConnected=");
        sb.append(this.f);
        sb.append(", hasAccessParkDownloads=");
        return rr4.m(", isTripAssistantAvailable=", ")", sb, this.g, this.h);
    }
}
