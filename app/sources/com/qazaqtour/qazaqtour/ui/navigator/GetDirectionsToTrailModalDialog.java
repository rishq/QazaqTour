package com.qazaqtour.qazaqtour.ui.navigator;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.GetDirectionsToTrailModalDialog;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.bwc;
import defpackage.f6s;
import defpackage.gh5;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.r07;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.v5g;
import defpackage.wce;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/GetDirectionsToTrailModalDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GetDirectionsToTrailModalDialog extends ComposeHostDialogFragment {
    public Function0 s = new bwc((byte) 20);
    public Function0 t = new bwc((byte) 21);
    public Function0 u = new bwc((byte) 22);

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(420791431);
        final byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.navigator_directions_dialog_title);
            bpy bpyVar2 = new bpy(R.string.navigator_directions_dialog_description);
            bpy bpyVar3 = new bpy(R.string.navigator_directions_dialog_positive);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: soe
                    public final /* synthetic */ GetDirectionsToTrailModalDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b2;
                        GetDirectionsToTrailModalDialog getDirectionsToTrailModalDialog = this.c;
                        switch (b4) {
                            case 0:
                                getDirectionsToTrailModalDialog.s.invoke();
                                getDirectionsToTrailModalDialog.U();
                                break;
                            case 1:
                                getDirectionsToTrailModalDialog.t.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                            default:
                                getDirectionsToTrailModalDialog.u.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            bpy bpyVar4 = new bpy(R.string.navigator_directions_dialog_negative);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: soe
                    public final /* synthetic */ GetDirectionsToTrailModalDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        GetDirectionsToTrailModalDialog getDirectionsToTrailModalDialog = this.c;
                        switch (b4) {
                            case 0:
                                getDirectionsToTrailModalDialog.s.invoke();
                                getDirectionsToTrailModalDialog.U();
                                break;
                            case 1:
                                getDirectionsToTrailModalDialog.t.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                            default:
                                getDirectionsToTrailModalDialog.u.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar4, (Function0) objO1);
            gh5 gh5Var = v5g.d;
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new Function0(this) { // from class: soe
                    public final /* synthetic */ GetDirectionsToTrailModalDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b;
                        GetDirectionsToTrailModalDialog getDirectionsToTrailModalDialog = this.c;
                        switch (b4) {
                            case 0:
                                getDirectionsToTrailModalDialog.s.invoke();
                                getDirectionsToTrailModalDialog.U();
                                break;
                            case 1:
                                getDirectionsToTrailModalDialog.t.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                            default:
                                getDirectionsToTrailModalDialog.u.invoke();
                                getDirectionsToTrailModalDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO2);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, bpyVar2, gh5Var, (Function0) objO2, null, null, wceVar, 1572864, 0, 792);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(this, i, (byte) 27);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s = new bwc((byte) 23);
        this.t = new bwc((byte) 24);
    }
}
