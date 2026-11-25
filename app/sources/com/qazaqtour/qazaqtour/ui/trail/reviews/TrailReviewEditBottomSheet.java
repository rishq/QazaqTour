package com.qazaqtour.qazaqtour.ui.trail.reviews;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.ast;
import defpackage.bj00;
import defpackage.ddw;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fyd;
import defpackage.g7;
import defpackage.ihs;
import defpackage.isg;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.muz;
import defpackage.myh;
import defpackage.njt;
import defpackage.ouz;
import defpackage.pjt;
import defpackage.rht;
import defpackage.tos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vnh;
import defpackage.xvh;
import defpackage.z68;
import defpackage.zd00;
import kotlin.Metadata;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/reviews/TrailReviewEditBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lrht;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailReviewEditBottomSheet extends BottomSheetDialogFragment implements rht {
    public ast r;
    public el20 s;
    public final v2y t;
    public final v2y u;
    public final g7 v;

    public TrailReviewEditBottomSheet() {
        final byte b = 0;
        this.t = myh.b(new Function0(this) { // from class: aj00
            public final /* synthetic */ TrailReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                TrailReviewEditBottomSheet trailReviewEditBottomSheet = this.c;
                switch (b2) {
                    case 0:
                        Bundle arguments = trailReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("KEY_REVIEW_LOCAL_ID", 0L) : 0L);
                    case 1:
                        ast astVar = trailReviewEditBottomSheet.r;
                        if (astVar != null) {
                            return new fdw(new pin(ln1.R(cn1.j(new cgu(new yrt(astVar, ((Number) trailReviewEditBottomSheet.t.getValue()).longValue(), null, (byte) 0)), h.b)), (byte) 0));
                        }
                        Intrinsics.l("reviewService");
                        throw null;
                    default:
                        el20 el20Var = trailReviewEditBottomSheet.s;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b2 = 1;
        this.u = myh.b(new Function0(this) { // from class: aj00
            public final /* synthetic */ TrailReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TrailReviewEditBottomSheet trailReviewEditBottomSheet = this.c;
                switch (b3) {
                    case 0:
                        Bundle arguments = trailReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("KEY_REVIEW_LOCAL_ID", 0L) : 0L);
                    case 1:
                        ast astVar = trailReviewEditBottomSheet.r;
                        if (astVar != null) {
                            return new fdw(new pin(ln1.R(cn1.j(new cgu(new yrt(astVar, ((Number) trailReviewEditBottomSheet.t.getValue()).longValue(), null, (byte) 0)), h.b)), (byte) 0));
                        }
                        Intrinsics.l("reviewService");
                        throw null;
                    default:
                        el20 el20Var = trailReviewEditBottomSheet.s;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b3 = 2;
        Function0 function0 = new Function0(this) { // from class: aj00
            public final /* synthetic */ TrailReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                TrailReviewEditBottomSheet trailReviewEditBottomSheet = this.c;
                switch (b4) {
                    case 0:
                        Bundle arguments = trailReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("KEY_REVIEW_LOCAL_ID", 0L) : 0L);
                    case 1:
                        ast astVar = trailReviewEditBottomSheet.r;
                        if (astVar != null) {
                            return new fdw(new pin(ln1.R(cn1.j(new cgu(new yrt(astVar, ((Number) trailReviewEditBottomSheet.t.getValue()).longValue(), null, (byte) 0)), h.b)), (byte) 0));
                        }
                        Intrinsics.l("reviewService");
                        throw null;
                    default:
                        el20 el20Var = trailReviewEditBottomSheet.s;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new muz(new muz(this, (byte) 25), (byte) 26));
        this.v = new g7(tos.a.b(ihs.class), new ouz(xvhVarA, (byte) 3), function0, new ouz(xvhVarA, (byte) 4));
    }

    @Override // defpackage.rht
    public final void A(View view) {
        view.getClass();
        T();
    }

    public final ihs c0() {
        return (ihs) this.v.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        fyd fydVar = (fyd) z68.c(layoutInflater, R.layout.fragment_recording_review_edit_bottomsheet, viewGroup, false);
        fydVar.s.setHint(Html.fromHtml(getText(R.string.save_flow_review_hint).toString(), 63));
        fydVar.s(this);
        fydVar.u(this);
        fydVar.w(c0());
        fydVar.u.getPaint().setUnderlineText(true);
        ddw ddwVar = (ddw) this.u.getValue();
        ddwVar.getClass();
        ut3.l0(ln1.B0(ddwVar, "TrailReviewEditBottomSheet", null, new bj00(this, (byte) 1), 2), this);
        return fydVar.d;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        ut3.l0(ln1.D0(((ddw) this.u.getValue()).m(), "TrailReviewEditBottomSheet", null, null, new bj00(this, (byte) 2), 6), this);
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        vnh vnhVarD0 = ln1.D0(c0().i, "RecordingReviewEditBottomSheet", null, null, new bj00(this, (byte) 0), 6);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        njt njtVar = pjt.Companion;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("KEY_REVIEW_FORM_SOURCE", null) : null;
        njtVar.getClass();
        pjt pjtVarA = njt.a(string);
        ddw ddwVar = (ddw) this.u.getValue();
        ddwVar.getClass();
        ln1.B0(ddwVar, "TrailReviewEditBottomSheet", null, new zd00(this, pjtVarA, (byte) 2), 2);
    }
}
