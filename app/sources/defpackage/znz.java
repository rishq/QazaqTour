package defpackage;

import com.alltrails.model.MapIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class znz {
    public final ynz a;
    public final wnz b;
    public final MapIdentifier c;
    public final lxm d;

    public znz(ynz ynzVar, wnz wnzVar, MapIdentifier mapIdentifier, lxm lxmVar) {
        mapIdentifier.getClass();
        lxmVar.getClass();
        this.a = ynzVar;
        this.b = wnzVar;
        this.c = mapIdentifier;
        this.d = lxmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof znz) {
            znz znzVar = (znz) obj;
            if (this.a.equals(znzVar.a) && this.b == znzVar.b && Intrinsics.f(this.c, znzVar.c) && Intrinsics.f(this.d, znzVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailDetailsBottomCtasViewState(downloadButton=" + this.a + ", navigateButton=" + this.b + ", mapIdentifier=" + this.c + ", networkConstraintTier=" + this.d + ")";
    }
}
