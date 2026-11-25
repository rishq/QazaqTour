package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uqh {
    public final byte a;
    public final long b;
    public final Function1 c;
    public final Function2 d;
    public final mj6 e;
    public final AtomicBoolean f;
    public final oil g;
    public final LinkedHashMap h;

    /* JADX WARN: Multi-variable type inference failed */
    public uqh(int i, long j, io6 io6Var, Function1 function1, Function2 function2) {
        io6Var.getClass();
        this.a = i;
        this.b = j;
        this.c = function1;
        this.d = function2;
        this.e = al6.J(io6Var);
        this.f = new AtomicBoolean(false);
        this.g = uq50.f();
        this.h = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080 A[Catch: all -> 0x0091, LOOP:0: B:26:0x007a->B:28:0x0080, LOOP_END, TryCatch #0 {all -> 0x0091, blocks: (B:25:0x0064, B:26:0x007a, B:28:0x0080, B:31:0x0093), top: B:45:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[LOOP:1: B:33:0x00a3->B:35:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(yk6 yk6Var) {
        tqh tqhVar;
        oil oilVar;
        boolean zIsEmpty;
        List<Map.Entry> list;
        LinkedHashMap linkedHashMap = this.h;
        if (yk6Var instanceof tqh) {
            tqhVar = (tqh) yk6Var;
            int i = tqhVar.k;
            if ((i & Level.ALL_INT) != 0) {
                tqhVar.k = i - Level.ALL_INT;
            } else {
                tqhVar = new tqh(this, yk6Var);
            }
        } else {
            tqhVar = new tqh(this, yk6Var);
        }
        Object obj = tqhVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tqhVar.k;
        AtomicBoolean atomicBoolean = this.f;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                tqhVar.k = 1;
                if (cn1.J(this.b, tqhVar) != vo6Var) {
                }
                return vo6Var;
            }
            return Unit.a;
        }
        if (i2 == 1) {
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = tqhVar.h;
            hzg.W(obj);
        }
        try {
            Set setEntrySet = linkedHashMap.entrySet();
            setEntrySet.getClass();
            List<Map.Entry> listF0 = CollectionsKt.F0(this.a, setEntrySet);
            for (Map.Entry entry : listF0) {
                entry.getClass();
                linkedHashMap.remove(entry.getKey());
            }
            zIsEmpty = linkedHashMap.isEmpty();
            oilVar.c(null);
            list = listF0;
            for (Map.Entry entry2 : list) {
                entry2.getClass();
                this.d.invoke(entry2.getKey(), entry2.getValue());
            }
            if (list.size() > 0) {
                this.c.invoke(new Integer(list.size()));
            }
            if (!zIsEmpty) {
                ln1.f0(this.e, null, null, new h2f(this, continuation, (byte) 18), 3);
            }
            return Unit.a;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
        atomicBoolean.set(false);
        oil oilVar2 = this.g;
        tqhVar.h = oilVar2;
        tqhVar.k = 2;
        if (oilVar2.a(tqhVar) != vo6Var) {
            oilVar = oilVar2;
            Set setEntrySet2 = linkedHashMap.entrySet();
            setEntrySet2.getClass();
            List<Map.Entry> listF1 = CollectionsKt.F0(this.a, setEntrySet2);
            while (r2.hasNext()) {
                entry.getClass();
                linkedHashMap.remove(entry.getKey());
            }
            zIsEmpty = linkedHashMap.isEmpty();
            oilVar.c(null);
            list = listF1;
            while (r1.hasNext()) {
                entry2.getClass();
                this.d.invoke(entry2.getKey(), entry2.getValue());
            }
            if (list.size() > 0) {
                this.c.invoke(new Integer(list.size()));
            }
            if (!zIsEmpty) {
                ln1.f0(this.e, null, null, new h2f(this, continuation, (byte) 18), 3);
            }
            return Unit.a;
        }
        return vo6Var;
    }
}
