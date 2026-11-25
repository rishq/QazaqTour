package com.alltrails.infra.ui.compose.map.layer.menu.component.dialog;

import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuErrorDialog;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/infra/ui/compose/map/layer/menu/component/dialog/LayerMenuErrorDialog;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "infra-ui-compose-map-layer-menu"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LayerMenuErrorDialog extends ComposeHostDialogFragment {
    public String s = "";

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(640815379);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            apy apyVarF = dpy.f(this.s);
            bpy bpyVar = new bpy(R.string.button_ok);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: bth
                    public final /* synthetic */ LayerMenuErrorDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b;
                        LayerMenuErrorDialog layerMenuErrorDialog = this.c;
                        switch (b3) {
                            case 0:
                                layerMenuErrorDialog.U();
                                break;
                            default:
                                layerMenuErrorDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar, (Function0) objO0);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: bth
                    public final /* synthetic */ LayerMenuErrorDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        LayerMenuErrorDialog layerMenuErrorDialog = this.c;
                        switch (b3) {
                            case 0:
                                layerMenuErrorDialog.U();
                                break;
                            default:
                                layerMenuErrorDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            ss4Var.k(apyVarF, tb60Var, null, null, null, (Function0) objO1, null, null, wceVar, 0, 220);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 9);
        }
    }
}
