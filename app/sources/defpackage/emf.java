package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class emf {
    public static final float a;

    static {
        y29 y29Var = y29.a;
        a = y29.C;
    }

    public static final void a(tfg tfgVar, Object obj, Function1 function1, bpy bpyVar, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-374787343);
        int i2 = 16384;
        int i3 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(obj) ? 32 : 16) | (wceVar.h(bpyVar) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ki7(uhlVar, (byte) 29);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            int i4 = ok6.a;
            nk6 nk6Var = nk6.a;
            wceVar.F0(606632707);
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (Object obj2 : tfgVar.b) {
                cpy cpyVar = (cpy) function1.invoke(obj2);
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.t;
                if (!Intrinsics.f(obj2, obj)) {
                    bx8Var = null;
                }
                bx8 bx8Var2 = bx8Var;
                int i5 = i3;
                boolean zJ = ((i5 & 57344) == i2) | wceVar.j(obj2);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new ijd(function0, function2, obj2, (byte) 6);
                    wceVar.R0(objO2);
                }
                arrayList.add(new bk6(cpyVar, null, null, null, null, null, bx8Var2, null, (Function0) objO2, 446));
                i3 = i5;
                i2 = 16384;
            }
            wceVar.w(false);
            nk6Var.a(isg.G(new dk6(0, isg.c0(arrayList))), o7lVar, null, new hzk(a), uhlVar, function0, szr.K(368356385, wceVar, new kk7(bpyVar, uhlVar, function1, obj)), wceVar, ((i3 >> 12) & SyslogConstants.LOG_ALERT) | 1794048, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(tfgVar, obj, function1, bpyVar, function2, o7lVar, i, (byte) 11);
        }
    }
}
