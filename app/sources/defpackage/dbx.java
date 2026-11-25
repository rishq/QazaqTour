package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dbx {
    public final mys a;
    public final String b;
    public final String c;

    public dbx(mys mysVar, String str, String str2) {
        this.a = mysVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbx)) {
            return false;
        }
        dbx dbxVar = (dbx) obj;
        return Intrinsics.f(this.a, dbxVar.a) && Intrinsics.f(this.b, dbxVar.b) && Intrinsics.f(this.c, dbxVar.c);
    }

    public final int hashCode() {
        mys mysVar = this.a;
        int iHashCode = (mysVar == null ? 0 : mysVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredConfigResponse(cfg=");
        sb.append(this.a);
        sb.append(", etag=");
        sb.append(this.b);
        sb.append(", deviceId=");
        return u.p(sb, this.c, ")");
    }
}
