package com.qazaqtour.qazaqtour.ui.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import defpackage.go;
import defpackage.i94;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/dialog/ErrorDialog;", "Lcom/qazaqtour/qazaqtour/ui/dialog/BaseDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "legacy-shared-databinding"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ErrorDialog extends BaseDialogFragment implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        view.getClass();
        V(false, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.s = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        layoutInflater.getClass();
        i94 i94VarC = i94.c(layoutInflater, viewGroup);
        TextView textView = (TextView) i94VarC.c;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("ERROR_MESSAGE")) == null) {
            string = "";
        }
        textView.setText(string);
        ((DenaliButtonPrimaryMedium) i94VarC.d).setOnClickListener(new go(this, (byte) 12));
        LinearLayout linearLayoutA = i94VarC.a();
        linearLayoutA.getClass();
        return linearLayoutA;
    }
}
