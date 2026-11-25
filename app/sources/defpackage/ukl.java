package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ukl {
    public final long a;
    public final vie b;
    public final n6p c;
    public final int d;

    public ukl(long j, vie vieVar, n6p n6pVar, int i) {
        this.a = j;
        this.b = vieVar;
        this.c = n6pVar;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ukl)) {
            return false;
        }
        ukl uklVar = (ukl) obj;
        return s30.a(this.a, uklVar.a) && this.b.equals(uklVar.b) && Intrinsics.f(this.c, uklVar.c) && this.d == uklVar.d;
    }

    public final int hashCode() {
        int iA = jwo.a(this.b, Long.hashCode(this.a) * 31, 31);
        n6p n6pVar = this.c;
        return Integer.hashCode(this.d) + ((iA + (n6pVar == null ? 0 : n6pVar.hashCode())) * 31);
    }

    public final String toString() {
        return "NationalParkToolbox(parkId=" + s30.b(this.a) + ", center=" + this.b + ", parkAssetIdentifier=" + this.c + ", views=" + this.d + ")";
    }
}
