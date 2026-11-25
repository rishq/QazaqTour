package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e5w implements f5w {
    public final l1e a;
    public final nnx b;
    public final bpy c;
    public final tfg d;

    public e5w(l1e l1eVar, nnx nnxVar) {
        nnxVar.getClass();
        this.a = l1eVar;
        this.b = nnxVar;
        this.c = new bpy(R.string.mod_upsell_timeline_title);
        mx8 mx8Var = mx8.a;
        this.d = isg.H(new d5w(fx8.u, l1eVar.a), new d5w(ax8.m, l1eVar.b), new d5w(ex8.F, l1eVar.c));
    }

    @Override // defpackage.f5w
    public final cpy d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5w)) {
            return false;
        }
        e5w e5wVar = (e5w) obj;
        return this.a.equals(e5wVar.a) && Intrinsics.f(this.b, e5wVar.b);
    }

    @Override // defpackage.f5w
    public final tfg g() {
        return this.d;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.f5w
    public final nnx i() {
        return this.b;
    }

    public final String toString() {
        return "Trial(timelineCopy=" + this.a + ", selectedTier=" + this.b + ")";
    }
}
