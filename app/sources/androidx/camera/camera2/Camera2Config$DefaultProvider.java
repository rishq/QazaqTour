package androidx.camera.camera2;

import defpackage.a04;
import defpackage.ebo;
import defpackage.er2;
import defpackage.o54;
import defpackage.p54;
import defpackage.q54;
import defpackage.yz3;
import defpackage.zgl;
import defpackage.zz3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class Camera2Config$DefaultProvider implements p54 {
    @Override // defpackage.p54
    public q54 getCameraXConfig() {
        yz3 yz3Var = new yz3();
        zz3 zz3Var = new zz3();
        a04 a04Var = new a04();
        o54 o54Var = new o54();
        er2 er2Var = q54.c;
        zgl zglVar = o54Var.b;
        zglVar.n(er2Var, yz3Var);
        zglVar.n(q54.d, zz3Var);
        zglVar.n(q54.e, a04Var);
        zglVar.n(q54.m, 0);
        zglVar.n(q54.n, Boolean.TRUE);
        return new q54(ebo.i(zglVar));
    }
}
