package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mbg extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ mbg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        View view2 = this.b;
        switch (b) {
            case 0:
                ImageFilterView imageFilterView = (ImageFilterView) view2;
                int width = imageFilterView.getWidth();
                int height = imageFilterView.getHeight();
                outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * imageFilterView.j) / 2.0f);
                break;
            case 1:
                ImageFilterView imageFilterView2 = (ImageFilterView) view2;
                outline.setRoundRect(0, 0, imageFilterView2.getWidth(), imageFilterView2.getHeight(), imageFilterView2.k);
                break;
            default:
                cl4 cl4Var = ((Chip) view2).f;
                if (cl4Var == null) {
                    outline.setAlpha(0.0f);
                } else {
                    cl4Var.getOutline(outline);
                }
                break;
        }
    }
}
