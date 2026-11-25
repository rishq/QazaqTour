package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hdv {
    public final apy a;
    public final apy b;
    public final apy c;
    public final cpy d;

    public hdv(apy apyVar, apy apyVar2, apy apyVar3, apy apyVar4) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = apyVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdv)) {
            return false;
        }
        hdv hdvVar = (hdv) obj;
        return this.a.equals(hdvVar.a) && this.b.equals(hdvVar.b) && this.c.equals(hdvVar.c) && Intrinsics.f(this.d, hdvVar.d);
    }

    public final int hashCode() {
        int iB = cy3.b(cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), 31, this.c.a);
        cpy cpyVar = this.d;
        return iB + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "SegmentStatsViewState(distance=" + this.a + ", elevationGain=" + this.b + ", elevationLoss=" + this.c + ", time=" + this.d + ")";
    }
}
