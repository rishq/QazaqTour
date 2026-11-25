package defpackage;

import android.view.View;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.ui.dialog.ChoosePhotoTypeDialog;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ll4 implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ChoosePhotoTypeDialog c;

    public /* synthetic */ ll4(ChoosePhotoTypeDialog choosePhotoTypeDialog, byte b) {
        this.b = b;
        this.c = choosePhotoTypeDialog;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ijf targetFragment;
        byte b = this.b;
        ChoosePhotoTypeDialog choosePhotoTypeDialog = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                q activity = choosePhotoTypeDialog.getActivity();
                if (activity instanceof z13) {
                    z13 z13Var = (z13) activity;
                    if (!z13Var.g || z13Var.isFinishing()) {
                    }
                } else if (activity == null) {
                }
                if (!choosePhotoTypeDialog.isDetached()) {
                    ijf targetFragment2 = choosePhotoTypeDialog.getTargetFragment();
                    if (targetFragment2 instanceof ml4) {
                        BasePhotoUploadFragment basePhotoUploadFragment = (BasePhotoUploadFragment) ((ml4) targetFragment2);
                        basePhotoUploadFragment.getClass();
                        p9q.H(basePhotoUploadFragment, false);
                    }
                    choosePhotoTypeDialog.V(false, false);
                }
                break;
            default:
                q activity2 = choosePhotoTypeDialog.getActivity();
                if (activity2 instanceof z13) {
                    z13 z13Var2 = (z13) activity2;
                    if (z13Var2.g && !z13Var2.isFinishing()) {
                        if (!choosePhotoTypeDialog.isDetached() && (targetFragment = choosePhotoTypeDialog.getTargetFragment()) != null && (targetFragment instanceof ml4)) {
                            ((BasePhotoUploadFragment) ((ml4) targetFragment)).d0();
                        }
                    }
                } else if (activity2 != null) {
                    if (!choosePhotoTypeDialog.isDetached()) {
                        ((BasePhotoUploadFragment) ((ml4) targetFragment)).d0();
                    }
                }
                choosePhotoTypeDialog.V(false, false);
                break;
        }
    }
}
