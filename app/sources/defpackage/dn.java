package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dn extends ek20 {
    public final FrameLayout s;
    public final ComposeView t;

    public dn(y68 y68Var, View view, FrameLayout frameLayout, ComposeView composeView) {
        super(y68Var, view, 0);
        this.s = frameLayout;
        this.t = composeView;
    }

    public static dn u(LayoutInflater layoutInflater) {
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        return (dn) ek20.i(layoutInflater, R.layout.activity_user_content_list, null, false, null);
    }
}
