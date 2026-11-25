package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w5s {
    public final oil a = uq50.f();
    public u5s b;

    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, blocks: (B:13:0x0029, B:32:0x006e, B:34:0x0075, B:35:0x007b), top: B:42:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c6s c6sVar, yk6 yk6Var) {
        v5s v5sVar;
        mil milVar;
        mil milVar2;
        Object z5sVar;
        a6s a6sVar;
        if (yk6Var instanceof v5s) {
            v5sVar = (v5s) yk6Var;
            int i = v5sVar.l;
            if ((i & Level.ALL_INT) != 0) {
                v5sVar.l = i - Level.ALL_INT;
            } else {
                v5sVar = new v5s(this, yk6Var);
            }
        } else {
            v5sVar = new v5s(this, yk6Var);
        }
        Object obj = v5sVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v5sVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                v5sVar.h = c6sVar;
                milVar = this.a;
                v5sVar.i = milVar;
                v5sVar.l = 1;
                if (milVar.a(v5sVar) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = v5sVar.i;
                try {
                    hzg.W(obj);
                    a6sVar = (a6s) obj;
                    if (a6sVar instanceof z5s) {
                        this.b = ((z5s) a6sVar).a;
                    }
                    z5sVar = (a6s) obj;
                    milVar = milVar2;
                    milVar.c(null);
                    return z5sVar;
                } catch (Throwable th) {
                    th = th;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = v5sVar.i;
            c6s c6sVar2 = v5sVar.h;
            hzg.W(obj);
            milVar = milVar3;
            c6sVar = c6sVar2;
            u5s u5sVar = this.b;
            if (u5sVar == null) {
                v5sVar.h = null;
                v5sVar.i = milVar;
                v5sVar.l = 2;
                Object objInvoke = c6sVar.invoke(v5sVar);
                if (objInvoke != vo6Var) {
                    mil milVar4 = milVar;
                    obj = objInvoke;
                    milVar2 = milVar4;
                    a6sVar = (a6s) obj;
                    if (a6sVar instanceof z5s) {
                        this.b = ((z5s) a6sVar).a;
                    }
                    z5sVar = (a6s) obj;
                    milVar = milVar2;
                }
                return vo6Var;
            }
            z5sVar = new z5s(u5sVar);
            milVar.c(null);
            return z5sVar;
        } catch (Throwable th2) {
            th = th2;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }
}
