package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zrj {
    public final long a;
    public final int b;
    public final String c;

    public zrj(int i, long j, String str) {
        this.a = j;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zrj)) {
            return false;
        }
        zrj zrjVar = (zrj) obj;
        return r30.b(this.a, zrjVar.a) && this.b == zrjVar.b && Intrinsics.f(this.c, zrjVar.c);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, Long.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(u.s(this.b, "MapCardImageViewState(mapRemoteId=", r30.c(this.a), ", photoCount=", ", localPhotoPath="), this.c, ")");
    }
}
