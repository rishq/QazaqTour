package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uxq implements vxq {
    public final cpy a;
    public final nxq b;
    public final boolean c;
    public final x8g d;
    public final e9g e;

    public uxq() {
        bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_activation_start);
        kxq kxqVar = new kxq(h1m.Start);
        mx8 mx8Var = mx8.a;
        ex8 ex8Var = ex8.k;
        this.a = bpyVar;
        this.b = kxqVar;
        this.c = true;
        this.d = ex8Var;
        this.e = a9g.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uxq)) {
            return false;
        }
        uxq uxqVar = (uxq) obj;
        return Intrinsics.f(this.a, uxqVar.a) && Intrinsics.f(this.b, uxqVar.b) && this.c == uxqVar.c && Intrinsics.f(this.d, uxqVar.d) && Intrinsics.f(this.e, uxqVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        return "Start(text=" + this.a + ", action=" + this.b + ", isPrimary=" + this.c + ", iconSource=" + this.d + ", iconStyle=" + this.e + ")";
    }
}
