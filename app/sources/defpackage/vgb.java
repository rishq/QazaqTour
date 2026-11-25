package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vgb {
    public final boolean a;
    public final ugb b;

    public vgb(boolean z, ugb ugbVar) {
        ugbVar.getClass();
        this.a = z;
        this.b = ugbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vgb)) {
            return false;
        }
        vgb vgbVar = (vgb) obj;
        return this.a == vgbVar.a && Intrinsics.f(this.b, vgbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Bottom(isRecenterVisible=" + this.a + ", count=" + this.b + ")";
    }
}
