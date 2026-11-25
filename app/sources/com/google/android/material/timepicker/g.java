package com.google.android.material.timepicker;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h) obj).c.e(i == R.id.material_clock_period_pm_button ? 1 : 0);
                break;
            default:
                int i2 = i == R.id.material_clock_period_pm_button ? 1 : 0;
                c cVar = ((TimePickerView) obj).w;
                if (cVar != null && z) {
                    cVar.c.e(i2);
                    break;
                }
                break;
        }
    }
}
