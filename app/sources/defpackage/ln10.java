package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ln10 implements qn10 {
    public static final kn10 Companion = new kn10();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new ll10(2))};
    public final UpsellTrigger a;

    public /* synthetic */ ln10(int i, UpsellTrigger upsellTrigger) {
        if (1 == (i & 1)) {
            this.a = upsellTrigger;
        } else {
            waj.j0(i, 1, jn10.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ln10) && Intrinsics.f(this.a, ((ln10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Dismissed(trigger=" + this.a + ")";
    }

    public ln10(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        this.a = upsellTrigger;
    }
}
