package com.qazaqtour.qazaqtour.ui.trail.reviews;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import defpackage.agz;
import defpackage.aot;
import defpackage.baj;
import defpackage.cgz;
import defpackage.dcs;
import defpackage.dgz;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gvv;
import defpackage.hvo;
import defpackage.iet;
import defpackage.j5z;
import defpackage.jj00;
import defpackage.kgt;
import defpackage.kzd;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mgt;
import defpackage.mtw;
import defpackage.myh;
import defpackage.nn1;
import defpackage.p45;
import defpackage.qgn;
import defpackage.r01;
import defpackage.r18;
import defpackage.r1x;
import defpackage.t18;
import defpackage.tos;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v28;
import defpackage.vnh;
import defpackage.vs6;
import defpackage.x3s;
import defpackage.xvh;
import defpackage.yvx;
import defpackage.z18;
import defpackage.z68;
import defpackage.zfz;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/reviews/TrailAddReviewFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "zfz", "x9j", "", "rating", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailAddReviewFragment extends BaseFragment {
    public el20 f;
    public v28 g;
    public r18 h;
    public z18 i;
    public yvx j;
    public final g7 k;
    public t18 l;
    public final g7 m;
    public zfz n;
    public final g7 o;
    public final g7 p;
    public final g7 q;
    public final g7 r;

    public TrailAddReviewFragment() {
        uos uosVar = tos.a;
        final byte b = 0;
        this.k = p45.z(this, uosVar.b(aot.class), new agz(this, b), new cgz(this, this, b));
        final byte b2 = 1;
        this.m = p45.z(this, uosVar.b(kgt.class), new agz(this, b2), new cgz(this, this, b2));
        Function0 function0 = new Function0(this) { // from class: xfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = trailAddReviewFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = trailAddReviewFragment.f;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        r18 r18Var = trailAddReviewFragment.h;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(trailAddReviewFragment.a0().a));
                        }
                        Intrinsics.l("recentReviewsViewModelFactory");
                        throw null;
                }
            }
        };
        dgz dgzVar = new dgz(this, (byte) 1);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new dcs((Object) dgzVar, (byte) 19));
        this.o = new g7(uosVar.b(iet.class), new gvv(xvhVarA, (byte) 8), function0, new gvv(xvhVarA, (byte) 9));
        Function0 function1 = new Function0(this) { // from class: xfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = trailAddReviewFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = trailAddReviewFragment.f;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        r18 r18Var = trailAddReviewFragment.h;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(trailAddReviewFragment.a0().a));
                        }
                        Intrinsics.l("recentReviewsViewModelFactory");
                        throw null;
                }
            }
        };
        final byte b3 = 2;
        xvh xvhVarA2 = myh.a(f2iVar, new dcs((Object) new dgz(this, (byte) 2), (byte) 20));
        this.p = new g7(uosVar.b(mgt.class), new gvv(xvhVarA2, (byte) 10), function1, new gvv(xvhVarA2, (byte) 11));
        this.q = p45.z(this, uosVar.b(jj00.class), new agz(this, b3), new cgz(this, this, b3));
        Function0 function2 = new Function0(this) { // from class: xfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b4) {
                    case 0:
                        el20 el20Var = trailAddReviewFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = trailAddReviewFragment.f;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        r18 r18Var = trailAddReviewFragment.h;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(trailAddReviewFragment.a0().a));
                        }
                        Intrinsics.l("recentReviewsViewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA3 = myh.a(f2iVar, new dcs((Object) new dgz(this, (byte) 0), (byte) 18));
        this.r = new g7(uosVar.b(x3s.class), new gvv(xvhVarA3, (byte) 6), function2, new gvv(xvhVarA3, (byte) 7));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final zfz a0() {
        zfz zfzVar = this.n;
        if (zfzVar != null) {
            return zfzVar;
        }
        Intrinsics.l("params");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.n = baj.R(getArguments());
        final byte b = 0;
        kzd kzdVar = (kzd) z68.c(layoutInflater, R.layout.fragment_trail_review, viewGroup, false);
        kzdVar.s(this);
        g7 g7Var = this.q;
        kzdVar.w((jj00) g7Var.getValue());
        kzdVar.v((kgt) this.m.getValue());
        g7 g7Var2 = this.o;
        g7 g7Var3 = this.p;
        kzdVar.u((x3s) this.r.getValue());
        kzdVar.v.setHint(Html.fromHtml(getText(R.string.save_flow_review_hint).toString(), 63));
        final byte b2 = 1;
        kzdVar.u.getPaint().setUnderlineText(true);
        RecyclerView recyclerView = kzdVar.s;
        recyclerView.getClass();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        hvo.J(recyclerView, viewLifecycleOwner, ((iet) g7Var2.getValue()).g, false, new mtw(this, (byte) 4));
        RecyclerView recyclerView2 = kzdVar.t;
        recyclerView2.getClass();
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        hvo.J(recyclerView2, viewLifecycleOwner2, ((mgt) g7Var3.getValue()).g, true, new mtw(this, (byte) 5));
        ComposeView composeView = kzdVar.w;
        if (composeView != null) {
            composeView.setContent(new gh5(true, -1195855348, new r1x(this, (byte) 24)));
        }
        ((jj00) g7Var.getValue()).B6().e(getViewLifecycleOwner(), new vs6(new Function1(this) { // from class: yfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                q activity;
                byte b3;
                byte b4 = b;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b4) {
                    case 0:
                        if (((Boolean) obj).booleanValue() && (activity = trailAddReviewFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        return Unit.a;
                    case 1:
                        gj00 gj00Var = (gj00) obj;
                        if (gj00Var == null) {
                            b3 = -1;
                        } else if (gj00Var instanceof ej00) {
                            b3 = 0;
                        } else if (gj00Var instanceof fj00) {
                            b3 = 1;
                        } else {
                            b3 = gj00Var instanceof dj00 ? (byte) 2 : (byte) -2;
                        }
                        if (b3 == 0) {
                            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                            sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 0, confirmationDialogFragment);
                            confirmationDialogFragment.g0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_title));
                            confirmationDialogFragment.c0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_text));
                            confirmationDialogFragment.f0(trailAddReviewFragment.getString(R.string.button_ok));
                            confirmationDialogFragment.b0(trailAddReviewFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                        } else if (b3 == 1) {
                            r01.d("Review Add Success", null);
                            q activity2 = trailAddReviewFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        } else {
                            if (b3 != 2) {
                                k530.a();
                                return null;
                            }
                            Toast.makeText(trailAddReviewFragment.getContext(), R.string.error_occurred_retry_later, 0).show();
                        }
                        return Unit.a;
                    default:
                        z9w z9wVar = (z9w) obj;
                        z9wVar.getClass();
                        z9wVar.a(trailAddReviewFragment);
                        return Unit.a;
                }
            }
        }, (byte) 7));
        ((jj00) g7Var.getValue()).D6().e(getViewLifecycleOwner(), new vs6(new Function1(this) { // from class: yfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                q activity;
                byte b3;
                byte b4 = b2;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b4) {
                    case 0:
                        if (((Boolean) obj).booleanValue() && (activity = trailAddReviewFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        return Unit.a;
                    case 1:
                        gj00 gj00Var = (gj00) obj;
                        if (gj00Var == null) {
                            b3 = -1;
                        } else if (gj00Var instanceof ej00) {
                            b3 = 0;
                        } else if (gj00Var instanceof fj00) {
                            b3 = 1;
                        } else {
                            b3 = gj00Var instanceof dj00 ? (byte) 2 : (byte) -2;
                        }
                        if (b3 == 0) {
                            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                            sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 0, confirmationDialogFragment);
                            confirmationDialogFragment.g0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_title));
                            confirmationDialogFragment.c0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_text));
                            confirmationDialogFragment.f0(trailAddReviewFragment.getString(R.string.button_ok));
                            confirmationDialogFragment.b0(trailAddReviewFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                        } else if (b3 == 1) {
                            r01.d("Review Add Success", null);
                            q activity2 = trailAddReviewFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        } else {
                            if (b3 != 2) {
                                k530.a();
                                return null;
                            }
                            Toast.makeText(trailAddReviewFragment.getContext(), R.string.error_occurred_retry_later, 0).show();
                        }
                        return Unit.a;
                    default:
                        z9w z9wVar = (z9w) obj;
                        z9wVar.getClass();
                        z9wVar.a(trailAddReviewFragment);
                        return Unit.a;
                }
            }
        }, (byte) 7));
        qgn qgnVarC6 = ((jj00) g7Var.getValue()).C6();
        final byte b3 = 2;
        vnh vnhVarD0 = ln1.D0(qgnVarC6, "TrailAddReviewFragment", null, null, new Function1(this) { // from class: yfz
            public final /* synthetic */ TrailAddReviewFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                q activity;
                byte b4;
                byte b5 = b3;
                TrailAddReviewFragment trailAddReviewFragment = this.c;
                switch (b5) {
                    case 0:
                        if (((Boolean) obj).booleanValue() && (activity = trailAddReviewFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        return Unit.a;
                    case 1:
                        gj00 gj00Var = (gj00) obj;
                        if (gj00Var == null) {
                            b4 = -1;
                        } else if (gj00Var instanceof ej00) {
                            b4 = 0;
                        } else if (gj00Var instanceof fj00) {
                            b4 = 1;
                        } else {
                            b4 = gj00Var instanceof dj00 ? (byte) 2 : (byte) -2;
                        }
                        if (b4 == 0) {
                            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                            sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 0, confirmationDialogFragment);
                            confirmationDialogFragment.g0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_title));
                            confirmationDialogFragment.c0(trailAddReviewFragment.getString(R.string.recording_edit_review_requires_stars_text));
                            confirmationDialogFragment.f0(trailAddReviewFragment.getString(R.string.button_ok));
                            confirmationDialogFragment.b0(trailAddReviewFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                        } else if (b4 == 1) {
                            r01.d("Review Add Success", null);
                            q activity2 = trailAddReviewFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        } else {
                            if (b4 != 2) {
                                k530.a();
                                return null;
                            }
                            Toast.makeText(trailAddReviewFragment.getContext(), R.string.error_occurred_retry_later, 0).show();
                        }
                        return Unit.a;
                    default:
                        z9w z9wVar = (z9w) obj;
                        z9wVar.getClass();
                        z9wVar.a(trailAddReviewFragment);
                        return Unit.a;
                }
            }
        }, 6);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner3);
        View view = kzdVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        r01.e("Add Review", getActivity());
        ln1.f0(nn1.H(this), null, null, new j5z(this, null, (byte) 2), 3);
    }
}
