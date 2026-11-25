package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pgg extends lwx implements y3e {
    public /* synthetic */ Map h;
    public /* synthetic */ Map i;

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        pgg pggVar = new pgg(3, (Continuation) obj3);
        pggVar.h = (Map) obj;
        pggVar.i = (Map) obj2;
        return pggVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vn9 vn9Var;
        Map map = this.h;
        Map map2 = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            long jM35unboximpl = ((b40.c) entry.getKey()).m35unboximpl();
            vn9 vn9Var2 = (vn9) entry.getValue();
            pm9 pm9Var = (pm9) map.get(b40.c.m29boximpl(jM35unboximpl));
            if (pm9Var == null || (vn9Var = pm9Var.b) == null) {
                vn9Var = un9.a;
            }
            linkedHashMap.put(key, new pm9(vn9Var, vn9Var2));
        }
        return linkedHashMap;
    }
}
