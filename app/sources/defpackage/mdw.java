package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.userleap.Sprig;
import com.userleap.SurveyState;
import io.ktor.server.http.content.StaticContentConfig;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mdw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mdw(cf7 cf7Var, String str, long j) {
        this.b = (byte) 20;
        this.c = cf7Var;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x03e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v20 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        q qVar;
        int i;
        jny jnyVarB;
        jny jnyVarB2;
        jny jnyVarB3;
        eny enyVar;
        v71 v71VarJ;
        dny dnyVar;
        byte b = 23;
        byte b2 = 10;
        byte b3 = 2;
        byte b4 = 4;
        nvw nvwVarC = 0;
        nvwVarC = 0;
        final byte b5 = 0;
        b5 = 0;
        final byte b6 = 1;
        switch (this.b) {
            case 0:
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) this.c;
                fa5 fa5Var = (fa5) this.d;
                usu usuVar = SingleCommunityFeedPostFragment.D;
                ((xkg) obj).getClass();
                ln1.f0(vbh.B(singleCommunityFeedPostFragment.getLifecycle()), null, null, new uds(singleCommunityFeedPostFragment, ((ca5) fa5Var).a, null, (byte) 7), 3);
                return Unit.a;
            case 1:
                er9 er9Var = (er9) this.c;
                bls blsVar = (bls) this.d;
                hb1 hb1Var = (hb1) obj;
                er9Var.a(((Number) hb1Var.e()).floatValue() - blsVar.b);
                blsVar.b = ((Number) hb1Var.e()).floatValue();
                return Unit.a;
            case 2:
                tmw tmwVar = (tmw) this.c;
                Function0 function0 = (Function0) this.d;
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
                y1x y1xVar = tmwVar.k;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                tmwVar.k = ln1.f0(a930.G(tmwVar), tmwVar.g, null, new ojb(tmwVar, zBooleanValue, nvwVarC, b6), 2);
                return new zjb(r8iVar, tmwVar, b6);
            case 3:
                jzw jzwVar = (jzw) this.c;
                tfj tfjVar = jzwVar.d;
                String str = (String) this.d;
                SurveyState surveyState = (SurveyState) obj;
                surveyState.getClass();
                int i2 = hzw.a[surveyState.ordinal()];
                if (i2 == 1) {
                    WeakReference weakReference = jzwVar.f;
                    if (weakReference != null && (qVar = (q) weakReference.get()) != null) {
                        Sprig.INSTANCE.presentSurvey(qVar);
                    }
                } else if (i2 == 2) {
                    tfj.i(tfjVar, "SprigPlatformDelegate", "Sprig: tracking " + str + " & survey state is disabled: " + surveyState, null, 12);
                } else if (i2 == 3) {
                    tfj.i(tfjVar, "SprigPlatformDelegate", "Sprig: tracking " + str + " & survey state is no_survey: " + surveyState, null, 12);
                } else {
                    if (i2 != 4) {
                        k530.a();
                        return null;
                    }
                    tfj.i(tfjVar, "SprigPlatformDelegate", "Sprig: tracking " + str + " & a previous survey is pending: " + surveyState, null, 12);
                }
                return Unit.a;
            case 4:
                q0x q0xVar = (q0x) this.c;
                Function1 function1 = (Function1) this.d;
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new o0x(b5), null, new gh5(true, -1849720542, new x4u(q0xVar, b2)));
                gwh.g(gwhVar, q0xVar.a.size(), null, new gh5(true, -1336829221, new fr(q0xVar, function1, (byte) 22)), 14);
                return Unit.a;
            case 5:
                ArrayList arrayList = (ArrayList) this.c;
                ak3 ak3Var = (ak3) this.d;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                for (Pair pair : CollectionsKt.U0(arrayList, (List) ak3Var.e)) {
                    idq.n(idqVar, (jdq) pair.b, ((mug) pair.c).a);
                }
                return Unit.a;
            case 6:
                unm unmVar = (unm) this.c;
                s0k s0kVar = (s0k) this.d;
                t3x t3xVar = (t3x) obj;
                t3xVar.getClass();
                return new qin(((un8) unmVar.c).v(s0kVar), new s3x(new lqw(t3xVar, b4), b3), (byte) 0);
            case 7:
                String str2 = (String) this.c;
                t3x t3xVar2 = (t3x) this.d;
                ((Unit) obj).getClass();
                return new Pair(str2, t3xVar2);
            case 8:
                return StaticContentConfig.contentType$lambda$3((Function1) this.c, (StaticContentConfig) this.d, obj);
            case 9:
                qbx qbxVar = (qbx) this.c;
                uhl uhlVar = (uhl) this.d;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (!zBooleanValue2) {
                    qbxVar.getClass();
                } else if (qbxVar.e.g() + 1 > qbxVar.a.m() - 1) {
                    b5 = 1;
                }
                if (b5 != 0) {
                    ((Function0) uhlVar.getValue()).invoke();
                } else {
                    qbxVar.b(qbxVar.e.g() + (zBooleanValue2 ? 1 : -1));
                }
                return Unit.a;
            case 10:
                final ftg ftgVar = (ftg) this.c;
                dol dolVar = (dol) this.d;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                fgh fghVarA = tos.a(j2t.class);
                t8h t8hVar = u8h.d;
                Map mapB = rjk.b(new Pair(fghVarA, new enh(t8hVar, jq6.i0(t8hVar.b, tos.a(j2t.class)), true)));
                gh5 gh5Var = new gh5(true, -1492242959, new klx(ftgVar, dolVar));
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(igx.class), mapB, y9aVar, null, null, null, null, gh5Var);
                gh5 gh5Var2 = new gh5(true, -1427750744, new a4e() { // from class: llx
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b7 = b5;
                        pk5 pk5Var = qk5.a;
                        ftg ftgVar2 = ftgVar;
                        ic1 ic1Var = (ic1) obj2;
                        nml nmlVar = (nml) obj3;
                        rk5 rk5Var = (rk5) obj4;
                        Integer num = (Integer) obj5;
                        switch (b7) {
                            case 0:
                                sh5.v(num, ic1Var, nmlVar);
                                wce wceVar = (wce) rk5Var;
                                Activity activity = (Activity) wceVar.n(s3j.a);
                                v030 v030Var = (v030) ftgVar2.h;
                                boolean zJ = wceVar.j(activity);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new uss(activity, (byte) 2);
                                    wceVar.R0(objO0);
                                }
                                tsi.x(v030Var, (Function0) objO0, wceVar, 0);
                                break;
                            default:
                                num.getClass();
                                ic1Var.getClass();
                                nmlVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                Activity activity2 = (Activity) wceVar2.n(s3j.a);
                                pgx pgxVar = (pgx) gfj.j0(nmlVar, tos.a.b(pgx.class));
                                ss4 ss4Var = ss4.s;
                                dss dssVar = pgxVar.a;
                                el20 el20Var = (el20) ftgVar2.c;
                                boolean zJ2 = wceVar2.j(activity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new uss(activity2, (byte) 3);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function2 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(activity2) | wceVar2.j(ftgVar2);
                                Object objO2 = wceVar2.o0();
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new e4w((Object) activity2, (Object) ftgVar2, (byte) 16);
                                    wceVar2.R0(objO2);
                                }
                                Function2 function3 = (Function2) objO2;
                                boolean zJ4 = wceVar2.j(activity2) | wceVar2.j(ftgVar2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new ali(activity2, ftgVar2);
                                    wceVar2.R0(objO3);
                                }
                                ss4Var.E(dssVar, el20Var, function2, function3, (Function1) objO3, wceVar2, 196608);
                                break;
                        }
                        return Unit.a;
                    }
                });
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                uq50.s(vnlVar, uosVar.b(qgx.class), aaaVar, y9aVar, null, null, null, null, gh5Var2);
                lgx lgxVar = mgx.Companion;
                fgh fghVarB = tos.b(ffc.class);
                xzo xzoVar = t8hVar.b;
                uq50.s(vnlVar, uosVar.b(mgx.class), rjk.b(new Pair(fghVarB, new enh(t8hVar, jq6.i0(xzoVar, tos.b(ffc.class)), false))), y9aVar, null, null, null, null, new gh5(true, -1258499159, new klx(dolVar, ftgVar)));
                ogx ogxVar = pgx.Companion;
                uq50.s(vnlVar, uosVar.b(pgx.class), rjk.b(new Pair(tos.b(dss.class), new enh(t8hVar, jq6.i0(xzoVar, tos.b(dss.class)), false))), y9aVar, null, null, null, null, new gh5(true, -1089247574, new a4e() { // from class: llx
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b7 = b6;
                        pk5 pk5Var = qk5.a;
                        ftg ftgVar2 = ftgVar;
                        ic1 ic1Var = (ic1) obj2;
                        nml nmlVar = (nml) obj3;
                        rk5 rk5Var = (rk5) obj4;
                        Integer num = (Integer) obj5;
                        switch (b7) {
                            case 0:
                                sh5.v(num, ic1Var, nmlVar);
                                wce wceVar = (wce) rk5Var;
                                Activity activity = (Activity) wceVar.n(s3j.a);
                                v030 v030Var = (v030) ftgVar2.h;
                                boolean zJ = wceVar.j(activity);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new uss(activity, (byte) 2);
                                    wceVar.R0(objO0);
                                }
                                tsi.x(v030Var, (Function0) objO0, wceVar, 0);
                                break;
                            default:
                                num.getClass();
                                ic1Var.getClass();
                                nmlVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                Activity activity2 = (Activity) wceVar2.n(s3j.a);
                                pgx pgxVar = (pgx) gfj.j0(nmlVar, tos.a.b(pgx.class));
                                ss4 ss4Var = ss4.s;
                                dss dssVar = pgxVar.a;
                                el20 el20Var = (el20) ftgVar2.c;
                                boolean zJ2 = wceVar2.j(activity2);
                                Object objO1 = wceVar2.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    objO1 = new uss(activity2, (byte) 3);
                                    wceVar2.R0(objO1);
                                }
                                Function0 function2 = (Function0) objO1;
                                boolean zJ3 = wceVar2.j(activity2) | wceVar2.j(ftgVar2);
                                Object objO2 = wceVar2.o0();
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new e4w((Object) activity2, (Object) ftgVar2, (byte) 16);
                                    wceVar2.R0(objO2);
                                }
                                Function2 function3 = (Function2) objO2;
                                boolean zJ4 = wceVar2.j(activity2) | wceVar2.j(ftgVar2);
                                Object objO3 = wceVar2.o0();
                                if (zJ4 || objO3 == pk5Var) {
                                    objO3 = new ali(activity2, ftgVar2);
                                    wceVar2.R0(objO3);
                                }
                                ss4Var.E(dssVar, el20Var, function2, function3, (Function1) objO3, wceVar2, 196608);
                                break;
                        }
                        return Unit.a;
                    }
                }));
                return Unit.a;
            case 11:
                dol dolVar2 = (dol) this.c;
                Activity activity = (Activity) this.d;
                ddc ddcVar = (ddc) obj;
                nml nmlVarO = dolVar2.b.o();
                if (nmlVarO != null) {
                    if (ddcVar != null) {
                        t8h t8hVar2 = u8h.d;
                        spu spuVarA = nmlVarO.a();
                        t8hVar2.getClass();
                        spuVarA.c(t8hVar2.c(cn3.V(ddc.Companion.serializer()), ddcVar), "feature_benefits_dismissed_result");
                    }
                    dolVar2.e();
                } else if (activity != null) {
                    if (ddcVar != null) {
                        Intent intent = new Intent();
                        t8h t8hVar3 = u8h.d;
                        try {
                            t8hVar3.getClass();
                            Intent intentPutExtra = intent.putExtra("feature_benefits_result", t8hVar3.c(ddc.Companion.serializer(), ddcVar));
                            intentPutExtra.getClass();
                            intent = intentPutExtra;
                        } catch (Exception unused) {
                        }
                        activity.setResult(-1, intent);
                    }
                    activity.finish();
                }
                return Unit.a;
            case 12:
                nmx nmxVar = (nmx) this.c;
                beq beqVar = (beq) this.d;
                omx omxVarC6 = nmxVar.U4();
                ae9 ae9Var = wd9.a;
                wdq wdqVar = beqVar.a;
                nnx nnxVar = wdqVar.a;
                String str3 = wdqVar.d.b;
                nnxVar.getClass();
                str3.getClass();
                if (nnxVar.equals(lnx.INSTANCE)) {
                    i = R.string.manage_subscription_web_resubscribe_dialog_peak_title;
                } else {
                    if (!nnxVar.equals(mnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    i = R.string.manage_subscription_web_resubscribe_dialog_plus_title;
                }
                return omx.c(omxVarC6, null, new ae9(new bpy(i), new uoy(R.string.manage_subscription_web_resubscribe_dialog_description, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str3)}, 1)), new bpy(R.string.manage_subscription_resume_subscription), new bpy(R.string.manage_subscription_cross_platform_dismiss), td9.a), false, null, false, false, null, false, null, 509);
            case 13:
                jk8 jk8Var = (jk8) this.c;
                hrx hrxVar = (hrx) this.d;
                ((r8i) obj).getClass();
                if (jk8Var.a()) {
                    hrxVar.g.j(a930.G(hrxVar));
                }
                return new ql((byte) 8);
            case 14:
                lg4 lg4Var = (lg4) this.c;
                Function1 function2 = (Function1) this.d;
                Integer num = (Integer) obj;
                num.intValue();
                lg4Var.B6();
                function2.invoke(num);
                return Unit.a;
            case 15:
                fjk fjkVar = (fjk) this.c;
                Function1 function3 = (Function1) this.d;
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                f9j.p(cyxVar, fjkVar);
                function3.invoke(cyxVar);
                return Unit.a;
            case 16:
                return new wx2((uhl) this.c, (lgl) this.d, (byte) 25);
            case 17:
                uf1 uf1Var = (uf1) this.c;
                hqw hqwVar = ((udi) this.d).b;
                eiy eiyVar = (eiy) obj;
                idi idiVar = (idi) uf1Var.a;
                jny jnyVarB4 = idiVar.b();
                nvw nvwVar = jnyVarB4 != null ? jnyVarB4.a : null;
                nvw nvwVarC2 = ((hqwVar.g() & 1) == 0 || (jnyVarB3 = idiVar.b()) == null) ? null : jnyVarB3.b;
                if (nvwVar != null) {
                    nvwVarC2 = nvwVar.c(nvwVarC2);
                }
                nvw nvwVarC3 = ((hqwVar.g() & 2) == 0 || (jnyVarB2 = idiVar.b()) == null) ? null : jnyVarB2.c;
                if (nvwVarC2 != null) {
                    nvwVarC3 = nvwVarC2.c(nvwVarC3);
                }
                if ((hqwVar.g() & 4) != 0 && (jnyVarB = idiVar.b()) != null) {
                    nvwVarC = jnyVarB.d;
                }
                if (nvwVarC3 != null) {
                    nvwVarC = nvwVarC3.c(nvwVarC);
                }
                zks zksVar = new zks();
                vf1 vf1Var = eiyVar.a;
                qks qksVar = new qks(zksVar, uf1Var, nvwVarC, b);
                vf1Var.getClass();
                tf1 tf1Var = new tf1(vf1Var);
                ArrayList arrayList2 = tf1Var.d;
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    uf1 uf1Var2 = (uf1) qksVar.invoke(((sf1) arrayList2.get(i3)).a(Level.ALL_INT));
                    arrayList2.set(i3, new sf1(uf1Var2.b, uf1Var2.c, uf1Var2.a, uf1Var2.d));
                }
                eiyVar.b = tf1Var.i();
                return Unit.a;
            case 18:
                iny inyVar = (iny) this.c;
                uf1 uf1Var3 = (uf1) this.d;
                rdt rdtVar = (rdt) obj;
                vf1 vf1Var2 = inyVar.b;
                uhl uhlVar2 = inyVar.a;
                eny enyVar2 = (eny) ((nqw) uhlVar2).getValue();
                if (Intrinsics.f(vf1Var2, (enyVar2 == null || (dnyVar = enyVar2.a) == null) ? null : dnyVar.a) && (enyVar = (eny) ((nqw) uhlVar2).getValue()) != null) {
                    tel telVar = enyVar.b;
                    uf1 uf1VarC = iny.c(uf1Var3, enyVar);
                    if (uf1VarC == null) {
                        v71VarJ = null;
                    } else {
                        int i4 = uf1VarC.c;
                        int i5 = uf1VarC.b;
                        v71VarJ = enyVar.j(i5, i4);
                        zis zisVarB = enyVar.b(i5);
                        int i6 = i4 - 1;
                        v71VarJ.l(((((long) Float.floatToRawIntBits(telVar.d(i5) == telVar.d(i6) ? Math.min(enyVar.b(i6).a, zisVarB.a) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(zisVarB.b)) & 4294967295L)) ^ (-9223372034707292160L));
                    }
                } else {
                    v71VarJ = null;
                }
                g3b g3bVar = v71VarJ != null ? new g3b(v71VarJ) : null;
                if (g3bVar != null) {
                    rdtVar.x(g3bVar);
                    rdtVar.f(true);
                }
                return Unit.a;
            case 19:
                List list = (List) this.c;
                List list2 = (List) this.d;
                idq idqVar2 = (idq) obj;
                if (list != null) {
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Pair pair2 = (Pair) list.get(i7);
                        idq.n(idqVar2, (jdq) pair2.b, ((mug) pair2.c).a);
                    }
                }
                if (list2 != null) {
                    int size3 = list2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Pair pair3 = (Pair) list2.get(i8);
                        jdq jdqVar = (jdq) pair3.b;
                        Function0 function4 = (Function0) pair3.c;
                        idq.n(idqVar2, jdqVar, function4 != null ? ((mug) function4.invoke()).a : 0L);
                    }
                }
                return Unit.a;
            case 20:
                cf7 cf7Var = (cf7) this.c;
                String str4 = (String) this.d;
                fdk fdkVar = (fdk) obj;
                fdkVar.getClass();
                synchronized (cf7Var.j) {
                    cf7Var.b = true;
                    y.e((String) cf7Var.c, "Downloads available");
                    Unit unit = Unit.a;
                }
                if (TextUtils.isEmpty(str4)) {
                    String str5 = (String) cf7Var.c;
                    str5.getClass();
                    y.c(str5, "Attempting to create a download with a null layerUid", true);
                    return Unit.a;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strF = rr4.f();
                String strZ = s39.z("Tile_Archive_Enqueued");
                HashMap map = new HashMap();
                String strK = fbu.k("downloadId", map, strF, strZ);
                HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
                long jP = ((hm2) cf7Var.h).k.p();
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(s39.z("userId"), String.valueOf(jP));
                String strZ2 = s39.z(strK);
                HashMap map3 = !map2.isEmpty() ? new HashMap(map2) : null;
                long j = fdkVar.e;
                if (map3 == null) {
                    map3 = new HashMap();
                }
                map3.put(s39.z("mapId"), String.valueOf(j));
                String strZ3 = s39.z(strZ2);
                HashMap map4 = map3.isEmpty() ? null : new HashMap(map3);
                long j2 = fdkVar.b;
                if (map4 == null) {
                    map4 = new HashMap();
                }
                map4.put(s39.z("mapLocalId"), String.valueOf(j2));
                uq50.e0(new s39(strZ3, map4).V("layer", str4).V("timestamp", hyg.a()).V("applicationState", "foreground").V("retry", "false"));
                gnk gnkVarE = ((v1k) cf7Var.f).f0(fdkVar, str4, strF, null, null).e(tvu.a);
                gif gifVar = tvu.e;
                cn1.d0(gifVar, "scheduler is null");
                new gnk(gnkVarE, gifVar, b5).b(new b7s(new usy(cf7Var, (byte) 0), b), new b7s(new x5x(cf7Var, strF, fdkVar, str4, jCurrentTimeMillis), (byte) 24), new i8c(b6));
                return Unit.a;
            case 21:
                j3z j3zVar = (j3z) this.c;
                uhl uhlVar3 = (uhl) this.d;
                uhlVar3.setValue(((Boolean) obj).booleanValue() ? CollectionsKt.t0((List) uhlVar3.getValue(), j3zVar) : CollectionsKt.o0(j3zVar, (List) uhlVar3.getValue()));
                return Unit.a;
            case 22:
                w5x w5xVar = (w5x) this.c;
                final h5z h5zVar = (h5z) this.d;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                List list3 = (List) w5xVar.getValue();
                m0iVar.f(list3.size(), null, new dlp(list3, (byte) 11), new gh5(true, 802480018, new g01(list3, h5zVar, b2)));
                m0i.e(m0iVar, null, null, new gh5(true, -1163980315, new y3e() { // from class: c5z
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b7 = b5;
                        pk5 pk5Var = qk5.a;
                        l7l l7lVar = l7l.b;
                        h5z h5zVar2 = h5zVar;
                        byte b8 = 1;
                        switch (b7) {
                            case 0:
                                rk5 rk5Var = (rk5) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((exh) obj2).getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    jy9 jy9Var = jy9.r;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    apy apyVar = new apy("Clear Live Share Intro tooltip");
                                    boolean zJ = wceVar.j(h5zVar2);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new b5z(h5zVar2, (byte) 2);
                                        wceVar.R0(objO0);
                                    }
                                    jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var2 = (rk5) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((exh) obj2).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    jy9 jy9Var2 = jy9.r;
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    apy apyVar2 = new apy("Clear Tagalong Tooltip");
                                    boolean zJ2 = wceVar2.j(h5zVar2);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new b5z(h5zVar2, b8);
                                        wceVar2.R0(objO1);
                                    }
                                    jy9Var2.y(apyVar2, null, (Function0) objO1, o7lVarE2, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                                    e78.d(wceVar2, phw.g(l7lVar, y29.E));
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                m0i.e(m0iVar, null, null, new gh5(true, 583640334, new y3e() { // from class: c5z
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        byte b7 = b6;
                        pk5 pk5Var = qk5.a;
                        l7l l7lVar = l7l.b;
                        h5z h5zVar2 = h5zVar;
                        byte b8 = 1;
                        switch (b7) {
                            case 0:
                                rk5 rk5Var = (rk5) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((exh) obj2).getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    jy9 jy9Var = jy9.r;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    apy apyVar = new apy("Clear Live Share Intro tooltip");
                                    boolean zJ = wceVar.j(h5zVar2);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new b5z(h5zVar2, (byte) 2);
                                        wceVar.R0(objO0);
                                    }
                                    jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var2 = (rk5) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((exh) obj2).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    jy9 jy9Var2 = jy9.r;
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    apy apyVar2 = new apy("Clear Tagalong Tooltip");
                                    boolean zJ2 = wceVar2.j(h5zVar2);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new b5z(h5zVar2, b8);
                                        wceVar2.R0(objO1);
                                    }
                                    jy9Var2.y(apyVar2, null, (Function0) objO1, o7lVarE2, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                                    e78.d(wceVar2, phw.g(l7lVar, y29.E));
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                return Unit.a;
            case 23:
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = (TrackingSaveTrailSelectionListFragment) this.c;
                lxm lxmVar = (lxm) this.d;
                Pair pair4 = (Pair) obj;
                kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                List list4 = (List) pair4.b;
                d4y d4yVar = (d4y) pair4.c;
                trackingSaveTrailSelectionListFragment.getClass();
                ArrayList<ysb> arrayList3 = new ArrayList();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    ysb ysbVar = ((yob) it.next()).d;
                    if (ysbVar != null) {
                        arrayList3.add(ysbVar);
                    }
                }
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (ysb ysbVar2 : arrayList3) {
                    k60 k60Var = ysbVar2.a;
                    z70 z70Var = ysbVar2.h;
                    s60 s60Var = ysbVar2.b;
                    y60 y60Var = ysbVar2.c;
                    i70 i70Var = ysbVar2.e;
                    m80 m80VarV = zti.V(ysbVar2);
                    Context contextRequireContext = trackingSaveTrailSelectionListFragment.requireContext();
                    contextRequireContext.getClass();
                    riz rizVarU = hct.u(k60Var, z70Var, s60Var, y60Var, i70Var, m80VarV, contextRequireContext, d4yVar, null, w6v.BROAD, new qiz(((Boolean) trackingSaveTrailSelectionListFragment.q.getValue()).booleanValue()), null, lxmVar);
                    lxm lxmVar2 = lxmVar;
                    mi6 mi6Var = new mi6(rizVarU);
                    xe6 xe6Var = trackingSaveTrailSelectionListFragment.n;
                    if (xe6Var == null) {
                        Intrinsics.l("contentListGroupFactory");
                        throw null;
                    }
                    arrayList4.add(xe6Var.a(j740.Y(mi6Var, false, false), lxmVar2, false));
                    lxmVar = lxmVar2;
                }
                ((w7f) trackingSaveTrailSelectionListFragment.f.getValue()).k(arrayList4, true);
                return Unit.a;
            case 24:
                ((ahz) this.c).d(((Integer) obj).intValue(), ((yiz) this.d).l);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                sqw sqwVar = (sqw) this.c;
                v100 v100Var = (v100) this.d;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                sqwVar.put(Integer.valueOf(v100Var.hashCode()), new z1o(guhVar.V(0L)));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.c;
                uj20 uj20Var = (uj20) this.d;
                t60 t60Var = (t60) obj;
                wtz wtzVar = TrailDetailsFragment.A2;
                t60Var.getClass();
                vie vieVar = t60Var.g.b;
                double d = vieVar.b;
                double d2 = vieVar.c;
                if (d != 0.0d && d2 != 0.0d) {
                    ykg ykgVar = trailDetailsFragment.K;
                    if (ykgVar == null) {
                        Intrinsics.l("openDirectionsChooserUseCase");
                        throw null;
                    }
                    if (ykgVar.d(uj20Var, d, d2) instanceof r8o) {
                        Toast.makeText(uj20Var, R.string.message_map_support_not_present, 0).show();
                    }
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                x700 x700Var = (x700) this.c;
                y700 y700Var = (y700) this.d;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                x700Var.b.E(ofuVar, y700Var);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                o9z o9zVar = (o9z) this.c;
                Function1 function5 = (Function1) this.d;
                gwh gwhVar2 = (gwh) obj;
                gwhVar2.getClass();
                tfg tfgVar = o9zVar.a;
                gwhVar2.f(tfgVar.b.size(), null, null, new dlp(tfgVar, HttpConstants.CR), new gh5(true, -1942245546, new tk(tfgVar, function5, b4)));
                return Unit.a;
            default:
                n900 n900Var = (n900) this.c;
                o900 o900Var = (o900) this.d;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Long.valueOf(n900Var.b.G(ofuVar2, o900Var));
        }
    }

    public /* synthetic */ mdw(iny inyVar, uf1 uf1Var, udi udiVar) {
        this.b = (byte) 17;
        this.c = uf1Var;
        this.d = udiVar;
    }

    public /* synthetic */ mdw(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
