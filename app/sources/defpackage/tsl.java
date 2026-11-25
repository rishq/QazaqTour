package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class tsl extends oul {
    public static final ssl Companion = new ssl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(9))};
    public final UpsellTrigger b;

    public /* synthetic */ tsl(int i, UpsellTrigger upsellTrigger) {
        if (1 == (i & 1)) {
            this.b = upsellTrigger;
        } else {
            waj.j0(i, 1, rsl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tsl) && Intrinsics.f(this.b, ((tsl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "PremiumUpsell(upsellTrigger=" + this.b + ")";
    }

    public tsl(UpsellTrigger upsellTrigger) {
        this.b = upsellTrigger;
    }
}
