package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class anu implements lmu {
    public final boolean a;
    public final cpy b;
    public final cpy c;
    public final cpy d;
    public final r4i e;

    public anu(boolean z, r4i r4iVar, int i) {
        z = (i & 1) != 0 ? false : z;
        bpy bpyVar = new bpy(R.string.saved_parks_null_state_title);
        bpy bpyVar2 = new bpy(R.string.saved_parks_plus_null_state_description);
        bpy bpyVar3 = new bpy(R.string.saved_parks_plus_null_state_cta);
        r4iVar = (i & 16) != 0 ? new s4i(7, null) : r4iVar;
        r4iVar.getClass();
        this.a = z;
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
        this.e = r4iVar;
    }

    @Override // defpackage.lmu
    public final cpy b() {
        return this.b;
    }

    @Override // defpackage.lmu
    public final cpy c() {
        return this.d;
    }

    @Override // defpackage.lmu
    public final r4i d() {
        return this.e;
    }

    @Override // defpackage.lmu
    public final cpy e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anu)) {
            return false;
        }
        anu anuVar = (anu) obj;
        return this.a == anuVar.a && Intrinsics.f(this.b, anuVar.b) && Intrinsics.f(this.c, anuVar.c) && Intrinsics.f(this.d, anuVar.d) && Intrinsics.f(this.e, anuVar.e);
    }

    @Override // defpackage.lmu
    public final boolean f() {
        return this.a;
    }

    public final int hashCode() {
        return this.e.hashCode() + rr4.b(this.d, rr4.b(this.c, rr4.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedParksUpsellState(hasAccessToFeature=");
        sb.append(this.a);
        sb.append(", titleText=");
        sb.append(this.b);
        sb.append(", nullStateDescriptionText=");
        sh5.w(sb, this.c, ", nullStateButtonText=", this.d, ", embeddedUpsell=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
