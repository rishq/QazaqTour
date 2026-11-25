package defpackage;

import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eto {
    public final gb1 a;
    public final o0p b;
    public final tb60 c = new tb60((byte) 15);
    public final tb60 d = new tb60((byte) 15);
    public final ycd e;

    public eto(gb1 gb1Var, o0p o0pVar, swf swfVar) {
        this.a = gb1Var;
        this.b = o0pVar;
        this.e = pgj.R(new qcm(swfVar, this, null, (byte) 19));
    }

    public static void b(eto etoVar) {
        etoVar.c.L(new vso(true, wso.d));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(w1p w1pVar, yk6 yk6Var) {
        zso zsoVar;
        if (yk6Var instanceof zso) {
            zsoVar = (zso) yk6Var;
            int i = zsoVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zsoVar.k = i - Level.ALL_INT;
            } else {
                zsoVar = new zso(this, yk6Var);
            }
        } else {
            zsoVar = new zso(this, yk6Var);
        }
        Object objInvoke = zsoVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zsoVar.k;
        if (i2 == 0) {
            hzg.W(objInvoke);
            gb1 gb1Var = this.a;
            zsoVar.h = w1pVar;
            zsoVar.k = 1;
            objInvoke = gb1Var.invoke(zsoVar);
            if (objInvoke == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w1pVar = zsoVar.h;
            hzg.W(objInvoke);
        }
        w1p w1pVar2 = (w1p) objInvoke;
        if (w1pVar2 == w1pVar) {
            k530.f("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
            return null;
        }
        Class<eto> cls = eto.class;
        w1pVar2.d(new hrm(0, this, cls, "invalidate", "invalidate()V", 0, (byte) 27));
        if (w1pVar != null) {
            hrm hrmVar = new hrm(0, this, cls, "invalidate", "invalidate()V", 0, (byte) 28);
            rc2 rc2Var = w1pVar.a;
            synchronized (((iyu) rc2Var.d)) {
                ((ArrayList) rc2Var.e).remove(hrmVar);
            }
        }
        if (w1pVar != null) {
            w1pVar.b();
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Generated new PagingSource " + w1pVar2, null);
        }
        return w1pVar2;
    }
}
