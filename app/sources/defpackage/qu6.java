package defpackage;

import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qu6 extends vb3 {
    public final l8i e;
    public final zb6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu6(l8i l8iVar, zb6 zb6Var, long j) {
        super(j);
        zb6Var.getClass();
        this.e = l8iVar;
        this.f = zb6Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        hc6 hc6Var = (hc6) dj20Var;
        hc6Var.getClass();
        ConstraintLayout constraintLayout = hc6Var.t;
        constraintLayout.getClass();
        vzd.B(constraintLayout, hc6Var.d.getContext().getString(R.string.accessibility_create_new_list_click_label), new z64(this, (byte) 18));
        ImageView imageView = hc6Var.s;
        imageView.setBackgroundResource(R.drawable.icon_background_interactive_circle_dark);
        TypedValue typedValue = new TypedValue();
        if (imageView.getContext().getTheme().resolveAttribute(R.attr.denaliColorTextPrimaryInverse, typedValue, true)) {
            imageView.setColorFilter(imageView.getContext().getColor(typedValue.resourceId), PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // defpackage.ub3
    public final int h() {
        return 0;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.content_list_create_list_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof qu6;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = hc6.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        hc6 hc6Var = (hc6) ek20.c(null, view, R.layout.content_list_create_list_item);
        s7j.U(hc6Var, this.e);
        return hc6Var;
    }
}
