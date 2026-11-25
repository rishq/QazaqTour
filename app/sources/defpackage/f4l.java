package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f4l implements g4l {
    public final boolean a;
    public final pm9 b;

    public f4l(pm9 pm9Var, boolean z) {
        pm9Var.getClass();
        this.a = z;
        this.b = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4l)) {
            return false;
        }
        f4l f4lVar = (f4l) obj;
        return this.a == f4lVar.a && Intrinsics.f(this.b, f4lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SaveAndDownload(isSaved=" + this.a + ", downloadIndicatorViewState=" + this.b + ")";
    }
}
