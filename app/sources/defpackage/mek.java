package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mek {
    public final irj a;
    public final guj b;
    public final qck c;
    public final gtj d;
    public final p7k e;
    public final l4k f;
    public final akw g;

    public /* synthetic */ mek(irj irjVar, gtj gtjVar, int i) {
        this((i & 1) != 0 ? new irj((vie) null, (gf30) null, (qt8) null, (qt8) null, (e9d) null, (rie) null, ModuleDescriptor.MODULE_VERSION) : irjVar, new guj(15), qck.TwoD, (i & 8) != 0 ? new gtj(false, false, 511, false) : gtjVar, new p7k(), new l4k((i43) null, 3), new akw());
    }

    public static mek a(mek mekVar, irj irjVar, guj gujVar, qck qckVar, gtj gtjVar, p7k p7kVar, l4k l4kVar, akw akwVar, int i) {
        if ((i & 1) != 0) {
            irjVar = mekVar.a;
        }
        irj irjVar2 = irjVar;
        if ((i & 2) != 0) {
            gujVar = mekVar.b;
        }
        guj gujVar2 = gujVar;
        if ((i & 4) != 0) {
            qckVar = mekVar.c;
        }
        qck qckVar2 = qckVar;
        if ((i & 8) != 0) {
            gtjVar = mekVar.d;
        }
        gtj gtjVar2 = gtjVar;
        if ((i & 16) != 0) {
            p7kVar = mekVar.e;
        }
        p7k p7kVar2 = p7kVar;
        if ((i & 32) != 0) {
            l4kVar = mekVar.f;
        }
        l4k l4kVar2 = l4kVar;
        if ((i & 64) != 0) {
            akwVar = mekVar.g;
        }
        akw akwVar2 = akwVar;
        mekVar.getClass();
        irjVar2.getClass();
        gujVar2.getClass();
        qckVar2.getClass();
        gtjVar2.getClass();
        p7kVar2.getClass();
        l4kVar2.getClass();
        akwVar2.getClass();
        return new mek(irjVar2, gujVar2, qckVar2, gtjVar2, p7kVar2, l4kVar2, akwVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mek)) {
            return false;
        }
        mek mekVar = (mek) obj;
        return Intrinsics.f(this.a, mekVar.a) && Intrinsics.f(this.b, mekVar.b) && this.c == mekVar.c && Intrinsics.f(this.d, mekVar.d) && Intrinsics.f(this.e, mekVar.e) && Intrinsics.f(this.f, mekVar.f) && Intrinsics.f(this.g, mekVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MapViewState(stateCamera=" + this.a + ", stateControls=" + this.b + ", stateTerrain=" + this.c + ", stateConfiguration=" + this.d + ", stateOverlays=" + this.e + ", stateLayer=" + this.f + ", stateSlots=" + this.g + ")";
    }

    public mek(irj irjVar, guj gujVar, qck qckVar, gtj gtjVar, p7k p7kVar, l4k l4kVar, akw akwVar) {
        irjVar.getClass();
        qckVar.getClass();
        gtjVar.getClass();
        this.a = irjVar;
        this.b = gujVar;
        this.c = qckVar;
        this.d = gtjVar;
        this.e = p7kVar;
        this.f = l4kVar;
        this.g = akwVar;
    }
}
