package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.util.ui.MultiSelectRecyclerView;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cd9 implements dj20 {
    public final ConstraintLayout a;
    public final MultiSelectRecyclerView b;
    public final DenaliButtonPrimaryMedium c;
    public final a1z d;

    public cd9(ConstraintLayout constraintLayout, MultiSelectRecyclerView multiSelectRecyclerView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, a1z a1zVar) {
        this.a = constraintLayout;
        this.b = multiSelectRecyclerView;
        this.c = denaliButtonPrimaryMedium;
        this.d = a1zVar;
    }

    public static cd9 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fragment_activity_selector, viewGroup, false);
        int i = R.id.dialog_fragment_activity_selection_listview;
        MultiSelectRecyclerView multiSelectRecyclerView = (MultiSelectRecyclerView) h7z.a(viewInflate, R.id.dialog_fragment_activity_selection_listview);
        if (multiSelectRecyclerView != null) {
            i = R.id.selectActivitySaveButton;
            DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.selectActivitySaveButton);
            if (denaliButtonPrimaryMedium != null) {
                i = R.id.select_activity_toolbar;
                View viewA = h7z.a(viewInflate, R.id.select_activity_toolbar);
                if (viewA != null) {
                    int i2 = a1z.u;
                    DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                    return new cd9((ConstraintLayout) viewInflate, multiSelectRecyclerView, denaliButtonPrimaryMedium, (a1z) ek20.c(null, viewA, R.layout.toolbar));
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public final ConstraintLayout a() {
        return this.a;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
