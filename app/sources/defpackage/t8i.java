package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t8i {
    public final ymg a;
    public final ymg b;
    public boolean c;
    public f74 d;

    public t8i() {
        ymg ymgVar = new ymg((byte) 2);
        this.a = ymgVar;
        this.b = ymgVar;
    }

    public final ymg a() {
        return this.b;
    }

    public final void b() {
        this.c = false;
    }

    public final void c() {
        goj gojVar = (goj) this.a.c;
        if (gojVar.b && !gojVar.d) {
            f74 f74Var = this.d;
            if (f74Var != null) {
                f74Var.cancel();
            }
            this.d = null;
            return;
        }
        if (gojVar.c) {
            return;
        }
        if (!gojVar.d) {
            gyq.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
        }
        if (!gojVar.e.i()) {
            gyq.a("Attempted to start retaining exited values with pending exited values");
        }
        gojVar.d = false;
    }

    public final void d(s8i s8iVar) {
        f74 f74VarV;
        goj gojVar = (goj) this.a.c;
        if (!gojVar.b || gojVar.d) {
            return;
        }
        try {
            f74VarV = ((ta30) s8iVar).b.v(new ca6(this, (byte) 27));
        } catch (CancellationException unused) {
            if (!gojVar.c) {
                if (gojVar.d) {
                    gyq.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                }
                gojVar.a();
                gojVar.d = true;
            }
            f74VarV = null;
        }
        f74 f74Var = this.d;
        if (f74Var != null) {
            f74Var.cancel();
        }
        this.d = f74VarV;
    }
}
