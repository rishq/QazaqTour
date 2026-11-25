package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bjl implements djl {
    public final ajl a;
    public final boolean b;
    public final boolean c;

    public bjl(ajl ajlVar, boolean z, boolean z2) {
        ajlVar.getClass();
        this.a = ajlVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bjl)) {
            return false;
        }
        bjl bjlVar = (bjl) obj;
        return Intrinsics.f(this.a, bjlVar.a) && this.b == bjlVar.b && this.c == bjlVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GrantedPermissions(permission=");
        sb.append(this.a);
        sb.append(", granted=");
        sb.append(this.b);
        sb.append(", shouldShowRationale=");
        return u.m(")", sb, this.c);
    }
}
