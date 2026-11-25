package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gfc {
    public final bcc a;
    public final bcc b;

    public gfc(bcc bccVar) {
        this.a = bccVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfc)) {
            return false;
        }
        gfc gfcVar = (gfc) obj;
        return Intrinsics.f(this.a, gfcVar.a) && Intrinsics.f(this.b, gfcVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bcc bccVar = this.b;
        return iHashCode + (bccVar == null ? 0 : bccVar.hashCode());
    }

    public final String toString() {
        return "FeatureBenefitsStickyFooter(primaryCta=" + this.a + ", secondaryCta=" + this.b + ")";
    }

    public gfc(bcc bccVar, bcc bccVar2) {
        this.a = bccVar;
        this.b = bccVar2;
    }
}
