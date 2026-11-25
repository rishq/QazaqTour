package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class phg implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uz5 c;

    public /* synthetic */ phg(uz5 uz5Var, byte b) {
        this.b = b;
        this.c = uz5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b;
        byte b2 = this.b;
        uz5 uz5Var = this.c;
        i56 i56Var = (i56) obj;
        switch (b2) {
            case 0:
                i56Var.getClass();
                if (i56Var instanceof h56) {
                    return new g36(new kyi(i56Var), uz5Var);
                }
                if (i56Var instanceof g56) {
                    return new g36(new myi(((g56) i56Var).a), uz5Var);
                }
                k530.a();
                return null;
            default:
                i56Var.getClass();
                if (i56Var instanceof h56) {
                    b = 0;
                } else {
                    b = i56Var instanceof g56 ? (byte) 1 : (byte) -2;
                }
                if (b == 0) {
                    return new g36(new kyi(i56Var), uz5Var);
                }
                if (b == 1) {
                    return new g36(new myi(((g56) i56Var).a), uz5Var);
                }
                k530.a();
                return null;
        }
    }
}
