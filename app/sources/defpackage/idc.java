package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class idc implements qdc {
    public final smx a;
    public final e20 b;
    public final j2t c;
    public final ZonedDateTime d;

    public idc(smx smxVar, e20 e20Var, j2t j2tVar, ZonedDateTime zonedDateTime) {
        smxVar.getClass();
        e20Var.getClass();
        j2tVar.getClass();
        zonedDateTime.getClass();
        this.a = smxVar;
        this.b = e20Var;
        this.c = j2tVar;
        this.d = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idc)) {
            return false;
        }
        idc idcVar = (idc) obj;
        return this.a == idcVar.a && Intrinsics.f(this.b, idcVar.b) && Intrinsics.f(this.c, idcVar.c) && Intrinsics.f(this.d, idcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClaimRetentionDiscountClicked(platform=" + this.a + ", subscriptionDetails=" + this.b + ", renewalOffer=" + this.c + ", renewalDate=" + this.d + ")";
    }
}
