package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yvd extends xvd implements o4o {
    public static final c9j C;
    public static final SparseIntArray D;
    public final q4o A;
    public long B;

    static {
        c9j c9jVar = new c9j(8);
        C = c9jVar;
        c9jVar.w(1, new int[]{4}, new int[]{R.layout.null_state_centered}, new String[]{"null_state_centered"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.removeSyncedContactsLabel, 5);
        sparseIntArray.put(R.id.removeSyncedContactsIcon, 6);
        sparseIntArray.put(R.id.bottomDivider, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public yvd(View view) {
        Object[] objArrL = ek20.l(view, 8, C, D);
        View view2 = (View) objArrL[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrL[0];
        gen genVar = (gen) objArrL[4];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrL[1];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrL[3];
        super(null, view, view2, constraintLayout, constraintLayout2, genVar, constraintLayout3, constraintLayout4);
        this.B = -1L;
        this.t.setTag(null);
        this.u.setTag(null);
        gen genVar2 = this.v;
        if (genVar2 != null) {
            genVar2.i = this;
        }
        this.w.setTag(null);
        this.x.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.A = new q4o(this, 1, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        xs4 xs4Var = this.y;
        if (xs4Var != null) {
            ea6 ea6Var = (ea6) xs4Var.d;
            ea6Var.getClass();
            d0e d0eVar = ea6Var.c;
            d0eVar.getClass();
            cl20 cl20Var = d0eVar.d;
            ((da6) d0eVar.c).getClass();
            ea6Var.e.getClass();
            cl20Var.b(lw5.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        int i;
        int iQ;
        pen penVar;
        g1s g1sVar;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        xs4 xs4Var = this.y;
        int iQ2 = 0;
        pen penVar2 = null;
        if ((59 & j) != 0) {
            if ((j & 49) != 0) {
                g1s g1sVar2 = xs4Var != null ? (g1s) xs4Var.g : null;
                bb20.N0(this, 0, g1sVar2);
                iQ = ek20.q(g1sVar2 != null ? (Integer) g1sVar2.b.getValue() : null);
            } else {
                iQ = 0;
            }
            if ((j & 50) != 0) {
                g1s g1sVar3 = xs4Var != null ? (g1s) xs4Var.c : null;
                j2 = 0;
                bb20.N0(this, 1, g1sVar3);
                if (g1sVar3 != null) {
                    penVar = (pen) g1sVar3.b.getValue();
                }
                if ((j & 56) != j2) {
                    if (xs4Var != null) {
                        g1sVar = (g1s) xs4Var.f;
                    } else {
                        g1sVar = null;
                    }
                    bb20.N0(this, 3, g1sVar);
                    iQ2 = ek20.q(g1sVar != null ? (Integer) g1sVar.b.getValue() : null);
                }
                penVar2 = penVar;
                i = iQ2;
                iQ2 = iQ;
            } else {
                j2 = 0;
            }
            penVar = null;
            if ((j & 56) != j2) {
                if (xs4Var != null) {
                    g1sVar = (g1s) xs4Var.f;
                } else {
                    g1sVar = null;
                }
                bb20.N0(this, 3, g1sVar);
                iQ2 = ek20.q(g1sVar != null ? (Integer) g1sVar.b.getValue() : null);
            }
            penVar2 = penVar;
            i = iQ2;
            iQ2 = iQ;
        } else {
            j2 = 0;
            i = 0;
        }
        if ((j & 49) != j2) {
            this.t.setVisibility(iQ2);
        }
        if ((j & 50) != j2) {
            this.v.v(penVar2);
        }
        if ((j & 56) != j2) {
            this.w.setVisibility(i);
        }
        if ((j & 32) != j2) {
            this.x.setOnClickListener(this.A);
        }
        this.v.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.v.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.B = 32L;
        }
        this.v.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.v.s(l8iVar);
    }
}
