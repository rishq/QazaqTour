package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.hzg;
import defpackage.ic0;
import defpackage.n6;
import defpackage.ng5;
import defpackage.nxa;
import defpackage.p39;
import defpackage.xf5;
import defpackage.yf5;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n6 lambda$getComponents$0(ng5 ng5Var) {
        return new n6((Context) ng5Var.get(Context.class), ng5Var.e(ic0.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarB = yf5.b(n6.class);
        xf5VarB.a = LIBRARY_NAME;
        xf5VarB.a(p39.c(Context.class));
        xf5VarB.a(p39.a(ic0.class));
        xf5VarB.f = new nxa();
        return Arrays.asList(xf5VarB.b(), hzg.m(LIBRARY_NAME, "21.1.1"));
    }
}
