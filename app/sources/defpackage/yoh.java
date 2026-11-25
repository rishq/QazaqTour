package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yoh {
    public final long a;
    public final String b;
    public final String c;

    public yoh(long j, String str, String str2) {
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yoh)) {
            return false;
        }
        yoh yohVar = (yoh) obj;
        return this.a == yohVar.a && this.b.equals(yohVar.b) && Intrinsics.f(this.c, yohVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31) + 1448620580) * 31);
    }

    public final String toString() {
        return u.q(rr4.s(this.a, "LandmarkLensDownloadAreaCardItem(areaId=", ", areaName=", this.b), ", areaSize=100 MB, areaUrl=", this.c, ")");
    }
}
