package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsFragment;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsSuccessfulFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1t extends p2e {
    public static final a1t b = new a1t(0);
    public static final a1t c = new a1t(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ a1t(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                RemoveContactsFragment removeContactsFragment = (RemoveContactsFragment) fragment;
                removeContactsFragment.getClass();
                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 4, confirmationDialogFragment);
                confirmationDialogFragment.g0(removeContactsFragment.getString(R.string.contact_settings_remove_are_you_sure));
                confirmationDialogFragment.c0(removeContactsFragment.getString(R.string.contact_settings_remove_description));
                confirmationDialogFragment.f0(removeContactsFragment.getString(R.string.contact_settings_yes));
                String string = removeContactsFragment.getString(R.string.button_cancel);
                string.getClass();
                confirmationDialogFragment.d0(string);
                confirmationDialogFragment.u = new ymg(removeContactsFragment, (byte) 17);
                confirmationDialogFragment.b0(removeContactsFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                break;
            default:
                RemoveContactsFragment removeContactsFragment2 = (RemoveContactsFragment) fragment;
                removeContactsFragment2.getClass();
                new RemoveContactsSuccessfulFragment().b0(removeContactsFragment2.getChildFragmentManager(), "ContactUploadSuccessfulFragment");
                break;
        }
    }
}
