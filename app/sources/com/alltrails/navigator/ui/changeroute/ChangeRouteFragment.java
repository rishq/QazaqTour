package com.alltrails.navigator.ui.changeroute;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import defpackage.el20;
import defpackage.fg4;
import defpackage.g7;
import defpackage.gg4;
import defpackage.gh5;
import defpackage.hg4;
import defpackage.ig4;
import defpackage.isg;
import defpackage.l8i;
import defpackage.lg4;
import defpackage.ln1;
import defpackage.t5a;
import defpackage.tos;
import defpackage.uos;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.zum;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/navigator/ui/changeroute/ChangeRouteFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lzg4;", "viewState", "navigator-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ChangeRouteFragment extends Fragment {
    public el20 b;
    public t5a c;
    public final g7 d;
    public final g7 e;

    public ChangeRouteFragment() {
        byte b = 0;
        fg4 fg4Var = new fg4(this, b);
        uos uosVar = tos.a;
        byte b2 = 1;
        this.d = new g7(uosVar.b(lg4.class), new ig4(this, b), fg4Var, new ig4(this, b2));
        this.e = new g7(uosVar.b(zum.class), new ig4(this, (byte) 2), new fg4(this, b2), new ig4(this, (byte) 3));
    }

    public final lg4 T() {
        return (lg4) this.d.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, 266778315, new gg4(this, (byte) 0)));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new hg4(this, null, (byte) 1), 3);
    }
}
