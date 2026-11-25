package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o0d implements r0d {
    public final apy a;
    public final String b;
    public final List c;
    public final boolean d;

    public o0d(apy apyVar, String str, List list, boolean z) {
        str.getClass();
        list.getClass();
        this.a = apyVar;
        this.b = str;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0d)) {
            return false;
        }
        o0d o0dVar = (o0d) obj;
        return this.a.equals(o0dVar.a) && Intrinsics.f(this.b, o0dVar.b) && Intrinsics.f(this.c, o0dVar.c) && this.d == o0dVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b(fbu.a(this.a.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "MultiSelect(title=" + this.a + ", uid=" + this.b + ", options=" + this.c + ", isExpanded=" + this.d + ")";
    }
}
