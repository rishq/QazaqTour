package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rf implements sf {
    public final String a;
    public final String b;

    public rf(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.sf
    public final String a() {
        return this.a;
    }

    @Override // defpackage.sf
    public final boolean b() {
        return false;
    }

    @Override // defpackage.sf
    public final int c() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rf)) {
            return false;
        }
        rf rfVar = (rf) obj;
        return Intrinsics.f(this.a, rfVar.a) && Intrinsics.f(this.b, rfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("StaticMapOnly(staticMapUrl=", this.a, ", cacheKey=", this.b, ")");
    }
}
