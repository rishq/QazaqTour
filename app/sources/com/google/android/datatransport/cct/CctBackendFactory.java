package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.dw6;
import defpackage.rb4;
import defpackage.rq00;
import defpackage.ss2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public rq00 create(dw6 dw6Var) {
        Context context = ((ss2) dw6Var).a;
        ss2 ss2Var = (ss2) dw6Var;
        return new rb4(context, ss2Var.b, ss2Var.c);
    }
}
