package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wm9 {
    public static final wm9 h = new wm9(new ffr(new bpy(R.string.trail_details_button_text_download)), new bpy(R.string.trail_details_button_text_download), 0.0f, tn9.a, false, true);
    public final hfr a;
    public final bpy b;
    public final float c;
    public final vn9 d;
    public final boolean e;
    public final boolean f;
    public final pm9 g;

    public wm9(hfr hfrVar, bpy bpyVar, float f, vn9 vn9Var, boolean z, boolean z2, pm9 pm9Var) {
        vn9Var.getClass();
        pm9Var.getClass();
        this.a = hfrVar;
        this.b = bpyVar;
        this.c = f;
        this.d = vn9Var;
        this.e = z;
        this.f = z2;
        this.g = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm9)) {
            return false;
        }
        wm9 wm9Var = (wm9) obj;
        return Intrinsics.f(this.a, wm9Var.a) && Intrinsics.f(this.b, wm9Var.b) && Float.compare(this.c, wm9Var.c) == 0 && Intrinsics.f(this.d, wm9Var.d) && this.e == wm9Var.e && this.f == wm9Var.f && Intrinsics.f(this.g, wm9Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b(jg3.b((this.d.hashCode() + h18.b(d6e.a(this.b.a, this.a.hashCode() * 31, 31), this.c, 31)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadMapButtonViewState(progressButtonViewState=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", downloadProgress=");
        sb.append(this.c);
        sb.append(", downloadState=");
        sb.append(this.d);
        sb.append(", isPrimaryCta=");
        cy3.r(", isDownloadEnabled=", ", downloadIndicatorViewState=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ wm9(hfr hfrVar, bpy bpyVar, float f, vn9 vn9Var, boolean z, boolean z2) {
        this(hfrVar, bpyVar, f, vn9Var, z, z2, new pm9(vn9Var, vn9Var));
    }
}
