package com.qazaqtour.qazaqtour.ui.recordingdetail.reviewedit;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.ReviewConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.a3k;
import defpackage.dcs;
import defpackage.dfs;
import defpackage.ecs;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f8q;
import defpackage.fyd;
import defpackage.g7;
import defpackage.gh5;
import defpackage.ghs;
import defpackage.hhs;
import defpackage.ihs;
import defpackage.isg;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.qr0;
import defpackage.r18;
import defpackage.rht;
import defpackage.tos;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vnh;
import defpackage.x3s;
import defpackage.xvh;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/recordingdetail/reviewedit/RecordingReviewEditBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lrht;", "<init>", "()V", "", "rating", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingReviewEditBottomSheet extends BottomSheetDialogFragment implements rht {
    public el20 r;
    public r18 s;
    public final g7 t;
    public final g7 u;
    public final v2y v;
    public final v2y w;
    public final g7 x;

    public RecordingReviewEditBottomSheet() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: fhs
            public final /* synthetic */ RecordingReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = recordingReviewEditBottomSheet.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = recordingReviewEditBottomSheet.r;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        Bundle arguments = recordingReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("trail_remote_id_key", 0L) : 0L);
                    case 3:
                        Bundle arguments2 = recordingReviewEditBottomSheet.getArguments();
                        if (arguments2 != null) {
                            qr0 qr0Var = qr0.values()[arguments2.getInt("review_source", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                    default:
                        r18 r18Var = recordingReviewEditBottomSheet.s;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recordingReviewEditBottomSheet.v.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        };
        uos uosVar = tos.a;
        final byte b2 = 1;
        this.t = new g7(uosVar.b(ihs.class), new hhs(this, (byte) 0), function0, new hhs(this, (byte) 1));
        final byte b3 = 2;
        final byte b4 = 3;
        this.u = new g7(uosVar.b(dfs.class), new hhs(this, (byte) 2), new Function0(this) { // from class: fhs
            public final /* synthetic */ RecordingReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b2;
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
                switch (b5) {
                    case 0:
                        el20 el20Var = recordingReviewEditBottomSheet.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = recordingReviewEditBottomSheet.r;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        Bundle arguments = recordingReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("trail_remote_id_key", 0L) : 0L);
                    case 3:
                        Bundle arguments2 = recordingReviewEditBottomSheet.getArguments();
                        if (arguments2 != null) {
                            qr0 qr0Var = qr0.values()[arguments2.getInt("review_source", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                    default:
                        r18 r18Var = recordingReviewEditBottomSheet.s;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recordingReviewEditBottomSheet.v.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        }, new hhs(this, (byte) 3));
        this.v = myh.b(new Function0(this) { // from class: fhs
            public final /* synthetic */ RecordingReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b3;
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
                switch (b5) {
                    case 0:
                        el20 el20Var = recordingReviewEditBottomSheet.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = recordingReviewEditBottomSheet.r;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        Bundle arguments = recordingReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("trail_remote_id_key", 0L) : 0L);
                    case 3:
                        Bundle arguments2 = recordingReviewEditBottomSheet.getArguments();
                        if (arguments2 != null) {
                            qr0 qr0Var = qr0.values()[arguments2.getInt("review_source", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                    default:
                        r18 r18Var = recordingReviewEditBottomSheet.s;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recordingReviewEditBottomSheet.v.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        });
        this.w = myh.b(new Function0(this) { // from class: fhs
            public final /* synthetic */ RecordingReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
                switch (b5) {
                    case 0:
                        el20 el20Var = recordingReviewEditBottomSheet.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = recordingReviewEditBottomSheet.r;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        Bundle arguments = recordingReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("trail_remote_id_key", 0L) : 0L);
                    case 3:
                        Bundle arguments2 = recordingReviewEditBottomSheet.getArguments();
                        if (arguments2 != null) {
                            qr0 qr0Var = qr0.values()[arguments2.getInt("review_source", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                    default:
                        r18 r18Var = recordingReviewEditBottomSheet.s;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recordingReviewEditBottomSheet.v.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        });
        final byte b5 = 4;
        Function0 function1 = new Function0(this) { // from class: fhs
            public final /* synthetic */ RecordingReviewEditBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
                switch (b6) {
                    case 0:
                        el20 el20Var = recordingReviewEditBottomSheet.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        el20 el20Var2 = recordingReviewEditBottomSheet.r;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        Bundle arguments = recordingReviewEditBottomSheet.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("trail_remote_id_key", 0L) : 0L);
                    case 3:
                        Bundle arguments2 = recordingReviewEditBottomSheet.getArguments();
                        if (arguments2 != null) {
                            qr0 qr0Var = qr0.values()[arguments2.getInt("review_source", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                    default:
                        r18 r18Var = recordingReviewEditBottomSheet.s;
                        if (r18Var != null) {
                            return new s3s(r18Var, Long.valueOf(((Number) recordingReviewEditBottomSheet.v.getValue()).longValue()));
                        }
                        Intrinsics.l("recentReviewsDialogViewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new dcs(new hhs(this, (byte) 4), (byte) 1));
        this.x = new g7(uosVar.b(x3s.class), new a3k(xvhVarA, (byte) 20), function1, new a3k(xvhVarA, (byte) 21));
    }

    @Override // defpackage.rht
    public final void A(View view) {
        view.getClass();
        T();
    }

    public final ihs c0() {
        return (ihs) this.t.getValue();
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
        isg.J(this);
        fyd fydVar = (fyd) z68.c(layoutInflater, R.layout.fragment_recording_review_edit_bottomsheet, viewGroup, false);
        fydVar.s.setHint(Html.fromHtml(getText(R.string.save_flow_review_hint).toString(), 63));
        fydVar.s(this);
        fydVar.u(this);
        fydVar.w(c0());
        fydVar.v((x3s) this.x.getValue());
        fydVar.u.getPaint().setUnderlineText(true);
        ComposeView composeView = fydVar.t;
        if (composeView != null) {
            composeView.setContent(new gh5(true, -1361475637, new f8q(this, (byte) 21)));
        }
        View view = fydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        g7 g7Var = this.u;
        float f = ((ecs) ((dfs) g7Var.getValue()).y.b.getValue()).u;
        String str = ((ecs) ((dfs) g7Var.getValue()).y.b.getValue()).v;
        c0().C6((qr0) this.w.getValue());
        if (!Intrinsics.b(f, (Float) c0().f.d()) || !str.equals(c0().g.d())) {
            q activity = getActivity();
            RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
            if (recordingDetailActivity != null) {
                recordingDetailActivity.W(new ghs(this, (byte) 1));
            }
            q activity2 = getActivity();
            RecordingDetailActivity recordingDetailActivity2 = activity2 instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity2 : null;
            if (recordingDetailActivity2 != null && !recordingDetailActivity2.getSupportFragmentManager().T()) {
                new ReviewConfirmationDialogFragment().b0(recordingDetailActivity2.getSupportFragmentManager(), "ReviewConfirmationDialogFragment");
            }
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        vnh vnhVarD0 = ln1.D0(c0().i, "RecordingReviewEditBottomSheet", null, null, new ghs(this, (byte) 0), 6);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner);
    }
}
