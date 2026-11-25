package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class unn implements vnn {
    public final long a;
    public final wnn b;
    public final String c;

    public unn(long j, wnn wnnVar, String str) {
        wnnVar.getClass();
        this.a = j;
        this.b = wnnVar;
        this.c = str;
    }

    @Override // defpackage.vnn
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof unn) {
            unn unnVar = (unn) obj;
            if (this.a == unnVar.a && this.b == unnVar.b && Intrinsics.f(this.c, unnVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strA = mon.a(this.a);
        StringBuilder sb = new StringBuilder("Incorrect(observationId=");
        sb.append(strA);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", comment=");
        return u.p(sb, this.c, ")");
    }
}
