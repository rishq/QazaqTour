package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class tix {
    public static final six Companion = new six();
    public final qix a;
    public final mrd b;

    public /* synthetic */ tix(int i, qix qixVar, mrd mrdVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = qixVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = mrdVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tix)) {
            return false;
        }
        tix tixVar = (tix) obj;
        return Intrinsics.f(this.a, tixVar.a) && Intrinsics.f(this.b, tixVar.b);
    }

    public final int hashCode() {
        qix qixVar = this.a;
        int iHashCode = (qixVar == null ? 0 : qixVar.hashCode()) * 31;
        mrd mrdVar = this.b;
        return iHashCode + (mrdVar != null ? mrdVar.hashCode() : 0);
    }

    public final String toString() {
        return "SubscriptionBenefitsVariantDto(header=" + this.a + ", footer=" + this.b + ")";
    }
}
