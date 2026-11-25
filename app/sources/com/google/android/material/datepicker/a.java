package com.google.android.material.datepicker;

import android.os.Bundle;
import defpackage.da20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final long e = da20.a(Month.b(1900, 0).g);
    public static final long f = da20.a(Month.b(2100, 11).g);
    public Long c;
    public long a = e;
    public long b = f;
    public CalendarConstraints.DateValidator d = new DateValidatorPointForward(Long.MIN_VALUE);

    public final CalendarConstraints a() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.d);
        Month monthC = Month.c(this.a);
        Month monthC2 = Month.c(this.b);
        CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = this.c;
        return new CalendarConstraints(monthC, monthC2, dateValidator, l == null ? null : Month.c(l.longValue()));
    }
}
