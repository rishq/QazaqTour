package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gfs implements cgs {
    public final /* synthetic */ byte a;

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                RecordingEditFragment recordingEditFragment = (RecordingEditFragment) fragment;
                recordingEditFragment.getClass();
                Intent intent = new Intent();
                intent.putExtra("RECORDING_EDIT_RESULT_KEY", yfs.b);
                recordingEditFragment.requireActivity().setResult(-1, intent);
                recordingEditFragment.requireActivity().finish();
                break;
            default:
                RecordingEditFragment recordingEditFragment2 = (RecordingEditFragment) fragment;
                recordingEditFragment2.getClass();
                RecordingEditActivity recordingEditActivityA0 = recordingEditFragment2.a0();
                if (recordingEditActivityA0.getSupportFragmentManager().F("ConfirmationDialogFragment") == null) {
                    String quantityString = recordingEditActivityA0.getResources().getQuantityString(R.plurals.message_delete_track_confirmation, 1, 1);
                    quantityString.getClass();
                    ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                    Bundle bundle = new Bundle(5);
                    bundle.putInt("KEY_CONFIRMATION_ACTION_CODE", 2);
                    confirmationDialogFragment.setArguments(bundle);
                    confirmationDialogFragment.c0(quantityString);
                    confirmationDialogFragment.f0(recordingEditActivityA0.getString(R.string.button_ok));
                    String string = recordingEditActivityA0.getString(R.string.button_cancel);
                    string.getClass();
                    confirmationDialogFragment.d0(string);
                    confirmationDialogFragment.u = new xrm(recordingEditActivityA0, confirmationDialogFragment, (byte) 1);
                    confirmationDialogFragment.b0(recordingEditActivityA0.getSupportFragmentManager(), "ConfirmationDialogFragment");
                }
                break;
        }
    }
}
