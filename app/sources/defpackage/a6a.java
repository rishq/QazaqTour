package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a6a {
    public final h6a a;
    public final Function1 b;

    public a6a(h6a h6aVar, Function1 function1) {
        h6aVar.getClass();
        this.a = h6aVar;
        this.b = function1;
    }

    public final void a(rk5 rk5Var, int i) {
        int i2;
        a6a a6aVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-686502280);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Activity activity = (Activity) wceVar.n(s3j.a);
            m7i lifecycle = ((l8i) wceVar.n(s5j.a)).getLifecycle();
            boolean zJ = wceVar.j(lifecycle) | ((i2 & 14) == 4) | wceVar.j(activity);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                a6aVar = this;
                t36 t36Var = new t36((Object) lifecycle, (Object) a6aVar, (Object) activity, (Continuation) null, (byte) 24);
                wceVar.R0(t36Var);
                objO0 = t36Var;
            } else {
                a6aVar = this;
            }
            isg.l(a6aVar.a, activity, lifecycle, (Function2) objO0, wceVar);
        } else {
            a6aVar = this;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(a6aVar, i, (byte) 12);
        }
    }

    public final void b(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-610798498);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        byte b = 0;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            jlx jlxVar = ((t5a) wceVar.n(u5a.a)).b;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (z || objO0 == pk5Var) {
                k5a k5aVar = new k5a(function1, b2);
                wceVar.R0(k5aVar);
                obj = k5aVar;
            }
            Function1 function2 = (Function1) obj;
            function2.getClass();
            wj wjVar = new wj((byte) 5);
            boolean zH = wceVar.h(function2);
            Object objO1 = wceVar.o0();
            Object obj2 = objO1;
            if (zH || objO1 == pk5Var) {
                k5a k5aVar2 = new k5a(function2, (byte) 7);
                wceVar.R0(k5aVar2);
                obj2 = k5aVar2;
            }
            foj fojVarT = nh60.t(wjVar, (Function1) obj2, wceVar, 0);
            boolean z2 = ((((wceVar.j(fojVarT) ? 1 : 0) | ((i2 & SyslogConstants.LOG_ALERT) != 32 ? (byte) 0 : (byte) 1)) | (wceVar.j(jlxVar) ? 1 : 0)) == true ? 1 : 0) | (wceVar.j(context) ? 1 : 0);
            Object objO2 = wceVar.o0();
            if (z2 != 0 || objO2 == pk5Var) {
                s36 s36Var = new s36((Object) this, (Object) fojVarT, (Object) jlxVar, (Object) context, (Continuation) null, (byte) 10);
                wceVar.R0(s36Var);
                objO2 = s36Var;
            }
            isg.k(wceVar, this.a, (Function2) objO2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z5a(this, function1, i, b);
        }
    }

    public final void c(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1007261161);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            baw bawVar = ((t5a) wceVar.n(u5a.a)).a;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            foj fojVarV = q2j.V(function1, wceVar, i2 & 14);
            boolean zJ = wceVar.j(fojVarV) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(bawVar) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                s36 s36Var = new s36((Object) this, (Object) fojVarV, (Object) bawVar, (Object) context, (Continuation) null, (byte) 11);
                wceVar.R0(s36Var);
                objO0 = s36Var;
            }
            isg.k(wceVar, this.a, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z5a(this, function1, i, b);
        }
    }

    public final void d(Object obj) {
        this.b.invoke(obj);
    }
}
