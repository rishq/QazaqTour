package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k6v implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ b9f f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ Function2 h;
    public final /* synthetic */ Function1 i;

    public k6v(List list, Function0 function0, boolean z, Function2 function2, b9f b9fVar, Function1 function1, Function2 function3, Function1 function4) {
        this.b = list;
        this.c = function0;
        this.d = z;
        this.e = function2;
        this.f = b9fVar;
        this.g = function1;
        this.h = function3;
        this.i = function4;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        exh exhVar = (exh) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        boolean z = true;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            int i2 = i & 126;
            l7v l7vVar = (l7v) this.b.get(iIntValue);
            wceVar.F0(1407922451);
            if (l7vVar != null) {
                if (l7vVar instanceof d7v) {
                    wceVar.F0(-1201508892);
                    fti.w(0, wceVar, null, ((d7v) l7vVar).a);
                    wceVar.w(false);
                } else if (l7vVar instanceof g7v) {
                    wceVar.F0(-1201506252);
                    swi.h(0, wceVar, null, this.c);
                    wceVar.w(false);
                } else {
                    boolean z2 = l7vVar instanceof j7v;
                    pk5 pk5Var = qk5.a;
                    if (z2) {
                        wceVar.F0(1408150610);
                        y3v y3vVar = ((j7v) l7vVar).a;
                        Function2 function2 = this.e;
                        boolean zH = wceVar.h(function2);
                        if ((((i & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar.f(iIntValue)) && (i & 48) != 32) {
                            z = false;
                        }
                        boolean zJ = zH | z | wceVar.j(l7vVar);
                        Object objO0 = wceVar.o0();
                        if (zJ || objO0 == pk5Var) {
                            objO0 = new y5(function2, iIntValue, l7vVar, (byte) 5);
                            wceVar.R0(objO0);
                        }
                        x5v.c(y3vVar, this.d, (Function0) objO0, null, wceVar, 0);
                        wceVar.w(false);
                    } else if (l7vVar instanceof e7v) {
                        wceVar.F0(-1201491426);
                        nel.a((e7v) l7vVar, this.f, iIntValue, null, wceVar, (i2 << 3) & 896);
                        wceVar.w(false);
                    } else if (l7vVar instanceof f7v) {
                        wceVar.F0(-1201483415);
                        jfl.a((f7v) l7vVar, this.g, null, wceVar, 0);
                        wceVar.w(false);
                    } else {
                        boolean z3 = l7vVar instanceof h7v;
                        Function2 function3 = this.h;
                        if (z3) {
                            wceVar.F0(1408945419);
                            if (function3 == null) {
                                wceVar.F0(1408945418);
                                wceVar.w(false);
                            } else {
                                wceVar.F0(1408945419);
                                str.b(((h7v) l7vVar).a, function3, null, wceVar, 0);
                                wceVar.w(false);
                                Unit unit = Unit.a;
                            }
                            wceVar.w(false);
                        } else if (l7vVar instanceof i7v) {
                            wceVar.F0(-1201466619);
                            if (function3 != null) {
                                wceVar.F0(-1201465379);
                                str.c(null, wceVar, 0);
                            } else {
                                wceVar.F0(1409306786);
                            }
                            wceVar.w(false);
                            wceVar.w(false);
                        } else if (l7vVar instanceof k7v) {
                            wceVar.F0(1409388502);
                            Function1 function1 = this.i;
                            if (function1 == null) {
                                wceVar.F0(1409388501);
                                wceVar.w(false);
                            } else {
                                wceVar.F0(1409388502);
                                boolean zH2 = wceVar.h(function1);
                                if ((((i & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar.f(iIntValue)) && (i & 48) != 32) {
                                    z = false;
                                }
                                boolean z4 = zH2 | z;
                                Object objO1 = wceVar.o0();
                                if (z4 || objO1 == pk5Var) {
                                    objO1 = new cr(function1, iIntValue, (byte) 2);
                                    wceVar.R0(objO1);
                                }
                                t2j.v(0, wceVar, null, (Function0) objO1);
                                wceVar.w(false);
                                Unit unit2 = Unit.a;
                            }
                            wceVar.w(false);
                        }
                    }
                }
                wceVar.w(false);
            }
            throw yjx.p(wceVar, -1201509136, false);
        }
        wceVar.w0();
        return Unit.a;
    }
}
