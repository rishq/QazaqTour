package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ibc {
    public final Object a;
    public final Object b;
    public final Object c;

    public ibc(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibc)) {
            return false;
        }
        ibc ibcVar = (ibc) obj;
        return Intrinsics.f(this.a, ibcVar.a) && Intrinsics.f(this.b, ibcVar.b) && Intrinsics.f(this.c, ibcVar.c);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FallbackOfferText(standardText=");
        sb.append(this.a);
        sb.append(", trialText=");
        sb.append(this.b);
        sb.append(", discountText=");
        return cy3.n(sb, ")", this.c);
    }
}
