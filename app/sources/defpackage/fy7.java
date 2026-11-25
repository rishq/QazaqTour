package defpackage;

import com.alltrails.invalid.localponent.ProgressDialogFragment;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fy7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ fy7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                AttributeSelectionDialog attributeSelectionDialog = (AttributeSelectionDialog) obj;
                attributeSelectionDialog.r = p28Var.N();
                attributeSelectionDialog.x = (pa2) p28Var.h3.get();
                break;
            case 1:
                EditWaypointFragment editWaypointFragment = (EditWaypointFragment) obj;
                editWaypointFragment.b = p28Var.N();
                editWaypointFragment.l = (pcz) p28Var.Q7.get();
                editWaypointFragment.m = (sfk) p28Var.E5.get();
                editWaypointFragment.n = (pz9) p28Var.h3.get();
                editWaypointFragment.o = (hm2) p28Var.U2.get();
                break;
            default:
                ((ProgressDialogFragment) obj).r = p28Var.N();
                break;
        }
    }
}
