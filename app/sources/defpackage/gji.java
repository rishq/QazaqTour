package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.list.bottomsheet.ListItemIncompatiblePrivacyLevelDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gji implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ListItemIncompatiblePrivacyLevelDialog c;

    public /* synthetic */ gji(ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog) {
        this.c = listItemIncompatiblePrivacyLevelDialog;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 2;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.collab_list_private_content_dialog_confirm);
                    boolean zJ = wceVar.j(listItemIncompatiblePrivacyLevelDialog);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new fji(listItemIncompatiblePrivacyLevelDialog, b2);
                        wceVar.R0(objO0);
                    }
                    jy9Var.E(bpyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                listItemIncompatiblePrivacyLevelDialog.d0((rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gji(ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog, int i) {
        this.c = listItemIncompatiblePrivacyLevelDialog;
    }
}
