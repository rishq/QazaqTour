package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fr implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fr(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ptz ptzVar = (ptz) this.c;
        Function1 function1 = (Function1) this.d;
        ek3 ek3Var = (ek3) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        ek3Var.getClass();
        if ((iIntValue & 6) == 0) {
            i = (((wce) rk5Var).h(ek3Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= ((wce) rk5Var).i(zBooleanValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            ruz ruzVar = new ruz(ptzVar.b.a(), zBooleanValue);
            boolean zH = wceVar.h(function1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new itz(function1, (byte) 4);
                wceVar.R0(objO0);
            }
            isi.K(ek3Var, ruzVar, (Function0) objO0, wceVar, i & 14);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3, Object obj4) {
        Function1 function1 = (Function1) this.c;
        hqw hqwVar = (hqw) this.d;
        rk5 rk5Var = (rk5) obj3;
        int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iD & 1, (iD & 129) != 128)) {
            boolean zH = wceVar.h(function1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new hny((Object) function1, (Object) hqwVar, (byte) 18);
                wceVar.R0(objO0);
            }
            d3j.k((Function0) objO0, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3, Object obj4) {
        qk00 qk00Var = (qk00) this.c;
        Function1 function1 = (Function1) this.d;
        int iIntValue = ((Integer) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((ek3) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            fyv fyvVar = qk00Var.d;
            fyv fyvVar2 = (fyvVar == null || fyvVar.a != iIntValue) ? null : fyvVar;
            yj00 yj00Var = (yj00) qk00Var.c.b.get(iIntValue);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            boolean zH = wceVar.h(fyvVar2) | wceVar.h(function1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new r2w(fyvVar2, function1, (byte) 1);
                wceVar.R0(objO0);
            }
            isi.L(yj00Var, function1, o7lVarD, fyvVar2, (Function1) objO0, wceVar, 384);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        yp8 yp8Var = (yp8) this.c;
        gh5 gh5Var = (gh5) this.d;
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((wzo) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            w5x w5xVarB = ub1.b(Math.abs(yp8Var.l(iIntValue)) > 0.5f ? 0.85f : 1.0f, null, "TrailShare.PageScale", wceVar, 3072, 22);
            o7l o7lVarB0 = ln1.b0(phw.e(l7l.b, 1.0f), ((Number) w5xVarB.getValue()).floatValue(), ((Number) w5xVarB.getValue()).floatValue(), 0.0f, 0.0f, 0L, null, 524284);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var.invoke(fk3.a, num, wceVar, Integer.valueOf((iIntValue2 & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        String string;
        String string2;
        String string3;
        int i4;
        byte b = this.b;
        byte b2 = 14;
        byte b3 = 2;
        l7l l7lVar = l7l.b;
        byte b4 = 8;
        pk5 pk5Var = qk5.a;
        z = true;
        boolean z = true;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                t6w t6wVar = (t6w) obj6;
                jw8 jw8Var = (jw8) obj5;
                bs bsVar = (bs) obj;
                qw8 qw8Var = (qw8) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                bsVar.getClass();
                qw8Var.getClass();
                if ((iIntValue & 6) == 0) {
                    i = ((iIntValue & 8) == 0 ? ((wce) rk5Var).h(bsVar) : ((wce) rk5Var).j(bsVar) ? (byte) 4 : (byte) 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? ((wce) rk5Var).h(qw8Var) : ((wce) rk5Var).j(qw8Var) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(i & 1, (i & 147) != 146)) {
                    wceVar.w0();
                } else if (qw8Var instanceof pw8) {
                    wceVar.F0(1462394379);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new w1(jw8Var, (byte) 9);
                        wceVar.R0(objO0);
                    }
                    v5g.o(bsVar, t6wVar, (Function1) objO0, wceVar, 384 | (14 & i));
                    wceVar.w(false);
                } else {
                    if (!(qw8Var instanceof kw8)) {
                        throw yjx.p(wceVar, 1462392823, false);
                    }
                    wceVar.F0(1462401272);
                    bsVar.d(null, null, null, null, szr.K(273663155, wceVar, new vc(qw8Var, jw8Var, (byte) 4)), wceVar, 24576 | ((i << 15) & 458752), 15);
                    wceVar.w(false);
                }
                return Unit.a;
            case 1:
                qh qhVar = (qh) obj6;
                Function1 function1 = (Function1) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((wce) rk5Var2).f(iIntValue2) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    cb60.a((uh) qhVar.a.get(iIntValue2), function1, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                nml nmlVar = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                ivf ivfVar = nmlVar.i;
                ll20 ll20VarH = ivfVar.h();
                zpu zpuVar = new zpu(nmlVar, ivfVar.b(), (aqu) obj5);
                fw6 fw6Var = fw6.b;
                iym.l((b9e) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(b9e.class)), (Function1) obj6, (rk5) obj3, 8);
                return Unit.a;
            case 3:
                nr7 nr7Var = (nr7) obj6;
                t77 t77Var = (t77) obj5;
                ek3 ek3Var = (ek3) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ek3Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var3).h(ek3Var) ? (byte) 4 : (byte) 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var3).i(zBooleanValue) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(i2 & 1, (i2 & 147) != 146)) {
                    wceVar3.w0();
                } else if (zBooleanValue && nr7Var.c) {
                    wceVar3.F0(-437872488);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var = mx8.a;
                    ex8 ex8Var = ex8.q;
                    boolean zJ = wceVar3.j(t77Var);
                    Object objO1 = wceVar3.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new ui7(0, t77Var, t77.class, "onPhotoTourPlayClick", "onPhotoTourPlayClick()V", 0, (byte) 19);
                        wceVar3.R0(objO1);
                    }
                    y7g y7gVar = y7g.b;
                    String strD0 = uq50.d0(wceVar3, R.string.details_photo_tour_button_content_description);
                    String strD1 = uq50.d0(wceVar3, R.string.details_photo_tour_button_on_click_label);
                    o7l o7lVarA = ek3Var.a(l7lVar, jy9.k);
                    float f = y29.G;
                    vlfVar.x(ex8Var, strD0, strD1, ut3.G0(o7lVarA, f, 32.0f + f), false, null, null, y7gVar, (Function0) ((dfh) objO1), wceVar3, 12582912, SyslogConstants.LOG_ALERT);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-437028048);
                    wceVar3.w(false);
                }
                return Unit.a;
            case 4:
                b7b b7bVar = (b7b) obj6;
                dol dolVar = (dol) obj5;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar4 = (wce) ((rk5) obj3);
                boolean zJ2 = wceVar4.j(dolVar);
                Object objO2 = wceVar4.o0();
                if (zJ2 || objO2 == pk5Var) {
                    objO2 = new sj2(dolVar, true ? (byte) 1 : (byte) 0);
                    wceVar4.R0(objO2);
                }
                uf30.u(b7bVar, (Function1) objO2, wceVar4, 8);
                return Unit.a;
            case 5:
                dol dolVar2 = (dol) obj6;
                nml nmlVar2 = (nml) obj2;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar2.getClass();
                uos uosVar = tos.a;
                o6b o6bVar = (o6b) gfj.j0(nmlVar2, uosVar.b(o6b.class));
                ll20 ll20VarH2 = nmlVar2.i.h();
                swf swfVar = new swf((byte) 1);
                swfVar.w(uosVar.b(v4b.class), new z5((ix7) obj5, o6bVar, b4));
                kk kkVarX = swfVar.x();
                fw6 fw6Var2 = fw6.b;
                fw6Var2.getClass();
                v4b v4bVar = (v4b) euw.m(new euw(ll20VarH2, kkVarX, fw6Var2), uosVar.b(v4b.class));
                e3o e3oVar = e3o.f;
                wce wceVar5 = (wce) ((rk5) obj3);
                boolean zJ3 = wceVar5.j(dolVar2) | wceVar5.h(o6bVar);
                Object objO3 = wceVar5.o0();
                if (zJ3 || objO3 == pk5Var) {
                    objO3 = new p2a(dolVar2, o6bVar, (byte) 6);
                    wceVar5.R0(objO3);
                }
                Function0 function0 = (Function0) objO3;
                boolean zJ4 = wceVar5.j(dolVar2) | wceVar5.h(o6bVar);
                Object objO4 = wceVar5.o0();
                if (zJ4 || objO4 == pk5Var) {
                    objO4 = new b6a((Object) dolVar2, (Object) o6bVar, (byte) 4);
                    wceVar5.R0(objO4);
                }
                e3oVar.A(v4bVar, function0, (Function1) objO4, wceVar5, 3080);
                return Unit.a;
            case 6:
                dol dolVar3 = (dol) obj6;
                nml nmlVar3 = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar3);
                uos uosVar2 = tos.a;
                r6b r6bVar = (r6b) gfj.j0(nmlVar3, uosVar2.b(r6b.class));
                ll20 ll20VarH3 = nmlVar3.i.h();
                swf swfVar2 = new swf((byte) 1);
                swfVar2.w(uosVar2.b(ty9.class), new z5((jx7) obj5, r6bVar, (byte) 9));
                kk kkVarX2 = swfVar2.x();
                fw6 fw6Var3 = fw6.b;
                fw6Var3.getClass();
                ty9 ty9Var = (ty9) euw.m(new euw(ll20VarH3, kkVarX2, fw6Var3), uosVar2.b(ty9.class));
                e0t e0tVar = e0t.h;
                wce wceVar6 = (wce) ((rk5) obj3);
                boolean zJ5 = wceVar6.j(dolVar3);
                Object objO5 = wceVar6.o0();
                if (zJ5 || objO5 == pk5Var) {
                    objO5 = new tj2(dolVar3, b3);
                    wceVar6.R0(objO5);
                }
                e0tVar.J(ty9Var, (Function0) objO5, wceVar6, 392);
                return Unit.a;
            case 7:
                Function1 function2 = (Function1) obj6;
                w5x w5xVar = (w5x) obj5;
                Integer num = (Integer) obj2;
                int iIntValue5 = num.intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((wce) rk5Var4).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar7 = (wce) rk5Var4;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    leb lebVar = (leb) function2.invoke(num);
                    vlf.h.B(lebVar.a, lebVar.b, ((Number) w5xVar.getValue()).floatValue(), lebVar.c, lebVar.d, wceVar7, 196608);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                m1i m1iVar = (m1i) obj6;
                gh5 gh5Var = (gh5) obj5;
                int iIntValue7 = ((Integer) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((iwh) obj).getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= ((wce) rk5Var5).f(iIntValue7) ? 32 : 16;
                }
                wce wceVar8 = (wce) rk5Var5;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    gqf gqfVar = (gqf) m1iVar.b(iIntValue7);
                    if (gqfVar == null) {
                        wceVar8.F0(1794843988);
                        wceVar8.w(false);
                    } else {
                        wceVar8.F0(1794843989);
                        gh5Var.invoke(gqfVar, wceVar8, 0);
                        wceVar8.w(false);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 9:
                tfg tfgVar = (tfg) obj6;
                final cph cphVar = (cph) obj5;
                exh exhVar = (exh) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                exhVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    i3 = iIntValue10 | (((wce) rk5Var6).h(exhVar) ? (byte) 4 : (byte) 2);
                } else {
                    i3 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i3 |= ((wce) rk5Var6).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar9 = (wce) rk5Var6;
                if (wceVar9.t0(i3 & 1, (i3 & 147) != 146)) {
                    final yoh yohVar = (yoh) tfgVar.b.get(iIntValue9);
                    o7l o7lVarA2 = exh.a(exhVar, l7lVar, null, 7);
                    boolean zH = wceVar9.h(cphVar) | wceVar9.h(yohVar);
                    Object objO6 = wceVar9.o0();
                    Object obj7 = objO6;
                    if (zH || objO6 == pk5Var) {
                        final byte b5 = false ? (byte) 1 : (byte) 0;
                        Function0 function3 = new Function0(cphVar, yohVar, b5) { // from class: zoh
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ yoh c;

                            {
                                this.b = b5;
                                this.c = yohVar;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = this.b;
                                yoh yohVar2 = this.c;
                                switch (b6) {
                                    case 0:
                                        long j = yohVar2.a;
                                        break;
                                    default:
                                        long j2 = yohVar2.a;
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar9.R0(function3);
                        obj7 = function3;
                    }
                    Function0 function4 = (Function0) obj7;
                    boolean zH2 = wceVar9.h(cphVar) | wceVar9.h(yohVar);
                    Object objO7 = wceVar9.o0();
                    Object obj8 = objO7;
                    if (zH2 || objO7 == pk5Var) {
                        final byte b6 = true ? (byte) 1 : (byte) 0;
                        Function0 function5 = new Function0(cphVar, yohVar, b6) { // from class: zoh
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ yoh c;

                            {
                                this.b = b6;
                                this.c = yohVar;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b7 = this.b;
                                yoh yohVar2 = this.c;
                                switch (b7) {
                                    case 0:
                                        long j = yohVar2.a;
                                        break;
                                    default:
                                        long j2 = yohVar2.a;
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar9.R0(function5);
                        obj8 = function5;
                    }
                    hvo.k(yohVar, function4, (Function0) obj8, o7lVarA2, wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 10:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj6;
                a9m a9mVar = (a9m) obj5;
                rk5 rk5Var7 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                mok mokVarC = rj3.c(jy9.c, false);
                wce wceVar10 = (wce) rk5Var7;
                int iHashCode = Long.hashCode(wceVar10.T);
                q2q q2qVarP = wceVar10.p();
                o7l o7lVarF = e78.F(rk5Var7, o7lVarD);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wce wceVar11 = (wce) rk5Var7;
                wceVar11.J0();
                if (wceVar11.S) {
                    wceVar11.o(vuhVar);
                } else {
                    wceVar11.U0();
                }
                h7z.f(rk5Var7, mokVarC, ik5.g);
                h7z.f(rk5Var7, q2qVarP, ik5.f);
                h7z.b(rk5Var7, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(rk5Var7, ik5.k);
                h7z.f(rk5Var7, o7lVarF, ik5.d);
                uhl uhlVarU = hvo.u(navigatorComposeFragment.t0().M, rk5Var7, 0);
                lg4 lg4Var = (lg4) navigatorComposeFragment.G1.getValue();
                boolean zJ6 = wceVar11.j(navigatorComposeFragment);
                Object objO8 = wceVar11.o0();
                if (zJ6 || objO8 == pk5Var) {
                    objO8 = new j7m(navigatorComposeFragment, b2);
                    wceVar11.R0(objO8);
                }
                Function1 function6 = (Function1) objO8;
                iom iomVarA = ((bum) uhlVarU.getValue()).c.a();
                boolean zJ7 = wceVar11.j(navigatorComposeFragment);
                Object objO9 = wceVar11.o0();
                if (zJ7 || objO9 == pk5Var) {
                    objO9 = new j7m(navigatorComposeFragment, (byte) 15);
                    wceVar11.R0(objO9);
                }
                Function1 function7 = (Function1) objO9;
                boolean zJ8 = wceVar11.j(navigatorComposeFragment);
                Object objO10 = wceVar11.o0();
                if (zJ8 || objO10 == pk5Var) {
                    objO10 = new n7m(navigatorComposeFragment, (byte) 26);
                    wceVar11.R0(objO10);
                }
                d8j.x(lg4Var, function6, iomVarA, function7, (Function0) objO10, ga20.m(l7lVar, 1.0f), rk5Var7, 196616);
                q5z q5zVar = (q5z) navigatorComposeFragment.C1.getValue();
                gh5 gh5VarK = szr.K(2110657977, rk5Var7, new l7m(navigatorComposeFragment, a9mVar, (byte) 4));
                int i5 = q5z.q;
                c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5VarK, rk5Var7, 196616, 30);
                wceVar11.w(true);
                return Unit.a;
            case 11:
                Function0 function8 = (Function0) obj6;
                vun vunVar = (vun) obj5;
                rk5 rk5Var8 = (rk5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                ((k72) obj2).getClass();
                wce wceVar12 = (wce) rk5Var8;
                if (wceVar12.t0(iIntValue11 & 1, (iIntValue11 & 129) != 128)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarC = b.c(yg8.n(hzg.i(ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, y29.D, 7), pwt.b(y29.m)), ry8.d.d(wceVar12), bb20.k), false, uq50.d0(wceVar12, R.string.observation_result_image_click_action), null, function8, 13);
                    pcg pcgVar = new pcg((Context) wceVar12.n(AndroidCompositionLocals_androidKt.b));
                    pcgVar.c = vunVar.a;
                    p45.c(pcgVar.a(), uq50.d0(wceVar12, R.string.observation_reference_image_content_description), o7lVarC, null, ofj.g, wceVar12, 1572864, 4024);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                OpenSourceAttributionFragment openSourceAttributionFragment = (OpenSourceAttributionFragment) obj6;
                dol dolVar4 = (dol) obj5;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                int i6 = ComposeFragment.$stable << 3;
                dolVar4.getClass();
                wce wceVar13 = (wce) ((rk5) obj3);
                wceVar13.F0(-199723802);
                if ((((i6 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar13.j(openSourceAttributionFragment)) && (i6 & 48) != 32) {
                    z = false;
                }
                boolean zJ9 = wceVar13.j(dolVar4) | z;
                Object objO11 = wceVar13.o0();
                if (zJ9 != 0 || objO11 == pk5Var) {
                    objO11 = new c64(openSourceAttributionFragment, dolVar4, false ? (byte) 1 : (byte) 0);
                    wceVar13.R0(objO11);
                }
                p45.d(null, null, null, null, null, null, false, null, (Function1) objO11, wceVar13, 0, 511);
                wceVar13.w(false);
                return Unit.a;
            case 13:
                f5p f5pVar = (f5p) obj6;
                nml nmlVar4 = (nml) obj2;
                rk5 rk5Var9 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar4);
                ivf ivfVar2 = nmlVar4.i;
                ll20 ll20VarH4 = ivfVar2.h();
                zpu zpuVar2 = new zpu(nmlVar4, ivfVar2.b(), (aqu) obj5);
                fw6 fw6Var4 = fw6.b;
                b9 b9Var = (b9) euw.m(cy3.e(fw6Var4, ll20VarH4, zpuVar2, fw6Var4), tos.a.b(b9.class));
                Bundle bundleB = ivfVar2.b();
                if (bundleB == null || (string = bundleB.getString("pageTitle")) == null) {
                    k530.f("Missing page title");
                    return null;
                }
                rzi.j(b9Var, string, f5pVar, rk5Var9, 8);
                return Unit.a;
            case 14:
                f5p f5pVar2 = (f5p) obj6;
                nml nmlVar5 = (nml) obj2;
                rk5 rk5Var10 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar5);
                ivf ivfVar3 = nmlVar5.i;
                ll20 ll20VarH5 = ivfVar3.h();
                zpu zpuVar3 = new zpu(nmlVar5, ivfVar3.b(), (aqu) obj5);
                fw6 fw6Var5 = fw6.b;
                ty tyVar = (ty) euw.m(cy3.e(fw6Var5, ll20VarH5, zpuVar3, fw6Var5), tos.a.b(ty.class));
                Bundle bundleB2 = ivfVar3.b();
                if (bundleB2 == null || (string2 = bundleB2.getString("pageTitle")) == null) {
                    k530.f("Missing page title");
                    return null;
                }
                p2j.l(tyVar, string2, f5pVar2, rk5Var10, 8);
                return Unit.a;
            case 15:
                nml nmlVar6 = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar6);
                ivf ivfVar4 = nmlVar6.i;
                ll20 ll20VarH6 = ivfVar4.h();
                zpu zpuVar4 = new zpu(nmlVar6, ivfVar4.b(), (aqu) obj5);
                fw6 fw6Var6 = fw6.b;
                d8j.i((vap) euw.m(cy3.e(fw6Var6, ll20VarH6, zpuVar4, fw6Var6), tos.a.b(vap.class)), (f5p) obj6, (rk5) obj3, 8);
                return Unit.a;
            case 16:
                rk5 rk5Var11 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                bx9 bx9Var = biw.a;
                vlf.c.s(false, szr.K(1734765296, rk5Var11, new wfp((ohp) obj6, (e4p) obj5)), rk5Var11, 48, 1);
                return Unit.a;
            case 17:
                f5p f5pVar3 = (f5p) obj6;
                nml nmlVar7 = (nml) obj2;
                rk5 rk5Var12 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar7);
                ivf ivfVar5 = nmlVar7.i;
                ll20 ll20VarH7 = ivfVar5.h();
                zpu zpuVar5 = new zpu(nmlVar7, ivfVar5.b(), (aqu) obj5);
                fw6 fw6Var7 = fw6.b;
                bqp bqpVar = (bqp) euw.m(cy3.e(fw6Var7, ll20VarH7, zpuVar5, fw6Var7), tos.a.b(bqp.class));
                Bundle bundleB3 = ivfVar5.b();
                if (bundleB3 == null || (string3 = bundleB3.getString("pageTitle")) == null) {
                    k530.f("Missing page title");
                    return null;
                }
                thj.h(bqpVar, string3, f5pVar3, rk5Var12, 8);
                return Unit.a;
            case 18:
                Function0 function9 = (Function0) obj6;
                dol dolVar5 = (dol) obj5;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                wce wceVar14 = (wce) ((rk5) obj3);
                boolean zJ10 = wceVar14.j(dolVar5);
                Object objO12 = wceVar14.o0();
                if (zJ10 || objO12 == pk5Var) {
                    objO12 = new tj2(dolVar5, (byte) 12);
                    wceVar14.R0(objO12);
                }
                x9j.o(function9, (Function0) objO12, wceVar14, 0);
                return Unit.a;
            case 19:
                tfg tfgVar2 = (tfg) obj6;
                final cku ckuVar = (cku) obj5;
                exh exhVar2 = (exh) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                rk5 rk5Var13 = (rk5) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                exhVar2.getClass();
                if ((iIntValue13 & 6) == 0) {
                    i4 = iIntValue13 | (((wce) rk5Var13).h(exhVar2) ? (byte) 4 : (byte) 2);
                } else {
                    i4 = iIntValue13;
                }
                if ((iIntValue13 & 48) == 0) {
                    i4 |= ((wce) rk5Var13).f(iIntValue12) ? 32 : 16;
                }
                wce wceVar15 = (wce) rk5Var13;
                if (wceVar15.t0(i4 & 1, (i4 & 147) != 146)) {
                    final qz1 qz1Var = (qz1) tfgVar2.b.get(iIntValue12);
                    o7l o7lVarA3 = exh.a(exhVar2, l7lVar, null, 7);
                    boolean zH3 = wceVar15.h(ckuVar) | wceVar15.j(qz1Var);
                    Object objO13 = wceVar15.o0();
                    Object obj9 = objO13;
                    if (zH3 || objO13 == pk5Var) {
                        final byte b7 = false ? (byte) 1 : (byte) 0;
                        Function0 function10 = new Function0() { // from class: fku
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b7) {
                                    case 0:
                                        ckuVar.H0(qz1Var.a);
                                        break;
                                    default:
                                        ckuVar.u3(qz1Var.a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar15.R0(function10);
                        obj9 = function10;
                    }
                    Function0 function11 = (Function0) obj9;
                    boolean zH4 = wceVar15.h(ckuVar) | wceVar15.j(qz1Var);
                    Object objO14 = wceVar15.o0();
                    Object obj10 = objO14;
                    if (zH4 || objO14 == pk5Var) {
                        final byte b8 = true ? (byte) 1 : (byte) 0;
                        Function0 function12 = new Function0() { // from class: fku
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b8) {
                                    case 0:
                                        ckuVar.H0(qz1Var.a);
                                        break;
                                    default:
                                        ckuVar.u3(qz1Var.a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar15.R0(function12);
                        obj10 = function12;
                    }
                    oie.d(qz1Var, function11, (Function0) obj10, o7lVarA3, wceVar15, 0);
                    zfx.b.getClass();
                    e78.d(wceVar15, phw.n(l7lVar, y29.G));
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 20:
                usf usfVar = (usf) obj6;
                j4y j4yVar = (j4y) obj5;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                wce wceVar16 = (wce) ((rk5) obj3);
                Activity activity = (Activity) wceVar16.n(s3j.a);
                xj xjVar = new xj(true ? (byte) 1 : (byte) 0);
                boolean zJ11 = wceVar16.j(usfVar);
                Object objO15 = wceVar16.o0();
                Object obj11 = objO15;
                if (zJ11 || objO15 == pk5Var) {
                    kiu kiuVar = new kiu(usfVar, (byte) 2);
                    wceVar16.R0(kiuVar);
                    obj11 = kiuVar;
                }
                foj fojVarT = nh60.t(xjVar, (Function1) obj11, wceVar16, 0);
                e1i e1iVarA = h1i.a(0, 0, wceVar16, 3);
                mcj.o(j4yVar, e1iVarA, wceVar16, 0);
                boolean zJ12 = wceVar16.j(activity) | wceVar16.j(fojVarT);
                Object objO16 = wceVar16.o0();
                Object obj12 = objO16;
                if (zJ12 || objO16 == pk5Var) {
                    gmu gmuVar = new gmu(activity, fojVarT, (byte) 0);
                    wceVar16.R0(gmuVar);
                    obj12 = gmuVar;
                }
                Function1 function13 = (Function1) obj12;
                boolean zJ13 = wceVar16.j(activity);
                Object objO17 = wceVar16.o0();
                Object obj13 = objO17;
                if (zJ13 || objO17 == pk5Var) {
                    uss ussVar = new uss(activity, (byte) 1);
                    wceVar16.R0(ussVar);
                    obj13 = ussVar;
                }
                fos.m(usfVar, function13, (Function0) obj13, null, e1iVarA, wceVar16, 8);
                return Unit.a;
            case 21:
                m1i m1iVar2 = (m1i) obj6;
                p9x p9xVar = (p9x) obj5;
                ((Integer) obj2).intValue();
                rk5 rk5Var14 = (rk5) obj3;
                int iIntValue14 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar17 = (wce) rk5Var14;
                if (wceVar17.t0(iIntValue14 & 1, (iIntValue14 & 129) != 128)) {
                    Object objB = m1iVar2.b(p9xVar.b);
                    t9v t9vVar = objB instanceof t9v ? (t9v) objB : null;
                    if (t9vVar == null) {
                        wceVar17.F0(-322985643);
                        wceVar17.w(false);
                    } else {
                        wceVar17.F0(-322985642);
                        e9j.t(t9vVar, wceVar17, 0);
                        wceVar17.w(false);
                    }
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 22:
                q0x q0xVar = (q0x) obj6;
                Function1 function14 = (Function1) obj5;
                int iIntValue15 = ((Integer) obj2).intValue();
                rk5 rk5Var15 = (rk5) obj3;
                int iIntValue16 = ((Integer) obj4).intValue();
                ((iwh) obj).getClass();
                if ((iIntValue16 & 48) == 0) {
                    iIntValue16 |= ((wce) rk5Var15).f(iIntValue15) ? 32 : 16;
                }
                wce wceVar18 = (wce) rk5Var15;
                if (wceVar18.t0(iIntValue16 & 1, (iIntValue16 & 145) != 144)) {
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar18.T);
                    q2q q2qVarP2 = wceVar18.p();
                    o7l o7lVarF2 = e78.F(wceVar18, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar18.J0();
                    if (wceVar18.S) {
                        wceVar18.o(vuhVar2);
                    } else {
                        wceVar18.U0();
                    }
                    h7z.f(wceVar18, mokVarC2, ik5.g);
                    h7z.f(wceVar18, q2qVarP2, ik5.f);
                    h7z.b(wceVar18, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar18, ik5.k);
                    h7z.f(wceVar18, o7lVarF2, ik5.d);
                    wgj.w((k0x) q0xVar.a.get(iIntValue15), function14, wceVar18, 0);
                    wceVar18.w(true);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 23:
                return a(obj, obj2, obj3, obj4);
            case 24:
                return b(obj, obj2, obj3, obj4);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return c(obj, obj2, obj3, obj4);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return e(obj, obj2, obj3, obj4);
            default:
                hqw hqwVar = (hqw) obj6;
                List list = (List) obj5;
                int iIntValue17 = ((Integer) obj2).intValue();
                rk5 rk5Var16 = (rk5) obj3;
                int iIntValue18 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue18 & 48) == 0) {
                    iIntValue18 |= ((wce) rk5Var16).f(iIntValue17) ? 32 : 16;
                }
                wce wceVar19 = (wce) rk5Var16;
                if (wceVar19.t0(iIntValue18 & 1, (iIntValue18 & 145) != 144)) {
                    boolean zH5 = wceVar19.h(hqwVar);
                    Object objO18 = wceVar19.o0();
                    if (zH5 || objO18 == pk5Var) {
                        objO18 = new kht(hqwVar, (byte) 14);
                        wceVar19.R0(objO18);
                    }
                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO18);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar19, 0);
                    int iHashCode3 = Long.hashCode(wceVar19.T);
                    q2q q2qVarP3 = wceVar19.p();
                    o7l o7lVarF3 = e78.F(wceVar19, o7lVarN0);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar19.J0();
                    if (wceVar19.S) {
                        wceVar19.o(vuhVar3);
                    } else {
                        wceVar19.U0();
                    }
                    h7z.f(wceVar19, x05VarA, ik5.g);
                    h7z.f(wceVar19, q2qVarP3, ik5.f);
                    h7z.b(wceVar19, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar19, ik5.k);
                    h7z.f(wceVar19, o7lVarF3, ik5.d);
                    wceVar19.F0(-991652715);
                    Iterator it = ((Iterable) list.get(iIntValue17)).iterator();
                    while (it.hasNext()) {
                        wv7.l((eic) it.next(), wceVar19, 0);
                    }
                    wceVar19.w(false);
                    wceVar19.w(true);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
        }
    }
}
