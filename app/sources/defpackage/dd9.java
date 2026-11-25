package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dd9 implements dj20 {
    public final ConstraintLayout a;
    public final RecyclerView b;

    public dd9(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = recyclerView;
    }

    public static dd9 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fragment_item_selector, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.recycler_view);
        if (recyclerView != null) {
            return new dd9((ConstraintLayout) viewInflate, recyclerView);
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recycler_view)));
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
