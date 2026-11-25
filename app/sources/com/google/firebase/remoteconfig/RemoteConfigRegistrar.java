package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.czs;
import defpackage.ftr;
import defpackage.gn8;
import defpackage.hzg;
import defpackage.i4d;
import defpackage.ic0;
import defpackage.n3d;
import defpackage.n6;
import defpackage.ng5;
import defpackage.p39;
import defpackage.v2d;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.ze3;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static czs lambda$getComponents$0(ftr ftrVar, ng5 ng5Var) {
        v2d v2dVar;
        Context context = (Context) ng5Var.get(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ng5Var.c(ftrVar);
        a3d a3dVar = (a3d) ng5Var.get(a3d.class);
        n3d n3dVar = (n3d) ng5Var.get(n3d.class);
        n6 n6Var = (n6) ng5Var.get(n6.class);
        synchronized (n6Var) {
            try {
                if (!n6Var.a.containsKey("frc")) {
                    n6Var.a.put("frc", new v2d(n6Var.b));
                }
                v2dVar = (v2d) n6Var.a.get("frc");
            } catch (Throwable th) {
                throw th;
            }
        }
        return new czs(context, scheduledExecutorService, a3dVar, n3dVar, v2dVar, ng5Var.e(ic0.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        ftr ftrVar = new ftr(ze3.class, ScheduledExecutorService.class);
        xf5 xf5Var = new xf5(czs.class, i4d.class);
        xf5Var.a = LIBRARY_NAME;
        xf5Var.a(p39.c(Context.class));
        xf5Var.a(new p39(ftrVar, 1, 0));
        xf5Var.a(p39.c(a3d.class));
        xf5Var.a(p39.c(n3d.class));
        xf5Var.a(p39.c(n6.class));
        xf5Var.a(p39.a(ic0.class));
        xf5Var.f = new gn8(ftrVar, (byte) 3);
        xf5Var.c(2);
        return Arrays.asList(xf5Var.b(), hzg.m(LIBRARY_NAME, "22.0.1"));
    }
}
