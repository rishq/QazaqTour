package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gho implements hho {
    public final UpsellTrigger a;
    public final qlo b;

    public gho(UpsellTrigger upsellTrigger, qlo qloVar) {
        upsellTrigger.getClass();
        qloVar.getClass();
        this.a = upsellTrigger;
        this.b = qloVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gho)) {
            return false;
        }
        gho ghoVar = (gho) obj;
        return Intrinsics.f(this.a, ghoVar.a) && this.b == ghoVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowUpsell(trigger=" + this.a + ", overlay=" + this.b + ")";
    }
}
