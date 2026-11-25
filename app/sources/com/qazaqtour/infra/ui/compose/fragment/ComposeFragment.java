package com.qazaqtour.infra.ui.compose.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import dagger.android.support.DaggerFragment;
import defpackage.el20;
import defpackage.gh5;
import defpackage.isg;
import defpackage.ofy;
import defpackage.rk5;
import defpackage.vlf;
import defpackage.zi5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lel20;", "viewModelFactory", "Lel20;", "getViewModelFactory", "()Lel20;", "setViewModelFactory", "(Lel20;)V", "Lofy;", "telemetry", "Lofy;", "getTelemetry", "()Lofy;", "setTelemetry", "(Lofy;)V", "infra-ui-compose"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class ComposeFragment extends DaggerFragment {
    public static final int $stable = 8;
    public ofy telemetry;
    public el20 viewModelFactory;

    public abstract void Content(rk5 rk5Var, int i);

    public final ofy getTelemetry() {
        ofy ofyVar = this.telemetry;
        if (ofyVar != null) {
            return ofyVar;
        }
        Intrinsics.l("telemetry");
        throw null;
    }

    public final el20 getViewModelFactory() {
        el20 el20Var = this.viewModelFactory;
        if (el20Var != null) {
            return el20Var;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        inflater.getClass();
        Log.d("ComposeFragment", getClass().getSimpleName());
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -122069581, new zi5((Object) this, (byte) 0)));
        return composeView;
    }

    public final void setTelemetry(ofy ofyVar) {
        ofyVar.getClass();
        this.telemetry = ofyVar;
    }

    public final void setViewModelFactory(el20 el20Var) {
        el20Var.getClass();
        this.viewModelFactory = el20Var;
    }
}
