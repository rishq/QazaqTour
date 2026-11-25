package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class glb extends olb {
    public final flb a;
    public final String b;
    public final cpy c;
    public final boolean d;

    public glb(flb flbVar, String str, cpy cpyVar, boolean z) {
        cpyVar.getClass();
        this.a = flbVar;
        this.b = str;
        this.c = cpyVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof glb)) {
            return false;
        }
        glb glbVar = (glb) obj;
        return this.a == glbVar.a && this.b.equals(glbVar.b) && Intrinsics.f(this.c, glbVar.c) && this.d == glbVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rr4.b(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "LoadingHeader(loadingState=" + this.a + ", loadedText=" + this.b + ", sortLabel=" + this.c + ", isNlsActive=" + this.d + ")";
    }
}
