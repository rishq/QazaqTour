package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class srl extends oul {
    public static final rrl Companion = new rrl();
    public static final xvh[] f;
    public final v4x b;
    public final ezf c;
    public final vib d;
    public final boolean e;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        f = new xvh[]{myh.a(f2iVar, new guk((byte) 28)), myh.a(f2iVar, new guk((byte) 29)), myh.a(f2iVar, new prl((byte) 0)), null};
    }

    public /* synthetic */ srl(int i, v4x v4xVar, ezf ezfVar, vib vibVar, boolean z) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, qrl.a.getDescriptor());
            throw null;
        }
        this.b = v4xVar;
        this.c = ezfVar;
        this.d = vibVar;
        this.e = z;
    }

    public static srl a(srl srlVar, int i) {
        v4x v4xVar = (i & 1) != 0 ? srlVar.b : null;
        ezf ezfVar = srlVar.c;
        vib vibVar = srlVar.d;
        boolean z = (i & 8) != 0 ? srlVar.e : true;
        ezfVar.getClass();
        vibVar.getClass();
        return new srl(v4xVar, ezfVar, vibVar, z);
    }

    public final vib b() {
        return this.d;
    }

    public final ezf c() {
        return this.c;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof srl)) {
            return false;
        }
        srl srlVar = (srl) obj;
        return this.b == srlVar.b && this.c == srlVar.c && Intrinsics.f(this.d, srlVar.d) && this.e == srlVar.e;
    }

    public final int hashCode() {
        v4x v4xVar = this.b;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((v4xVar == null ? 0 : v4xVar.hashCode()) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Explore(startupDelayedUpsell=" + this.b + ", homepageLauncherOrigin=" + this.c + ", child=" + this.d + ", isForegroundDestination=" + this.e + ")";
    }

    public srl(v4x v4xVar, ezf ezfVar, vib vibVar, boolean z) {
        ezfVar.getClass();
        vibVar.getClass();
        this.b = v4xVar;
        this.c = ezfVar;
        this.d = vibVar;
        this.e = z;
    }
}
