package com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuWifiOnlyDownloadDialog;
import defpackage.alg;
import defpackage.bpy;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/dialog/LayerMenuWifiOnlyDownloadDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "infra-ui-compose-map-layer-menu"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LayerMenuWifiOnlyDownloadDialog extends ComposeHostDialogFragment {
    public Function0 s = new alg((byte) 22);

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1671021295);
        final byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.network_wifi_connection_required_title);
            bpy bpyVar2 = new bpy(R.string.network_wifi_connection_required_message);
            bpy bpyVar3 = new bpy(R.string.button_ok);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: kth
                    public final /* synthetic */ LayerMenuWifiOnlyDownloadDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b2;
                        LayerMenuWifiOnlyDownloadDialog layerMenuWifiOnlyDownloadDialog = this.c;
                        switch (b4) {
                            case 0:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            case 1:
                                layerMenuWifiOnlyDownloadDialog.s.invoke();
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            default:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            bpy bpyVar4 = new bpy(R.string.continue_downloading);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: kth
                    public final /* synthetic */ LayerMenuWifiOnlyDownloadDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        LayerMenuWifiOnlyDownloadDialog layerMenuWifiOnlyDownloadDialog = this.c;
                        switch (b4) {
                            case 0:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            case 1:
                                layerMenuWifiOnlyDownloadDialog.s.invoke();
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            default:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar4, (Function0) objO1);
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new Function0(this) { // from class: kth
                    public final /* synthetic */ LayerMenuWifiOnlyDownloadDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b;
                        LayerMenuWifiOnlyDownloadDialog layerMenuWifiOnlyDownloadDialog = this.c;
                        switch (b4) {
                            case 0:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            case 1:
                                layerMenuWifiOnlyDownloadDialog.s.invoke();
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                            default:
                                layerMenuWifiOnlyDownloadDialog.U();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO2);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, bpyVar2, null, (Function0) objO2, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 11);
        }
    }
}
