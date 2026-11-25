package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b200 {
    public static final b200 f;
    public static final b200 g;
    public final cpy a;
    public final x8g b;
    public final e9g c;
    public final boolean d;
    public final float e;

    static {
        bpy bpyVar = new bpy(R.string.trail_details_snackbar_marked_completed);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        f = new b200(bpyVar, true);
        g = new b200(new bpy(R.string.trail_details_snackbar_removed_complete), false);
    }

    public b200(cpy cpyVar, x8g x8gVar, e9g e9gVar, boolean z, float f2) {
        cpyVar.getClass();
        x8gVar.getClass();
        e9gVar.getClass();
        this.a = cpyVar;
        this.b = x8gVar;
        this.c = e9gVar;
        this.d = z;
        this.e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b200)) {
            return false;
        }
        b200 b200Var = (b200) obj;
        return Intrinsics.f(this.a, b200Var.a) && Intrinsics.f(this.b, b200Var.b) && Intrinsics.f(this.c, b200Var.c) && this.d == b200Var.d && fp9.b(this.e, b200Var.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + jg3.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        String strC = fp9.c(this.e);
        StringBuilder sb = new StringBuilder("TrailDetailsSnackbarState(text=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", iconStyle=");
        sb.append(this.c);
        sb.append(", reviewTrailOnClear=");
        sb.append(this.d);
        sb.append(", bottomPadding=");
        return u.p(sb, strC, ")");
    }

    public b200(bpy bpyVar, boolean z) {
        this(bpyVar, bx8.s, a9g.b, z, 0.0f);
    }
}
