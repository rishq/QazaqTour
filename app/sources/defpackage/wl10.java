package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wl10 implements xm10 {
    public final onx a;
    public final tfg b;
    public final List c;

    public wl10(onx onxVar, tfg tfgVar, List list) {
        onxVar.getClass();
        tfgVar.getClass();
        list.getClass();
        this.a = onxVar;
        this.b = tfgVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl10)) {
            return false;
        }
        wl10 wl10Var = (wl10) obj;
        return Intrinsics.f(this.a, wl10Var.a) && Intrinsics.f(this.b, wl10Var.b) && Intrinsics.f(this.c, wl10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureChart(selectedTier=");
        sb.append(this.a);
        sb.append(", featureList=");
        sb.append(this.b);
        sb.append(", availableTiers=");
        return u.l(")", sb, this.c);
    }
}
