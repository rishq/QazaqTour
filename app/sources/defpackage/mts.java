package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mts implements tts {
    public static final lts Companion = new lts();
    public static final xvh[] e;
    public final String a;
    public final rkx b;
    public final wrs c;
    public final wrs d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{null, null, myh.a(f2iVar, new kzr((byte) 17)), myh.a(f2iVar, new kzr((byte) 18))};
    }

    public /* synthetic */ mts(int i, String str, rkx rkxVar, wrs wrsVar, wrs wrsVar2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, kts.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = rkxVar;
        this.c = wrsVar;
        this.d = wrsVar2;
    }

    @Override // defpackage.cus
    public final rkx a() {
        return this.b;
    }

    @Override // defpackage.dus
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mts)) {
            return false;
        }
        mts mtsVar = (mts) obj;
        return Intrinsics.f(this.a, mtsVar.a) && Intrinsics.f(this.b, mtsVar.b) && Intrinsics.f(this.c, mtsVar.c) && Intrinsics.f(this.d, mtsVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        wrs wrsVar = this.d;
        return iHashCode + (wrsVar == null ? 0 : wrsVar.hashCode());
    }

    public final String toString() {
        return "PendingDiscountClaimed(memberId=" + this.a + ", currentSub=" + this.b + ", pendingDiscount=" + this.c + ", upgradeOffer=" + this.d + ")";
    }

    public mts(String str, rkx rkxVar, wrs wrsVar, wrs wrsVar2) {
        str.getClass();
        rkxVar.getClass();
        wrsVar.getClass();
        this.a = str;
        this.b = rkxVar;
        this.c = wrsVar;
        this.d = wrsVar2;
    }
}
