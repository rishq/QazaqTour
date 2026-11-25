package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zoc extends xpc {
    public final long b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public zoc(long j, ArrayList arrayList, long j2, long j3) {
        super(j);
        this.b = j;
        this.c = arrayList;
        this.d = j2;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zoc)) {
            return false;
        }
        zoc zocVar = (zoc) obj;
        return this.b == zocVar.b && this.c.equals(zocVar.c) && l220.b(this.d, zocVar.d) && h0t.a(this.e, zocVar.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u.b(jwo.c(this.c, Long.hashCode(this.b) * 31, 31), 31, this.d);
    }

    public final String toString() {
        String strD = l220.d(this.d);
        String strValueOf = String.valueOf(this.e);
        StringBuilder sb = new StringBuilder("ContentAdditionPhotosModel(id=");
        sb.append(this.b);
        sb.append(", photos=");
        sb.append(this.c);
        rr4.B(sb, ", listRemoteId=", strD, ", userRemoteId=", strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
