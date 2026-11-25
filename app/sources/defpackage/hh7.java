package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hh7 implements ih7 {
    public final UpsellTrigger.Feature a;

    public hh7(UpsellTrigger.Feature.Paywall paywall) {
        paywall.getClass();
        this.a = paywall;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hh7) && Intrinsics.f(this.a, ((hh7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowUpsell(upsellTrigger=" + this.a + ")";
    }
}
