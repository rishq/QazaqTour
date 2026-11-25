package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lcy {
    public final boolean a;
    public final vie b;
    public final boolean c;

    public lcy(boolean z, vie vieVar, boolean z2) {
        this.a = z;
        this.b = vieVar;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lcy)) {
            return false;
        }
        lcy lcyVar = (lcy) obj;
        return this.a == lcyVar.a && Intrinsics.f(this.b, lcyVar.b) && this.c == lcyVar.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        vie vieVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (vieVar == null ? 0 : vieVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signals(isOnline=");
        sb.append(this.a);
        sb.append(", userLocation=");
        sb.append(this.b);
        sb.append(", hasTakeMeThereAccess=");
        return u.m(")", sb, this.c);
    }
}
