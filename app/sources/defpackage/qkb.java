package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qkb {
    public final q3c a;
    public final g0k b;
    public final baw c;
    public final Map d;
    public final io6 e;
    public final acb f;
    public final acb g;

    public qkb(q3c q3cVar, g0k g0kVar, baw bawVar, LinkedHashMap linkedHashMap, io6 io6Var, acb acbVar, acb acbVar2) {
        q3cVar.getClass();
        g0kVar.getClass();
        bawVar.getClass();
        linkedHashMap.getClass();
        io6Var.getClass();
        this.a = q3cVar;
        this.b = g0kVar;
        this.c = bawVar;
        this.d = linkedHashMap;
        this.e = io6Var;
        this.f = acbVar;
        this.g = acbVar2;
    }

    public final void a(List list) {
        list.getClass();
        List listB = b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (!list.contains((qlo) obj)) {
                arrayList.add(obj);
            }
        }
        ln1.f0((to6) this.f.invoke(), this.e, null, new mf9(this, arrayList, null, (byte) 7), 2);
    }

    public final List b() {
        return this.a.c.R3();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0021 A[RETURN] */
    public final boolean c() {
        for (Object obj : b()) {
            if (((qlo) obj) == qlo.HeatmapOverlay) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        pkb pkbVar;
        if (yk6Var instanceof pkb) {
            pkbVar = (pkb) yk6Var;
            int i = pkbVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pkbVar.j = i - Level.ALL_INT;
            } else {
                pkbVar = new pkb(this, yk6Var);
            }
        } else {
            pkbVar = new pkb(this, yk6Var);
        }
        Object objL6 = pkbVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pkbVar.j;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objL6);
            pkbVar.j = 1;
            objL6 = this.a.L6(pkbVar);
            if (objL6 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objL6);
        }
        boolean zBooleanValue = ((Boolean) objL6).booleanValue();
        if ((!zBooleanValue || !c()) && (zBooleanValue || c())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
