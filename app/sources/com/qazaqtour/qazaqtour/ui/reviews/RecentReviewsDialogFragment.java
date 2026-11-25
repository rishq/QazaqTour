package com.qazaqtour.qazaqtour.ui.reviews;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.reviews.RecentReviewsDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.a3k;
import defpackage.br20;
import defpackage.cn1;
import defpackage.dni;
import defpackage.edq;
import defpackage.f2i;
import defpackage.g7;
import defpackage.i94;
import defpackage.ik9;
import defpackage.isg;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.p3s;
import defpackage.r18;
import defpackage.r3s;
import defpackage.tos;
import defpackage.v2y;
import defpackage.x3s;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/reviews/RecentReviewsDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecentReviewsDialogFragment extends BottomSheetDialogFragment {
    public r18 r;
    public final v2y s;
    public br20 t;
    public final g7 u;

    public RecentReviewsDialogFragment() {
        final byte b = 0;
        this.s = myh.b(new Function0(this) { // from class: o3s
            public final /* synthetic */ RecentReviewsDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                RecentReviewsDialogFragment recentReviewsDialogFragment = this.c;
                switch (b2) {
                    case 0:
                        Bundle arguments = recentReviewsDialogFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    default:
                        r18 r18Var = recentReviewsDialogFragment.r;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recentReviewsDialogFragment.s.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        });
        final byte b2 = 1;
        Function0 function0 = new Function0(this) { // from class: o3s
            public final /* synthetic */ RecentReviewsDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                RecentReviewsDialogFragment recentReviewsDialogFragment = this.c;
                switch (b3) {
                    case 0:
                        Bundle arguments = recentReviewsDialogFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    default:
                        r18 r18Var = recentReviewsDialogFragment.r;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recentReviewsDialogFragment.s.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 28), (byte) 29));
        this.u = new g7(tos.a.b(x3s.class), new a3k(xvhVarA, (byte) 16), function0, new a3k(xvhVarA, (byte) 17));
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
        i94 i94VarE = i94.e(layoutInflater, viewGroup);
        byte b = 0;
        this.t = new br20(new p3s(this, b));
        Continuation continuation = null;
        ln1.f0(nn1.H(this), null, null, new r3s(this, continuation, b), 3);
        ln1.f0(nn1.H(this), null, null, new r3s(this, continuation, (byte) 1), 3);
        RecyclerView recyclerView = (RecyclerView) i94VarE.c;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        br20 br20Var = this.t;
        if (br20Var == null) {
            Intrinsics.l("reviewAdapter");
            throw null;
        }
        recyclerView.setAdapter(br20Var);
        ik9 ik9Var = new ik9(getContext());
        Drawable drawableQ = cn1.Q(requireContext(), R.drawable.recycler_item_divider);
        drawableQ.getClass();
        ik9Var.e(drawableQ);
        recyclerView.i(ik9Var);
        ((ImageButton) i94VarE.d).setOnClickListener(new edq(this, (byte) 11));
        CardView cardViewB = i94VarE.b();
        cardViewB.getClass();
        return cardViewB;
    }
}
