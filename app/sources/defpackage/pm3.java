package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pm3 extends v4e implements y3e {
    public static final pm3 b = new pm3(3, sm3.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        sm3 sm3Var = (sm3) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sm3.e;
        sm3Var.getClass();
        if (obj3 == um3.l) {
            obj3 = new qh4(sm3Var.m());
        }
        return new sh4(obj3);
    }
}
