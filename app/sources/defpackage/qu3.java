package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@nb3(uid = -6343163155698584460L)
@lmv
public final class qu3 {
    public static final pu3 Companion = new pu3();
    public final String a;
    public final String b;
    public final mys c;

    public /* synthetic */ qu3(int i, String str, String str2, mys mysVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ou3.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = mysVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu3)) {
            return false;
        }
        qu3 qu3Var = (qu3) obj;
        return Intrinsics.f(this.a, qu3Var.a) && Intrinsics.f(this.b, qu3Var.b) && Intrinsics.f(this.c, qu3Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CachedConfiguration(deviceId=", this.a, ", etag=", this.b, ", remoteConfig=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }

    public qu3(mys mysVar, String str, String str2) {
        str.getClass();
        mysVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = mysVar;
    }
}
