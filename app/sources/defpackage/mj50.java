package defpackage;

import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.internal.ads.zzbud;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mj50 implements dn1, k250, q150, a150, g150, pq30, y050, a250, e150, o450 {
    public final pa50 j;
    public final AtomicReference b = new AtomicReference();
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();
    public final AtomicReference f = new AtomicReference();
    public final AtomicBoolean g = new AtomicBoolean(true);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final ArrayBlockingQueue k = new ArrayBlockingQueue(((Integer) qb40.d.c.a(xa40.z8)).intValue());

    public mj50(pa50 pa50Var) {
        this.j = pa50Var;
    }

    @Override // defpackage.o450
    public final void C() {
        Object obj = this.b.get();
        if (obj == null) {
            return;
        }
        try {
            ((eg40) obj).a();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.q150
    public final synchronized void D0() {
        Object obj;
        Object obj2 = this.b.get();
        if (obj2 == null) {
            obj = this.e.get();
            if (obj != null) {
                try {
                    ((di40) obj).p();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                } catch (NullPointerException e2) {
                    zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
                }
            }
            this.i.set(true);
            s();
        } else {
            try {
                ((eg40) obj2).e();
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
            } catch (NullPointerException e4) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
            }
            obj = this.e.get();
            if (obj != null) {
                ((di40) obj).p();
            }
            this.i.set(true);
            s();
        }
        throw th;
    }

    @Override // defpackage.g150
    public final void L() {
        Object obj = this.b.get();
        if (obj == null) {
            return;
        }
        try {
            ((eg40) obj).f();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        this.g.set(true);
        this.i.set(false);
    }

    public final synchronized eg40 a() {
        return (eg40) this.b.get();
    }

    @Override // defpackage.a250
    public final void b(zzt zztVar) {
        Object obj = this.d.get();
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
        AtomicReference atomicReference = this.b;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((eg40) obj).l(zzeVar);
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((eg40) obj2).v(zzeVar.b);
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
            } catch (NullPointerException e4) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
            }
        }
        Object obj3 = this.e.get();
        if (obj3 != null) {
            try {
                ((di40) obj3).c3(zzeVar);
            } catch (RemoteException e5) {
                zvz.Y("#007 Could not call remote method.", e5);
            } catch (NullPointerException e6) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
        this.g.set(false);
        this.k.clear();
    }

    @Override // defpackage.pq30
    public final void f0() {
        Object obj;
        if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue() || (obj = this.b.get()) == null) {
            return;
        }
        try {
            ((eg40) obj).p();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    public final void g(uw40 uw40Var) {
        this.c.set(uw40Var);
        this.h.set(true);
        s();
    }

    @Override // defpackage.y050
    public final void i() {
        Object obj = this.b.get();
        if (obj != null) {
            try {
                ((eg40) obj).k();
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
            ((zz40) obj2).p();
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    @Override // defpackage.e150
    public final void l(zze zzeVar) {
        Object obj = this.f.get();
        if (obj == null) {
            return;
        }
        try {
            ((zz40) obj).O(zzeVar);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y050
    public final void n() {
        Object obj = this.b.get();
        if (obj == null) {
            return;
        }
        try {
            ((eg40) obj).h();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        } catch (NullPointerException e2) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
        }
    }

    @Override // defpackage.y050
    public final void p() {
        Object obj = this.b.get();
        if (obj != null) {
            try {
                ((eg40) obj).j();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            } catch (NullPointerException e2) {
                zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
            }
        }
        AtomicReference atomicReference = this.f;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((zz40) obj2).d();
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
            ((zz40) obj3).c();
        } catch (RemoteException e5) {
            zvz.Y("#007 Could not call remote method.", e5);
        } catch (NullPointerException e6) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e6);
        }
    }

    @Override // defpackage.o450
    public final void p0() {
        Object obj;
        if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue() && (obj = this.b.get()) != null) {
            try {
                ((eg40) obj).p();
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
            ((zz40) obj2).n();
        } catch (RemoteException e3) {
            zvz.Y("#007 Could not call remote method.", e3);
        } catch (NullPointerException e4) {
            zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e4);
        }
    }

    public final void s() {
        if (this.h.get() && this.i.get()) {
            ArrayBlockingQueue<Pair> arrayBlockingQueue = this.k;
            for (Pair pair : arrayBlockingQueue) {
                Object obj = this.c.get();
                if (obj != null) {
                    try {
                        ((uw40) obj).y3((String) pair.first, (String) pair.second);
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    } catch (NullPointerException e2) {
                        zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
                    }
                }
            }
            arrayBlockingQueue.clear();
            this.g.set(false);
        }
    }

    @Override // defpackage.dn1
    public final synchronized void y(String str, String str2) {
        if (!this.g.get()) {
            Object obj = this.c.get();
            if (obj != null) {
                try {
                    ((uw40) obj).y3(str, str2);
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                } catch (NullPointerException e2) {
                    zvz.X("NullPointerException occurs when invoking a method from a delegating listener.", e2);
                }
            }
            return;
        }
        if (!this.k.offer(new Pair(str, str2))) {
            zvz.R("The queue for app events is full, dropping the new event.");
            pa50 pa50Var = this.j;
            if (pa50Var != null) {
                f000 f000VarA = pa50Var.a();
                f000VarA.B("action", "dae_action");
                f000VarA.B("dae_name", str);
                f000VarA.B("dae_data", str2);
                f000VarA.Q();
            }
        }
    }

    @Override // defpackage.y050
    public final void c() {
    }

    @Override // defpackage.y050
    public final void d() {
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
    }
}
