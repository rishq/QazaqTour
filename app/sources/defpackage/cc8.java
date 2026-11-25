package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cc8 extends w1p {
    public final hvt b;
    public final bvt c;
    public final m45 d;
    public final /* synthetic */ dc8 e;

    public cc8(hvt hvtVar, dc8 dc8Var, bvt bvtVar, String[] strArr) {
        this.e = dc8Var;
        this.b = hvtVar;
        this.c = bvtVar;
        q31 q31Var = new q31(3, this, cc8.class, "convertRows", "convertRows(Landroidx/room/RoomRawQuery;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5);
        m45 m45Var = new m45();
        m45Var.b = strArr;
        m45Var.c = this;
        m45Var.d = q31Var;
        bvt bvtVar2 = this.c;
        m45Var.e = bvtVar2;
        m45Var.f = this.b;
        m45Var.g = new AtomicInteger(-1);
        m45Var.h = new AtomicBoolean(false);
        m45Var.i = ln1.f0(bvtVar2.j(), null, null, new j45(m45Var, null, (byte) 0), 3);
        d(new in3(m45Var, (byte) 9));
        this.d = m45Var;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        Integer num = x1pVar.b;
        if (num != null) {
            return Integer.valueOf(Math.max(0, num.intValue() - (x1pVar.c.d / 2)));
        }
        return null;
    }

    @Override // defpackage.w1p
    public final Object c(r1p r1pVar, yk6 yk6Var) {
        return this.d.q(r1pVar, yk6Var);
    }
}
