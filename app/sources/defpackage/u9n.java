package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u9n {
    public final String a;
    public final yto b;

    public u9n(String str, yto ytoVar) {
        str.getClass();
        this.a = str;
        this.b = ytoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9n)) {
            return false;
        }
        u9n u9nVar = (u9n) obj;
        return Intrinsics.f(this.a, u9nVar.a) && this.b.equals(u9nVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NotificationPagingKey(cursoredUrl=" + this.a + ", pageIndexCountBoundary=" + this.b + ")";
    }
}
