package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yqa {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final Integer f;

    public yqa(long j, long j2, String str, String str2, boolean z, Integer num) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqa)) {
            return false;
        }
        yqa yqaVar = (yqa) obj;
        return this.a == yqaVar.a && this.b == yqaVar.b && Intrinsics.f(this.c, yqaVar.c) && Intrinsics.f(this.d, yqaVar.d) && this.e == yqaVar.e && Intrinsics.f(this.f, yqaVar.f);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.a(fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Integer num = this.f;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityParkStamp(localId=", ", parkCanonicalId=");
        jg3.j(this.b, ", parkName=", this.c, sbP);
        sbP.append(", assetName=");
        sbP.append(this.d);
        sbP.append(", visited=");
        sbP.append(this.e);
        sbP.append(", shareAssetOrder=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
