package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ryf extends lwx implements a4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ int i;
    public /* synthetic */ List j;

    public ryf() {
        super(4, null);
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        ryf ryfVar = new ryf(4, (Continuation) obj4);
        ryfVar.h = zBooleanValue;
        ryfVar.i = iIntValue;
        ryfVar.j = (List) obj3;
        return ryfVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.h;
        int i = this.i;
        List list = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (!z) {
            return isg.H(new czc[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!((ewb) obj2).c.isEmpty()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i2 = 0;
        for (Object obj3 : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            ewb ewbVar = (ewb) obj3;
            arrayList2.add(new czc(i2, dpy.f(ewbVar.b), dpy.f(ewbVar.b), i2 == i));
            i2 = i3;
        }
        return isg.c0(arrayList2);
    }
}
