package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ti50 extends yi40 {
    public final w050 b;
    public final n450 c;
    public final f150 d;
    public final n150 e;
    public final p150 f;
    public final t250 g;
    public final y150 h;
    public final u450 i;
    public final p250 j;
    public final d150 k;

    public ti50(w050 w050Var, n450 n450Var, f150 f150Var, n150 n150Var, p150 p150Var, t250 t250Var, y150 y150Var, u450 u450Var, p250 p250Var, d150 d150Var) {
        this.b = w050Var;
        this.c = n450Var;
        this.d = f150Var;
        this.e = n150Var;
        this.f = p150Var;
        this.g = t250Var;
        this.h = y150Var;
        this.i = u450Var;
        this.j = p250Var;
        this.k = d150Var;
    }

    @Override // defpackage.zi40
    public final void B() {
        this.f.D0();
    }

    public void D() {
        this.i.R1(new sju((byte) 23));
    }

    @Override // defpackage.zi40
    public final void I1(int i) {
        r1(new zze(i, "", "undefined", null, null));
    }

    public void M() {
        u450 u450Var = this.i;
        synchronized (u450Var) {
            u450Var.R1(new wku((byte) 23));
            u450Var.d = true;
        }
    }

    @Override // defpackage.zi40
    public final void c() {
        this.b.f0();
        this.c.p0();
    }

    @Override // defpackage.zi40
    public final void d() {
        this.h.E1(4);
    }

    @Override // defpackage.zi40
    public final void d0() {
        this.e.n();
    }

    public void e0() {
        this.d.i();
        this.j.R1(new onu((byte) 21));
    }

    @Override // defpackage.zi40
    public final void h3() {
        this.h.i1();
        this.j.R1(new kmu((byte) 21));
    }

    @Override // defpackage.zi40
    public final void r1(zze zzeVar) {
        this.k.s(qq50.d(8, zzeVar));
    }

    @Override // defpackage.zi40
    public final void t3(String str, String str2) {
        this.g.a(str, str2);
    }

    @Override // defpackage.zi40
    public final void x() {
        this.i.R1(new igu((byte) 23));
    }

    @Override // defpackage.zi40
    public final void x0() {
        u450 u450Var = this.i;
        synchronized (u450Var) {
            try {
                byte b = 23;
                if (!u450Var.d) {
                    u450Var.R1(new wku(b));
                    u450Var.d = true;
                }
                u450Var.R1(new kmu(b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zi40
    public final void y0(String str) {
        r1(new zze(0, str, "undefined", null, null));
    }

    public void C() {
    }

    public void X() {
    }

    @Override // defpackage.zi40
    public final void E0(zze zzeVar) {
    }

    public void O0(zzbvb zzbvbVar) {
    }

    public void w2(gn40 gn40Var) {
    }

    @Override // defpackage.zi40
    public final void y(int i) {
    }

    @Override // defpackage.zi40
    public final void B0(int i, String str) {
    }

    @Override // defpackage.zi40
    public final void K3(vd40 vd40Var, String str) {
    }
}
