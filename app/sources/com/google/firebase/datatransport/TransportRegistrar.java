package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.br00;
import defpackage.ftr;
import defpackage.hs3;
import defpackage.hzg;
import defpackage.m6i;
import defpackage.ng5;
import defpackage.p39;
import defpackage.qfu;
import defpackage.qq00;
import defpackage.sq00;
import defpackage.xf5;
import defpackage.yf5;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sq00 lambda$getComponents$0(ng5 ng5Var) {
        br00.b((Context) ng5Var.get(Context.class));
        return br00.a().c(hs3.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sq00 lambda$getComponents$1(ng5 ng5Var) {
        br00.b((Context) ng5Var.get(Context.class));
        return br00.a().c(hs3.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sq00 lambda$getComponents$2(ng5 ng5Var) {
        br00.b((Context) ng5Var.get(Context.class));
        return br00.a().c(hs3.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarB = yf5.b(sq00.class);
        xf5VarB.a = LIBRARY_NAME;
        xf5VarB.a(p39.c(Context.class));
        xf5VarB.f = new qfu((byte) 24);
        yf5 yf5VarB = xf5VarB.b();
        xf5 xf5VarA = yf5.a(new ftr(m6i.class, sq00.class));
        xf5VarA.a(p39.c(Context.class));
        xf5VarA.f = new qfu((byte) 25);
        yf5 yf5VarB2 = xf5VarA.b();
        xf5 xf5VarA2 = yf5.a(new ftr(qq00.class, sq00.class));
        xf5VarA2.a(p39.c(Context.class));
        xf5VarA2.f = new qfu((byte) 26);
        return Arrays.asList(yf5VarB, yf5VarB2, xf5VarA2.b(), hzg.m(LIBRARY_NAME, "19.0.0"));
    }
}
