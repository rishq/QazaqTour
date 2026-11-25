package defpackage;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.classic.Level;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sb3 {
    public final ofy a;

    public sb3(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(Context context, Intent intent, yk6 yk6Var) {
        qb3 qb3Var;
        if (yk6Var instanceof qb3) {
            qb3Var = (qb3) yk6Var;
            int i = qb3Var.j;
            if ((i & Level.ALL_INT) != 0) {
                qb3Var.j = i - Level.ALL_INT;
            } else {
                qb3Var = new qb3(this, yk6Var);
            }
        } else {
            qb3Var = new qb3(this, yk6Var);
        }
        Object objY = qb3Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qb3Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objY);
                ect ectVar = gct.c;
                p1 p1Var = new p1((Object) this, (Object) intent, (Object) context, (Continuation) null, (byte) 14);
                qb3Var.j = 1;
                objY = isi.Y(10000L, p1Var, qb3Var);
                if (objY == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objY);
            }
            Pair pair = (Pair) objY;
            ect ectVar2 = gct.c;
            return pair;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }
}
