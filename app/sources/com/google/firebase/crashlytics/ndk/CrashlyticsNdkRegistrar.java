package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.bq6;
import defpackage.hzg;
import defpackage.p39;
import defpackage.xf5;
import defpackage.yf5;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xf5 xf5VarB = yf5.b(bq6.class);
        xf5VarB.a = "fire-cls-ndk";
        xf5VarB.a(p39.c(Context.class));
        xf5VarB.f = new a();
        xf5VarB.c(2);
        return Arrays.asList(xf5VarB.b(), hzg.m("fire-cls-ndk", "19.2.1"));
    }
}
