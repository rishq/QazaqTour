package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jh50 extends yi40 implements o150 {
    public zi40 b;
    public wgw c;

    @Override // defpackage.zi40
    public final synchronized void B() {
        try {
            zi40 zi40Var = this.b;
            if (zi40Var != null) {
                zi40Var.B();
            }
            wgw wgwVar = this.c;
            if (wgwVar != null) {
                synchronized (wgwVar) {
                    ((sp40) wgwVar.e).a(null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.zi40
    public final synchronized void B0(int i, String str) {
        wgw wgwVar = this.c;
        if (wgwVar != null) {
            synchronized (wgwVar) {
                try {
                    if (!wgwVar.c) {
                        wgwVar.c = true;
                        if (str == null) {
                            str = "Error from: " + ((qg50) wgwVar.d).a + ", code: " + i;
                        }
                        wgwVar.E(new zze(i, str, "undefined", null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.zi40
    public final synchronized void C() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.C();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void D() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.D();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void E0(zze zzeVar) {
        wgw wgwVar = this.c;
        if (wgwVar != null) {
            synchronized (wgwVar) {
                if (!wgwVar.c) {
                    wgwVar.c = true;
                    wgwVar.E(zzeVar);
                }
            }
        }
    }

    @Override // defpackage.zi40
    public final synchronized void I1(int i) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.I1(i);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void K3(vd40 vd40Var, String str) {
    }

    @Override // defpackage.zi40
    public final synchronized void M() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.M();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void O0(zzbvb zzbvbVar) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.O0(zzbvbVar);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void X() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.X();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void c() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.c();
        }
    }

    public final synchronized void c4(ti50 ti50Var) {
        this.b = ti50Var;
    }

    @Override // defpackage.zi40
    public final synchronized void d() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.d();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void d0() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.d0();
        }
    }

    @Override // defpackage.o150
    public final synchronized void d2(wgw wgwVar) {
        this.c = wgwVar;
    }

    @Override // defpackage.zi40
    public final synchronized void e0() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.e0();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void h3() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.h3();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void r1(zze zzeVar) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.r1(zzeVar);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void t3(String str, String str2) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.t3(str, str2);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void w2(gn40 gn40Var) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.w2(gn40Var);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void x() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.x();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void x0() {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.x0();
        }
    }

    @Override // defpackage.zi40
    public final synchronized void y(int i) {
        wgw wgwVar = this.c;
        if (wgwVar != null) {
            wgwVar.x(i);
        }
    }

    @Override // defpackage.zi40
    public final synchronized void y0(String str) {
        zi40 zi40Var = this.b;
        if (zi40Var != null) {
            zi40Var.y0(str);
        }
    }
}
