package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.components.alertdialog.ListActionModalDialogConfig;
import com.qazaqtour.qazaqtour.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wi9 implements hd6 {
    public final ListActionModalDialogConfig.DeleteMapListItem a;

    public wi9(ListActionModalDialogConfig.DeleteMapListItem deleteMapListItem) {
        this.a = deleteMapListItem;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        if (contentListFragment.getActivity() != null) {
            bp5 bp5Var = new bp5((Object) this, (Object) contentListFragment, (byte) 27);
            new xh("ListActionModalDialogFragment", contentListFragment, new hpg((byte) 11), new xef(1, ListActionModalDialogFragment.u, hei.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/ui/contentlist/components/alertdialog/ListActionModalDialogConfig;)Lcom/qazaqtour/qazaqtour/ui/contentlist/components/alertdialog/ListActionModalDialogFragment;", 0, (byte) 22), new gzh(bp5Var, (byte) 8)).I(this.a);
        }
    }
}
