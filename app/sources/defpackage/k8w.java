package defpackage;

import android.os.Build;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k8w {
    public final q2h a;
    public final aq8 b;

    public k8w(q2h q2hVar, g0r g0rVar, gwp gwpVar) {
        q2hVar.getClass();
        g0rVar.getClass();
        this.a = q2hVar;
        this.b = new aq8(gwpVar.b.getPermissionString(), wl6.d, g0rVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        j8w j8wVar;
        if (yk6Var instanceof j8w) {
            j8wVar = (j8w) yk6Var;
            int i = j8wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                j8wVar.j = i - Level.ALL_INT;
            } else {
                j8wVar = new j8w(this, yk6Var);
            }
        } else {
            j8wVar = new j8w(this, yk6Var);
        }
        Object objA = j8wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j8wVar.j;
        boolean z = false;
        if (i2 == 0) {
            hzg.W(objA);
            if (Build.VERSION.SDK_INT >= 33) {
                j8wVar.j = 1;
                objA = this.a.a(j8wVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        if (!((Boolean) objA).booleanValue() && !this.b.a()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
