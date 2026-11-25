package com.qazaqtour.qazaqtour.ui.recordingdetail.splits;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.ei;
import defpackage.g0r;
import defpackage.isg;
import defpackage.ln1;
import defpackage.myh;
import defpackage.qop;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.wbl;
import defpackage.zm5;
import defpackage.zxw;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/recordingdetail/splits/SplitsBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SplitsBottomSheetFragment extends BottomSheetDialogFragment {
    public g0r r;
    public final v2y s;
    public final v2y t;

    public SplitsBottomSheetFragment() {
        final byte b = 0;
        this.s = myh.b(new Function0(this) { // from class: cyw
            public final /* synthetic */ SplitsBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zE;
                byte b2 = b;
                SplitsBottomSheetFragment splitsBottomSheetFragment = this.c;
                switch (b2) {
                    case 0:
                        g0r g0rVar = splitsBottomSheetFragment.r;
                        if (g0rVar == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        zE = g0rVar.e();
                        break;
                        break;
                    default:
                        g0r g0rVar2 = splitsBottomSheetFragment.r;
                        if (g0rVar2 == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        zE = g0rVar2.a();
                        break;
                        break;
                }
                return Boolean.valueOf(zE);
            }
        });
        final byte b2 = 1;
        this.t = myh.b(new Function0(this) { // from class: cyw
            public final /* synthetic */ SplitsBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zE;
                byte b3 = b2;
                SplitsBottomSheetFragment splitsBottomSheetFragment = this.c;
                switch (b3) {
                    case 0:
                        g0r g0rVar = splitsBottomSheetFragment.r;
                        if (g0rVar == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        zE = g0rVar.e();
                        break;
                        break;
                    default:
                        g0r g0rVar2 = splitsBottomSheetFragment.r;
                        if (g0rVar2 == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        zE = g0rVar2.a();
                        break;
                        break;
                }
                return Boolean.valueOf(zE);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        layoutInflater.getClass();
        ei eiVarC = ei.c(layoutInflater, viewGroup);
        zm5 zm5Var = new zm5();
        ((RecyclerView) eiVarC.c).setAdapter(zm5Var);
        v2y v2yVar = this.s;
        boolean zBooleanValue = ((Boolean) v2yVar.getValue()).booleanValue();
        v2y v2yVar2 = this.t;
        qop qopVar = new qop(zBooleanValue, ((Boolean) v2yVar2.getValue()).booleanValue());
        zxw zxwVar = new zxw(((Boolean) v2yVar.getValue()).booleanValue(), ((Boolean) v2yVar2.getValue()).booleanValue());
        q activity = getActivity();
        RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
        if (recordingDetailActivity == null) {
            throw new Throwable("activity must be RecordingDetailMapProvider");
        }
        ut3.l0(ln1.D0(ln1.R(recordingDetailActivity.K()), "SplitsBottomSheetFragment", null, null, new wbl(zm5Var, zxwVar, qopVar, this, (byte) 19), 6), this);
        return eiVarC.b();
    }
}
