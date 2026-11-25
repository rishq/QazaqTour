package com.alltrails.alltrails.ui.homepage.hybrid;

import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.dfh;
import defpackage.f6s;
import defpackage.hjb;
import defpackage.ijb;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.r07;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.wce;
import defpackage.z7b;
import defpackage.zi3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/homepage/hybrid/ExploreOfflineDialog;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "hjb", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExploreOfflineDialog extends ComposeHostDialogFragment {
    public static final hjb s = new hjb();

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar;
        int i2;
        bpy bpyVar;
        pk5 pk5Var;
        ExploreOfflineDialog exploreOfflineDialog = this;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-901743758);
        int i3 = (wceVar2.h(exploreOfflineDialog) ? 4 : 2) | i;
        if (wceVar2.t0(i3 & 1, (i3 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar2 = new bpy(R.string.explore_offline_dialog_title);
            bpy bpyVar3 = new bpy(R.string.explore_offline_dialog_message);
            bpy bpyVar4 = new bpy(R.string.explore_offline_dialog_cta);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                i2 = i4;
                bpyVar = bpyVar4;
                pk5Var = pk5Var2;
                z7b z7bVar = new z7b(0, exploreOfflineDialog, ExploreOfflineDialog.class, "dismiss", "dismiss()V", 0, (byte) 29);
                wceVar2.R0(z7bVar);
                objO0 = z7bVar;
            } else {
                i2 = i4;
                bpyVar = bpyVar4;
                pk5Var = pk5Var2;
            }
            tb60 tb60Var = new tb60(bpyVar, (Function0) ((dfh) objO0));
            boolean z2 = i2 == 4;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                exploreOfflineDialog = this;
                ijb ijbVar = new ijb(0, exploreOfflineDialog, ExploreOfflineDialog.class, "dismiss", "dismiss()V", 0, (byte) 0);
                wceVar2.R0(ijbVar);
                objO1 = ijbVar;
            } else {
                exploreOfflineDialog = this;
            }
            wceVar = wceVar2;
            ss4Var.k(bpyVar2, tb60Var, null, bpyVar3, zi3.c, (Function0) ((dfh) objO1), null, null, wceVar, 24576, 196);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(exploreOfflineDialog, i, (byte) 15);
        }
    }
}
