package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p1e implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tuc c;

    public /* synthetic */ p1e(tuc tucVar, byte b) {
        this.b = b;
        this.c = tucVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        tuc tucVar = this.c;
        switch (b) {
            case 0:
                z36 z36Var = (z36) obj;
                z36Var.getClass();
                zz5 zz5Var = (zz5) tucVar.c;
                if (z36Var.b instanceof g16) {
                    zz5Var.c.b("community_sync_facebook", true);
                }
                if (z36Var.a instanceof g16) {
                    zz5Var.c.b("community_sync_facebook", true);
                }
                return Boolean.valueOf(z36Var.a());
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool.booleanValue() ? qgn.u(new nyi()) : eo1.o(new qin(s9j.x((i710) tucVar.d, new eig(false, (byte) 3), ((cdo) tucVar.b).d()), new k8c(new m1e((byte) 2), (byte) 21), (byte) 0));
        }
    }
}
