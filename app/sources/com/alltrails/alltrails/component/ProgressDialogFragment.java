package com.alltrails.alltrails.component;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import com.alltrails.alltrails.ui.dialog.BaseDialogFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/component/ProgressDialogFragment;", "Lcom/alltrails/alltrails/ui/dialog/BaseDialogFragment;", "<init>", "()V", "legacy-shared-databinding"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ProgressDialogFragment extends BaseDialogFragment {
    @Override // com.alltrails.alltrails.ui.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        String string;
        ProgressDialog progressDialog = new ProgressDialog(requireContext());
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("KEY_MESSAGE")) == null) {
            string = "";
        }
        progressDialog.setMessage(string);
        Bundle arguments2 = getArguments();
        progressDialog.setCancelable(arguments2 != null ? arguments2.getBoolean("KEY_CANCELABLE") : false);
        Bundle arguments3 = getArguments();
        progressDialog.setCanceledOnTouchOutside(arguments3 != null ? arguments3.getBoolean("KEY_CANCELABLE") : false);
        return progressDialog;
    }
}
