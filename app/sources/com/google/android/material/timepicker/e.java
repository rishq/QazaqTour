package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import defpackage.npy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends npy {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.npy, android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                TimeModel timeModel = ((h) obj).c;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        timeModel.c(0);
                    } else {
                        timeModel.c(Integer.parseInt(editable.toString()));
                    }
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case 1:
                TimeModel timeModel2 = ((h) obj).c;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        timeModel2.b(0);
                    } else {
                        timeModel2.b(Integer.parseInt(editable.toString()));
                    }
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            default:
                boolean zIsEmpty = TextUtils.isEmpty(editable);
                ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) obj;
                Chip chip = chipTextInputComboView.b;
                if (!zIsEmpty) {
                    Resources resources = chipTextInputComboView.getResources();
                    Parcelable.Creator<TimeModel> creator = TimeModel.CREATOR;
                    chip.setText(String.format(resources.getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt(String.valueOf(editable)))));
                } else {
                    Resources resources2 = chipTextInputComboView.getResources();
                    Parcelable.Creator<TimeModel> creator2 = TimeModel.CREATOR;
                    chip.setText(String.format(resources2.getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt("00"))));
                }
                break;
        }
    }
}
