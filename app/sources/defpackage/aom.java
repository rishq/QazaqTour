package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aom {
    public final okm a;
    public final qnd b;
    public final boolean c;

    public aom(okm okmVar, qnd qndVar, boolean z) {
        this.a = okmVar;
        this.b = qndVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aom)) {
            return false;
        }
        aom aomVar = (aom) obj;
        return Intrinsics.f(this.a, aomVar.a) && Intrinsics.f(this.b, aomVar.b) && this.c == aomVar.c;
    }

    public final int hashCode() {
        okm okmVar = this.a;
        int iHashCode = (okmVar == null ? 0 : okmVar.hashCode()) * 31;
        qnd qndVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (qndVar != null ? qndVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentData(overview=");
        sb.append(this.a);
        sb.append(", segment=");
        sb.append(this.b);
        sb.append(", started=");
        return u.m(")", sb, this.c);
    }
}
