package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x01 implements npw {
    public final /* synthetic */ e21 a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ w01 c;

    public x01(e21 e21Var, Function1 function1, w01 w01Var) {
        this.a = e21Var;
        this.b = function1;
        this.c = w01Var;
    }

    @Override // defpackage.npw
    public final float a(float f) {
        e21 e21Var = this.a;
        float fH = e21Var.h();
        Object objG = j62.G(e21Var.d(), fH, f, this.b, this.c);
        if (!((Boolean) e21Var.a.invoke(objG)).booleanValue()) {
            objG = ((nqw) e21Var.h).getValue();
        }
        return e21Var.d().e(objG) - fH;
    }

    @Override // defpackage.npw
    public final float b(float f, float f2) {
        return 0.0f;
    }
}
