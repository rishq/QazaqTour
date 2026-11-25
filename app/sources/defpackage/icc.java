package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class icc implements ddc {
    public static final hcc Companion = new hcc();
    public final e20 a;
    public final ZonedDateTime b;

    public /* synthetic */ icc(int i, e20 e20Var, ZonedDateTime zonedDateTime) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, gcc.a.getDescriptor());
            throw null;
        }
        this.a = e20Var;
        this.b = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof icc)) {
            return false;
        }
        icc iccVar = (icc) obj;
        return Intrinsics.f(this.a, iccVar.a) && Intrinsics.f(this.b, iccVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ClaimedExpiringRetentionDiscount(offer=" + this.a + ", renewalDate=" + this.b + ")";
    }

    public icc(e20 e20Var, ZonedDateTime zonedDateTime) {
        e20Var.getClass();
        zonedDateTime.getClass();
        this.a = e20Var;
        this.b = zonedDateTime;
    }
}
