package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lqe implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b40 c;

    public /* synthetic */ lqe(b40 b40Var, byte b) {
        this.b = b;
        this.c = b40Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        b40 b40Var = this.c;
        switch (b) {
            case 0:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                return new m5k(b40Var, b40Var2);
            case 1:
                ((Throwable) obj).getClass();
                return new m5k(b40Var, null);
            default:
                b40 b40Var3 = (b40) obj;
                b40Var3.getClass();
                return Boolean.valueOf(b40Var3.getRemoteId() == b40Var.getRemoteId());
        }
    }
}
