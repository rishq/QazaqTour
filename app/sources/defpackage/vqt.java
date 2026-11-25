package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vqt extends p2e {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ vqt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        fragment.getClass();
        switch (b) {
            case 0:
                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 1, confirmationDialogFragment);
                confirmationDialogFragment.g0(fragment.getString(R.string.review_delete_confirmation_title));
                confirmationDialogFragment.c0(fragment.getString(R.string.review_delete_confirmation_message));
                confirmationDialogFragment.f0(fragment.getString(R.string.review_delete_confirmation_confirm_button));
                String string = fragment.getString(R.string.review_delete_confirmation_cancel_button);
                string.getClass();
                confirmationDialogFragment.d0(string);
                confirmationDialogFragment.u = new yuf(this, (byte) 17);
                confirmationDialogFragment.b0(fragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                break;
            default:
                d8j.S(fragment, (ppy) this.b);
                break;
        }
    }
}
