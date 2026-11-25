package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class riz {
    public final long a;
    public final liz b;
    public final niz c;
    public final miz d;
    public final kiz e;
    public final oiz f;
    public final i9p g;
    public final lxm h;
    public final List i;

    public riz(long j, liz lizVar, niz nizVar, miz mizVar, kiz kizVar, oiz oizVar, i9p i9pVar, lxm lxmVar) {
        lxmVar.getClass();
        this.a = j;
        this.b = lizVar;
        this.c = nizVar;
        this.d = mizVar;
        this.e = kizVar;
        this.f = oizVar;
        this.g = i9pVar;
        this.h = lxmVar;
        this.i = iz4.j(lizVar, nizVar, mizVar, kizVar, oizVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof riz)) {
            return false;
        }
        riz rizVar = (riz) obj;
        return this.a == rizVar.a && this.b.equals(rizVar.b) && this.c.equals(rizVar.c) && this.d.equals(rizVar.d) && this.e.equals(rizVar.e) && this.f.equals(rizVar.f) && Intrinsics.f(this.g, rizVar.g) && Intrinsics.f(this.h, rizVar.h);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.a.hashCode() + jg3.b((this.c.a.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d.a)) * 31)) * 31;
        i9p i9pVar = this.g;
        return this.h.hashCode() + ((iHashCode + (i9pVar == null ? 0 : i9pVar.hashCode())) * 31);
    }

    public final String toString() {
        return "TrailCardV2UiModel(id=" + this.a + ", coreUiModel=" + this.b + ", listCountUiModel=" + this.c + ", editModeUiModel=" + this.d + ", completedStatusModel=" + this.e + ", trailDownloadUiModel=" + this.f + ", mapAssociatedParkDownload=" + this.g + ", networkConstraintTier=" + this.h + ")";
    }
}
