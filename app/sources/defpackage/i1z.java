package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkActivityNavigationBehavior;
import com.alltrails.alltrails.util.debugdrawer.ToolboxActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1z implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ToolboxActivity c;

    public /* synthetic */ i1z(ToolboxActivity toolboxActivity, byte b) {
        this.b = b;
        this.c = toolboxActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        final byte b2 = 2;
        final byte b3 = 3;
        final ToolboxActivity toolboxActivity = this.c;
        switch (b) {
            case 0:
                UpsellTrigger upsellTrigger = (UpsellTrigger) obj;
                int i = ToolboxActivity.t;
                upsellTrigger.getClass();
                baw bawVar = toolboxActivity.f;
                if (bawVar != null) {
                    ((car) bawVar).c(toolboxActivity, upsellTrigger, null);
                    return Unit.a;
                }
                Intrinsics.l("showUpsell");
                throw null;
            case 1:
                ffc ffcVar = (ffc) obj;
                int i2 = ToolboxActivity.t;
                ffcVar.getClass();
                mgx mgxVar = new mgx(ffcVar);
                Intent intent = new Intent(toolboxActivity, (Class<?>) SubscriptionManagementActivity.class);
                t8h t8hVar = u8h.d;
                try {
                    t8hVar.getClass();
                    intent.putExtra("start_destination", t8hVar.c(rgx.Companion.serializer(), mgxVar)).getClass();
                    break;
                } catch (Exception unused) {
                }
                toolboxActivity.startActivity(intent);
                return Unit.a;
            case 2:
                t910 t910Var = (t910) obj;
                int i3 = ToolboxActivity.t;
                t910Var.getClass();
                if (t910Var instanceof q910) {
                    Intent intent2 = new Intent(toolboxActivity, (Class<?>) GuideActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putLong("GuideIdKey", 29L);
                    bundle.putString("GuideBackgroundColorHexStringKey", "#2c5601");
                    intent2.putExtras(bundle);
                    intent2.setFlags(268435456);
                    toolboxActivity.startActivity(intent2);
                } else if (t910Var.equals(r910.a)) {
                    Intent intent3 = new Intent(toolboxActivity, (Class<?>) GuidesLandingPageActivity.class);
                    intent3.setFlags(268435456);
                    toolboxActivity.startActivity(intent3);
                } else if (t910Var.equals(p910.a)) {
                    ln1.f0(vbh.B(toolboxActivity.getLifecycle()), null, null, new j1z(toolboxActivity, null, (byte) 2), 3);
                } else {
                    if (!t910Var.equals(s910.a)) {
                        k530.a();
                        return null;
                    }
                    ln1.f0(vbh.B(toolboxActivity.getLifecycle()), null, null, new j1z(toolboxActivity, null, (byte) 3), 3);
                }
                return Unit.a;
            case 3:
                int i4 = ToolboxActivity.t;
                long j = ((q6p) obj).a;
                ParkActivityNavigationBehavior.Default r15 = ParkActivityNavigationBehavior.Default.b;
                Intent intent4 = new Intent(toolboxActivity, (Class<?>) ParkActivity.class);
                intent4.setFlags(131072);
                Bundle bundle2 = new Bundle();
                bundle2.putLong("ParkIdKey", j);
                bundle2.putParcelable("ParkNavigationBehavior", r15);
                intent4.putExtras(bundle2);
                intent4.addFlags(268435456);
                toolboxActivity.startActivity(intent4);
                return Unit.a;
            default:
                vnl vnlVar = (vnl) obj;
                int i5 = ToolboxActivity.t;
                vnlVar.getClass();
                final byte b4 = 21;
                gh5 gh5Var = new gh5(true, 466753141, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b5 = b4;
                        byte b6 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b5) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b7 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b7);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b6);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                });
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(d3z.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                final byte b5 = 8;
                uq50.s(vnlVar, uosVar.b(n2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1357776030, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b6 = b5;
                        byte b7 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b6) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b8 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b8);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b7);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b6 = HttpConstants.CR;
                uq50.s(vnlVar, uosVar.b(i2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 698709949, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b7 = b6;
                        byte b8 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b7) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b9 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b9);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b8);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b7 = 14;
                uq50.s(vnlVar, uosVar.b(t2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 39643868, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b8 = b7;
                        byte b9 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b8) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b10 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b10);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b9);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b8 = 15;
                uq50.s(vnlVar, uosVar.b(b3z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -619422213, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b9 = b8;
                        byte b10 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b9) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b11 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b11);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b10);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b9 = 16;
                uq50.s(vnlVar, uosVar.b(s2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1278488294, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b10 = b9;
                        byte b11 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b10) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b12 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b12);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b11);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b10 = 17;
                uq50.s(vnlVar, uosVar.b(o2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1937554375, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b11 = b10;
                        byte b12 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b11) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b13 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b13);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b12);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b11 = 18;
                uq50.s(vnlVar, uosVar.b(q2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1698346840, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b12 = b11;
                        byte b13 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b12) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b14 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b14);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b13);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b12 = 19;
                uq50.s(vnlVar, uosVar.b(f3z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1039280759, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b13 = b12;
                        byte b14 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b13) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b15 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b15);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b14);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b13 = 20;
                uq50.s(vnlVar, uosVar.b(r2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 380214678, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b14 = b13;
                        byte b15 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b14) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b16 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b16);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b15);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b14 = 22;
                uq50.s(vnlVar, uosVar.b(z2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -2119834104, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b15 = b14;
                        byte b16 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b15) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b17 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b17);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b16);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b15 = 23;
                uq50.s(vnlVar, uosVar.b(m2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1516067111, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b16 = b15;
                        byte b17 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b16) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b18 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b18);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b17);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                uq50.s(vnlVar, uosVar.b(x2z.class), aaaVar, y9aVar, null, null, null, null, c5q.e);
                final byte b16 = 0;
                a4e a4eVar = new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b17 = b16;
                        byte b18 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b17) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b19 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b19);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b18);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                };
                final byte b17 = 1;
                uq50.s(vnlVar, uosVar.b(e2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 197934949, a4eVar));
                uq50.s(vnlVar, uosVar.b(u2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -461131132, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b18 = b17;
                        byte b19 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b18) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b110 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b110);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b19);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                uq50.s(vnlVar, uosVar.b(c3z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1120197213, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b18 = b2;
                        byte b19 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b18) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b110 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b110);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b19);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                uq50.s(vnlVar, uosVar.b(g2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1779263294, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b18 = b3;
                        byte b19 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b18) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b110 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b110);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b19);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b18 = 4;
                uq50.s(vnlVar, uosVar.b(j2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1856637921, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b19 = b18;
                        byte b110 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b19) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b111 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b111);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b110);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b19 = 5;
                uq50.s(vnlVar, uosVar.b(l2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1197571840, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b19;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b20 = 6;
                uq50.s(vnlVar, uosVar.b(f2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 538505759, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b20;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b21 = 7;
                uq50.s(vnlVar, uosVar.b(y2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1076046135, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b21;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b22 = 9;
                uq50.s(vnlVar, uosVar.b(k2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1735112216, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b22;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b23 = 10;
                uq50.s(vnlVar, uosVar.b(v2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1900788999, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b23;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                uq50.s(vnlVar, uosVar.b(w2z.class), aaaVar, y9aVar, null, null, null, null, c5q.f);
                uq50.s(vnlVar, uosVar.b(a3z.class), aaaVar, y9aVar, null, null, null, null, c5q.g);
                final byte b24 = 11;
                uq50.s(vnlVar, uosVar.b(p2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -76409244, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b24;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                final byte b25 = 12;
                uq50.s(vnlVar, uosVar.b(d2z.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -735475325, new a4e() { // from class: f1z
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) throws IOException {
                        byte b110 = b25;
                        byte b111 = 1;
                        pk5 pk5Var = qk5.a;
                        ToolboxActivity toolboxActivity2 = toolboxActivity;
                        ic1 ic1Var = (ic1) obj2;
                        switch (b110) {
                            case 0:
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i6 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar.getClass();
                                ll20 ll20VarH = nmlVar.i.h();
                                el20 el20VarT = toolboxActivity2.t();
                                fw6 fw6Var = fw6.b;
                                qy1 qy1Var = (qy1) euw.m(yjx.d(fw6Var, ll20VarH, el20VarT, fw6Var), tos.a.b(qy1.class));
                                oy1.a.e(qy1Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 1:
                                nml nmlVar2 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i7 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar2.getClass();
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                el20 el20VarT2 = toolboxActivity2.t();
                                fw6 fw6Var2 = fw6.b;
                                k6p k6pVar = (k6p) euw.m(yjx.d(fw6Var2, ll20VarH2, el20VarT2, fw6Var2), tos.a.b(k6p.class));
                                q5p q5pVar = q5p.a;
                                wce wceVar = (wce) ((rk5) obj4);
                                boolean zJ = wceVar.j(toolboxActivity2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new i1z(toolboxActivity2, (byte) 3);
                                    wceVar.R0(objO0);
                                }
                                q5pVar.e(k6pVar, (Function1) objO0, wceVar, 392);
                                return Unit.a;
                            case 2:
                                ((Integer) obj5).getClass();
                                int i8 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                aa10 aa10Var = aa10.a;
                                wce wceVar2 = (wce) ((rk5) obj4);
                                boolean zJ2 = wceVar2.j(toolboxActivity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new h1z(toolboxActivity2, (byte) 1);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function0 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(toolboxActivity2);
                                Object objO2 = wceVar2.o0();
                                byte b112 = 2;
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new h1z(toolboxActivity2, (byte) 2);
                                    wceVar2.R0(objO2);
                                }
                                Function0 function1 = (Function0) objO2;
                                boolean zJ4 = wceVar2.j(toolboxActivity2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new i1z(toolboxActivity2, b112);
                                    wceVar2.R0(objO3);
                                }
                                aa10Var.e(function0, function1, (Function1) objO3, wceVar2, 3072);
                                return Unit.a;
                            case 3:
                                nml nmlVar3 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i9 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar3.getClass();
                                ll20 ll20VarH3 = nmlVar3.i.h();
                                el20 el20VarT3 = toolboxActivity2.t();
                                fw6 fw6Var3 = fw6.b;
                                r93 r93Var = (r93) euw.m(yjx.d(fw6Var3, ll20VarH3, el20VarT3, fw6Var3), tos.a.b(r93.class));
                                n93.b.g(r93Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 4:
                                rk5 rk5Var = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i10 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                File cacheDir = toolboxActivity2.getCacheDir();
                                cacheDir.getClass();
                                cgg cggVar = toolboxActivity2.k;
                                if (cggVar == null) {
                                    Intrinsics.l("deepLinkStrategies");
                                    throw null;
                                }
                                File file = new File(cacheDir, "index.html");
                                b2g.c(file, new a2g(cggVar));
                                dk8.a.e(file, rk5Var, 48);
                                return Unit.a;
                            case 5:
                                nml nmlVar4 = (nml) obj3;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                int i11 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar4.getClass();
                                ll20 ll20VarH4 = nmlVar4.i.h();
                                el20 el20VarT4 = toolboxActivity2.t();
                                fw6 fw6Var4 = fw6.b;
                                b7b b7bVar = (b7b) euw.m(yjx.d(fw6Var4, ll20VarH4, el20VarT4, fw6Var4), tos.a.b(b7b.class));
                                t6b t6bVar = t6b.a;
                                ix7 ix7Var = toolboxActivity2.h;
                                if (ix7Var == null) {
                                    Intrinsics.l("experimentDetailsVmFactory");
                                    throw null;
                                }
                                jx7 jx7Var = toolboxActivity2.i;
                                if (jx7Var != null) {
                                    t6bVar.e(b7bVar, ix7Var, jx7Var, rk5Var2, 3080);
                                    return Unit.a;
                                }
                                Intrinsics.l("editCustomVariantVmFactory");
                                throw null;
                            case 6:
                                nml nmlVar5 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i12 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar5.getClass();
                                ll20 ll20VarH5 = nmlVar5.i.h();
                                el20 el20VarT5 = toolboxActivity2.t();
                                fw6 fw6Var5 = fw6.b;
                                al2 al2Var = (al2) euw.m(yjx.d(fw6Var5, ll20VarH5, el20VarT5, fw6Var5), tos.a.b(al2.class));
                                wk2.a.e(al2Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 7:
                                nml nmlVar6 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i13 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar6.getClass();
                                ll20 ll20VarH6 = nmlVar6.i.h();
                                el20 el20VarT6 = toolboxActivity2.t();
                                fw6 fw6Var6 = fw6.b;
                                z4w z4wVar = (z4w) euw.m(yjx.d(fw6Var6, ll20VarH6, el20VarT6, fw6Var6), tos.a.b(z4w.class));
                                v4w.a.e(z4wVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 8:
                                nml nmlVar7 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i14 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar7.getClass();
                                ll20 ll20VarH7 = nmlVar7.i.h();
                                el20 el20VarT7 = toolboxActivity2.t();
                                fw6 fw6Var7 = fw6.b;
                                rtd rtdVar = (rtd) euw.m(yjx.d(fw6Var7, ll20VarH7, el20VarT7, fw6Var7), tos.a.b(rtd.class));
                                otd.a.e(rtdVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 9:
                                nml nmlVar8 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i15 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar8.getClass();
                                ll20 ll20VarH8 = nmlVar8.i.h();
                                el20 el20VarT8 = toolboxActivity2.t();
                                fw6 fw6Var8 = fw6.b;
                                fo9 fo9Var = (fo9) euw.m(yjx.d(fw6Var8, ll20VarH8, el20VarT8, fw6Var8), tos.a.b(fo9.class));
                                do9.a.e(fo9Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 10:
                                nml nmlVar9 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i16 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar9.getClass();
                                ll20 ll20VarH9 = nmlVar9.i.h();
                                el20 el20VarT9 = toolboxActivity2.t();
                                fw6 fw6Var9 = fw6.b;
                                nip nipVar = (nip) euw.m(yjx.d(fw6Var9, ll20VarH9, el20VarT9, fw6Var9), tos.a.b(nip.class));
                                jip.a.g(nipVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 11:
                                nml nmlVar10 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i17 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar10.getClass();
                                ll20 ll20VarH10 = nmlVar10.i.h();
                                el20 el20VarT10 = toolboxActivity2.t();
                                fw6 fw6Var10 = fw6.b;
                                tsk tskVar = (tsk) euw.m(yjx.d(fw6Var10, ll20VarH10, el20VarT10, fw6Var10), tos.a.b(tsk.class));
                                isk.a.e(tskVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 12:
                                nml nmlVar11 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i18 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar11.getClass();
                                ll20 ll20VarH11 = nmlVar11.i.h();
                                el20 el20VarT11 = toolboxActivity2.t();
                                fw6 fw6Var11 = fw6.b;
                                n01 n01Var = (n01) euw.m(yjx.d(fw6Var11, ll20VarH11, el20VarT11, fw6Var11), tos.a.b(n01.class));
                                c01.a.e(n01Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 13:
                                nml nmlVar12 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i19 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar12.getClass();
                                ll20 ll20VarH12 = nmlVar12.i.h();
                                el20 el20VarT12 = toolboxActivity2.t();
                                fw6 fw6Var12 = fw6.b;
                                f47 f47Var = (f47) euw.m(yjx.d(fw6Var12, ll20VarH12, el20VarT12, fw6Var12), tos.a.b(f47.class));
                                g37.a.e(f47Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 14:
                                nml nmlVar13 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i20 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar13.getClass();
                                ll20 ll20VarH13 = nmlVar13.i.h();
                                el20 el20VarT13 = toolboxActivity2.t();
                                fw6 fw6Var13 = fw6.b;
                                myn mynVar = (myn) euw.m(yjx.d(fw6Var13, ll20VarH13, el20VarT13, fw6Var13), tos.a.b(myn.class));
                                rxn.a.e(mynVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 15:
                                nml nmlVar14 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i21 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar14.getClass();
                                ll20 ll20VarH14 = nmlVar14.i.h();
                                el20 el20VarT14 = toolboxActivity2.t();
                                fw6 fw6Var14 = fw6.b;
                                h5z h5zVar = (h5z) euw.m(yjx.d(fw6Var14, ll20VarH14, el20VarT14, fw6Var14), tos.a.b(h5z.class));
                                a5z.a.e(h5zVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 16:
                                nml nmlVar15 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i22 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar15.getClass();
                                ll20 ll20VarH15 = nmlVar15.i.h();
                                el20 el20VarT15 = toolboxActivity2.t();
                                fw6 fw6Var15 = fw6.b;
                                k0n k0nVar = (k0n) euw.m(yjx.d(fw6Var15, ll20VarH15, el20VarT15, fw6Var15), tos.a.b(k0n.class));
                                bzm.a.e(k0nVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 17:
                                nml nmlVar16 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i23 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar16.getClass();
                                ll20 ll20VarH16 = nmlVar16.i.h();
                                el20 el20VarT16 = toolboxActivity2.t();
                                fw6 fw6Var16 = fw6.b;
                                wdk wdkVar = (wdk) euw.m(yjx.d(fw6Var16, ll20VarH16, el20VarT16, fw6Var16), tos.a.b(wdk.class));
                                ldk.a.e(wdkVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 18:
                                ((Integer) obj5).getClass();
                                int i24 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                blm blmVar = blm.a;
                                ToolboxActivity toolboxActivity3 = toolboxActivity;
                                plm plmVar = (plm) toolboxActivity3.q.getValue();
                                wce wceVar3 = (wce) ((rk5) obj4);
                                boolean zJ5 = wceVar3.j(toolboxActivity3);
                                Object objO4 = wceVar3.o0();
                                if (zJ5 || objO4 == pk5Var) {
                                    jxw jxwVar = new jxw(0, toolboxActivity3, ToolboxActivity.class, "showNavigatorSandboxLayerMenu", "showNavigatorSandboxLayerMenu()V", 0, (byte) 12);
                                    wceVar3.R0(jxwVar);
                                    objO4 = jxwVar;
                                }
                                blmVar.e(plmVar, (Function0) ((dfh) objO4), wceVar3, 392);
                                return Unit.a;
                            case 19:
                                nml nmlVar17 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i25 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar17.getClass();
                                ll20 ll20VarH17 = nmlVar17.i.h();
                                el20 el20VarT17 = toolboxActivity2.t();
                                fw6 fw6Var17 = fw6.b;
                                xe20 xe20Var = (xe20) euw.m(yjx.d(fw6Var17, ll20VarH17, el20VarT17, fw6Var17), tos.a.b(xe20.class));
                                pe20.a.e(xe20Var, (rk5) obj4, 56);
                                return Unit.a;
                            case 20:
                                nml nmlVar18 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i26 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar18.getClass();
                                ll20 ll20VarH18 = nmlVar18.i.h();
                                el20 el20VarT18 = toolboxActivity2.t();
                                fw6 fw6Var18 = fw6.b;
                                drm drmVar = (drm) euw.m(yjx.d(fw6Var18, ll20VarH18, el20VarT18, fw6Var18), tos.a.b(drm.class));
                                hqm.a.e(drmVar, (rk5) obj4, 56);
                                return Unit.a;
                            case 21:
                                ((Integer) obj5).getClass();
                                int i27 = ToolboxActivity.t;
                                ic1Var.getClass();
                                ((nml) obj3).getClass();
                                ao10 ao10Var = ao10.a;
                                el20 el20VarT19 = toolboxActivity2.t();
                                wce wceVar4 = (wce) ((rk5) obj4);
                                boolean zJ6 = wceVar4.j(toolboxActivity2);
                                Object objO5 = wceVar4.o0();
                                if (zJ6 || objO5 == pk5Var) {
                                    objO5 = new i1z(toolboxActivity2, (byte) 0);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function2 = (Function1) objO5;
                                boolean zJ7 = wceVar4.j(toolboxActivity2);
                                Object objO6 = wceVar4.o0();
                                if (zJ7 || objO6 == pk5Var) {
                                    objO6 = new i1z(toolboxActivity2, b111);
                                    wceVar4.R0(objO6);
                                }
                                ao10Var.e(el20VarT19, function2, (Function1) objO6, wceVar4, 3072);
                                return Unit.a;
                            case 22:
                                nml nmlVar19 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i28 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar19.getClass();
                                ll20 ll20VarH19 = nmlVar19.i.h();
                                el20 el20VarT20 = toolboxActivity2.t();
                                fw6 fw6Var19 = fw6.b;
                                j2y j2yVar = (j2y) euw.m(yjx.d(fw6Var19, ll20VarH19, el20VarT20, fw6Var19), tos.a.b(j2y.class));
                                b2y b2yVar = b2y.a;
                                SimpleDateFormat simpleDateFormat = j2y.f;
                                b2yVar.e(j2yVar, (rk5) obj4, 56);
                                return Unit.a;
                            default:
                                nml nmlVar20 = (nml) obj3;
                                ((Integer) obj5).getClass();
                                int i29 = ToolboxActivity.t;
                                ic1Var.getClass();
                                nmlVar20.getClass();
                                ll20 ll20VarH20 = nmlVar20.i.h();
                                el20 el20VarT21 = toolboxActivity2.t();
                                fw6 fw6Var20 = fw6.b;
                                ezb ezbVar = (ezb) euw.m(yjx.d(fw6Var20, ll20VarH20, el20VarT21, fw6Var20), tos.a.b(ezb.class));
                                yyb yybVar = yyb.a;
                                SimpleDateFormat simpleDateFormat2 = ezb.d;
                                yybVar.e(ezbVar, (rk5) obj4, 56);
                                return Unit.a;
                        }
                    }
                }));
                return Unit.a;
        }
    }
}
