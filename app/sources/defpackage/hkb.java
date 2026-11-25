package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hkb implements ikb {
    public final List b;
    public final ArrayList c;
    public final i1r d;

    public hkb(ArrayList arrayList, ArrayList arrayList2, i1r i1rVar) {
        this.b = arrayList;
        this.c = arrayList2;
        this.d = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hkb)) {
            return false;
        }
        hkb hkbVar = (hkb) obj;
        return Intrinsics.f(this.b, hkbVar.b) && this.c.equals(hkbVar.c) && this.d == hkbVar.d;
    }

    public final int hashCode() {
        List list = this.b;
        int iC = jwo.c(this.c, (list == null ? 0 : list.hashCode()) * 31, 31);
        i1r i1rVar = this.d;
        return iC + (i1rVar != null ? i1rVar.hashCode() : 0);
    }

    public final String toString() {
        return "Ready(smartDownloadItemViewStates=" + this.b + ", offlineItemStates=" + this.c + ", userTierBadge=" + this.d + ")";
    }
}
