package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class znd {
    public static final znd e = new znd(null, null, null, "");
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final String d;

    public znd(Integer num, Integer num2, Integer num3, String str) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof znd)) {
            return false;
        }
        znd zndVar = (znd) obj;
        return Intrinsics.f(this.a, zndVar.a) && Intrinsics.f(this.b, zndVar.b) && Intrinsics.f(this.c, zndVar.c) && this.d.equals(zndVar.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "FollowListViewState(mutualConnectionsCount=" + this.a + ", followersCount=" + this.b + ", followingCount=" + this.c + ", userDisplayName=" + this.d + ")";
    }
}
