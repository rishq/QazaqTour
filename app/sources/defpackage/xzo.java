package defpackage;

import androidx.compose.runtime.b;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xzo {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;

    public xzo(int i, float f, h0p h0pVar) {
        this.b = h0pVar;
        this.c = b.b(i);
        this.d = b.a(f);
        this.f = new ozh(i, 30, 100);
    }

    public void a(dnv dnvVar) {
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ceh cehVar = (ceh) entry.getKey();
            vk6 vk6Var = (vk6) entry.getValue();
            if (vk6Var instanceof tk6) {
                cehVar.getClass();
                dnvVar.d(cehVar, ((tk6) vk6Var).b());
            } else {
                if (!(vk6Var instanceof uk6)) {
                    k530.a();
                    return;
                }
                dnvVar.e(cehVar, ((uk6) vk6Var).b());
            }
        }
        for (Map.Entry entry2 : ((Map) this.c).entrySet()) {
            ceh cehVar2 = (ceh) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                ceh cehVar3 = (ceh) entry3.getKey();
                egh eghVar = (egh) entry3.getValue();
                cehVar2.getClass();
                cehVar3.getClass();
                eghVar.getClass();
                dnvVar.b(cehVar2, cehVar3, eghVar);
            }
        }
        for (Map.Entry entry4 : ((Map) this.d).entrySet()) {
            ceh cehVar4 = (ceh) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            cehVar4.getClass();
            function1.getClass();
            p310.e(1, function1);
            dnvVar.f(cehVar4, function1);
        }
        for (Map.Entry entry5 : ((Map) this.f).entrySet()) {
            ceh cehVar5 = (ceh) entry5.getKey();
            Function1 function2 = (Function1) entry5.getValue();
            cehVar5.getClass();
            function2.getClass();
            p310.e(1, function2);
            dnvVar.c(cehVar5, function2);
        }
    }

    public egh b(ceh cehVar, List list) {
        list.getClass();
        vk6 vk6Var = (vk6) ((Map) this.b).get(cehVar);
        egh eghVarA = vk6Var != null ? vk6Var.a(list) : null;
        if (eghVarA instanceof egh) {
            return eghVarA;
        }
        return null;
    }

    public int c() {
        return ((hqw) this.c).g();
    }

    public float d() {
        return ((fqw) this.d).g();
    }

    public egh e(Object obj, ceh cehVar) {
        egh eghVar;
        cehVar.getClass();
        obj.getClass();
        if (cehVar.q(obj)) {
            Map map = (Map) ((Map) this.c).get(cehVar);
            if (map != null) {
                eghVar = (egh) map.get(tos.a.b(obj.getClass()));
            } else {
                eghVar = null;
            }
            egh eghVar2 = eghVar instanceof egh ? eghVar : null;
            if (eghVar2 != null) {
                return eghVar2;
            }
            Object obj2 = ((Map) this.d).get(cehVar);
            Function1 function1 = p310.f(1, obj2) ? (Function1) obj2 : null;
            if (function1 != null) {
                return (egh) function1.invoke(obj);
            }
        }
        return null;
    }

    public xzo(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        this.b = map;
        this.c = map2;
        this.d = map3;
        this.e = map4;
        this.f = map5;
        this.a = z;
    }
}
