package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pn10 implements qn10 {
    public static final on10 Companion = new on10();
    public static final xvh[] c;
    public final UpsellTrigger a;
    public final nnx b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new ll10((byte) 4)), myh.a(f2iVar, new ll10((byte) 5))};
    }

    public /* synthetic */ pn10(int i, UpsellTrigger upsellTrigger, nnx nnxVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, nn10.a.getDescriptor());
            throw null;
        }
        this.a = upsellTrigger;
        this.b = nnxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn10)) {
            return false;
        }
        pn10 pn10Var = (pn10) obj;
        return Intrinsics.f(this.a, pn10Var.a) && Intrinsics.f(this.b, pn10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Upgraded(trigger=" + this.a + ", newTier=" + this.b + ")";
    }

    public pn10(UpsellTrigger upsellTrigger, nnx nnxVar) {
        upsellTrigger.getClass();
        nnxVar.getClass();
        this.a = upsellTrigger;
        this.b = nnxVar;
    }
}
