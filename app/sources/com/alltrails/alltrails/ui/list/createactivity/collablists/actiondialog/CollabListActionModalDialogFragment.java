package com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog;

import android.os.Bundle;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.ct4;
import defpackage.dt4;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.gt4;
import defpackage.ht4;
import defpackage.hz0;
import defpackage.isg;
import defpackage.k530;
import defpackage.ke0;
import defpackage.me0;
import defpackage.myh;
import defpackage.or;
import defpackage.pk5;
import defpackage.pu4;
import defpackage.qk5;
import defpackage.r0;
import defpackage.rk5;
import defpackage.s9;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.te4;
import defpackage.wce;
import defpackage.ws10;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "dt4", "gt4", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CollabListActionModalDialogFragment extends ComposeHostDialogFragment {
    public static final gt4 w = new gt4();
    public hz0 s;
    public s9 t;
    public Function0 u = new te4((byte) 8);
    public final xvh v = myh.a(f2i.NONE, new ct4(this, 0));

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1987640817);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new or(this, null, (byte) 12);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(g0().getTitle());
            bpy bpyVar2 = new bpy(g0().getDescription());
            bpy bpyVar3 = new bpy(g0().q());
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new ct4(this, b2);
                wceVar.R0(objO1);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO1);
            bpy bpyVar4 = new bpy(R.string.cancel);
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new ct4(this, b);
                wceVar.R0(objO2);
            }
            tb60 tb60Var2 = new tb60(bpyVar4, (Function0) objO2);
            boolean zJ4 = wceVar.j(this);
            Object objO3 = wceVar.o0();
            if (zJ4 || objO3 == pk5Var) {
                objO3 = new ct4(this, (byte) 3);
                wceVar.R0(objO3);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, bpyVar2, null, (Function0) objO3, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 18);
        }
    }

    public final CollabListActionModalDialogConfig g0() {
        return (CollabListActionModalDialogConfig) this.v.getValue();
    }

    public final void h0(dt4 dt4Var) {
        ke0 ke0Var;
        hz0 hz0Var = this.s;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        String strValueOf = String.valueOf(g0().getB());
        int i = ht4.a[dt4Var.ordinal()];
        boolean z = true;
        if (i == 1) {
            CollabListActionModalDialogConfig collabListActionModalDialogConfigG0 = g0();
            collabListActionModalDialogConfigG0.getClass();
            if (collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.Delete) {
                ke0Var = ke0.Delete;
            } else {
                if (!(collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.LeaveAsCollaborator) && !(collabListActionModalDialogConfigG0 instanceof CollabListActionModalDialogConfig.TransferOwnershipInstantly)) {
                    k530.a();
                    return;
                }
                ke0Var = ke0.Leave;
            }
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            ke0Var = ke0.Cancel;
        }
        ke0 ke0Var2 = ke0Var;
        me0 me0VarA = a.a(g0());
        CollabListActionModalDialogConfig collabListActionModalDialogConfigG1 = g0();
        collabListActionModalDialogConfigG1.getClass();
        if (!(collabListActionModalDialogConfigG1 instanceof CollabListActionModalDialogConfig.Delete) && !(collabListActionModalDialogConfigG1 instanceof CollabListActionModalDialogConfig.TransferOwnershipInstantly)) {
            if (!(collabListActionModalDialogConfigG1 instanceof CollabListActionModalDialogConfig.LeaveAsCollaborator)) {
                k530.a();
                return;
            }
            z = false;
        }
        s9 s9Var = this.t;
        if (s9Var == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        hz0Var.b(new pu4(String.valueOf(ws10Var.p()), strValueOf, ke0Var2, me0VarA, Boolean.valueOf(z), 16));
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.u = new te4((byte) 9);
    }
}
