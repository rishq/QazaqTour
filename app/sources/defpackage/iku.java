package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iku implements lmu {
    public final boolean a;
    public final cpy b;
    public final cpy c;
    public final cpy d;
    public final r4i e;

    public iku() {
        bpy bpyVar = new bpy(R.string.download_area_null_state_title);
        bpy bpyVar2 = new bpy(R.string.download_area_null_state_description);
        bpy bpyVar3 = new bpy(R.string.download_area_null_state_cta);
        nee neeVar = nee.b;
        this(false, bpyVar, bpyVar2, bpyVar3, new p4i(chj.Z(nee.c), new bpy(R.string.download_area_null_state_description), new bpy(R.string.saved_parks_free_null_state_cta)));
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
        if (!(obj instanceof iku)) {
            return false;
        }
        iku ikuVar = (iku) obj;
        return this.a == ikuVar.a && Intrinsics.f(this.b, ikuVar.b) && Intrinsics.f(this.c, ikuVar.c) && Intrinsics.f(this.d, ikuVar.d) && Intrinsics.f(this.e, ikuVar.e);
    }

    @Override // defpackage.lmu
    public final boolean f() {
        return this.a;
    }

    public final int hashCode() {
        return this.e.hashCode() + rr4.b(this.d, rr4.b(this.c, rr4.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedAreasNullState(hasAccessToFeature=");
        sb.append(this.a);
        sb.append(", titleText=");
        sb.append(this.b);
        sb.append(", nullStateDescriptionText=");
        sh5.w(sb, this.c, ", nullStateButtonText=", this.d, ", embeddedUpsell=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }

    public iku(boolean z, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, r4i r4iVar) {
        cpyVar.getClass();
        cpyVar2.getClass();
        cpyVar3.getClass();
        r4iVar.getClass();
        this.a = z;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = cpyVar3;
        this.e = r4iVar;
    }
}
