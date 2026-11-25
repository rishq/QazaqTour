package defpackage;

import ch.qos.logback.classic.Level;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nkq {
    public final k98 a;

    public nkq(k98 k98Var) {
        this.a = k98Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ikq ikqVar, yk6 yk6Var) {
        jkq jkqVar;
        if (yk6Var instanceof jkq) {
            jkqVar = (jkq) yk6Var;
            int i = jkqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                jkqVar.k = i - Level.ALL_INT;
            } else {
                jkqVar = new jkq(this, yk6Var);
            }
        } else {
            jkqVar = new jkq(this, yk6Var);
        }
        Object obj = jkqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jkqVar.k;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                cbq cbqVar = new cbq((Object) ikqVar, continuation, (byte) 5);
                jkqVar.h = ikqVar;
                jkqVar.k = 1;
                if (jq6.x(k98Var, cbqVar, jkqVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ikqVar = jkqVar.h;
                hzg.W(obj);
            }
        } catch (IOException e) {
            y.b("PlusEducationTopicRepository", "Error writing " + ikqVar + " completion to dataStore", e);
        }
        return Unit.a;
    }

    public final xdd b() {
        ikq[] ikqVarArrValues = ikq.values();
        ArrayList arrayList = new ArrayList(ikqVarArrValues.length);
        byte b = 0;
        for (ikq ikqVar : ikqVarArrValues) {
            ikqVar.getClass();
            arrayList.add(new Pair(ikqVar, new d0r(rr4.l("plus_education_", ikqVar.getKey()))));
        }
        return new xdd(new d1o(this.a.getData(), arrayList, (byte) 17), new mkq(3, null, b), (byte) 1);
    }
}
