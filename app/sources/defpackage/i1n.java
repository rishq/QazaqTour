package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i1n extends hsi {
    public final Long b;
    public final String c;
    public final boolean d;

    public i1n(Long l, String str, boolean z) {
        super(new xit(zi3.B(str), Boolean.valueOf(z), l));
        this.b = l;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1n)) {
            return false;
        }
        i1n i1nVar = (i1n) obj;
        return Intrinsics.f(this.b, i1nVar.b) && Intrinsics.f(this.c, i1nVar.c) && this.d == i1nVar.d;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return u.m(")", hza.g("ReviewFlowPhotoAccessCTATapped(trailId=", this.b, ", activityUid=", this.c, ", settingsTapped="), this.d);
    }
}
