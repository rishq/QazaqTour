package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kou implements qou {
    public final long a;
    public final String b;

    public kou(long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kou)) {
            return false;
        }
        kou kouVar = (kou) obj;
        return this.a == kouVar.a && Intrinsics.f(this.b, kouVar.b);
    }

    @Override // defpackage.qou
    public final uou getId() {
        return new uou(tou.Area, this.a);
    }

    @Override // defpackage.qou
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Area(canonicalId=", ", name=", this.b);
        sbS.append(")");
        return sbS.toString();
    }
}
