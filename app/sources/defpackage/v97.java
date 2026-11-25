package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v97 implements x97 {
    public final UpsellTrigger.Feature a;

    public v97(UpsellTrigger.Feature.Paywall paywall) {
        paywall.getClass();
        this.a = paywall;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v97) && Intrinsics.f(this.a, ((v97) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowDeviceIntegrationUpsell(trigger=" + this.a + ")";
    }
}
