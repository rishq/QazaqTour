package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class du8 extends n7l {
    public final int p = y4n.e(this);
    public n7l q;

    @Override // defpackage.n7l
    public final void S0() {
        super.S0();
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.b1(this.i);
            if (!n7lVar.o) {
                n7lVar.S0();
            }
        }
    }

    @Override // defpackage.n7l
    public final void T0() {
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.T0();
        }
        super.T0();
    }

    @Override // defpackage.n7l
    public final void X0() {
        super.X0();
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.X0();
        }
    }

    @Override // defpackage.n7l
    public final void Y0() {
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.Y0();
        }
        super.Y0();
    }

    @Override // defpackage.n7l
    public final void Z0() {
        super.Z0();
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.Z0();
        }
    }

    @Override // defpackage.n7l
    public final void a1(n7l n7lVar) {
        this.b = n7lVar;
        for (n7l n7lVar2 = this.q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
            n7lVar2.a1(n7lVar);
        }
    }

    @Override // defpackage.n7l
    public final void b1(w4n w4nVar) {
        this.i = w4nVar;
        for (n7l n7lVar = this.q; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.b1(w4nVar);
        }
    }

    public final wt8 c1(wt8 wt8Var) {
        n7l n7lVar = ((n7l) wt8Var).b;
        if (n7lVar != wt8Var) {
            n7l n7lVar2 = wt8Var instanceof n7l ? (n7l) wt8Var : null;
            n7l n7lVar3 = n7lVar2 != null ? n7lVar2.f : null;
            if (n7lVar != this.b || !Intrinsics.f(n7lVar3, this)) {
                k530.f("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (n7lVar.o) {
                gmg.b("Cannot delegate to an already attached node");
            }
            n7lVar.a1(this.b);
            int i = this.d;
            int iF = y4n.f(n7lVar);
            n7lVar.d = iF;
            int i2 = this.d;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof suh)) {
                gmg.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + n7lVar);
            }
            n7lVar.g = this.q;
            this.q = n7lVar;
            n7lVar.f = this;
            e1(iF | this.d, false);
            if (this.o) {
                if (i3 == 0 || (i & 2) != 0) {
                    b1(this.i);
                } else {
                    xs2 xs2Var = ln1.y0(this).G;
                    this.b.b1(null);
                    xs2Var.i();
                }
                n7lVar.S0();
                n7lVar.Y0();
                if (!n7lVar.o) {
                    gmg.b("autoInvalidateInsertedNode called on unattached node");
                }
                y4n.a(n7lVar, -1, 1);
            }
        }
        return wt8Var;
    }

    public final void d1(wt8 wt8Var) {
        n7l n7lVar = null;
        for (n7l n7lVar2 = this.q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
            if (n7lVar2 == wt8Var) {
                boolean z = n7lVar2.o;
                if (z) {
                    ugl uglVar = y4n.a;
                    if (!z) {
                        gmg.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    y4n.a(n7lVar2, -1, 2);
                    n7lVar2.Z0();
                    n7lVar2.T0();
                }
                n7lVar2.a1(n7lVar2);
                n7lVar2.e = 0;
                n7l n7lVar3 = n7lVar2.g;
                if (n7lVar == null) {
                    this.q = n7lVar3;
                } else {
                    n7lVar.g = n7lVar3;
                }
                n7lVar2.g = null;
                n7lVar2.f = null;
                int i = this.d;
                int iF = y4n.f(this);
                e1(iF, true);
                if (this.o && (i & 2) != 0 && (iF & 2) == 0) {
                    xs2 xs2Var = ln1.y0(this).G;
                    this.b.b1(null);
                    xs2Var.i();
                    return;
                }
                return;
            }
            n7lVar = n7lVar2;
        }
        lr6.i(wt8Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v2, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void e1(int i, boolean z) {
        n7l n7lVar;
        int i2 = this.d;
        this.d = i;
        if (i2 != i) {
            n7l n7lVar2 = this.b;
            if (n7lVar2 == this) {
                this.e = i;
            }
            boolean z2 = this.o;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.d;
                    r2.d = i;
                    if (r2 == n7lVar2) {
                        break;
                    } else {
                        r2 = r2.f;
                    }
                }
                if (z && r2 == n7lVar2) {
                    i = y4n.f(n7lVar2);
                    n7lVar2.d = i;
                }
                int i3 = i | ((r2 == 0 || (n7lVar = r2.g) == null) ? 0 : n7lVar.e);
                for (?? r3 = r2; r3 != 0; r3 = r3.f) {
                    i3 |= r3.d;
                    r3.e = i3;
                }
            }
        }
    }
}
