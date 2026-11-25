package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pce {
    public final obe a;
    public final tfg b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final tfg g;
    public final kbe h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    public pce(obe obeVar, tfg tfgVar, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        obeVar.getClass();
        tfgVar.getClass();
        this.a = obeVar;
        this.b = tfgVar;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        Iterator it = tfgVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(new mbv(((kbe) it.next()).a));
        }
        this.g = isg.c0(arrayList);
        kbe kbeVar = (kbe) CollectionsKt.W(this.c, this.b);
        this.h = kbeVar;
        boolean z4 = kbeVar instanceof hbe;
        this.i = z4;
        if ((kbeVar instanceof jbe) || z4) {
            z3 = true;
        } else {
            ibe ibeVar = kbeVar instanceof ibe ? (ibe) kbeVar : null;
            if (ibeVar == null || !ibeVar.e.b) {
                z3 = false;
            } else {
                z3 = true;
            }
        }
        this.j = z3;
        ibe ibeVar2 = kbeVar instanceof ibe ? (ibe) kbeVar : null;
        this.k = ibeVar2 != null && ibeVar2.g;
        this.l = this.b.b.size() > 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pce)) {
            return false;
        }
        pce pceVar = (pce) obj;
        return Intrinsics.f(this.a, pceVar.a) && Intrinsics.f(this.b, pceVar.b) && this.c == pceVar.c && this.d == pceVar.d && this.e == pceVar.e && this.f == pceVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(d6e.a(this.d, d6e.a(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b.b), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryViewState(toolbarViewState=");
        sb.append(this.a);
        sb.append(", sections=");
        sb.append(this.b);
        sb.append(", selectedSectionIndex=");
        h18.o(this.c, this.d, ", initialTabIndex=", ", lockTour=", sb);
        return rr4.m(", shouldShowAddPhotoSuccessToast=", ")", sb, this.e, this.f);
    }

    public /* synthetic */ pce(obe obeVar, tfg tfgVar, int i, int i2, boolean z, int i3) {
        this(obeVar, tfgVar, i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, false);
    }
}
