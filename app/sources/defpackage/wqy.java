package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wqy {
    public final long a;
    public final rry b;
    public final Long c;
    public final Integer d;

    public wqy(long j, rry rryVar, Long l, Integer num) {
        this.a = j;
        this.b = rryVar;
        this.c = l;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wqy)) {
            return false;
        }
        wqy wqyVar = (wqy) obj;
        return this.a == wqyVar.a && Intrinsics.f(this.b, wqyVar.b) && this.c.equals(wqyVar.c) && this.d.equals(wqyVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        rry rryVar = this.b;
        return this.d.hashCode() + coi.e(this.c, (iHashCode + (rryVar == null ? 0 : rryVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "ThreadBlockageSample(timestamp=" + this.a + ", threadSample=" + this.b + ", sampleOverheadMs=" + this.c + ", code=" + this.d + ")";
    }
}
