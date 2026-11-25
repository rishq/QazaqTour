package com.google.firebase.ktx;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a0t;
import defpackage.e0t;
import defpackage.elv;
import defpackage.fa10;
import defpackage.ftr;
import defpackage.gsv;
import defpackage.gy2;
import defpackage.io6;
import defpackage.iz4;
import defpackage.j9i;
import defpackage.p39;
import defpackage.v39;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.ze3;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lyf5;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@v39
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarA = yf5.a(new ftr(gy2.class, io6.class));
        xf5VarA.a(new p39(new ftr(gy2.class, Executor.class), 1, 0));
        xf5VarA.f = a0t.h;
        yf5 yf5VarB = xf5VarA.b();
        xf5 xf5VarA2 = yf5.a(new ftr(j9i.class, io6.class));
        xf5VarA2.a(new p39(new ftr(j9i.class, Executor.class), 1, 0));
        xf5VarA2.f = e0t.i;
        yf5 yf5VarB2 = xf5VarA2.b();
        xf5 xf5VarA3 = yf5.a(new ftr(ze3.class, io6.class));
        xf5VarA3.a(new p39(new ftr(ze3.class, Executor.class), 1, 0));
        xf5VarA3.f = elv.h;
        yf5 yf5VarB3 = xf5VarA3.b();
        xf5 xf5VarA4 = yf5.a(new ftr(fa10.class, io6.class));
        xf5VarA4.a(new p39(new ftr(fa10.class, Executor.class), 1, 0));
        xf5VarA4.f = gsv.j;
        return iz4.j(yf5VarB, yf5VarB2, yf5VarB3, xf5VarA4.b());
    }
}
