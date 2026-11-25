package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z5k implements d6k {
    public final ntk a;
    public final long b;
    public final String c;

    public z5k(ntk ntkVar, long j, String str) {
        str.getClass();
        this.a = ntkVar;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5k)) {
            return false;
        }
        z5k z5kVar = (z5k) obj;
        return this.a.equals(z5kVar.a) && this.b == z5kVar.b && Intrinsics.f(this.c, z5kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Double.hashCode(this.a.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowMapDeleteDialog(downloadSizeMb=");
        sb.append(this.a);
        sb.append(", mapLocalId=");
        sb.append(this.b);
        return u.q(sb, ", layerUid=", this.c, ")");
    }
}
