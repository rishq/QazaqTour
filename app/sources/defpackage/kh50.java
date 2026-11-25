package defpackage;

import com.google.android.gms.internal.ads.zzbvb;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kh50 extends wm40 implements o150 {
    public oi50 b;
    public wgw c;
    public gi40 d;

    @Override // defpackage.dn40
    public final synchronized void B3(h7g h7gVar, zzbvb zzbvbVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.e.T(zzbvbVar);
        }
    }

    @Override // defpackage.dn40
    public final synchronized void L3(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.L3(h7gVar);
        }
    }

    @Override // defpackage.dn40
    public final synchronized void N(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.e.T(null);
        }
    }

    @Override // defpackage.dn40
    public final synchronized void S1(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.d.R1(new sju((byte) 20));
        }
    }

    @Override // defpackage.dn40
    public final synchronized void Y2(h7g h7gVar) {
        wgw wgwVar = this.c;
        if (wgwVar != null) {
            synchronized (wgwVar) {
                ((sp40) wgwVar.e).a(null);
            }
        }
    }

    @Override // defpackage.dn40
    public final synchronized void b2(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.e.p();
        }
    }

    @Override // defpackage.o150
    public final synchronized void d2(wgw wgwVar) {
        this.c = wgwVar;
    }

    @Override // defpackage.dn40
    public final synchronized void g1(h7g h7gVar) {
        gi40 gi40Var = this.d;
        if (gi40Var != null) {
            Executor executor = ((gi50) gi40Var.f).c;
            qg50 qg50Var = (qg50) gi40Var.e;
            executor.execute(new hb4(gi40Var, (zp50) gi40Var.c, (fp50) gi40Var.d, false, qg50Var, (byte) 10));
        }
    }

    @Override // defpackage.dn40
    public final synchronized void l3(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.b.i1();
        }
    }

    @Override // defpackage.dn40
    public final synchronized void m3(h7g h7gVar, int i) {
        wgw wgwVar = this.c;
        if (wgwVar != null) {
            wgwVar.x(i);
        }
    }

    @Override // defpackage.dn40
    public final synchronized void s1() {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.d.n();
        }
    }

    @Override // defpackage.dn40
    public final synchronized void z2() {
        gi40 gi40Var = this.d;
        if (gi40Var != null) {
            zvz.W("Fail to initialize adapter ".concat(String.valueOf(((qg50) gi40Var.e).a)));
        }
    }

    @Override // defpackage.dn40
    public final synchronized void zze(h7g h7gVar) {
        oi50 oi50Var = this.b;
        if (oi50Var != null) {
            oi50Var.c.f0();
        }
    }
}
