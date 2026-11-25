package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.ftr;
import defpackage.gn8;
import defpackage.hzg;
import defpackage.js8;
import defpackage.n3d;
import defpackage.ng5;
import defpackage.o3d;
import defpackage.p39;
import defpackage.qq00;
import defpackage.rbc;
import defpackage.sq00;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.yhx;
import defpackage.ylf;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(ftr ftrVar, ng5 ng5Var) {
        a3d a3dVar = (a3d) ng5Var.get(a3d.class);
        if (ng5Var.get(o3d.class) == null) {
            return new FirebaseMessaging(a3dVar, null, ng5Var.e(js8.class), ng5Var.e(ylf.class), (n3d) ng5Var.get(n3d.class), ng5Var.b(ftrVar), (yhx) ng5Var.get(yhx.class));
        }
        rbc.f();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        ftr ftrVar = new ftr(qq00.class, sq00.class);
        xf5 xf5VarB = yf5.b(FirebaseMessaging.class);
        xf5VarB.a = LIBRARY_NAME;
        xf5VarB.a(p39.c(a3d.class));
        xf5VarB.a(new p39(0, 0, o3d.class));
        xf5VarB.a(p39.a(js8.class));
        xf5VarB.a(p39.a(ylf.class));
        xf5VarB.a(p39.c(n3d.class));
        xf5VarB.a(new p39(ftrVar, 0, 1));
        xf5VarB.a(p39.c(yhx.class));
        xf5VarB.f = new gn8(ftrVar, (byte) 1);
        xf5VarB.c(1);
        return Arrays.asList(xf5VarB.b(), hzg.m(LIBRARY_NAME, "24.1.0"));
    }
}
