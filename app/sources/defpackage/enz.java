package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class enz {
    public final MapIdentifier a;
    public final pm9 b;
    public final k9p c;
    public final List d;
    public final lxm e;
    public final w7s f;
    public final boolean g;
    public final boolean h;

    public enz(MapIdentifier mapIdentifier, pm9 pm9Var, k9p k9pVar, List list, lxm lxmVar, w7s w7sVar, boolean z, boolean z2) {
        mapIdentifier.getClass();
        pm9Var.getClass();
        k9pVar.getClass();
        list.getClass();
        lxmVar.getClass();
        w7sVar.getClass();
        this.a = mapIdentifier;
        this.b = pm9Var;
        this.c = k9pVar;
        this.d = list;
        this.e = lxmVar;
        this.f = w7sVar;
        this.g = z;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enz)) {
            return false;
        }
        enz enzVar = (enz) obj;
        return Intrinsics.f(this.a, enzVar.a) && Intrinsics.f(this.b, enzVar.b) && Intrinsics.f(this.c, enzVar.c) && Intrinsics.f(this.d, enzVar.d) && Intrinsics.f(this.e, enzVar.e) && Intrinsics.f(this.f, enzVar.f) && this.g == enzVar.g && this.h == enzVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b((this.f.hashCode() + ((this.e.hashCode() + fbu.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d)) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomBarWrapper(mapIdentifier=");
        sb.append(this.a);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.b);
        sb.append(", parkDownload=");
        sb.append(this.c);
        sb.append(", areaDownloads=");
        sb.append(this.d);
        sb.append(", networkConstraintTier=");
        sb.append(this.e);
        sb.append(", recorderSession=");
        sb.append(this.f);
        sb.append(", isConnected=");
        return rr4.m(", hasAccessToFeature=", ")", sb, this.g, this.h);
    }
}
