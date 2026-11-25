package com.alltrails.alltrails.ui.contentlist.components.alertdialog;

import android.os.Bundle;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.alg;
import defpackage.bpy;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.gei;
import defpackage.hei;
import defpackage.isg;
import defpackage.myh;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.wce;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/components/alertdialog/ListActionModalDialogFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "hei", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ListActionModalDialogFragment extends ComposeHostDialogFragment {
    public static final hei u = new hei();
    public Function0 s = new alg((byte) 29);
    public final xvh t = myh.a(f2i.NONE, new gei(this, 3));

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-228551715);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            xvh xvhVar = this.t;
            ((ListActionModalDialogConfig) xvhVar.getValue()).getClass();
            bpy bpyVar = new bpy(R.string.saved_delete_list_item_dialog_title);
            ((ListActionModalDialogConfig) xvhVar.getValue()).getClass();
            bpy bpyVar2 = new bpy(R.string.saved_delete_list_item_dialog_message);
            ((ListActionModalDialogConfig) xvhVar.getValue()).getClass();
            bpy bpyVar3 = new bpy(R.string.delete);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new gei(this, b2);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            ((ListActionModalDialogConfig) xvhVar.getValue()).getClass();
            bpy bpyVar4 = new bpy(R.string.saved_delete_list_item_dialog_secondary_cta_text);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new gei(this, b3);
                wceVar.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar4, (Function0) objO1);
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new gei(this, b);
                wceVar.R0(objO2);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, bpyVar2, null, (Function0) objO2, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 14);
        }
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s = new alg((byte) 28);
    }
}
