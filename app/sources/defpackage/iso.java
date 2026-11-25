package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iso {
    public final UpsellTrigger a;
    public final am0 b;
    public final bpg c;

    public iso(UpsellTrigger.Generic generic, am0 am0Var, bpg bpgVar) {
        am0Var.getClass();
        bpgVar.getClass();
        this.a = generic;
        this.b = am0Var;
        this.c = bpgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iso)) {
            return false;
        }
        iso isoVar = (iso) obj;
        return Intrinsics.f(this.a, isoVar.a) && this.b == isoVar.b && this.c == isoVar.c;
    }

    public final int hashCode() {
        UpsellTrigger upsellTrigger = this.a;
        int iHashCode = upsellTrigger == null ? 0 : upsellTrigger.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "PageConfig(genericUpsellTrigger=" + this.a + ", photoStorySource=" + this.b + ", inspirationalContentLocation=" + this.c + ")";
    }
}
