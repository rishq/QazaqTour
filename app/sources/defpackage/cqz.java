package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cqz implements oqz {
    public final UpsellTrigger a;

    public cqz(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        this.a = upsellTrigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cqz) && Intrinsics.f(this.a, ((cqz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PremiumInsightsUnlockClick(trigger=" + this.a + ")";
    }
}
