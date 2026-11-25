package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nfx {
    public final String a;
    public final String b;

    public nfx(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.a;
        if (Intrinsics.f(str, "alltrails")) {
            return u.k("https://console.mapbox.com/studio/styles/", str, "/", this.b, "/");
        }
        return null;
    }

    public final String b() {
        return d6e.o(this.a, "/", this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nfx)) {
            return false;
        }
        nfx nfxVar = (nfx) obj;
        return Intrinsics.f(this.a, nfxVar.a) && Intrinsics.f(this.b, nfxVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("StyleRef(owner=", this.a, ", styleId=", this.b, ")");
    }
}
