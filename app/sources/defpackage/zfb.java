package defpackage;

import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zfb {
    public static final zfb f = new zfb(isg.H(new gf00[0]), isg.H(new gf00[0]), isg.H(new ijp[0]), isg.H(new joq[0]));
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final tfg d;
    public final tfg e;

    public zfb(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, tfg tfgVar4) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = tfgVar4;
        this.e = isg.c0(CollectionsKt.s0(tfgVar, tfgVar2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfb)) {
            return false;
        }
        zfb zfbVar = (zfb) obj;
        return this.a.equals(zfbVar.a) && this.b.equals(zfbVar.b) && this.c.equals(zfbVar.c) && this.d.equals(zfbVar.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b);
    }

    public final String toString() {
        return "Pins(highPriorityTrailPins=" + this.a + ", collapsedTrailPins=" + this.b + ", parkPins=" + this.c + ", poiPins=" + this.d + ")";
    }
}
