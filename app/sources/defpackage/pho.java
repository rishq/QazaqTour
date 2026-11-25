package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pho extends rho {
    public final qlo a;
    public final ArrayList b;
    public final c0f c;
    public final int d;

    public pho(qlo qloVar, ArrayList arrayList, c0f c0fVar, int i) {
        qloVar.getClass();
        this.a = qloVar;
        this.b = arrayList;
        this.c = c0fVar;
        this.d = i;
    }

    @Override // defpackage.rho
    public final qlo a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pho)) {
            return false;
        }
        pho phoVar = (pho) obj;
        return this.a == phoVar.a && Intrinsics.f(this.b, phoVar.b) && Intrinsics.f(this.c, phoVar.c) && this.d == phoVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "OverlayGradientLegendDomainModel(overlayType=" + this.a + ", colorGradientPoints=" + this.b + ", label=" + this.c + ", backgroundBrushColor=" + this.d + ")";
    }
}
