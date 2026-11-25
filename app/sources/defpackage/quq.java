package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class quq {
    public final b1l a;
    public final ymm b;

    static {
        y9a y9aVar = y9a.b;
        new quq(new b1l(y9aVar, a1l.Track), new ymm(y9aVar));
    }

    public quq(b1l b1lVar, ymm ymmVar) {
        b1lVar.getClass();
        this.a = b1lVar;
        this.b = ymmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof quq)) {
            return false;
        }
        quq quqVar = (quq) obj;
        return Intrinsics.f(this.a, quqVar.a) && this.b.equals(quqVar.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PolylineWithSections(mergedPolyline=" + this.a + ", sections=" + this.b + ")";
    }
}
