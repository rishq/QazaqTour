package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sbv {
    public final rbv a;
    public final String b;

    public sbv(rbv rbvVar, String str) {
        rbvVar.getClass();
        str.getClass();
        this.a = rbvVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sbv)) {
            return false;
        }
        sbv sbvVar = (sbv) obj;
        return this.a == sbvVar.a && Intrinsics.f(this.b, sbvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SegmentAlertDomain(level=" + this.a + ", message=" + this.b + ")";
    }
}
