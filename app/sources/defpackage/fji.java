package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.ListItemIncompatiblePrivacyLevelDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fji implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ListItemIncompatiblePrivacyLevelDialog c;

    public /* synthetic */ fji(ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog, byte b) {
        this.b = b;
        this.c = listItemIncompatiblePrivacyLevelDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo parceledListInfo;
        byte b = this.b;
        ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog = this.c;
        switch (b) {
            case 0:
                Bundle arguments = listItemIncompatiblePrivacyLevelDialog.getArguments();
                if (arguments != null && (parceledListInfo = (ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo) w7.l(arguments, "ListItemIncompatiblePrivacyLevelDialogFragment.ArgKeys.ListInfo", ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo.class)) != null) {
                    return parceledListInfo;
                }
                k530.f("ListItemIncompatiblePrivacyLevelDialogFragment.ArgKeys.ListInfo not found");
                return null;
            case 1:
                listItemIncompatiblePrivacyLevelDialog.V(false, false);
                return Unit.a;
            default:
                listItemIncompatiblePrivacyLevelDialog.s.invoke(new l220(((ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo) listItemIncompatiblePrivacyLevelDialog.t.getValue()).b));
                listItemIncompatiblePrivacyLevelDialog.V(false, false);
                return Unit.a;
        }
    }
}
