package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.ui.platform.ComposeView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xi5 implements dj20 {
    public final LinearLayoutCompat a;
    public final ComposeView b;
    public final ImageView c;

    public xi5(LinearLayoutCompat linearLayoutCompat, ComposeView composeView, ImageView imageView) {
        this.a = linearLayoutCompat;
        this.b = composeView;
        this.c = imageView;
    }

    public static xi5 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.compose_bottom_sheet_fragment, viewGroup, false);
        int i = R.id.composeContainer;
        ComposeView composeView = (ComposeView) h7z.a(viewInflate, R.id.composeContainer);
        if (composeView != null) {
            i = R.id.dragHandle;
            ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.dragHandle);
            if (imageView != null) {
                return new xi5((LinearLayoutCompat) viewInflate, composeView, imageView);
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public final LinearLayoutCompat a() {
        return this.a;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
