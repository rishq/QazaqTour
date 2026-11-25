package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yo10 implements zo10 {
    public final UpsellTrigger a;

    public yo10(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        this.a = upsellTrigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yo10) && Intrinsics.f(this.a, ((yo10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenUpsell(upsellTrigger=" + this.a + ")";
    }
}
