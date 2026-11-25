package defpackage;

import android.util.Log;
import ch.qos.logback.classic.Level;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wrv implements urv {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final a3d a;
    public final n3d b;
    public final ltv c;
    public final n030 d;
    public final CoroutineContext e;

    public wrv(a3d a3dVar, n3d n3dVar, ltv ltvVar, n030 n030Var, CoroutineContext coroutineContext) {
        a3dVar.getClass();
        n3dVar.getClass();
        ltvVar.getClass();
        coroutineContext.getClass();
        this.a = a3dVar;
        this.b = n3dVar;
        this.c = ltvVar;
        this.d = n030Var;
        this.e = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        vrv vrvVar;
        if (yk6Var instanceof vrv) {
            vrvVar = (vrv) yk6Var;
            int i = vrvVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vrvVar.k = i - Level.ALL_INT;
            } else {
                vrvVar = new vrv(this, yk6Var);
            }
        } else {
            vrvVar = new vrv(this, yk6Var);
        }
        Object obj = vrvVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vrvVar.k;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            hzg.W(obj);
            Log.d("SessionFirelogPublisher", "Data Collection is enabled for at least one Subscriber");
            vrvVar.h = this;
            vrvVar.k = 1;
            if (this.c.b(vrvVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = vrvVar.h;
            hzg.W(obj);
        }
        ltv ltvVar = this.c;
        Boolean boolR = ltvVar.a.r();
        if (boolR != null) {
            zBooleanValue = boolR.booleanValue();
        } else {
            Boolean boolA = ltvVar.b.a();
            if (boolA != null) {
                zBooleanValue = boolA.booleanValue();
            }
        }
        if (!zBooleanValue) {
            Log.d("SessionFirelogPublisher", "Sessions SDK disabled. Events will not be sent.");
            return Boolean.FALSE;
        }
        if (f <= this.c.a()) {
            return Boolean.TRUE;
        }
        Log.d("SessionFirelogPublisher", "Sessions SDK has dropped this session due to sampling.");
        return Boolean.FALSE;
    }
}
