package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.alltrails.denali.view.DenaliLinkPrimaryMedium;
import com.alltrails.denali.view.DenaliLinkPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyd extends kyd {
    public static final c9j E;
    public static final SparseIntArray F;
    public di3 A;
    public di3 B;
    public di3 C;
    public long D;

    static {
        c9j c9jVar = new c9j(12);
        E = c9jVar;
        c9jVar.w(1, new int[]{5}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.imageHeader, 6);
        sparseIntArray.put(R.id.textTitle, 7);
        sparseIntArray.put(R.id.textSubTitle, 8);
        sparseIntArray.put(R.id.space, 9);
        sparseIntArray.put(R.id.textShareWithFriends, 10);
        sparseIntArray.put(R.id.share_target_buttons_recycler_view, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lyd(View view) {
        Object[] objArrL = ek20.l(view, 12, E, F);
        DenaliLinkPrimarySmall denaliLinkPrimarySmall = (DenaliLinkPrimarySmall) objArrL[4];
        RecyclerView recyclerView = (RecyclerView) objArrL[11];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[2];
        TextView textView = (TextView) objArrL[8];
        super(null, view, denaliLinkPrimarySmall, recyclerView, denaliButtonPrimaryMedium, textView, (DenaliLinkPrimaryMedium) objArrL[3], (a1z) objArrL[5]);
        this.D = -1L;
        this.s.setTag(null);
        ((ScrollView) objArrL[0]).setTag(null);
        ((ConstraintLayout) objArrL[1]).setTag(null);
        this.u.setTag(null);
        this.w.setTag(null);
        a1z a1zVar = this.x;
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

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
        int iQ;
        di3 di3Var;
        di3 di3Var2;
        di3 di3Var3;
        zqi zqiVar;
        zqi zqiVar2;
        zqi zqiVar3;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        zdk zdkVar = this.y;
        long j2 = 14 & j;
        View.OnClickListener onClickListener = null;
        if (j2 != 0) {
            if ((j & 12) != 0) {
                if (zdkVar != null) {
                    zqiVar = (zqi) zdkVar.d;
                    zqiVar2 = (zqi) zdkVar.e;
                    zqiVar3 = (zqi) zdkVar.c;
                } else {
                    zqiVar = null;
                    zqiVar2 = null;
                    zqiVar3 = null;
                }
                if (zqiVar != null) {
                    di3Var2 = this.C;
                    if (di3Var2 == null) {
                        di3Var2 = new di3((byte) 19);
                        this.C = di3Var2;
                    }
                    di3Var2.c = zqiVar;
                } else {
                    di3Var2 = null;
                }
                if (zqiVar2 != null) {
                    di3Var3 = this.A;
                    if (di3Var3 == null) {
                        di3Var3 = new di3((byte) 20);
                        this.A = di3Var3;
                    }
                    di3Var3.c = zqiVar2;
                } else {
                    di3Var3 = null;
                }
                if (zqiVar3 != null) {
                    di3Var = this.B;
                    if (di3Var == null) {
                        di3Var = new di3((byte) 18);
                        this.B = di3Var;
                    }
                    di3Var.c = zqiVar3;
                } else {
                    di3Var = null;
                }
            } else {
                di3Var3 = null;
                di3Var = null;
                di3Var2 = null;
            }
            g1s g1sVar = zdkVar != null ? (g1s) zdkVar.b : null;
            bb20.N0(this, 1, g1sVar);
            iQ = ek20.q(g1sVar != null ? (Integer) g1sVar.b.getValue() : null);
            onClickListener = di3Var3;
        } else {
            iQ = 0;
            di3Var = null;
            di3Var2 = null;
        }
        if ((j & 12) != 0) {
            this.s.setOnClickListener(onClickListener);
            this.u.setOnClickListener(di3Var);
            this.w.setOnClickListener(di3Var2);
        }
        if (j2 != 0) {
            this.u.setText(iQ);
        }
        this.x.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.D = 8L;
        }
        this.x.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 1;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.x.s(l8iVar);
    }
}
