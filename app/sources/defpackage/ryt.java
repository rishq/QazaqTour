package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ryt implements syt {
    public final vn9 a;
    public final boolean b;

    public ryt(vn9 vn9Var, boolean z) {
        vn9Var.getClass();
        this.a = vn9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ryt)) {
            return false;
        }
        ryt rytVar = (ryt) obj;
        return Intrinsics.f(this.a, rytVar.a) && this.b == rytVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Download(downloadState=" + this.a + ", isDownloadEnabled=" + this.b + ")";
    }
}
