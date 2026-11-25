package defpackage;

import android.os.RemoteException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class io extends ko {
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public final /* synthetic */ Object e;

    public io(ivf ivfVar) {
        this.b = (byte) 1;
        this.e = ivfVar;
        this.c = new Object();
    }

    @Override // defpackage.ko
    public void a() {
        switch (this.b) {
            case 1:
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.ko
    public void b(ryi ryiVar) {
        switch (this.b) {
            case 1:
                ivf ivfVar = (ivf) this.e;
                xg20 xg20Var = (xg20) ivfVar.f;
                mo40 mo40Var = (mo40) ivfVar.l;
                zf50 zf50VarM = null;
                if (mo40Var != null) {
                    try {
                        zf50VarM = mo40Var.m();
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                    break;
                }
                xg20Var.a(zf50VarM);
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.b(ryiVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.ko
    public final void c() {
        switch (this.b) {
            case 0:
                ((Function0) this.c).invoke();
                return;
            default:
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.c();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.ko, defpackage.pq30
    public final void f0() {
        switch (this.b) {
            case 0:
                ((fo) this.e).invoke();
                return;
            default:
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.f0();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.ko
    public final void g() {
        switch (this.b) {
            case 0:
                ((ejz) this.d).b.setVisibility(0);
                return;
            default:
                ivf ivfVar = (ivf) this.e;
                xg20 xg20Var = (xg20) ivfVar.f;
                mo40 mo40Var = (mo40) ivfVar.l;
                zf50 zf50VarM = null;
                if (mo40Var != null) {
                    try {
                        zf50VarM = mo40Var.m();
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                    break;
                }
                xg20Var.a(zf50VarM);
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.g();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.ko
    public void i() {
        switch (this.b) {
            case 1:
                synchronized (this.c) {
                    try {
                        ko koVar = (ko) this.d;
                        if (koVar != null) {
                            koVar.i();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    public io(Function0 function0, ejz ejzVar, fo foVar) {
        this.b = (byte) 0;
        this.c = function0;
        this.d = ejzVar;
        this.e = foVar;
    }
}
