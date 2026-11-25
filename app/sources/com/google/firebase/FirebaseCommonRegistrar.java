package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a3d;
import defpackage.dnh;
import defpackage.ftr;
import defpackage.gn8;
import defpackage.gy2;
import defpackage.hn8;
import defpackage.hzg;
import defpackage.js8;
import defpackage.lr6;
import defpackage.p39;
import defpackage.rbc;
import defpackage.vlf;
import defpackage.vt2;
import defpackage.wlf;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.ylf;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        xf5 xf5VarB = yf5.b(js8.class);
        xf5VarB.a(new p39(2, 0, vt2.class));
        xf5VarB.f = new lr6((byte) 6);
        arrayList.add(xf5VarB.b());
        ftr ftrVar = new ftr(gy2.class, Executor.class);
        xf5 xf5Var = new xf5(hn8.class, wlf.class, ylf.class);
        xf5Var.a(p39.c(Context.class));
        xf5Var.a(p39.c(a3d.class));
        xf5Var.a(new p39(2, 0, vlf.class));
        xf5Var.a(new p39(1, 1, js8.class));
        xf5Var.a(new p39(ftrVar, 1, 0));
        xf5Var.f = new gn8(ftrVar, (byte) 0);
        arrayList.add(xf5Var.b());
        arrayList.add(hzg.m("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(hzg.m("fire-core", "21.0.0"));
        arrayList.add(hzg.m("device-name", a(Build.PRODUCT)));
        arrayList.add(hzg.m("device-model", a(Build.DEVICE)));
        arrayList.add(hzg.m("device-brand", a(Build.BRAND)));
        arrayList.add(hzg.s("android-target-sdk", new rbc((byte) 4)));
        arrayList.add(hzg.s("android-min-sdk", new rbc((byte) 5)));
        arrayList.add(hzg.s("android-platform", new rbc((byte) 6)));
        arrayList.add(hzg.s("android-installer", new rbc((byte) 7)));
        try {
            string = dnh.g.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(hzg.m("kotlin", string));
        }
        return arrayList;
    }
}
