package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zjo implements ako {
    public static final zjo g;
    public final mvp a;
    public final rvp b;
    public final tfg c;
    public final int d;
    public final boolean e;
    public final cpy f;

    static {
        mvp mvpVar = new mvp(new apy(""), "");
        rvp rvpVar = rvp.d;
        apy apyVar = new apy("None");
        vu9 vu9Var = wu9.c;
        long jG0 = bb20.G0(0, cv9.SECONDS);
        int i = xty.b;
        g = new zjo(mvpVar, rvpVar, isg.G(new yjo("None", apyVar, jG0)), 0, false, new apy(""));
    }

    public zjo(mvp mvpVar, rvp rvpVar, tfg tfgVar, int i, boolean z, cpy cpyVar) {
        rvpVar.getClass();
        this.a = mvpVar;
        this.b = rvpVar;
        this.c = tfgVar;
        this.d = i;
        this.e = z;
        this.f = cpyVar;
    }

    public static zjo a(zjo zjoVar, mvp mvpVar, rvp rvpVar, tfg tfgVar, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            mvpVar = zjoVar.a;
        }
        mvp mvpVar2 = mvpVar;
        if ((i2 & 2) != 0) {
            rvpVar = zjoVar.b;
        }
        rvp rvpVar2 = rvpVar;
        if ((i2 & 4) != 0) {
            tfgVar = zjoVar.c;
        }
        tfg tfgVar2 = tfgVar;
        if ((i2 & 8) != 0) {
            i = zjoVar.d;
        }
        int i3 = i;
        zjoVar.getClass();
        if ((i2 & 32) != 0) {
            z = zjoVar.e;
        }
        cpy cpyVar = zjoVar.f;
        zjoVar.getClass();
        rvpVar2.getClass();
        return new zjo(mvpVar2, rvpVar2, tfgVar2, i3, z, cpyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zjo)) {
            return false;
        }
        zjo zjoVar = (zjo) obj;
        return this.a.equals(zjoVar.a) && Intrinsics.f(this.b, zjoVar.b) && this.c.equals(zjoVar.c) && this.d == zjoVar.d && this.e == zjoVar.e && this.f.equals(zjoVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b(jg3.b(d6e.a(this.d, fbu.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c.b), 31), 31, false), 31, this.e);
    }

    public final String toString() {
        return "Ready(period=" + this.a + ", periodMenu=" + this.b + ", snapPoints=" + this.c + ", currentPosition=" + this.d + ", showPlaybackControls=false, isPlaying=" + this.e + ", periodClickLabel=" + this.f + ")";
    }
}
