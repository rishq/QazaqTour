package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbm {
    public final nsy a;
    public final pm9 b;
    public final k9p c;
    public final Double d;
    public final boolean e;
    public final boolean f;

    public lbm(nsy nsyVar, pm9 pm9Var, k9p k9pVar, Double d, boolean z, boolean z2) {
        this.a = nsyVar;
        this.b = pm9Var;
        this.c = k9pVar;
        this.d = d;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbm)) {
            return false;
        }
        lbm lbmVar = (lbm) obj;
        return this.a.equals(lbmVar.a) && this.b.equals(lbmVar.b) && this.c.equals(lbmVar.c) && Intrinsics.f(this.d, lbmVar.d) && this.e == lbmVar.e && this.f == lbmVar.f;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Double d = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iHashCode + (d == null ? 0 : d.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadMapFlowValues(tileDownloadResources=");
        sb.append(this.a);
        sb.append(", downloadIndicatorStatus=");
        sb.append(this.b);
        sb.append(", parkDownload=");
        sb.append(this.c);
        sb.append(", distance=");
        sb.append(this.d);
        sb.append(", isConnected=");
        return rr4.m(", hasAccessToFeature=", ")", sb, this.e, this.f);
    }
}
