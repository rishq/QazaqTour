package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cpx {
    public final apy a;
    public final bpy b;
    public final String c;
    public final List d;

    public cpx(apy apyVar, bpy bpyVar, String str, List list) {
        list.getClass();
        this.a = apyVar;
        this.b = bpyVar;
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cpx)) {
            return false;
        }
        cpx cpxVar = (cpx) obj;
        return this.a.equals(cpxVar.a) && this.b.equals(cpxVar.b) && Intrinsics.f(this.c, cpxVar.c) && Intrinsics.f(this.d, cpxVar.d);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b.a, this.a.a.hashCode() * 31, 31);
        String str = this.c;
        return this.d.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "SuggestedTrailPillViewState(title=" + this.a + ", subtitle=" + this.b + ", trailImageUrl=" + this.c + ", trailIds=" + this.d + ")";
    }
}
