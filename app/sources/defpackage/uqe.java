package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uqe {
    public final k8r a;

    public uqe(k8r k8rVar) {
        k8rVar.getClass();
        this.a = k8rVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(h40 h40Var, yk6 yk6Var) {
        tqe tqeVar;
        if (yk6Var instanceof tqe) {
            tqeVar = (tqe) yk6Var;
            int i = tqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tqeVar.j = i - Level.ALL_INT;
            } else {
                tqeVar = new tqe(this, yk6Var);
            }
        } else {
            tqeVar = new tqe(this, yk6Var);
        }
        Object objF = tqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tqeVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            PrivacyPreferenceType.Map map = new PrivacyPreferenceType.Map(h40Var.b);
            tqeVar.j = 1;
            objF = this.a.f(map, tqeVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return ((s7r) objF).a;
    }
}
