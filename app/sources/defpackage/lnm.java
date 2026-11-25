package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lnm extends lwx implements a4e {
    public /* synthetic */ List h;
    public /* synthetic */ qnd i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ qnm k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lnm(qnm qnmVar, Continuation continuation) {
        super(4, continuation);
        this.k = qnmVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        lnm lnmVar = new lnm(this.k, (Continuation) obj4);
        lnmVar.h = (List) obj;
        lnmVar.i = (qnd) obj2;
        lnmVar.j = zBooleanValue;
        return lnmVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        zel zelVar;
        ouq ouqVar;
        List list = this.h;
        qnd qndVar = this.i;
        boolean z = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Integer num = qndVar != null ? new Integer(qndVar.b) : null;
        Integer num2 = qndVar != null ? new Integer(qndVar.b) : null;
        if (list == null || list.size() <= 1) {
            zelVar = zel.d;
        } else {
            List<gnm> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (gnm gnmVar : list2) {
                int i = gnmVar.a;
                tfg tfgVarG = isg.G(gnmVar.c);
                wbv wbvVar = gnmVar.b;
                int i2 = wbvVar == null ? -1 : jnm.a[wbvVar.ordinal()];
                if (i2 == -1 || i2 == 1) {
                    ouqVar = ouq.ROUTE_LINE;
                } else if (i2 == 2) {
                    ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_1;
                } else if (i2 == 3) {
                    ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_2;
                } else if (i2 == 4) {
                    ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_3;
                } else {
                    if (i2 != 5) {
                        k530.a();
                        return null;
                    }
                    ouqVar = ouq.ROUTE_LINE_CUSTOM_ROUTE_4;
                }
                arrayList.add(new y2u(i, tfgVarG, ouqVar, num2 != null && gnmVar.a == num2.intValue()));
            }
            zelVar = new zel(isg.c0(CollectionsKt.B0(arrayList, new lff((byte) 29))), true);
        }
        return new knm(list, num, z, zelVar);
    }
}
