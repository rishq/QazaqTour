package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c7b {
    public static final c7b e = new c7b(y9a.b, "", false, new e1d(iz4.j(new x0d(true), new y0d(true), new v0d(false), new w0d(false), new z0d(false), new c1d(false))));
    public final List a;
    public final String b;
    public final boolean c;
    public final e1d d;

    public c7b(List list, String str, boolean z, e1d e1dVar) {
        list.getClass();
        str.getClass();
        e1dVar.getClass();
        this.a = list;
        this.b = str;
        this.c = z;
        this.d = e1dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7b)) {
            return false;
        }
        c7b c7bVar = (c7b) obj;
        return Intrinsics.f(this.a, c7bVar.a) && Intrinsics.f(this.b, c7bVar.b) && this.c == c7bVar.c && Intrinsics.f(this.d, c7bVar.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "ExperimentsToolboxViewState(experimentsAndFlags=" + this.a + ", searchQuery=" + this.b + ", showFilters=" + this.c + ", filterTags=" + this.d + ")";
    }
}
