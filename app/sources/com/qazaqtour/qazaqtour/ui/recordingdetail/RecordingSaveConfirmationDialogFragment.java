package com.qazaqtour.qazaqtour.ui.recordingdetail;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment;
import defpackage.kkg;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/recordingdetail/RecordingSaveConfirmationDialogFragment;", "Lcom/qazaqtour/informativealertdialog/InformativeAlertDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingSaveConfirmationDialogFragment extends InformativeAlertDialogFragment {
    public static final kkg w = new kkg(R.drawable.illustration_denali_bird, R.string.recording_confirmation_headline, Integer.valueOf(R.string.recording_confirmation_message), 56);
    public final boolean v;

    public RecordingSaveConfirmationDialogFragment() {
        super(w, "RecordingSaveConfirmationDialogFragment");
        this.v = true;
    }

    @Override // com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getV() {
        return this.v;
    }
}
