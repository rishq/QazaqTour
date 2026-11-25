package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class npa {
    public final bge a;
    public final UpsellTrigger b;

    public npa(bge bgeVar, UpsellTrigger.Feature.Paywall paywall) {
        bgeVar.getClass();
        this.a = bgeVar;
        this.b = paywall;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof npa)) {
            return false;
        }
        npa npaVar = (npa) obj;
        return Intrinsics.f(this.a, npaVar.a) && Intrinsics.f(this.b, npaVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        UpsellTrigger upsellTrigger = this.b;
        return iHashCode + (upsellTrigger == null ? 0 : upsellTrigger.hashCode());
    }

    public final String toString() {
        return "Entitlement(feature=" + this.a + ", selectionUpsell=" + this.b + ")";
    }
}
