package com.alltrails.ui.alerts.compose;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import com.alltrails.denali.compose.dialog.ComposeToastHost;
import com.alltrails.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import defpackage.f2i;
import defpackage.m710;
import defpackage.myh;
import defpackage.s810;
import defpackage.u810;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/ui/alerts/compose/UiAlertSnackbarDialogFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeToastHost;", "<init>", "()V", "u810", "ui-alerts-compose"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UiAlertSnackbarDialogFragment extends ComposeToastHost {
    public static final u810 y = new u810();
    public Function1 t = new m710(7);
    public Function1 u = new m710(8);
    public final xvh v;
    public final s810 w;
    public final s810 x;

    /* JADX WARN: Type inference failed for: r0v4, types: [s810] */
    /* JADX WARN: Type inference failed for: r0v5, types: [s810] */
    public UiAlertSnackbarDialogFragment() {
        final byte b = 0;
        this.v = myh.a(f2i.NONE, new Function0(this) { // from class: s810
            public final /* synthetic */ UiAlertSnackbarDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = this.c;
                switch (b2) {
                    case 0:
                        Bundle arguments = uiAlertSnackbarDialogFragment.getArguments();
                        if (arguments != null) {
                            return (UiAlert$Parameters) w7.l(arguments, "UiAlertSnackbarDialogFragment:parameters", UiAlert$Parameters.class);
                        }
                        return null;
                    case 1:
                        uiAlertSnackbarDialogFragment.t.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                    default:
                        uiAlertSnackbarDialogFragment.u.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                }
            }
        });
        final byte b2 = 1;
        this.w = new Function0(this) { // from class: s810
            public final /* synthetic */ UiAlertSnackbarDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = this.c;
                switch (b3) {
                    case 0:
                        Bundle arguments = uiAlertSnackbarDialogFragment.getArguments();
                        if (arguments != null) {
                            return (UiAlert$Parameters) w7.l(arguments, "UiAlertSnackbarDialogFragment:parameters", UiAlert$Parameters.class);
                        }
                        return null;
                    case 1:
                        uiAlertSnackbarDialogFragment.t.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                    default:
                        uiAlertSnackbarDialogFragment.u.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                }
            }
        };
        final byte b3 = 2;
        this.x = new Function0(this) { // from class: s810
            public final /* synthetic */ UiAlertSnackbarDialogFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = this.c;
                switch (b4) {
                    case 0:
                        Bundle arguments = uiAlertSnackbarDialogFragment.getArguments();
                        if (arguments != null) {
                            return (UiAlert$Parameters) w7.l(arguments, "UiAlertSnackbarDialogFragment:parameters", UiAlert$Parameters.class);
                        }
                        return null;
                    case 1:
                        uiAlertSnackbarDialogFragment.t.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                    default:
                        uiAlertSnackbarDialogFragment.u.invoke((UiAlert$Parameters) uiAlertSnackbarDialogFragment.v.getValue());
                        return Unit.a;
                }
            }
        };
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final boolean f0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("is_full_screen");
        }
        return false;
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeToastHost
    public final Function0 g0() {
        return this.w;
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeToastHost
    public final Function0 h0() {
        return this.x;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.t = new m710((byte) 9);
        this.u = new m710((byte) 10);
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (!f0() || (dialog = this.m) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }
}
