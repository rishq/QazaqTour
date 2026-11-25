package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ihy implements jhy {
    public final pgy a;
    public final n6f b;
    public final rux c;
    public final tfg d;
    public final vws e;
    public final uws f;

    public ihy(pgy pgyVar, n6f n6fVar, rux ruxVar, tfg tfgVar, vws vwsVar, uws uwsVar) {
        this.a = pgyVar;
        this.b = n6fVar;
        this.c = ruxVar;
        this.d = tfgVar;
        this.e = vwsVar;
        this.f = uwsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ihy)) {
            return false;
        }
        ihy ihyVar = (ihy) obj;
        return this.a.equals(ihyVar.a) && this.b.equals(ihyVar.b) && this.c.equals(ihyVar.c) && this.d.equals(ihyVar.d) && Intrinsics.f(this.e, ihyVar.e) && Intrinsics.f(this.f, ihyVar.f);
    }

    public final int hashCode() {
        int iB = fbu.b((this.c.hashCode() + ((this.b.a.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d.b);
        vws vwsVar = this.e;
        int iHashCode = (iB + (vwsVar == null ? 0 : vwsVar.hashCode())) * 31;
        uws uwsVar = this.f;
        return iHashCode + (uwsVar != null ? uwsVar.hashCode() : 0);
    }

    public final String toString() {
        return "Show(terrainHeaderViewState=" + this.a + ", groundConditionsGraphViewState=" + this.b + ", surfaceTypeViewState=" + this.c + ", dailyOverlayDetailsCardViewStateList=" + this.d + ", relatedReviewsViewState=" + this.e + ", relatedReview=" + this.f + ")";
    }
}
