package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w01 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j39 c;

    public /* synthetic */ w01(j39 j39Var, byte b) {
        this.b = b;
        this.c = j39Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fX0;
        byte b = this.b;
        j39 j39Var = this.c;
        switch (b) {
            case 0:
                fX0 = j39Var.x0(125.0f);
                break;
            case 1:
                fX0 = j39Var.x0(100.0f);
                break;
            default:
                fX0 = j39Var.x0(125.0f);
                break;
        }
        return Float.valueOf(fX0);
    }
}
