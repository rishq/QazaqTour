package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dgf {
    public final tfg a;
    public final tfg b;
    public final bgf c;
    public final uff d;
    public final tff e;

    public dgf(tfg tfgVar, tfg tfgVar2, bgf bgfVar, uff uffVar, tff tffVar) {
        tffVar.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = bgfVar;
        this.d = uffVar;
        this.e = tffVar;
    }

    public static dgf a(dgf dgfVar, tfg tfgVar, bgf bgfVar, uff uffVar, tff tffVar, int i) {
        tfg tfgVar2 = tfgVar;
        tfg tfgVar3 = dgfVar.a;
        if ((i & 2) != 0) {
            tfgVar2 = dgfVar.b;
        }
        if ((i & 4) != 0) {
            bgfVar = dgfVar.c;
        }
        if ((i & 8) != 0) {
            uffVar = dgfVar.d;
        }
        if ((i & 16) != 0) {
            tffVar = dgfVar.e;
        }
        tff tffVar2 = tffVar;
        dgfVar.getClass();
        tfgVar3.getClass();
        tfgVar2.getClass();
        bgfVar.getClass();
        uffVar.getClass();
        tffVar2.getClass();
        uff uffVar2 = uffVar;
        return new dgf(tfgVar3, tfgVar2, bgfVar, uffVar2, tffVar2);
    }

    public final cgf b() {
        Object next;
        Iterator<E> it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((cgf) next).e) {
                return (cgf) next;
            }
        }
        next = null;
        return (cgf) next;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dgf)) {
            return false;
        }
        dgf dgfVar = (dgf) obj;
        return Intrinsics.f(this.a, dgfVar.a) && Intrinsics.f(this.b, dgfVar.b) && Intrinsics.f(this.c, dgfVar.c) && Intrinsics.f(this.d, dgfVar.d) && this.e == dgfVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fbu.b(this.a.b.hashCode() * 31, 31, this.b.b)) * 31)) * 31);
    }

    public final String toString() {
        return "GuidesLandingViewState(featuredGuides=" + this.a + ", guideLocations=" + this.b + ", parksSection=" + this.c + ", drawerOption=" + this.d + ", sortOption=" + this.e + ")";
    }
}
