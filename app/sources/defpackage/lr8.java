package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lr8 {
    public static final fwq a;

    static {
        a = new fwq((30 & 1) == 0, true, true, pav.Inherit, true);
    }

    public static final void a(qjy qjyVar, djy djyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1904307118);
        byte b = 2;
        int i2 = (wceVar.h(qjyVar) ? 4 : 2) | i | (wceVar.j(djyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.F0(-1009482584);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            wceVar.w(false);
            boolean zJ = wceVar.j(djyVar) | ((i2 & 14) == 4) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new gd8(djyVar, context, qjyVar, b);
                wceVar.R0(objO0);
            }
            lj6.b(null, null, (Function1) objO0, wceVar, 0, 3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(qjyVar, djyVar, i, (byte) 10);
        }
    }

    public static final void b(final int i, final long j, rk5 rk5Var, final int i2) {
        final int i3;
        int i4;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (wceVar.f(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.g(j) ? 32 : 16;
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = ((i4 & 14) == 4) | wceVar.h(context);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                wceVar.R0(objO0);
            }
            int iIntValue = ((Number) objO0).intValue();
            if (iIntValue == -1) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 1;
                function2 = new Function2() { // from class: kr8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).intValue();
                        switch (b2) {
                            case 0:
                                lr8.b(i3, j, rk5Var2, p45.i0(i2 | 1));
                                break;
                            default:
                                lr8.b(i3, j, rk5Var2, p45.i0(i2 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                b2p b2pVarO0 = cn3.o0(iIntValue, wceVar, 0);
                boolean z = (i4 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = j == 16 ? null : new ee3(j, 5);
                    wceVar.R0(objO1);
                }
                rj3.a(al6.w0(phw.n(l7l.b, kj6.e), b2pVarO0, null, ofj.h, 0.0f, (wz4) objO1, 22), wceVar, 0);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 0;
            function2 = new Function2() { // from class: kr8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).intValue();
                    switch (b3) {
                        case 0:
                            lr8.b(i, j, rk5Var2, p45.i0(i2 | 1));
                            break;
                        default:
                            lr8.b(i, j, rk5Var2, p45.i0(i2 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void c(qjy qjyVar, ejy ejyVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(qjyVar) : wceVar.j(qjyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(ejyVar) : wceVar.j(ejyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.h(ejyVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new eoj(new xi50(new bp5((Object) ejyVar, (Object) function0, (byte) 24), HttpConstants.CR));
                wceVar.R0(objO0);
            }
            eoj eojVar = (eoj) objO0;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar.j(qjyVar))) {
                z = true;
            }
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new p37(qjyVar, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            o81.a(eojVar, (Function0) objO1, a, szr.K(1315155414, wceVar, new lk7(ejyVar, qjyVar, (byte) 9)), wceVar, 3456, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) qjyVar, (Object) ejyVar, (Object) function0, i, (byte) 27);
        }
    }

    public static final void d(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1392105195);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            d0f.n(o7lVar, ojy.a, gh5Var, wceVar, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar, gh5Var, i, (byte) 3);
        }
    }
}
