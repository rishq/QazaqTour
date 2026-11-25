package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class sts implements tts {
    public static final rts Companion = new rts();
    public static final xvh[] e;
    public final String a;
    public final rkx b;
    public final wrs c;
    public final wrs d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{null, null, myh.a(f2iVar, new kzr((byte) 21)), myh.a(f2iVar, new kzr((byte) 22))};
    }

    public /* synthetic */ sts(int i, String str, rkx rkxVar, wrs wrsVar, wrs wrsVar2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, qts.a.getDescriptor());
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
        if (!(obj instanceof sts)) {
            return false;
        }
        sts stsVar = (sts) obj;
        return Intrinsics.f(this.a, stsVar.a) && Intrinsics.f(this.b, stsVar.b) && Intrinsics.f(this.c, stsVar.c) && Intrinsics.f(this.d, stsVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        wrs wrsVar = this.d;
        return iHashCode + (wrsVar == null ? 0 : wrsVar.hashCode());
    }

    public final String toString() {
        return "ReClaimIneligible(memberId=" + this.a + ", currentSub=" + this.b + ", reClaimOffer=" + this.c + ", upgradeOffer=" + this.d + ")";
    }

    public sts(String str, rkx rkxVar, wrs wrsVar, wrs wrsVar2) {
        str.getClass();
        rkxVar.getClass();
        this.a = str;
        this.b = rkxVar;
        this.c = wrsVar;
        this.d = wrsVar2;
    }
}
