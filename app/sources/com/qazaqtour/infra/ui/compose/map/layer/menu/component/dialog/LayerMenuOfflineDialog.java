package com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuOfflineDialog;
import defpackage.apy;
import defpackage.bpy;
import defpackage.dpy;
import defpackage.f6s;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.wce;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/dialog/LayerMenuOfflineDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "infra-ui-compose-map-layer-menu"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LayerMenuOfflineDialog extends ComposeHostDialogFragment {
    public final String s;
    public final String t;

    public LayerMenuOfflineDialog(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.s = str;
        this.t = str2;
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1073568371);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            apy apyVarF = dpy.f(this.s);
            apy apyVarF2 = dpy.f(this.t);
            bpy bpyVar = new bpy(R.string.button_ok);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: jth
                    public final /* synthetic */ LayerMenuOfflineDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b;
                        LayerMenuOfflineDialog layerMenuOfflineDialog = this.c;
                        switch (b3) {
                            case 0:
                                layerMenuOfflineDialog.U();
                                break;
                            default:
                                layerMenuOfflineDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar, (Function0) objO0);
            b = i3 == 4 ? (byte) 1 : (byte) 0;
            Object objO1 = wceVar.o0();
            if (b != 0 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: jth
                    public final /* synthetic */ LayerMenuOfflineDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        LayerMenuOfflineDialog layerMenuOfflineDialog = this.c;
                        switch (b3) {
                            case 0:
                                layerMenuOfflineDialog.U();
                                break;
                            default:
                                layerMenuOfflineDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            ss4Var.k(apyVarF, tb60Var, null, apyVarF2, null, (Function0) objO1, null, null, wceVar, 0, 212);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 10);
        }
    }
}
