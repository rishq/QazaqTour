package defpackage;

import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AdvancedSettingsFragment c;

    public /* synthetic */ aw(AdvancedSettingsFragment advancedSettingsFragment, byte b) {
        this.b = b;
        this.c = advancedSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        final AdvancedSettingsFragment advancedSettingsFragment = this.c;
        final byte b2 = 0;
        switch (b) {
            case 0:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                final byte b3 = 3;
                m0i.e(m0iVar, null, null, v5g.b, 3);
                s9 s9Var = advancedSettingsFragment.j;
                if (s9Var == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                final byte b4 = 1;
                List list = (List) new aw(advancedSettingsFragment, b4).invoke(s9Var.a.k);
                m0iVar.f(list.size(), null, new sk(list, (byte) 3), new gh5(true, 2039820996, new dw(list, list, (byte) 0)));
                m0i.e(m0iVar, null, null, new gh5(true, -616112260, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b5 = b2;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b5) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                m0i.e(m0iVar, null, null, new gh5(true, -1452907203, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b5 = b4;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b5) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                final byte b5 = 2;
                m0i.e(m0iVar, null, null, new gh5(true, 2005265150, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b6 = b5;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b6) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                m0i.e(m0iVar, null, null, new gh5(true, 1168470207, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b6 = b3;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b6) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                final byte b6 = 4;
                m0i.e(m0iVar, null, null, new gh5(true, 331675264, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b7 = b6;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b7) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                final byte b7 = 5;
                m0i.e(m0iVar, null, null, new gh5(true, -505119679, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b8 = b7;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b8) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                final byte b8 = 6;
                m0i.e(m0iVar, null, null, new gh5(true, -1341914622, new y3e() { // from class: bw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b9 = b8;
                        AdvancedSettingsFragment advancedSettingsFragment2 = advancedSettingsFragment;
                        exh exhVar = (exh) obj2;
                        rk5 rk5Var = (rk5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        switch (b9) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.a0(wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.b0(wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            case 2:
                                exhVar.getClass();
                                wce wceVar3 = (wce) rk5Var;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.c0(wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            case 3:
                                exhVar.getClass();
                                wce wceVar4 = (wce) rk5Var;
                                if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.d0(wceVar4, 0);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                            case 4:
                                exhVar.getClass();
                                wce wceVar5 = (wce) rk5Var;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.Y(wceVar5, 0);
                                } else {
                                    wceVar5.w0();
                                }
                                break;
                            case 5:
                                exhVar.getClass();
                                wce wceVar6 = (wce) rk5Var;
                                if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.X(wceVar6, 0);
                                } else {
                                    wceVar6.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar7 = (wce) rk5Var;
                                if (wceVar7.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    advancedSettingsFragment2.e0(wceVar7, 0);
                                } else {
                                    wceVar7.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                return Unit.a;
            default:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                apy apyVar = new apy(rr4.l("Current identity token:\n", ws10Var.d()));
                ct10 ct10VarI = ws10Var.a.i();
                apy apyVar2 = new apy(rr4.l("Current refresh token:\n", ct10VarI != null ? ct10VarI.Z() : null));
                apy apyVar3 = new apy(rr4.l("Current monolith token:\n", ws10Var.a()));
                i2h i2hVar = advancedSettingsFragment.o;
                if (i2hVar == null) {
                    Intrinsics.l("isIdentityServiceAuthTokenEnabled");
                    throw null;
                }
                apy apyVar4 = new apy(d6e.p("Priority to Identity token?:\n", i2hVar.e));
                apy apyVar5 = new apy("Login Provider:\n".concat(ws10Var.b()));
                apy apyVar6 = new apy("Subscription Tier:\n" + ws10Var.i().a);
                u9 u9Var = advancedSettingsFragment.q;
                if (u9Var != null) {
                    return iz4.j(apyVar, apyVar2, apyVar3, apyVar4, apyVar5, apyVar6, new apy(d6e.p("Is token exchange complete?:\n", ((Boolean) u9Var.a.getValue(u9Var, u9.b[0])).booleanValue())));
                }
                Intrinsics.l("tokenExchangePreference");
                throw null;
        }
    }
}
