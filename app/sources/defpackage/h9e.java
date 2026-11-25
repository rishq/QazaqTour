package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h9e {
    public final h1p a;
    public final List b;

    public h9e(h1p h1pVar, List list) {
        list.getClass();
        this.a = h1pVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9e)) {
            return false;
        }
        h9e h9eVar = (h9e) obj;
        return this.a.equals(h9eVar.a) && Intrinsics.f(this.b, h9eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GalleryPhotosPage(pagingInfo=" + this.a + ", photos=" + this.b + ")";
    }
}
