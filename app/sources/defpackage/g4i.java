package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g4i {
    public final yif a;

    public g4i(yif yifVar) {
        yifVar.getClass();
        this.a = yifVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        f4i f4iVar;
        if (yk6Var instanceof f4i) {
            f4iVar = (f4i) yk6Var;
            int i = f4iVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f4iVar.j = i - Level.ALL_INT;
            } else {
                f4iVar = new f4i(this, yk6Var);
            }
        } else {
            f4iVar = new f4i(this, yk6Var);
        }
        Object objB = f4iVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f4iVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            afe afeVar = afe.b;
            f4iVar.j = 1;
            objB = ((zif) this.a).b(afeVar, f4iVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return new c4i(new bpy(R.string.explore_offline_null_state_body_free), new bpy(R.string.explore_offline_null_state_cta_free), ((Boolean) objB).booleanValue());
    }
}
