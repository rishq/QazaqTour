package defpackage;

import androidx.compose.ui.ModifierNodeDetachedCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class n7l implements wt8 {
    public mj6 c;
    public int d;
    public n7l f;
    public n7l g;
    public pzn h;
    public w4n i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ge n;
    public boolean o;
    public n7l b = this;
    public int e = -1;

    public final to6 Q0() {
        mj6 mj6Var = this.c;
        if (mj6Var != null) {
            return mj6Var;
        }
        mj6 mj6VarJ = al6.J(((a41) ln1.z0(this)).getCoroutineContext().plus(new n7h((m7h) ((a41) ln1.z0(this)).getCoroutineContext().get(hct.j))));
        this.c = mj6VarJ;
        return mj6VarJ;
    }

    public boolean R0() {
        return !(this instanceof xq4);
    }

    public void S0() {
        if (this.o) {
            gmg.b("node attached multiple times");
        }
        if (this.i == null) {
            gmg.b("attach invoked on a node without a coordinator");
        }
        this.o = true;
        this.l = true;
    }

    public void T0() {
        if (!this.o) {
            gmg.b("Cannot detach a node that is not attached");
        }
        if (this.l) {
            gmg.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.m) {
            gmg.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.o = false;
        mj6 mj6Var = this.c;
        if (mj6Var != null) {
            al6.Z(mj6Var, new ModifierNodeDetachedCancellationException());
            this.c = null;
        }
    }

    public void X0() {
        if (!this.o) {
            gmg.b("reset() called on an unattached node");
        }
        W0();
    }

    public void Y0() {
        if (!this.o) {
            gmg.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.l) {
            gmg.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.l = false;
        U0();
        this.m = true;
    }

    public void Z0() {
        if (!this.o) {
            gmg.b("node detached multiple times");
        }
        if (this.i == null) {
            gmg.b("detach invoked on a node without a coordinator");
        }
        if (!this.m) {
            gmg.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.m = false;
        ge geVar = this.n;
        if (geVar != null) {
            geVar.invoke();
        }
        V0();
    }

    public void a1(n7l n7lVar) {
        this.b = n7lVar;
    }

    public void b1(w4n w4nVar) {
        this.i = w4nVar;
    }

    public void U0() {
    }

    public void V0() {
    }

    public void W0() {
    }
}
