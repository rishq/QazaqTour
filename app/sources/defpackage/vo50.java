package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vo50 implements v3o, q150, a150, y050, e150, a250, io50, o450 {
    public final sq50 b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();
    public final AtomicReference f = new AtomicReference();
    public final AtomicReference g = new AtomicReference();
    public final AtomicReference h = new AtomicReference();
    public final AtomicReference i = new AtomicReference();
    public vo50 j = null;

    public vo50(sq50 sq50Var) {
        this.b = sq50Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.D0();
            return;
        }
        Object obj = this.d.get();
        if (obj != null) {
            try {
                ((qn40) obj).f();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = this.f.get();
        if (obj2 == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj2;
            tm40Var.E1(1, tm40Var.l0());
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    @Override // defpackage.io50
    public final void a(io50 io50Var) {
        this.j = (vo50) io50Var;
    }

    @Override // defpackage.a250
    public final void b(zzt zztVar) {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.b(zztVar);
            return;
        }
        Object obj = this.i.get();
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
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.b1(zzeVar);
            return;
        }
        int i = zzeVar.b;
        AtomicReference atomicReference = this.d;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((qn40) obj).l(zzeVar);
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((qn40) obj2).v(i);
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
            } catch (NullPointerException e4) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
            }
        }
        Object obj3 = this.f.get();
        if (obj3 == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj3;
            Parcel parcelL0 = tm40Var.l0();
            parcelL0.writeInt(i);
            tm40Var.E1(7, parcelL0);
        } catch (RemoteException e5) {
            zvz.Y("#007 Could not call remote method.", e5);
        } catch (NullPointerException e6) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
        }
    }

    @Override // defpackage.y050
    public final void c() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.c();
            return;
        }
        Object obj = this.f.get();
        if (obj == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj;
            tm40Var.E1(8, tm40Var.l0());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y050
    public final void d() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.d();
            return;
        }
        Object obj = this.f.get();
        if (obj == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj;
            tm40Var.E1(3, tm40Var.l0());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.v3o
    public final void g() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.g();
            return;
        }
        Object obj = this.c.get();
        if (obj == null) {
            return;
        }
        try {
            ((v3o) obj).g();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y050
    public final void i() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.i();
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
        Object obj = this.e.get();
        if (obj != null) {
            try {
                ((mn40) obj).f();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = this.f.get();
        if (obj2 == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj2;
            tm40Var.E1(4, tm40Var.l0());
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
        int i = qm40Var.c;
        String str3 = qm40Var.b;
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.k(qm40Var, str, str2);
            return;
        }
        Object obj = this.e.get();
        if (obj != null) {
            try {
                ((mn40) obj).J0(new vn40(str3, i));
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = this.g.get();
        if (obj2 != null) {
            try {
                rn40 rn40Var = (rn40) obj2;
                vn40 vn40Var = new vn40(str3, i);
                Parcel parcelL0 = rn40Var.l0();
                m540.e(parcelL0, vn40Var);
                parcelL0.writeString(str);
                parcelL0.writeString(str2);
                rn40Var.E1(2, parcelL0);
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
            } catch (NullPointerException e4) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
            }
        }
        Object obj3 = this.f.get();
        if (obj3 != null) {
            try {
                tm40 tm40Var = (tm40) obj3;
                Parcel parcelL1 = tm40Var.l0();
                m540.e(parcelL1, qm40Var);
                tm40Var.E1(5, parcelL1);
            } catch (RemoteException e5) {
                zvz.Y("#007 Could not call remote method.", e5);
            } catch (NullPointerException e6) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        Object obj4 = this.h.get();
        if (obj4 == null) {
            return;
        }
        try {
            sm40 sm40Var = (sm40) obj4;
            Parcel parcelL2 = sm40Var.l0();
            m540.e(parcelL2, qm40Var);
            parcelL2.writeString(str);
            parcelL2.writeString(str2);
            sm40Var.E1(2, parcelL2);
        } catch (RemoteException e7) {
            zvz.Y("#007 Could not call remote method.", e7);
        } catch (NullPointerException e8) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e8);
        }
    }

    @Override // defpackage.e150
    public final void l(zze zzeVar) {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.l(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.e;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mn40) obj).R1(zzeVar);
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
            ((mn40) obj2).V(zzeVar.b);
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    @Override // defpackage.y050
    public final void n() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.n();
            return;
        }
        Object obj = this.f.get();
        if (obj == null) {
            return;
        }
        try {
            tm40 tm40Var = (tm40) obj;
            tm40Var.E1(6, tm40Var.l0());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y050
    public final void p() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.p();
            return;
        }
        AtomicReference atomicReference = this.e;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mn40) obj).j();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = this.f.get();
        if (obj2 != null) {
            try {
                tm40 tm40Var = (tm40) obj2;
                tm40Var.E1(2, tm40Var.l0());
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
            ((mn40) obj3).d();
        } catch (RemoteException e5) {
            zvz.Y("#007 Could not call remote method.", e5);
        } catch (NullPointerException e6) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
        }
    }

    @Override // defpackage.o450
    public final void p0() {
        vo50 vo50Var = this.j;
        if (vo50Var != null) {
            vo50Var.p0();
            return;
        }
        Object obj = this.e.get();
        if (obj == null) {
            return;
        }
        try {
            ((mn40) obj).c();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.o450
    public final void C() {
    }
}
