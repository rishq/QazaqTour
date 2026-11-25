package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ TimePickerView b;

    public i(TimePickerView timePickerView) {
        this.b = timePickerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        MaterialTimePicker materialTimePicker = this.b.y;
        if (materialTimePicker == null) {
            return false;
        }
        materialTimePicker.K = 1;
        materialTimePicker.f0(materialTimePicker.I);
        h hVar = materialTimePicker.y;
        ChipTextInputComboView chipTextInputComboView = hVar.f;
        TimeModel timeModel = hVar.c;
        chipTextInputComboView.setChecked(timeModel.g == 12);
        hVar.g.setChecked(timeModel.g == 10);
        return true;
    }
}
