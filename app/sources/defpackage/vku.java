package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vku implements p73 {
    public final tfg b;
    public final oku c;
    public final iku d;

    public vku(tfg tfgVar, oku okuVar, iku ikuVar) {
        okuVar.getClass();
        this.b = tfgVar;
        this.c = okuVar;
        this.d = ikuVar;
    }

    public static vku c(vku vkuVar, tfg tfgVar, oku okuVar, iku ikuVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = vkuVar.b;
        }
        if ((i & 2) != 0) {
            okuVar = vkuVar.c;
        }
        if ((i & 4) != 0) {
            ikuVar = vkuVar.d;
        }
        vkuVar.getClass();
        okuVar.getClass();
        return new vku(tfgVar, okuVar, ikuVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vku)) {
            return false;
        }
        vku vkuVar = (vku) obj;
        return this.b.equals(vkuVar.b) && Intrinsics.f(this.c, vkuVar.c) && this.d.equals(vkuVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SavedAreasViewState(areas=" + this.b + ", stateOfAreaDownloadDialog=" + this.c + ", nullState=" + this.d + ")";
    }
}
