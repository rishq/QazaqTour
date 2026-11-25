package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s4i implements r4i {
    public final i1r a;
    public final cpy b;
    public final cpy c;

    static {
        new s4i(7, null);
    }

    public s4i(int i, i1r i1rVar) {
        if ((i & 1) != 0) {
            ffe ffeVar = ffe.b;
            i1rVar = chj.Z(ffe.c);
        }
        bpy bpyVar = new bpy(R.string.saved_parks_free_null_state_description);
        bpy bpyVar2 = new bpy(R.string.saved_parks_free_null_state_cta);
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    @Override // defpackage.r4i
    public final i1r c() {
        return this.a;
    }

    @Override // defpackage.r4i
    public final cpy d() {
        return this.b;
    }

    @Override // defpackage.r4i
    public final cpy e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4i)) {
            return false;
        }
        s4i s4iVar = (s4i) obj;
        return this.a == s4iVar.a && Intrinsics.f(this.b, s4iVar.b) && Intrinsics.f(this.c, s4iVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SavedParksNullStateUpsell(premiumBadge=" + this.a + ", descriptionText=" + this.b + ", buttonText=" + this.c + ")";
    }
}
