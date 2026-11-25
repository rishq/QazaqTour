package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tnc {
    public final w7i a;
    public final hys b;
    public final pnc c;

    public tnc(w7i w7iVar, hys hysVar, pnc pncVar) {
        pncVar.getClass();
        this.a = w7iVar;
        this.b = hysVar;
        this.c = pncVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(npc npcVar, yk6 yk6Var) {
        rnc rncVar;
        hq00 hq00Var;
        String str;
        if (yk6Var instanceof rnc) {
            rncVar = (rnc) yk6Var;
            int i = rncVar.k;
            if ((i & Level.ALL_INT) != 0) {
                rncVar.k = i - Level.ALL_INT;
            } else {
                rncVar = new rnc(this, yk6Var);
            }
        } else {
            rncVar = new rnc(this, yk6Var);
        }
        Object objP = rncVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = rncVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objP);
            long j = npcVar.i;
            pnc pncVar = this.c;
            npc npcVar2 = (npc) ((Map) pncVar.a.getValue()).get(Long.valueOf(j));
            if (npcVar2 != null) {
                qyi qyiVar = npcVar2.e;
                kyi kyiVar = qyiVar instanceof kyi ? (kyi) qyiVar : null;
                if (kyiVar != null && (hq00Var = (hq00) kyiVar.a) != null && (str = hq00Var.a) != null && str.length() > 0) {
                    pncVar.a(npcVar);
                }
                return Unit.a;
            }
            long j2 = npcVar.i;
            rncVar.h = npcVar;
            rncVar.k = 1;
            objP = this.b.p(j2);
            if (objP == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            npcVar = rncVar.h;
            hzg.W(objP);
        }
        uq50.O(new ced(new ced(new nfd((ycd) objP, new cgu(new ea(2, continuation)), new v61(3, continuation, (byte) 7)), new mf9(this, npcVar, continuation, (byte) 20)), new snc((Object) this, (Object) npcVar, continuation, (byte) 0), (byte) 2), this.a);
        return Unit.a;
    }

    public final void b(npc npcVar) {
        b610 b610Var = npcVar.f;
        Continuation continuation = null;
        npc npcVarA = npc.a(npcVar, null, f9j.J(b610Var), false, 239);
        if (b610Var != b610.DisplayOriginalText) {
            this.c.a(npcVarA);
        } else {
            ln1.f0(this.a, null, null, new lfc((Object) this, (Object) npcVarA, continuation, (byte) 2), 3);
        }
    }
}
