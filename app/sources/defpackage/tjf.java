package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tjf {
    public static final qjf d;
    public final cpy a;
    public final cpy b;
    public final qjf c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        d = new qjf(new bpy(R.string.accessibility_navigator_close_button_on_click_label), new bpy(R.string.accessibility_navigator_close_button_content_description));
    }

    public tjf(bpy bpyVar, cpy cpyVar, qjf qjfVar) {
        this.a = bpyVar;
        this.b = cpyVar;
        this.c = qjfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tjf)) {
            return false;
        }
        tjf tjfVar = (tjf) obj;
        return Intrinsics.f(this.a, tjfVar.a) && Intrinsics.f(this.b, tjfVar.b) && Intrinsics.f(this.c, tjfVar.c);
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        int iHashCode = (cpyVar == null ? 0 : cpyVar.hashCode()) * 31;
        cpy cpyVar2 = this.b;
        int iHashCode2 = (iHashCode + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        qjf qjfVar = this.c;
        return (iHashCode2 + (qjfVar != null ? qjfVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "Header(title=" + this.a + ", subtitle=" + this.b + ", startIcon=" + this.c + ", endIcon=null)";
    }
}
