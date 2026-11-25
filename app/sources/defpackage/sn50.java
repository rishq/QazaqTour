package defpackage;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sn50 implements a150, x150, io50, y070, a250, e150, o450 {
    public final sq50 b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();
    public final AtomicReference f = new AtomicReference();
    public final AtomicReference g = new AtomicReference();
    public final AtomicReference h = new AtomicReference();
    public sn50 i = null;

    public sn50(sq50 sq50Var) {
        this.b = sq50Var;
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.E1(i);
            return;
        }
        Object obj = this.g.get();
        if (obj == null) {
            return;
        }
        try {
            ((y070) obj).E1(i);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.io50
    public final void a(io50 io50Var) {
        this.i = (sn50) io50Var;
    }

    @Override // defpackage.a250
    public final void b(zzt zztVar) {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.b(zztVar);
            return;
        }
        Object obj = this.h.get();
        if (obj == null) {
            return;
        }
        try {
            ((na50) obj).p3(zztVar);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.b1(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.c;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((u640) obj).r3(zzeVar);
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((u640) obj2).w(zzeVar.b);
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    public final void c() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.c();
            return;
        }
        w030 w030Var = this.b.a;
        if (w030Var != null) {
            ir50 ir50Var = (ir50) w030Var.c;
            synchronized (ir50Var) {
                ir50Var.e = (byte) 1;
                ir50Var.a();
            }
        }
        Object obj = this.d.get();
        if (obj != null) {
            try {
                phd.j(obj);
                throw null;
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = this.e.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((w640) obj2).p();
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    @Override // defpackage.x150
    public final void f() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.f();
            return;
        }
        Object obj = this.f.get();
        if (obj == null) {
            return;
        }
        try {
            ((x150) obj).f();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    public final void g(xx40 xx40Var) {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.g(xx40Var);
            return;
        }
        Object obj = this.c.get();
        if (obj == null) {
            return;
        }
        try {
            ((u640) obj).M2(xx40Var);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y070
    public final void g0() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.g0();
            return;
        }
        Object obj = this.g.get();
        if (obj == null) {
            return;
        }
        try {
            ((y070) obj).g0();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y070
    public final void i1() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.i1();
            return;
        }
        Object obj = this.g.get();
        if (obj != null) {
            try {
                ((y070) obj).i1();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        AtomicReference atomicReference = this.e;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((w640) obj2).d();
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
            } catch (NullPointerException e4) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((w640) obj3).c();
        } catch (RemoteException e5) {
            zvz.Y("#007 Could not call remote method.", e5);
        } catch (NullPointerException e6) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
        }
    }

    @Override // defpackage.e150
    public final void l(zze zzeVar) {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.l(zzeVar);
            return;
        }
        Object obj = this.e.get();
        if (obj == null) {
            return;
        }
        try {
            ((w640) obj).O(zzeVar);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y070
    public final void l0() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.l0();
            return;
        }
        Object obj = this.g.get();
        if (obj == null) {
            return;
        }
        try {
            ((y070) obj).l0();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.o450
    public final void p0() {
        sn50 sn50Var = this.i;
        if (sn50Var != null) {
            sn50Var.p0();
            return;
        }
        Object obj = this.e.get();
        if (obj == null) {
            return;
        }
        try {
            ((w640) obj).n();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.o450
    public final void C() {
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }
}
