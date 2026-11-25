package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import defpackage.b8;
import defpackage.op4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends op4 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ TimeModel g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, TimeModel timeModel, byte b) {
        super(context, R.string.material_hour_selection);
        this.f = b;
        switch (b) {
            case 1:
                this.g = timeModel;
                super(context, R.string.material_minute_selection);
                break;
            default:
                this.g = timeModel;
                break;
        }
    }

    @Override // defpackage.op4, defpackage.m7
    public final void d(View view, b8 b8Var) {
        byte b = this.f;
        TimeModel timeModel = this.g;
        switch (b) {
            case 0:
                super.d(view, b8Var);
                b8Var.k(view.getResources().getString(R.string.material_hour_suffix, String.valueOf(timeModel.a())));
                break;
            default:
                super.d(view, b8Var);
                b8Var.k(view.getResources().getString(R.string.material_minute_suffix, String.valueOf(timeModel.f)));
                break;
        }
    }
}
