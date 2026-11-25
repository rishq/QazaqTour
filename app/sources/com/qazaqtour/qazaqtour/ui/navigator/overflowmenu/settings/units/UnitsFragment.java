package com.qazaqtour.qazaqtour.ui.navigator.overflowmenu.settings.units;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import defpackage.ac10;
import defpackage.bxd;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.h0x;
import defpackage.isg;
import defpackage.ln1;
import defpackage.mgl;
import defpackage.mk1;
import defpackage.muz;
import defpackage.myh;
import defpackage.ouz;
import defpackage.sb60;
import defpackage.tc00;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z68;
import defpackage.zb10;
import defpackage.zwd;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/overflowmenu/settings/units/UnitsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UnitsFragment extends Fragment {
    public el20 b;
    public final g7 c;

    public UnitsFragment() {
        h0x h0xVar = new h0x(this, (byte) 28);
        xvh xvhVarA = myh.a(f2i.NONE, new zb10(new muz(this, (byte) 29), (byte) 0));
        this.c = new g7(tos.a.b(ac10.class), new ouz(xvhVarA, (byte) 7), h0xVar, new ouz(xvhVarA, (byte) 8));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = zwd.y;
        zwd zwdVar = (zwd) z68.c(layoutInflater, R.layout.fragment_navigation_units, viewGroup, false);
        mgl mglVar = ((ac10) this.c.getValue()).h;
        Resources resources = getResources();
        resources.getClass();
        Resources.Theme theme = requireActivity().getTheme();
        theme.getClass();
        sb60 sb60Var = new sb60(mglVar, resources, theme, (ac10) this.c.getValue());
        bxd bxdVar = (bxd) zwdVar;
        bxdVar.x = sb60Var;
        synchronized (bxdVar) {
            bxdVar.C |= 16;
        }
        bxdVar.m(21);
        bxdVar.p();
        zwdVar.s(this);
        zwdVar.v.setEnabled(false);
        zwdVar.w.s.setTitle(getString(R.string.preference_title_units));
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(zwdVar.w.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.q(true);
            }
        }
        return zwdVar.d;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ut3.m0(ln1.D0(((ac10) this.c.getValue()).j.w(tvu.e), "UnitsFragmentEvent", null, null, new tc00(this, (byte) 9), 6), this);
    }
}
