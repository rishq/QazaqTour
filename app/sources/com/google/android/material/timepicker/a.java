package com.google.android.material.timepicker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public TimeModel a = new TimeModel(0);

    public final void a(int i) {
        TimeModel timeModel = this.a;
        timeModel.h = i >= 12 ? 1 : 0;
        timeModel.e = i;
    }

    public final void b(int i) {
        this.a.c(i);
    }

    public final void c(int i) {
        TimeModel timeModel = this.a;
        int i2 = timeModel.e;
        int i3 = timeModel.f;
        TimeModel timeModel2 = new TimeModel(i);
        this.a = timeModel2;
        timeModel2.c(i3);
        TimeModel timeModel3 = this.a;
        timeModel3.h = i2 >= 12 ? 1 : 0;
        timeModel3.e = i2;
    }
}
