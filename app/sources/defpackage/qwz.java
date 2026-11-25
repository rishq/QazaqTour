package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qwz implements rwz {
    public final UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta a;
    public final pwz b;

    public qwz(UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta trailPageDownloadCta, pwz pwzVar) {
        pwzVar.getClass();
        this.a = trailPageDownloadCta;
        this.b = pwzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qwz)) {
            return false;
        }
        qwz qwzVar = (qwz) obj;
        return this.a.equals(qwzVar.a) && this.b == qwzVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a.b) * 31);
    }

    public final String toString() {
        return "ShowUpsell(upsellTrigger=" + this.a + ", destination=" + this.b + ")";
    }
}
