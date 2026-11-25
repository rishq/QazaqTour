package defpackage;

import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class rkx {
    public static final bkx Companion = new bkx();
    public static final xvh[] l;
    public final ZonedDateTime a;
    public final nnx b;
    public final qkx c;
    public final hkx d;
    public final String e;
    public final String f;
    public final String g;
    public final smx h;
    public final ZonedDateTime i;
    public final dkx j;
    public final boolean k;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        l = new xvh[]{null, myh.a(f2iVar, new qtw((byte) 25)), myh.a(f2iVar, new qtw((byte) 26)), null, null, null, null, myh.a(f2iVar, new qtw((byte) 27)), null, myh.a(f2iVar, new qtw((byte) 28)), null};
    }

    public rkx(int i, ZonedDateTime zonedDateTime, nnx nnxVar, qkx qkxVar, hkx hkxVar, String str, String str2, String str3, smx smxVar, ZonedDateTime zonedDateTime2, dkx dkxVar, boolean z) {
        if (415 != (i & 415)) {
            waj.j0(i, 415, akx.a.getDescriptor());
            throw null;
        }
        this.a = zonedDateTime;
        this.b = nnxVar;
        this.c = qkxVar;
        this.d = hkxVar;
        this.e = str;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        this.h = smxVar;
        this.i = zonedDateTime2;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = dkxVar;
        }
        if ((i & 1024) == 0) {
            this.k = (hkxVar.f == null && hkxVar.e == null) ? false : true;
        } else {
            this.k = z;
        }
    }

    public static rkx a(rkx rkxVar, kkx kkxVar, String str, int i) {
        ZonedDateTime zonedDateTime = rkxVar.a;
        nnx nnxVar = rkxVar.b;
        qkx qkxVar = kkxVar;
        if ((i & 4) != 0) {
            qkxVar = rkxVar.c;
        }
        qkx qkxVar2 = qkxVar;
        hkx hkxVar = rkxVar.d;
        if ((i & 16) != 0) {
            str = rkxVar.e;
        }
        String str2 = rkxVar.f;
        String str3 = rkxVar.g;
        smx smxVar = rkxVar.h;
        ZonedDateTime zonedDateTime2 = rkxVar.i;
        dkx dkxVar = rkxVar.j;
        rkxVar.getClass();
        zonedDateTime.getClass();
        nnxVar.getClass();
        qkxVar2.getClass();
        hkxVar.getClass();
        smxVar.getClass();
        zonedDateTime2.getClass();
        return new rkx(zonedDateTime, nnxVar, qkxVar2, hkxVar, str, str2, str3, smxVar, zonedDateTime2, dkxVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkx)) {
            return false;
        }
        rkx rkxVar = (rkx) obj;
        return Intrinsics.f(this.a, rkxVar.a) && Intrinsics.f(this.b, rkxVar.b) && Intrinsics.f(this.c, rkxVar.c) && Intrinsics.f(this.d, rkxVar.d) && Intrinsics.f(this.e, rkxVar.e) && Intrinsics.f(this.f, rkxVar.f) && Intrinsics.f(this.g, rkxVar.g) && this.h == rkxVar.h && Intrinsics.f(this.i, rkxVar.i) && this.j == rkxVar.j;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31;
        dkx dkxVar = this.j;
        return iHashCode4 + (dkxVar != null ? dkxVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionInfo(renewalOrEndDate=");
        sb.append(this.a);
        sb.append(", subscriptionTier=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", pricingInfo=");
        sb.append(this.d);
        sb.append(", productId=");
        rr4.B(sb, this.e, ", currentOfferId=", this.f, ", lastAppliedOfferId=");
        sb.append(this.g);
        sb.append(", subscriptionPlatform=");
        sb.append(this.h);
        sb.append(", startDate=");
        sb.append(this.i);
        sb.append(", discountSource=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public rkx(ZonedDateTime zonedDateTime, nnx nnxVar, qkx qkxVar, hkx hkxVar, String str, String str2, String str3, smx smxVar, ZonedDateTime zonedDateTime2, dkx dkxVar) {
        zonedDateTime.getClass();
        nnxVar.getClass();
        qkxVar.getClass();
        smxVar.getClass();
        zonedDateTime2.getClass();
        this.a = zonedDateTime;
        this.b = nnxVar;
        this.c = qkxVar;
        this.d = hkxVar;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = smxVar;
        this.i = zonedDateTime2;
        this.j = dkxVar;
        this.k = (hkxVar.f == null && hkxVar.e == null) ? false : true;
    }

    public /* synthetic */ rkx(ZonedDateTime zonedDateTime, nnx nnxVar, qkx qkxVar, hkx hkxVar, String str, String str2, smx smxVar, ZonedDateTime zonedDateTime2, dkx dkxVar, int i) {
        this(zonedDateTime, nnxVar, qkxVar, hkxVar, str, (i & 32) != 0 ? null : str2, (String) null, smxVar, zonedDateTime2, (i & 512) != 0 ? null : dkxVar);
    }
}
