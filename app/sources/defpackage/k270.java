package defpackage;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k270 implements n370, v070 {
    public final Object a;
    public m370 b;
    public m330 c;
    public final /* synthetic */ m270 d;

    public k270(m270 m270Var, Object obj) {
        this.d = m270Var;
        this.b = new m370((CopyOnWriteArrayList) m270Var.c.b, null);
        this.c = new m330((CopyOnWriteArrayList) m270Var.d.d, null, false, (byte) 26);
        this.a = obj;
    }

    @Override // defpackage.n370
    public final void a(int i, z270 z270Var, r270 r270Var, w270 w270Var, int i2) {
        if (g(z270Var)) {
            m370 m370Var = this.b;
            m370Var.a(new uc50(m370Var, r270Var, f(w270Var, z270Var), i2));
        }
    }

    @Override // defpackage.n370
    public final void b(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        if (g(z270Var)) {
            m370 m370Var = this.b;
            m370Var.a(new gv50(m370Var, r270Var, f(w270Var, z270Var)));
        }
    }

    @Override // defpackage.n370
    public final void c(int i, z270 z270Var, r270 r270Var, w270 w270Var, IOException iOException, boolean z) {
        if (g(z270Var)) {
            m370 m370Var = this.b;
            m370Var.a(new lp3(m370Var, r270Var, f(w270Var, z270Var), iOException, z));
        }
    }

    @Override // defpackage.n370
    public final void d(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        if (g(z270Var)) {
            m370 m370Var = this.b;
            m370Var.a(new xq50(m370Var, r270Var, f(w270Var, z270Var)));
        }
    }

    @Override // defpackage.n370
    public final void e(int i, z270 z270Var, w270 w270Var) {
        if (g(z270Var)) {
            m370 m370Var = this.b;
            m370Var.a(new dw60(m370Var, f(w270Var, z270Var)));
        }
    }

    public final w270 f(w270 w270Var, z270 z270Var) {
        long j = w270Var.c;
        m270 m270Var = this.d;
        Object obj = this.a;
        m270Var.v(j, obj);
        long j2 = w270Var.d;
        m270Var.v(j2, obj);
        return (j == w270Var.c && j2 == w270Var.d) ? w270Var : new w270(w270Var.a, w270Var.b, j, j2);
    }

    public final boolean g(z270 z270Var) {
        z270 z270VarW;
        Object obj = this.a;
        boolean z = false;
        m270 m270Var = this.d;
        if (z270Var != null) {
            z270VarW = m270Var.w(obj, z270Var);
            if (z270VarW == null) {
                return false;
            }
        } else {
            z270VarW = null;
        }
        m270Var.u(obj);
        z270 z270Var2 = (z270) this.b.a;
        int i = vi50.a;
        if (!Objects.equals(z270Var2, z270VarW)) {
            this.b = new m370((CopyOnWriteArrayList) m270Var.c.b, z270VarW);
        }
        if (Objects.equals((z270) this.c.c, z270VarW)) {
            return true;
        }
        this.c = new m330((CopyOnWriteArrayList) m270Var.d.d, z270VarW, z, (byte) 26);
        return true;
    }
}
