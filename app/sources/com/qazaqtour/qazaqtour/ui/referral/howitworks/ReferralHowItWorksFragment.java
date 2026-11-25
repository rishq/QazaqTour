package com.qazaqtour.qazaqtour.ui.referral.howitworks;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import defpackage.dgh;
import defpackage.djq;
import defpackage.e78;
import defpackage.edq;
import defpackage.eh4;
import defpackage.ei;
import defpackage.el20;
import defpackage.ems;
import defpackage.g7;
import defpackage.h7z;
import defpackage.hz0;
import defpackage.isg;
import defpackage.j740;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.mr5;
import defpackage.oyd;
import defpackage.tos;
import defpackage.u;
import defpackage.uln;
import defpackage.ums;
import defpackage.un8;
import defpackage.vbh;
import defpackage.w8r;
import defpackage.xb;
import defpackage.ycd;
import defpackage.yxd;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/referral/howitworks/ReferralHowItWorksFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "mr5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ReferralHowItWorksFragment extends BaseFragment {
    public hz0 f;
    public el20 g;
    public final g7 h = new g7(tos.a.b(ums.class), new ems(this, 0), new w8r(this, 8), new ems(this, 1));
    public final zn2 i = e78.h(this);
    public static final /* synthetic */ dgh[] k = {new khl(ReferralHowItWorksFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentReferralHowItWorksBinding;", 0)};
    public static final mr5 j = new mr5();

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final oyd a0() {
        return (oyd) this.i.getValue(this, k[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_referral_how_it_works, viewGroup, false);
        int i = R.id.button_invite_your_friends;
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.button_invite_your_friends);
        if (denaliButtonPrimaryMedium != null) {
            i = R.id.header;
            View viewA = h7z.a(viewInflate, R.id.header);
            if (viewA != null) {
                yxd yxdVarA = yxd.a(viewA);
                int i2 = R.id.imageIconDownload1;
                if (((ImageView) h7z.a(viewInflate, R.id.imageIconDownload1)) != null) {
                    i2 = R.id.imageIconDownload2;
                    if (((ImageView) h7z.a(viewInflate, R.id.imageIconDownload2)) != null) {
                        i2 = R.id.imageIconDownload3;
                        if (((ImageView) h7z.a(viewInflate, R.id.imageIconDownload3)) != null) {
                            i2 = R.id.space1;
                            if (((Space) h7z.a(viewInflate, R.id.space1)) != null) {
                                i2 = R.id.space2;
                                if (((Space) h7z.a(viewInflate, R.id.space2)) != null) {
                                    i2 = R.id.space3;
                                    if (((Space) h7z.a(viewInflate, R.id.space3)) != null) {
                                        i2 = R.id.space4;
                                        if (((Space) h7z.a(viewInflate, R.id.space4)) != null) {
                                            i2 = R.id.space5;
                                            if (((Space) h7z.a(viewInflate, R.id.space5)) != null) {
                                                i2 = R.id.textSubTitle1;
                                                if (((TextView) h7z.a(viewInflate, R.id.textSubTitle1)) != null) {
                                                    i2 = R.id.textSubTitle2;
                                                    if (((TextView) h7z.a(viewInflate, R.id.textSubTitle2)) != null) {
                                                        i2 = R.id.textSubTitle3;
                                                        if (((TextView) h7z.a(viewInflate, R.id.textSubTitle3)) != null) {
                                                            i2 = R.id.textTitle1;
                                                            if (((TextView) h7z.a(viewInflate, R.id.textTitle1)) != null) {
                                                                i2 = R.id.textTitle2;
                                                                if (((TextView) h7z.a(viewInflate, R.id.textTitle2)) != null) {
                                                                    i2 = R.id.textTitle3;
                                                                    if (((TextView) h7z.a(viewInflate, R.id.textTitle3)) != null) {
                                                                        oyd oydVar = new oyd((ScrollView) viewInflate, denaliButtonPrimaryMedium, yxdVarA);
                                                                        dgh dghVar = k[0];
                                                                        zn2 zn2Var = this.i;
                                                                        zn2Var.getClass();
                                                                        dghVar.getClass();
                                                                        zn2Var.d = oydVar;
                                                                        Toolbar toolbar = (Toolbar) ((ei) a0().c.e).c;
                                                                        Context contextRequireContext = requireContext();
                                                                        contextRequireContext.getClass();
                                                                        toolbar.setBackgroundColor(j740.y(R.attr.denaliColorTransparent, contextRequireContext));
                                                                        q activity = getActivity();
                                                                        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
                                                                        if (mk1Var != null) {
                                                                            mk1Var.setSupportActionBar((Toolbar) ((ei) a0().c.e).c);
                                                                            xb supportActionBar = mk1Var.getSupportActionBar();
                                                                            if (supportActionBar != null) {
                                                                                supportActionBar.z("");
                                                                            }
                                                                            xb supportActionBar2 = mk1Var.getSupportActionBar();
                                                                            if (supportActionBar2 != null) {
                                                                                supportActionBar2.t(R.drawable.ic_denali_arrow_sq_left);
                                                                            }
                                                                            xb supportActionBar3 = mk1Var.getSupportActionBar();
                                                                            if (supportActionBar3 != null) {
                                                                                supportActionBar3.q(true);
                                                                            }
                                                                        }
                                                                        setHasOptionsMenu(true);
                                                                        ((TextView) a0().c.d).setText(getString(R.string.referral_howitworks_title));
                                                                        a0().b.setOnClickListener(new edq(this, (byte) 14));
                                                                        ScrollView scrollView = a0().a;
                                                                        scrollView.getClass();
                                                                        return scrollView;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.f;
        if (hz0Var != null) {
            hz0Var.b(new uln((byte) 18));
        } else {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((ums) this.h.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 7), 3);
    }
}
