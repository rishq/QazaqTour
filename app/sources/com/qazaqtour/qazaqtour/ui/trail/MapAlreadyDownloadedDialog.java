package com.qazaqtour.qazaqtour.ui.trail;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.cb60;
import defpackage.dfh;
import defpackage.eej;
import defpackage.f6s;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.roj;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.wce;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/MapAlreadyDownloadedDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "roj", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapAlreadyDownloadedDialog extends ComposeHostDialogFragment {
    public static final roj s = new roj();

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar;
        int i2;
        bpy bpyVar;
        pk5 pk5Var;
        MapAlreadyDownloadedDialog mapAlreadyDownloadedDialog = this;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1503453000);
        int i3 = (wceVar2.h(mapAlreadyDownloadedDialog) ? 4 : 2) | i;
        if (wceVar2.t0(i3 & 1, (i3 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar2 = new bpy(R.string.trail_details_map_downloaded_dialog_title);
            bpy bpyVar3 = new bpy(R.string.trail_details_map_downloaded_dialog_body);
            bpy bpyVar4 = new bpy(R.string.trail_details_map_downloaded_dialog_confirm);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                i2 = i4;
                bpyVar = bpyVar4;
                pk5Var = pk5Var2;
                eej eejVar = new eej(0, mapAlreadyDownloadedDialog, MapAlreadyDownloadedDialog.class, "dismiss", "dismiss()V", 0, (byte) 2);
                wceVar2.R0(eejVar);
                objO0 = eejVar;
            } else {
                i2 = i4;
                bpyVar = bpyVar4;
                pk5Var = pk5Var2;
            }
            tb60 tb60Var = new tb60(bpyVar, (Function0) ((dfh) objO0));
            boolean z2 = i2 == 4;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                mapAlreadyDownloadedDialog = this;
                eej eejVar2 = new eej(0, mapAlreadyDownloadedDialog, MapAlreadyDownloadedDialog.class, "dismiss", "dismiss()V", 0, (byte) 3);
                wceVar2.R0(eejVar2);
                objO1 = eejVar2;
            } else {
                mapAlreadyDownloadedDialog = this;
            }
            wceVar = wceVar2;
            ss4Var.k(bpyVar2, tb60Var, null, bpyVar3, cb60.d, (Function0) ((dfh) objO1), null, null, wceVar, 24576, 196);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(mapAlreadyDownloadedDialog, i, (byte) 23);
        }
    }
}
