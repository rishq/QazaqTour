package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.cn1;
import defpackage.dwx;
import defpackage.dxa;
import defpackage.hzg;
import defpackage.ic0;
import defpackage.je50;
import defpackage.lc0;
import defpackage.ng5;
import defpackage.og9;
import defpackage.p39;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.yhx;
import defpackage.zgx;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static ic0 lambda$getComponents$0(ng5 ng5Var) {
        a3d a3dVar = (a3d) ng5Var.get(a3d.class);
        Context context = (Context) ng5Var.get(Context.class);
        yhx yhxVar = (yhx) ng5Var.get(yhx.class);
        cn1.x(a3dVar);
        cn1.x(context);
        cn1.x(yhxVar);
        cn1.x(context.getApplicationContext());
        if (lc0.c == null) {
            synchronized (lc0.class) {
                try {
                    if (lc0.c == null) {
                        Bundle bundle = new Bundle(1);
                        a3dVar.a();
                        if ("[DEFAULT]".equals(a3dVar.b)) {
                            ((dxa) yhxVar).a(new og9((byte) 3), new dwx());
                            bundle.putBoolean("dataCollectionDefaultEnabled", a3dVar.h());
                        }
                        lc0.c = new lc0(je50.e(context, null, null, null, bundle).d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc0.c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarB = yf5.b(ic0.class);
        xf5VarB.a(p39.c(a3d.class));
        xf5VarB.a(p39.c(Context.class));
        xf5VarB.a(p39.c(yhx.class));
        xf5VarB.f = new zgx((byte) 8);
        xf5VarB.c(2);
        return Arrays.asList(xf5VarB.b(), hzg.m("fire-analytics", "22.1.2"));
    }
}
