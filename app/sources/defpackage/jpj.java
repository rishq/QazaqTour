package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jpj extends unh implements Function2 {
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Integer i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jpj(Function0 function0, Integer num, int i, Function0 function1, int i2, Function0 function2, int i3) {
        super(2);
        gh5 gh5Var = ci5.a;
        this.h = function0;
        this.i = num;
        this.j = i;
        this.k = function1;
        this.l = i2;
        this.m = function2;
        this.n = i3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0078  */
    /* JADX WARN: Code duplicated, block: B:11:0x007c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0099  */
    /* JADX WARN: Code duplicated, block: B:15:0x009b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        gh5 gh5Var;
        wce wceVar;
        vuh vuhVar;
        boolean z;
        Function0 function0;
        int i;
        Integer num;
        rk5 rk5Var = (rk5) obj;
        if ((((Number) obj2).intValue() & 11) == 2) {
            wce wceVar2 = (wce) rk5Var;
            if (wceVar2.W()) {
                wceVar2.w0();
            } else {
                o7l o7lVarE = phw.e(ut3.H0(l7l.b, 16.0f, 0.0f, 2), 1.0f);
                gh5Var = ci5.c;
                wceVar = (wce) rk5Var;
                wceVar.G0(-483455358);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                wceVar.G0(-1323940314);
                j39 j39Var = (j39) wceVar.n(lm5.h);
                huh huhVar = (huh) wceVar.n(lm5.n);
                zj20 zj20Var = (zj20) wceVar.n(lm5.t);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                gh5 gh5Var2 = new gh5(true, -2123382363, new hz6(o7lVarE, (byte) 1));
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wceVar.y = false;
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, j39Var, ik5.e);
                h7z.f(wceVar, huhVar, ik5.h);
                h7z.f(wceVar, zj20Var, ik5.i);
                if (wceVar.z >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wceVar.y = z;
                gh5Var2.invoke(new fiw(wceVar), wceVar, 0);
                wceVar.G0(2058660585);
                wceVar.G0(-1163856341);
                wceVar.G0(16175460);
                wceVar.G0(485857121);
                function0 = this.h;
                i = this.j;
                if (function0 != null && (num = this.i) != null) {
                    gh5Var.invoke(function0, num, wceVar, Integer.valueOf(((i >> 3) & 14) | 384 | ((i >> 9) & SyslogConstants.LOG_ALERT)));
                }
                wceVar.w(false);
                gh5Var.invoke(this.k, Integer.valueOf(this.l), wceVar, Integer.valueOf(((i >> 6) & 14) | 384 | ((i >> 12) & SyslogConstants.LOG_ALERT)));
                gh5Var.invoke(this.m, Integer.valueOf(this.n), wceVar, Integer.valueOf(((i >> 15) & SyslogConstants.LOG_ALERT) | ((i >> 9) & 14) | 384));
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
            }
        } else {
            o7l o7lVarE2 = phw.e(ut3.H0(l7l.b, 16.0f, 0.0f, 2), 1.0f);
            gh5Var = ci5.c;
            wceVar = (wce) rk5Var;
            wceVar.G0(-483455358);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            wceVar.G0(-1323940314);
            j39 j39Var2 = (j39) wceVar.n(lm5.h);
            huh huhVar2 = (huh) wceVar.n(lm5.n);
            zj20 zj20Var2 = (zj20) wceVar.n(lm5.t);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            gh5 gh5Var3 = new gh5(true, -2123382363, new hz6(o7lVarE2, (byte) 1));
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wceVar.y = false;
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, j39Var2, ik5.e);
            h7z.f(wceVar, huhVar2, ik5.h);
            h7z.f(wceVar, zj20Var2, ik5.i);
            if (wceVar.z >= 0) {
                z = true;
            } else {
                z = false;
            }
            wceVar.y = z;
            gh5Var3.invoke(new fiw(wceVar), wceVar, 0);
            wceVar.G0(2058660585);
            wceVar.G0(-1163856341);
            wceVar.G0(16175460);
            wceVar.G0(485857121);
            function0 = this.h;
            i = this.j;
            if (function0 != null) {
                gh5Var.invoke(function0, num, wceVar, Integer.valueOf(((i >> 3) & 14) | 384 | ((i >> 9) & SyslogConstants.LOG_ALERT)));
            }
            wceVar.w(false);
            gh5Var.invoke(this.k, Integer.valueOf(this.l), wceVar, Integer.valueOf(((i >> 6) & 14) | 384 | ((i >> 12) & SyslogConstants.LOG_ALERT)));
            gh5Var.invoke(this.m, Integer.valueOf(this.n), wceVar, Integer.valueOf(((i >> 15) & SyslogConstants.LOG_ALERT) | ((i >> 9) & 14) | 384));
            wceVar.w(false);
            wceVar.w(false);
            wceVar.w(false);
            wceVar.w(true);
            wceVar.w(false);
            wceVar.w(false);
        }
        return Unit.a;
    }
}
