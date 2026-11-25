package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ldrq;", "Lbl20;", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class drq extends bl20 {
    public final wpq c;
    public final long d;
    public final g1s e;

    public drq(spu spuVar, wpq wpqVar) {
        spuVar.getClass();
        wpqVar.getClass();
        this.c = wpqVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.d = ((Number) objH).longValue();
        this.e = oo3.U(new cgu(new tqg(this, continuation, (byte) 17)), a930.G(this), new t4x(0L, Long.MAX_VALUE), grq.a);
    }

    public static irq C6(List list, pmq pmqVar) {
        Integer num;
        int iIntValue = (pmqVar == null || (num = pmqVar.a) == null) ? 0 : num.intValue();
        List listF0 = CollectionsKt.F0(iIntValue, list);
        long size = list.size();
        hrq hrqVar = null;
        hrqVar = null;
        String str = pmqVar != null ? pmqVar.b : null;
        Object objW = CollectionsKt.W(iIntValue, list);
        if (str != null && objW != null) {
            ilq ilqVar = (ilq) objW;
            hrqVar = new hrq(ilqVar.i ? Long.valueOf(ilqVar.a) : null, swi.N(ilqVar.d), str);
        }
        return new irq(listF0, size, hrqVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        yqq yqqVar;
        if (yk6Var instanceof yqq) {
            yqqVar = (yqq) yk6Var;
            int i = yqqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yqqVar.j = i - Level.ALL_INT;
            } else {
                yqqVar = new yqq(this, yk6Var);
            }
        } else {
            yqqVar = new yqq(this, yk6Var);
        }
        Object objB = yqqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yqqVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            yqqVar.j = 1;
            objB = ((hmq) this.c).b(this.d, yqqVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        vpq vpqVar = (vpq) objB;
        if (vpqVar != null) {
            byte b = 6;
            if (vpqVar instanceof upq) {
                upq upqVar = (upq) vpqVar;
                return C6(CollectionsKt.B0(upqVar.a, new y0o(b)), upqVar.b);
            }
            if (vpqVar instanceof rpq) {
                rpq rpqVar = (rpq) vpqVar;
                return C6(CollectionsKt.B0(rpqVar.a, new y0o(b)), rpqVar.b);
            }
            if ((vpqVar instanceof qpq) || (vpqVar instanceof spq)) {
                return frq.a;
            }
        }
        k530.a();
        return null;
    }
}
