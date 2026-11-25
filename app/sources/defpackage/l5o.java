package defpackage;

import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l5o implements jg4 {
    @Override // defpackage.jg4
    public final void a(Fragment fragment) {
        fragment.getClass();
        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", Level.TRACE_INT, confirmationDialogFragment);
        confirmationDialogFragment.g0(fragment.getString(R.string.recorder_load_map_failure_title));
        confirmationDialogFragment.c0(fragment.getString(R.string.recorder_load_map_failure_text));
        confirmationDialogFragment.f0(fragment.getString(R.string.button_ok));
        confirmationDialogFragment.b0(fragment.getParentFragmentManager(), "ConfirmationDialogFragment");
    }
}
