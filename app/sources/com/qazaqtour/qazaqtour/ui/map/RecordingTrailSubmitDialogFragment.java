package com.qazaqtour.qazaqtour.ui.map;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliLinkPrimarySmall;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.edq;
import defpackage.ei;
import defpackage.eu;
import defpackage.h7z;
import defpackage.ijf;
import defpackage.jk;
import defpackage.k530;
import defpackage.v39;
import defpackage.y;
import defpackage.yb00;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/RecordingTrailSubmitDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class RecordingTrailSubmitDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Window window;
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_recording_title_dialog, viewGroup, false);
        int i = R.id.trailNameDialogCancelButton;
        DenaliLinkPrimarySmall denaliLinkPrimarySmall = (DenaliLinkPrimarySmall) h7z.a(viewInflate, R.id.trailNameDialogCancelButton);
        if (denaliLinkPrimarySmall != null) {
            i = R.id.trailNameDialogEditText;
            TextInputEditText textInputEditText = (TextInputEditText) h7z.a(viewInflate, R.id.trailNameDialogEditText);
            if (textInputEditText != null) {
                i = R.id.trailNameDialogInputField;
                if (((TextInputLayout) h7z.a(viewInflate, R.id.trailNameDialogInputField)) != null) {
                    i = R.id.trailNameDialogSaveButton;
                    DenaliLinkPrimarySmall denaliLinkPrimarySmall2 = (DenaliLinkPrimarySmall) h7z.a(viewInflate, R.id.trailNameDialogSaveButton);
                    if (denaliLinkPrimarySmall2 != null) {
                        i = R.id.trailNameDialogTitle;
                        if (((TextView) h7z.a(viewInflate, R.id.trailNameDialogTitle)) != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                            ei eiVar = new ei(constraintLayout, denaliLinkPrimarySmall, textInputEditText, denaliLinkPrimarySmall2);
                            Bundle arguments = getArguments();
                            if (arguments == null || (string = arguments.getString("starting_input_key")) == null) {
                                string = "";
                            }
                            textInputEditText.setText(new SpannableStringBuilder(string));
                            denaliLinkPrimarySmall.setOnClickListener(new edq(this, HttpConstants.CR));
                            denaliLinkPrimarySmall2.setOnClickListener(new eu(eiVar, this, HttpConstants.CR));
                            textInputEditText.requestFocus();
                            Dialog dialog = this.m;
                            if (dialog != null && (window = dialog.getWindow()) != null) {
                                window.setSoftInputMode(5);
                            }
                            return constraintLayout;
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        ijf parentFragment = getParentFragment();
        if ((parentFragment instanceof yb00 ? (yb00) parentFragment : null) != null) {
            y.a("RecordingTrailSubmitDialogFragment", "dispatching dismiss to targetFragment");
        }
        jk activity = getActivity();
        if ((activity instanceof yb00 ? (yb00) activity : null) != null) {
            y.a("RecordingTrailSubmitDialogFragment", "dispatching dismiss to activity");
        }
    }
}
