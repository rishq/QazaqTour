package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a650 extends ye50 {
    public final Object b = new Object();
    public final zf50 c;
    public final ej40 d;

    public a650(zf50 zf50Var, ej40 ej40Var) {
        this.c = zf50Var;
        this.d = ej40Var;
    }

    @Override // defpackage.zf50
    public final void F2(boolean z) throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final void T() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final void Y0(kg50 kg50Var) {
        synchronized (this.b) {
            try {
                zf50 zf50Var = this.c;
                if (zf50Var != null) {
                    zf50Var.Y0(kg50Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zf50
    public final void a() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final float c() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final float d() {
        ej40 ej40Var = this.d;
        if (ej40Var != null) {
            return ej40Var.f();
        }
        return 0.0f;
    }

    @Override // defpackage.zf50
    public final void d0() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final kg50 e() {
        synchronized (this.b) {
            try {
                zf50 zf50Var = this.c;
                if (zf50Var == null) {
                    return null;
                }
                return zf50Var.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zf50
    public final float f() {
        ej40 ej40Var = this.d;
        if (ej40Var != null) {
            return ej40Var.h();
        }
        return 0.0f;
    }

    @Override // defpackage.zf50
    public final int h() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final boolean q() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final boolean s() throws RemoteException {
        throw new RemoteException();
    }

    @Override // defpackage.zf50
    public final boolean u() throws RemoteException {
        throw new RemoteException();
    }
}
