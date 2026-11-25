package defpackage;

import com.qazaqtour.qazaqtour.ui.map.MapPageContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p6k implements q6k {
    public final qlo a;
    public final MapPageContext b;
    public final v6k c;

    public p6k(qlo qloVar, MapPageContext mapPageContext, v6k v6kVar) {
        qloVar.getClass();
        mapPageContext.getClass();
        v6kVar.getClass();
        this.a = qloVar;
        this.b = mapPageContext;
        this.c = v6kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6k)) {
            return false;
        }
        p6k p6kVar = (p6k) obj;
        return this.a == p6kVar.a && this.b == p6kVar.b && this.c == p6kVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RequestPremiumOverlay(overlay=" + this.a + ", mapPageContext=" + this.b + ", requestSource=" + this.c + ")";
    }
}
