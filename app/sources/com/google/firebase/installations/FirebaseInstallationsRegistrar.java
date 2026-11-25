package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.cmv;
import defpackage.ftr;
import defpackage.gy2;
import defpackage.hzg;
import defpackage.m3d;
import defpackage.n3d;
import defpackage.ng5;
import defpackage.p39;
import defpackage.rbc;
import defpackage.vlf;
import defpackage.wf5;
import defpackage.wlf;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.ze3;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static n3d lambda$getComponents$0(ng5 ng5Var) {
        return new m3d((a3d) ng5Var.get(a3d.class), ng5Var.e(wlf.class), (ExecutorService) ng5Var.c(new ftr(gy2.class, ExecutorService.class)), new cmv((Executor) ng5Var.c(new ftr(ze3.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarB = yf5.b(n3d.class);
        xf5VarB.a = LIBRARY_NAME;
        xf5VarB.a(p39.c(a3d.class));
        xf5VarB.a(p39.a(wlf.class));
        byte b = 0;
        xf5VarB.a(new p39(new ftr(gy2.class, ExecutorService.class), 1, 0));
        xf5VarB.a(new p39(new ftr(ze3.class, Executor.class), 1, 0));
        xf5VarB.f = new rbc((byte) 8);
        yf5 yf5VarB = xf5VarB.b();
        vlf vlfVar = new vlf(b);
        xf5 xf5VarB2 = yf5.b(vlf.class);
        xf5VarB2.e = true;
        xf5VarB2.f = new wf5(vlfVar, b);
        return Arrays.asList(yf5VarB, xf5VarB2.b(), hzg.m(LIBRARY_NAME, "18.0.0"));
    }
}
