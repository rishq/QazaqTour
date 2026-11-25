package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k5o implements hd6 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public k5o(mm0 mm0Var) {
        mm0Var.getClass();
        this.b = mm0Var;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                contentListFragment.b0().C.setText((String) obj);
                break;
            case 1:
                q qVarRequireActivity = contentListFragment.requireActivity();
                qVarRequireActivity.getClass();
                int i = CustomRouteEditorActivity.z;
                qVarRequireActivity.startActivity(vs5.i(qVarRequireActivity, mg0.SavedListCustomMapCta, (u8h) obj, null, 24));
                break;
            default:
                q activity = contentListFragment.getActivity();
                if (activity != null) {
                    gn.g(activity, (mm0) obj, null, null, 122);
                }
                break;
        }
    }

    public k5o(String str) {
        this.b = str;
    }

    public k5o(u8h u8hVar) {
        u8hVar.getClass();
        this.b = u8hVar;
    }
}
