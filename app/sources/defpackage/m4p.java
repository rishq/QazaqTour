package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m4p extends ek20 {
    public final ComposeView s;
    public final ei t;

    public m4p(y68 y68Var, View view, ComposeView composeView, ei eiVar) {
        super(y68Var, view, 0);
        this.s = composeView;
        this.t = eiVar;
    }

    public static m4p u(LayoutInflater layoutInflater) {
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        return (m4p) ek20.i(layoutInflater, R.layout.park_activity, null, false, null);
    }
}
