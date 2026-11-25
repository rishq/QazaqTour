package com.qazaqtour.qazaqtour.ui.record.telemetry;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.dialog.BaseDialogFragment;
import com.qazaqtour.qazaqtour.ui.record.telemetry.RecordingTelemetryFragment;
import defpackage.al5;
import defpackage.b7s;
import defpackage.bis;
import defpackage.cn1;
import defpackage.djq;
import defpackage.edq;
import defpackage.egd;
import defpackage.ehn;
import defpackage.faj;
import defpackage.fl1;
import defpackage.g0r;
import defpackage.i94;
import defpackage.isg;
import defpackage.k7i;
import defpackage.kis;
import defpackage.l8i;
import defpackage.lis;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.njn;
import defpackage.pqg;
import defpackage.qgn;
import defpackage.r01;
import defpackage.tvu;
import defpackage.ucr;
import defpackage.un8;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vnh;
import defpackage.wnh;
import defpackage.x93;
import defpackage.xb;
import defpackage.y;
import defpackage.ycd;
import defpackage.zt9;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/record/telemetry/RecordingTelemetryFragment;", "Lcom/qazaqtour/qazaqtour/ui/dialog/BaseDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingTelemetryFragment extends BaseDialogFragment {
    public final v2y B;
    public final v2y C;
    public final v2y D;
    public faj u;
    public g0r v;
    public zt9 w;
    public final x93 x = x93.J(new lis());
    public final x93 y = x93.J(new lis());
    public final x93 z = x93.J(new lis());
    public final al5 A = new al5();
    public final fl1 E = new fl1(this, (byte) 6);

    public RecordingTelemetryFragment() {
        final byte b = 0;
        this.B = myh.b(new Function0(this) { // from class: iis
            public final /* synthetic */ RecordingTelemetryFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                RecordingTelemetryFragment recordingTelemetryFragment = this.c;
                switch (b2) {
                    case 0:
                        return recordingTelemetryFragment.getString(R.string.label_nodata);
                    case 1:
                        g0r g0rVar = recordingTelemetryFragment.v;
                        if (g0rVar != null) {
                            return Boolean.valueOf(g0rVar.e());
                        }
                        Intrinsics.l("preferencesManager");
                        throw null;
                    default:
                        g0r g0rVar2 = recordingTelemetryFragment.v;
                        if (g0rVar2 == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        Resources resources = g0rVar2.b;
                        String string = resources.getString(R.string.preference_key_coordinate_system);
                        string.getClass();
                        String string2 = resources.getString(R.string.preference_coordinates_decimal_degrees);
                        string2.getClass();
                        String string3 = g0rVar2.a.getString(string, string2);
                        string3.getClass();
                        return string3;
                }
            }
        });
        final byte b2 = 1;
        this.C = myh.b(new Function0(this) { // from class: iis
            public final /* synthetic */ RecordingTelemetryFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                RecordingTelemetryFragment recordingTelemetryFragment = this.c;
                switch (b3) {
                    case 0:
                        return recordingTelemetryFragment.getString(R.string.label_nodata);
                    case 1:
                        g0r g0rVar = recordingTelemetryFragment.v;
                        if (g0rVar != null) {
                            return Boolean.valueOf(g0rVar.e());
                        }
                        Intrinsics.l("preferencesManager");
                        throw null;
                    default:
                        g0r g0rVar2 = recordingTelemetryFragment.v;
                        if (g0rVar2 == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        Resources resources = g0rVar2.b;
                        String string = resources.getString(R.string.preference_key_coordinate_system);
                        string.getClass();
                        String string2 = resources.getString(R.string.preference_coordinates_decimal_degrees);
                        string2.getClass();
                        String string3 = g0rVar2.a.getString(string, string2);
                        string3.getClass();
                        return string3;
                }
            }
        });
        final byte b3 = 2;
        this.D = myh.b(new Function0(this) { // from class: iis
            public final /* synthetic */ RecordingTelemetryFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                RecordingTelemetryFragment recordingTelemetryFragment = this.c;
                switch (b4) {
                    case 0:
                        return recordingTelemetryFragment.getString(R.string.label_nodata);
                    case 1:
                        g0r g0rVar = recordingTelemetryFragment.v;
                        if (g0rVar != null) {
                            return Boolean.valueOf(g0rVar.e());
                        }
                        Intrinsics.l("preferencesManager");
                        throw null;
                    default:
                        g0r g0rVar2 = recordingTelemetryFragment.v;
                        if (g0rVar2 == null) {
                            Intrinsics.l("preferencesManager");
                            throw null;
                        }
                        Resources resources = g0rVar2.b;
                        String string = resources.getString(R.string.preference_key_coordinate_system);
                        string.getClass();
                        String string2 = resources.getString(R.string.preference_coordinates_decimal_degrees);
                        string2.getClass();
                        String string3 = g0rVar2.a.getString(string, string2);
                        string3.getClass();
                        return string3;
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int W() {
        return R.style.FullScreenDialog;
    }

    public final String c0() {
        return (String) this.B.getValue();
    }

    @Override // dagger.android.support.DaggerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        i94 i94VarF = i94.f(layoutInflater, viewGroup);
        kis kisVar = new kis();
        RecyclerView recyclerView = (RecyclerView) i94VarF.c;
        recyclerView.setAdapter(kisVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Toolbar toolbar = (Toolbar) i94VarF.d;
        toolbar.setNavigationOnClickListener(new edq(this, (byte) 12));
        bis bisVar = new bis(new pqg((Object) this, (byte) 25), (byte) 1);
        x93 x93Var = this.x;
        cn1.d0(x93Var, "source1 is null");
        x93 x93Var2 = this.y;
        cn1.d0(x93Var2, "source2 is null");
        x93 x93Var3 = this.z;
        cn1.d0(x93Var3, "source3 is null");
        ehn ehnVarW = qgn.j(new njn[]{x93Var, x93Var2, x93Var3}, new un8(bisVar, (byte) 16), egd.b).w(tvu.e);
        vnh vnhVar = new vnh(new b7s(new ucr(kisVar, HttpConstants.CR), HttpConstants.CR), cn1.g, cn1.e);
        ehnVarW.b(vnhVar);
        al5 al5Var = this.A;
        al5Var.getClass();
        al5Var.a(vnhVar);
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(toolbar);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.q(true);
            }
        }
        return i94VarF.a();
    }

    @Override // com.qazaqtour.qazaqtour.ui.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        q activity = getActivity();
        if (activity != null) {
            activity.unregisterReceiver(this.E);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        q activity = getActivity();
        if (activity != null) {
            activity.registerReceiver(this.E, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        }
        faj fajVar = this.u;
        if (fajVar == null) {
            Intrinsics.l("mapLocationObservable");
            throw null;
        }
        wnh wnhVarE0 = ln1.E0(fajVar.b("RecordingTelemetryFragment").q(tvu.a), "RecordingTelemetryFragment", new ucr(this, (byte) 14), 6);
        al5 al5Var = this.t;
        if (al5Var == null) {
            al5Var = new al5();
            this.t = al5Var;
        }
        al5Var.a(wnhVarE0);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        zt9 zt9Var = this.w;
        if (zt9Var == null) {
            Intrinsics.l("recorderStateUseCase");
            throw null;
        }
        ycd ycdVarT = zt9Var.t();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8Var, k7i.STARTED, ycdVarT, (Continuation) null, (Object) this, (byte) 5), 3);
        y.e("RecordingTelemetryFragment", "needsToUpdateCalorieInfoSubject");
        r01.e("Record Info", getActivity());
        r01.d("Record Info View", null);
    }
}
