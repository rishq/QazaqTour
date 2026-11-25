package com.alltrails.alltrails.ui.contentlist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.contentlist.SortMenuBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.cc6;
import defpackage.isw;
import defpackage.ksw;
import defpackage.myh;
import defpackage.v2y;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/SortMenuBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SortMenuBottomSheetDialogFragment extends BottomSheetDialogFragment {
    public final v2y r;
    public final v2y s;

    public SortMenuBottomSheetDialogFragment() {
        final byte b = 0;
        this.r = myh.b(new Function0(this) { // from class: hsw
            public final /* synthetic */ SortMenuBottomSheetDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                SortMenuBottomSheetDialogFragment sortMenuBottomSheetDialogFragment = this.c;
                switch (b2) {
                    case 0:
                        Bundle arguments = sortMenuBottomSheetDialogFragment.getArguments();
                        if (arguments != null) {
                            return (ksw) q6c.k(arguments, "arg:recently_added_initial_state", ksw.class);
                        }
                        return null;
                    default:
                        Bundle arguments2 = sortMenuBottomSheetDialogFragment.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("arg:show_downloaded_option", false));
                        }
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.s = myh.b(new Function0(this) { // from class: hsw
            public final /* synthetic */ SortMenuBottomSheetDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                SortMenuBottomSheetDialogFragment sortMenuBottomSheetDialogFragment = this.c;
                switch (b3) {
                    case 0:
                        Bundle arguments = sortMenuBottomSheetDialogFragment.getArguments();
                        if (arguments != null) {
                            return (ksw) q6c.k(arguments, "arg:recently_added_initial_state", ksw.class);
                        }
                        return null;
                    default:
                        Bundle arguments2 = sortMenuBottomSheetDialogFragment.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("arg:show_downloaded_option", false));
                        }
                        return null;
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        layoutInflater.getClass();
        int i2 = cc6.w;
        final cc6 cc6Var = (cc6) z68.c(layoutInflater, R.layout.content_list_bottomsheet_sort_menu, viewGroup, false);
        cc6Var.s(this);
        RadioGroup radioGroup = cc6Var.u;
        v2y v2yVar = this.r;
        ksw kswVar = (ksw) v2yVar.getValue();
        int i3 = kswVar == null ? -1 : isw.a[kswVar.ordinal()];
        if (i3 != 1) {
            i = i3 != 2 ? R.id.recentlyAddedButton : R.id.downloadedButton;
        } else {
            i = R.id.nameButton;
        }
        ksw kswVar2 = ksw.NAME;
        radioGroup.check(i);
        cc6Var.s.setVisibility(Intrinsics.f((Boolean) this.s.getValue(), Boolean.TRUE) ? 0 : 8);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: gsw
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i4) {
                jsw jswVar;
                radioGroup2.getClass();
                cc6 cc6Var2 = cc6Var;
                if (i4 == R.id.nameButton) {
                    cc6Var2.t.jumpDrawablesToCurrentState();
                } else if (i4 == R.id.downloadedButton) {
                    cc6Var2.s.jumpDrawablesToCurrentState();
                } else {
                    cc6Var2.v.jumpDrawablesToCurrentState();
                }
                SortMenuBottomSheetDialogFragment sortMenuBottomSheetDialogFragment = this;
                if (i4 == R.id.nameButton) {
                    ijf parentFragment = sortMenuBottomSheetDialogFragment.getParentFragment();
                    jswVar = parentFragment instanceof jsw ? (jsw) parentFragment : null;
                    if (jswVar != null) {
                        ((ContentListFragment) jswVar).h0(ksw.NAME);
                    }
                } else if (i4 == R.id.downloadedButton) {
                    ijf parentFragment2 = sortMenuBottomSheetDialogFragment.getParentFragment();
                    jswVar = parentFragment2 instanceof jsw ? (jsw) parentFragment2 : null;
                    if (jswVar != null) {
                        ((ContentListFragment) jswVar).h0(ksw.RECENTLY_DOWNLOADED);
                    }
                } else {
                    ijf parentFragment3 = sortMenuBottomSheetDialogFragment.getParentFragment();
                    jswVar = parentFragment3 instanceof jsw ? (jsw) parentFragment3 : null;
                    if (jswVar != null) {
                        ((ContentListFragment) jswVar).h0(ksw.RECENTLY_ADDED);
                    }
                }
                sortMenuBottomSheetDialogFragment.T();
            }
        });
        View view = cc6Var.d;
        view.getClass();
        return view;
    }
}
