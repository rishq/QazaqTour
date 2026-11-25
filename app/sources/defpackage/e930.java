package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e930 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ ne20 d;

    public /* synthetic */ e930(add addVar, ne20 ne20Var, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = ne20Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        d930 d930Var;
        h930 h930Var;
        byte b = this.b;
        add addVar = this.c;
        ne20 ne20Var = this.d;
        switch (b) {
            case 0:
                if (continuation instanceof d930) {
                    d930Var = (d930) continuation;
                    int i = d930Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        d930Var.i = i - Level.ALL_INT;
                    } else {
                        d930Var = new d930(this, continuation);
                    }
                } else {
                    d930Var = new d930(this, continuation);
                }
                Object obj2 = d930Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = d930Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    u830 u830Var = (u830) obj;
                    nn9 nn9VarQ = u830Var != null ? ne20.q(u830Var) : null;
                    tfj.c(((ofy) ne20Var.d).a(), "WorkManagerParkDownloadStatusRepository", "Work info: " + (u830Var != null ? u830Var.b : null) + ", download: " + nn9VarQ, null, 12);
                    d930Var.i = 1;
                    if (addVar.emit(nn9VarQ, d930Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof h930) {
                    h930Var = (h930) continuation;
                    int i3 = h930Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        h930Var.i = i3 - Level.ALL_INT;
                    } else {
                        h930Var = new h930(this, continuation);
                    }
                } else {
                    h930Var = new h930(this, continuation);
                }
                Object obj3 = h930Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = h930Var.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    List list = (List) obj;
                    list.getClass();
                    ArrayList<u830> arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        u830 u830Var2 = (u830) obj4;
                        u830Var2.getClass();
                        if (ne20.l(u830Var2) != null) {
                            arrayList.add(obj4);
                        }
                    }
                    int iA = rjk.a(jz4.q(10, arrayList));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (u830 u830Var3 : arrayList) {
                        u830Var3.getClass();
                        q6p q6pVarL = ne20.l(u830Var3);
                        q6pVarL.getClass();
                        nn9 nn9VarQ2 = ne20.q(u830Var3);
                        tfj.c(((ofy) ne20Var.d).a(), "WorkManagerParkDownloadStatusRepository", "Work info: " + u830Var3.b + ", download state: " + nn9VarQ2, null, 12);
                        linkedHashMap.put(q6pVarL, nn9VarQ2);
                    }
                    h930Var.i = 1;
                    if (addVar.emit(linkedHashMap, h930Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
