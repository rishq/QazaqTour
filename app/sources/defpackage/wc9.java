package defpackage;

import android.view.View;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wc9 implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public ConfirmationDialogFragment c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                ConfirmationDialogFragment confirmationDialogFragment = this.c;
                confirmationDialogFragment.getClass();
                view.getClass();
                hu5 hu5Var = confirmationDialogFragment.u;
                if (hu5Var != null) {
                    if (confirmationDialogFragment.w == null) {
                        Intrinsics.l("viewModel");
                        throw null;
                    }
                    hu5Var.Q();
                }
                confirmationDialogFragment.V(false, false);
                return;
            case 1:
                ConfirmationDialogFragment confirmationDialogFragment2 = this.c;
                confirmationDialogFragment2.getClass();
                view.getClass();
                hu5 hu5Var2 = confirmationDialogFragment2.u;
                if (hu5Var2 != null) {
                    if (confirmationDialogFragment2.w == null) {
                        Intrinsics.l("viewModel");
                        throw null;
                    }
                    hu5Var2.e0();
                }
                confirmationDialogFragment2.V(false, false);
                return;
            default:
                ConfirmationDialogFragment confirmationDialogFragment3 = this.c;
                confirmationDialogFragment3.getClass();
                view.getClass();
                hu5 hu5Var3 = confirmationDialogFragment3.u;
                if (hu5Var3 != null) {
                    if (confirmationDialogFragment3.w == null) {
                        Intrinsics.l("viewModel");
                        throw null;
                    }
                    hu5Var3.p0();
                }
                confirmationDialogFragment3.V(false, false);
                return;
        }
    }
}
