package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ytm extends ul2 {
    public final UpsellTrigger a;

    public ytm(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        this.a = upsellTrigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ytm) && Intrinsics.f(this.a, ((ytm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowUpsell(trigger=" + this.a + ")";
    }
}
