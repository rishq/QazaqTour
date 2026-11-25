package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kst implements dj20 {
    public final FrameLayout a;
    public final RecyclerView b;

    public kst(FrameLayout frameLayout, RecyclerView recyclerView) {
        this.a = frameLayout;
        this.b = recyclerView;
    }

    public static kst a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.reviews_list, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.recycler);
        if (recyclerView != null) {
            return new kst((FrameLayout) viewInflate, recyclerView);
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recycler)));
        return null;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
