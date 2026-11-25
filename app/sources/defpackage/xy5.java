package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xy5 implements yy5 {
    public final UpsellTrigger a;

    public xy5(UpsellTrigger.Feature.Paywall paywall) {
        paywall.getClass();
        this.a = paywall;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xy5) && Intrinsics.f(this.a, ((xy5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowUpsell(trigger=" + this.a + ")";
    }
}
