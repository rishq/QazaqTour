package com.qazaqtour.qazaqtour.ui.navigator.overflowmenu.settings;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import defpackage.bn20;
import defpackage.dcs;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gvv;
import defpackage.isg;
import defpackage.ivv;
import defpackage.kiu;
import defpackage.lju;
import defpackage.ln1;
import defpackage.lxd;
import defpackage.mgl;
import defpackage.mk1;
import defpackage.myh;
import defpackage.nhn;
import defpackage.nxd;
import defpackage.tb60;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z68;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/overflowmenu/settings/SettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SettingsFragment extends Fragment {
    public el20 b;
    public final g7 c;

    public SettingsFragment() {
        lju ljuVar = new lju(this, (byte) 22);
        xvh xvhVarA = myh.a(f2i.NONE, new dcs(new dcs(this, (byte) 10), (byte) 11));
        this.c = new g7(tos.a.b(ivv.class), new gvv(xvhVarA, (byte) 0), ljuVar, new gvv(xvhVarA, (byte) 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = lxd.w;
        lxd lxdVar = (lxd) z68.c(layoutInflater, R.layout.fragment_navigator_settings, viewGroup, false);
        mgl mglVar = ((ivv) this.c.getValue()).f;
        Resources resources = getResources();
        resources.getClass();
        tb60 tb60Var = new tb60(mglVar, resources, (ivv) this.c.getValue());
        nxd nxdVar = (nxd) lxdVar;
        nxdVar.v = tb60Var;
        synchronized (nxdVar) {
            nxdVar.A |= 4;
        }
        nxdVar.m(21);
        nxdVar.p();
        lxdVar.s(this);
        lxdVar.t.s.setTitle(getString(R.string.label_settings));
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(lxdVar.t.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.q(true);
            }
        }
        return lxdVar.d;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        g7 g7Var = this.c;
        ivv ivvVar = (ivv) g7Var.getValue();
        ivvVar.e.k(new bn20(ivvVar.c.e()));
        nhn nhnVar = ((ivv) g7Var.getValue()).h;
        nhnVar.getClass();
        ut3.m0(ln1.D0(nhnVar.w(tvu.e), "SettingsFragmentEvent", null, null, new kiu(this, (byte) 21), 6), this);
    }
}
