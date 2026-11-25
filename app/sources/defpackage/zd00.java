package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.multiuseravatar.HorizontalMultiUserAvatar;
import com.google.android.gms.location.ActivityRecognition;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zd00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zd00(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v11 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        m020 m020VarB;
        byte b = 20;
        byte b2 = 4;
        byte b3 = 2;
        byte b4 = 3;
        Long l = 0;
        final byte b5 = 1;
        switch (this.b) {
            case 0:
                ae00 ae00Var = (ae00) this.c;
                yd00 yd00Var = (yd00) this.d;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ae00Var.b.E(ofuVar, yd00Var);
                return Unit.a;
            case 1:
                je00 je00Var = (je00) this.c;
                ihn ihnVar = (ihn) this.d;
                lvw lvwVar = (lvw) obj;
                String str = ke00.a;
                lvwVar.getClass();
                tfj.i(lvwVar.d, ke00.a, "performSyncObservable", null, 12);
                je00Var.v();
                qgn.k(new vf3(new ge00(je00Var, lvwVar), b3), new vf3(new n63((Object) new xh(je00Var, je00Var.p, je00Var.q, lvwVar, new he00(je00Var, b3)), je00Var.l.k.p(), (byte) (false ? 1 : 0)), b3)).b(new vnh(new sni(), new e8k(je00Var, lvwVar, ihnVar, b3), new noi(je00Var, ihnVar)));
                return null;
            case 2:
                TrailReviewEditBottomSheet trailReviewEditBottomSheet = (TrailReviewEditBottomSheet) this.c;
                pjt pjtVar = (pjt) this.d;
                ihs ihsVarC0 = trailReviewEditBottomSheet.c0();
                Long lValueOf = Long.valueOf(((Number) trailReviewEditBottomSheet.t.getValue()).longValue());
                ggz activity = ((fet) obj).getActivity();
                ihsVarC0.B6(pjtVar, lValueOf, activity != null ? Long.valueOf(activity.getLocalId()) : 0, qr0.TrailDetails);
                return Unit.a;
            case 3:
                fet fetVar = (fet) this.c;
                jj00 jj00Var = (jj00) this.d;
                ((fet) obj).getClass();
                return hzg.J(Long.valueOf(fetVar.getAssociatedRecordingRemoteId())) ? new nin(jj00Var.j.f0(fetVar.getAssociatedRecordingRemoteId()).s(new ozz(new cj00(jj00Var, b3), b4), Integer.MAX_VALUE)) : he5.b;
            case 4:
                jj00 jj00Var2 = (jj00) this.c;
                pjt pjtVar2 = (pjt) this.d;
                fet fetVar2 = (fet) obj;
                fetVar2.getClass();
                jj00Var2.E6(fetVar2, pjtVar2);
                return Unit.a;
            case 5:
                Function1 function1 = (Function1) this.c;
                yp8 yp8Var = (yp8) this.d;
                vyv vyvVar = (vyv) obj;
                vyvVar.getClass();
                function1.invoke(new g2w(yp8Var.d.c(), vyvVar));
                return Unit.a;
            case 6:
                em00 em00Var = (em00) this.c;
                cm00 cm00Var = (cm00) this.d;
                jm00 jm00Var = (jm00) obj;
                jm00Var.getClass();
                hm00 hm00Var = jm00Var instanceof hm00 ? (hm00) jm00Var : null;
                if (hm00Var == null) {
                    return jm00Var;
                }
                dm00 dm00VarF0 = hm00Var.f;
                if (em00Var == em00.Day) {
                    dm00VarF0 = szi.f0(dm00VarF0, dm00VarF0.e);
                }
                dm00 dm00Var = dm00VarF0;
                dm00 dm00VarF1 = hm00Var.g;
                if (em00Var == em00.Month) {
                    dm00VarF1 = szi.f0(dm00VarF1, dm00VarF1.e);
                }
                dm00 dm00Var2 = dm00VarF1;
                hm00 hm00Var2 = (hm00) jm00Var;
                jp20 jp20Var = cm00Var.e;
                List list = cm00Var.m;
                le8 le8Var = hm00Var.e;
                int i = le8Var instanceof ke8 ? ((ke8) le8Var).b : 0;
                le8 le8Var2 = cm00Var.l;
                jp20Var.getClass();
                return hm00.c(hm00Var2, em00Var, jp20.a(list, i, le8Var2), dm00Var, dm00Var2, 67);
            case 7:
                ((mtk) this.c).k(((Function1) this.d).invoke(obj));
                return Unit.a;
            case 8:
                mtk mtkVar = (mtk) this.c;
                zks zksVar = (zks) this.d;
                Object objD = mtkVar.d();
                if (zksVar.b || ((objD == null && obj != null) || (objD != null && !objD.equals(obj)))) {
                    zksVar.b = false;
                    mtkVar.k(obj);
                }
                return Unit.a;
            case 9:
                ln1.f0((to6) this.c, null, yo6.UNDISPATCHED, new kp00((pp00) this.d, null), 1);
                return new j81((byte) 4);
            case 10:
                df1 df1Var = (df1) this.c;
                ((gbv) df1Var).z0(new vqw(new zd00(Thread.currentThread(), (to6) this.d, (byte) 11)));
                return new ik(df1Var, (byte) 27);
            case 11:
                Object obj2 = this.c;
                to6 to6Var = (to6) this.d;
                Function0 function0 = (Function0) obj;
                if (obj2 == Thread.currentThread()) {
                    function0.invoke();
                } else {
                    ln1.f0(to6Var, null, null, new mc5(function0, l, b), 3);
                }
                return Unit.a;
            case 12:
                final tnt tntVar = (tnt) this.c;
                final uwl uwlVar = (uwl) this.d;
                sra sraVar = (sra) obj;
                sraVar.getClass();
                gh5 gh5Var = new gh5(true, -1310726611, new x4u(tntVar, b));
                hbw hbwVar = hbw.m;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                uos uosVar = tos.a;
                sraVar.a(uosVar.b(zu00.class), hbwVar, new csd(aaaVar, (byte) 3), gh5Var);
                final boolean z = false ? 1 : 0;
                sraVar.a(uosVar.b(yu00.class), hbw.n, new csd(aaaVar, (byte) 4), new gh5(true, 604405580, new y3e() { // from class: wu00
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Class cls;
                        byte b6 = z;
                        l7l l7lVar = l7l.b;
                        pk5 pk5Var = qk5.a;
                        uwl uwlVar2 = uwlVar;
                        tnt tntVar2 = tntVar;
                        switch (b6) {
                            case 0:
                                rk5 rk5Var = (rk5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((yu00) obj3).getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    el20 el20Var = (el20) tntVar2.b;
                                    ol20 ol20VarA = r7j.a(wceVar);
                                    if (ol20VarA == null) {
                                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                        return null;
                                    }
                                    Class<uw00> cls2 = uw00.class;
                                    uw00 uw00Var = (uw00) s9j.A(ol20VarA, tos.a.b(uw00.class), null, el20Var, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                                    hu00 hu00Var = (hu00) hvo.u((g1s) uw00Var.f.f, wceVar, 0).getValue();
                                    boolean zJ = wceVar.j(uw00Var);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        nu00 nu00Var = new nu00(1, uw00Var, cls2, "onHistoryItemClick", "onHistoryItemClick(Lcom/qazaqtour/feature/trip/assistant/domain/model/TripAssistantHistoryItem;)V", 0, (byte) 3);
                                        wceVar.R0(nu00Var);
                                        objO0 = nu00Var;
                                    }
                                    Function1 function2 = (Function1) ((dfh) objO0);
                                    boolean zJ2 = wceVar.j(uw00Var);
                                    Object objO1 = wceVar.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        ou00 ou00Var = new ou00(0, uw00Var, uw00.class, "onHistoryClick", "onHistoryClick()V", 0, (byte) 4);
                                        wceVar.R0(ou00Var);
                                        objO1 = ou00Var;
                                    }
                                    Function0 function3 = (Function0) ((dfh) objO1);
                                    boolean zJ3 = wceVar.j(uwlVar2);
                                    Object objO2 = wceVar.o0();
                                    if (zJ3 || objO2 == pk5Var) {
                                        objO2 = new vu00(uwlVar2, (byte) 1);
                                        wceVar.R0(objO2);
                                    }
                                    waj.J(hu00Var, function2, function3, (Function0) objO2, ut3.J0(phw.d(l7lVar, 1.0f), 0.0f, ((fp9) wceVar.n(q7j.a)).b, 0.0f, 0.0f, 13), wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                return Unit.a;
                            default:
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((av00) obj3).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    el20 el20Var2 = (el20) tntVar2.b;
                                    ol20 ol20VarA2 = r7j.a(wceVar2);
                                    if (ol20VarA2 == null) {
                                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                        return null;
                                    }
                                    final uw00 uw00Var2 = (uw00) s9j.A(ol20VarA2, tos.a.b(uw00.class), null, el20Var2, ol20VarA2 instanceof ijf ? ((ijf) ol20VarA2).getDefaultViewModelCreationExtras() : fw6.b);
                                    g1s g1sVar = uw00Var2.s;
                                    dl dlVar = uw00Var2.m;
                                    uhl uhlVarU = hvo.u(g1sVar, wceVar2, 0);
                                    uhl uhlVarU2 = hvo.u(uw00Var2.i.e, wceVar2, 0);
                                    uhl uhlVarU3 = hvo.u((g1s) uw00Var2.j.h, wceVar2, 0);
                                    uhl uhlVarU4 = hvo.u(uw00Var2.k.b, wceVar2, 0);
                                    uhl uhlVarU5 = hvo.u((g1s) uw00Var2.l.c, wceVar2, 0);
                                    uhl uhlVarU6 = hvo.u((g1s) dlVar.g, wceVar2, 0);
                                    uhl uhlVarU7 = hvo.u((g1s) dlVar.i, wceVar2, 0);
                                    tv00 tv00Var = (tv00) uhlVarU.getValue();
                                    Set set = (Set) uhlVarU2.getValue();
                                    Map map = (Map) uhlVarU3.getValue();
                                    vt00 vt00Var = (vt00) uhlVarU4.getValue();
                                    boolean zBooleanValue = ((Boolean) uhlVarU5.getValue()).booleanValue();
                                    boolean zBooleanValue2 = ((Boolean) uhlVarU6.getValue()).booleanValue();
                                    boolean zJ4 = wceVar2.j(uw00Var2);
                                    Object objO3 = wceVar2.o0();
                                    if (zJ4 || objO3 == pk5Var) {
                                        cls = uw00.class;
                                        ou00 ou00Var2 = new ou00(0, uw00Var2, cls, "onBetaDisclaimerDismiss", "onBetaDisclaimerDismiss()V", 0, (byte) 5);
                                        wceVar2.R0(ou00Var2);
                                        objO3 = ou00Var2;
                                    } else {
                                        cls = uw00.class;
                                    }
                                    dfh dfhVar = (dfh) objO3;
                                    boolean zJ5 = wceVar2.j(uw00Var2);
                                    Object objO4 = wceVar2.o0();
                                    if (zJ5 || objO4 == pk5Var) {
                                        ou00 ou00Var3 = new ou00(0, uw00Var2, cls, "onResultRetryClick", "onResultRetryClick()V", 0, (byte) 7);
                                        wceVar2.R0(ou00Var3);
                                        objO4 = ou00Var3;
                                    }
                                    dfh dfhVar2 = (dfh) objO4;
                                    boolean zJ6 = wceVar2.j(uw00Var2);
                                    Object objO5 = wceVar2.o0();
                                    if (zJ6 || objO5 == pk5Var) {
                                        ou00 ou00Var4 = new ou00(0, uw00Var2, cls, "onShareClick", "onShareClick()V", 0, (byte) 8);
                                        wceVar2.R0(ou00Var4);
                                        objO5 = ou00Var4;
                                    }
                                    dfh dfhVar3 = (dfh) objO5;
                                    boolean zJ7 = wceVar2.j(uw00Var2);
                                    Object objO6 = wceVar2.o0();
                                    if (zJ7 || objO6 == pk5Var) {
                                        ou00 ou00Var5 = new ou00(0, uw00Var2, cls, "onResultSaveClick", "onResultSaveClick()V", 0, (byte) 9);
                                        wceVar2.R0(ou00Var5);
                                        objO6 = ou00Var5;
                                    }
                                    dfh dfhVar4 = (dfh) objO6;
                                    boolean zJ8 = wceVar2.j(uw00Var2);
                                    Object objO7 = wceVar2.o0();
                                    if (zJ8 || objO7 == pk5Var) {
                                        ou00 ou00Var6 = new ou00(0, uw00Var2, cls, "onSaveToListToastDismissed", "onSaveToListToastDismissed()V", 0, (byte) 10);
                                        wceVar2.R0(ou00Var6);
                                        objO7 = ou00Var6;
                                    }
                                    dfh dfhVar5 = (dfh) objO7;
                                    boolean zJ9 = wceVar2.j(uw00Var2);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ9 || objO8 == pk5Var) {
                                        nu00 nu00Var2 = new nu00(1, uw00Var2, cls, "onTrailSaveClick", "onTrailSaveClick-gfrnxcY(J)V", 0, (byte) 5);
                                        wceVar2.R0(nu00Var2);
                                        objO8 = nu00Var2;
                                    }
                                    dfh dfhVar6 = (dfh) objO8;
                                    boolean zJ10 = wceVar2.j(uw00Var2);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ10 || objO9 == pk5Var) {
                                        nu00 nu00Var3 = new nu00(1, uw00Var2, cls, "onTrailCompletedClick", "onTrailCompletedClick-gfrnxcY(J)V", 0, (byte) 6);
                                        wceVar2.R0(nu00Var3);
                                        objO9 = nu00Var3;
                                    }
                                    dfh dfhVar7 = (dfh) objO9;
                                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                                    float f = ((fp9) wceVar2.n(q7j.a)).b;
                                    v30 v30Var = ((su00) uhlVarU7.getValue()).c;
                                    boolean zJ11 = wceVar2.j(uw00Var2);
                                    Object objO10 = wceVar2.o0();
                                    if (zJ11 || objO10 == pk5Var) {
                                        ou00 ou00Var7 = new ou00(0, uw00Var2, cls, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 11);
                                        wceVar2.R0(ou00Var7);
                                        objO10 = ou00Var7;
                                    }
                                    dfh dfhVar8 = (dfh) objO10;
                                    Function0 function4 = (Function0) dfhVar;
                                    boolean zJ12 = wceVar2.j(uw00Var2) | wceVar2.j(uwlVar2);
                                    Object objO11 = wceVar2.o0();
                                    if (zJ12 || objO11 == pk5Var) {
                                        objO11 = new hny((Object) uw00Var2, (Object) uwlVar2, (byte) 20);
                                        wceVar2.R0(objO11);
                                    }
                                    Function0 function5 = (Function0) objO11;
                                    Function0 function6 = (Function0) dfhVar2;
                                    Function0 function7 = (Function0) dfhVar3;
                                    Function0 function8 = (Function0) dfhVar4;
                                    Function0 function9 = (Function0) dfhVar5;
                                    boolean zJ13 = wceVar2.j(uw00Var2);
                                    Object objO12 = wceVar2.o0();
                                    if (zJ13 || objO12 == pk5Var) {
                                        final byte b7 = 0;
                                        objO12 = new Function1() { // from class: xu00
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                switch (b7) {
                                                    case 0:
                                                        niu niuVar = (niu) obj6;
                                                        niuVar.getClass();
                                                        long j = niuVar.a;
                                                        long j2 = niuVar.b;
                                                        uw00 uw00Var3 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var3), null, null, new gdf(uw00Var3, j, j2, (Continuation) null), 3);
                                                        break;
                                                    default:
                                                        uv00 uv00Var = (uv00) obj6;
                                                        uv00Var.getClass();
                                                        long j3 = uv00Var.a.b;
                                                        uw00 uw00Var4 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var4), null, null, new rw00(uw00Var4, j3, null, (byte) 0), 3);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO12);
                                    }
                                    Function1 function10 = (Function1) objO12;
                                    boolean zJ14 = wceVar2.j(uw00Var2);
                                    Object objO13 = wceVar2.o0();
                                    if (zJ14 || objO13 == pk5Var) {
                                        final byte b8 = 1;
                                        objO13 = new Function1() { // from class: xu00
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                switch (b8) {
                                                    case 0:
                                                        niu niuVar = (niu) obj6;
                                                        niuVar.getClass();
                                                        long j = niuVar.a;
                                                        long j2 = niuVar.b;
                                                        uw00 uw00Var3 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var3), null, null, new gdf(uw00Var3, j, j2, (Continuation) null), 3);
                                                        break;
                                                    default:
                                                        uv00 uv00Var = (uv00) obj6;
                                                        uv00Var.getClass();
                                                        long j3 = uv00Var.a.b;
                                                        uw00 uw00Var4 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var4), null, null, new rw00(uw00Var4, j3, null, (byte) 0), 3);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO13);
                                    }
                                    pv00.b(tv00Var, o7lVarD, set, map, vt00Var, uw00Var2, zBooleanValue, zBooleanValue2, function4, function5, function6, function7, function8, function9, function10, (Function1) objO13, (Function1) dfhVar6, (Function1) dfhVar7, f, v30Var, (Function0) dfhVar8, szr.K(-1411215121, wceVar2, new htz(tntVar2, uw00Var2, uhlVarU7, (byte) 2)), wceVar2, 262192, 48, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                        }
                    }
                }));
                sraVar.a(uosVar.b(av00.class), hbw.o, new csd(aaaVar, (byte) 5), new gh5(true, 1238637356, new y3e() { // from class: wu00
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Class cls;
                        byte b6 = b5;
                        l7l l7lVar = l7l.b;
                        pk5 pk5Var = qk5.a;
                        uwl uwlVar2 = uwlVar;
                        tnt tntVar2 = tntVar;
                        switch (b6) {
                            case 0:
                                rk5 rk5Var = (rk5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((yu00) obj3).getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    el20 el20Var = (el20) tntVar2.b;
                                    ol20 ol20VarA = r7j.a(wceVar);
                                    if (ol20VarA == null) {
                                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                        return null;
                                    }
                                    Class<uw00> cls2 = uw00.class;
                                    uw00 uw00Var = (uw00) s9j.A(ol20VarA, tos.a.b(uw00.class), null, el20Var, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                                    hu00 hu00Var = (hu00) hvo.u((g1s) uw00Var.f.f, wceVar, 0).getValue();
                                    boolean zJ = wceVar.j(uw00Var);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        nu00 nu00Var = new nu00(1, uw00Var, cls2, "onHistoryItemClick", "onHistoryItemClick(Lcom/qazaqtour/feature/trip/assistant/domain/model/TripAssistantHistoryItem;)V", 0, (byte) 3);
                                        wceVar.R0(nu00Var);
                                        objO0 = nu00Var;
                                    }
                                    Function1 function2 = (Function1) ((dfh) objO0);
                                    boolean zJ2 = wceVar.j(uw00Var);
                                    Object objO1 = wceVar.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        ou00 ou00Var = new ou00(0, uw00Var, uw00.class, "onHistoryClick", "onHistoryClick()V", 0, (byte) 4);
                                        wceVar.R0(ou00Var);
                                        objO1 = ou00Var;
                                    }
                                    Function0 function3 = (Function0) ((dfh) objO1);
                                    boolean zJ3 = wceVar.j(uwlVar2);
                                    Object objO2 = wceVar.o0();
                                    if (zJ3 || objO2 == pk5Var) {
                                        objO2 = new vu00(uwlVar2, (byte) 1);
                                        wceVar.R0(objO2);
                                    }
                                    waj.J(hu00Var, function2, function3, (Function0) objO2, ut3.J0(phw.d(l7lVar, 1.0f), 0.0f, ((fp9) wceVar.n(q7j.a)).b, 0.0f, 0.0f, 13), wceVar, 0);
                                } else {
                                    wceVar.w0();
                                }
                                return Unit.a;
                            default:
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((av00) obj3).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    el20 el20Var2 = (el20) tntVar2.b;
                                    ol20 ol20VarA2 = r7j.a(wceVar2);
                                    if (ol20VarA2 == null) {
                                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                        return null;
                                    }
                                    final uw00 uw00Var2 = (uw00) s9j.A(ol20VarA2, tos.a.b(uw00.class), null, el20Var2, ol20VarA2 instanceof ijf ? ((ijf) ol20VarA2).getDefaultViewModelCreationExtras() : fw6.b);
                                    g1s g1sVar = uw00Var2.s;
                                    dl dlVar = uw00Var2.m;
                                    uhl uhlVarU = hvo.u(g1sVar, wceVar2, 0);
                                    uhl uhlVarU2 = hvo.u(uw00Var2.i.e, wceVar2, 0);
                                    uhl uhlVarU3 = hvo.u((g1s) uw00Var2.j.h, wceVar2, 0);
                                    uhl uhlVarU4 = hvo.u(uw00Var2.k.b, wceVar2, 0);
                                    uhl uhlVarU5 = hvo.u((g1s) uw00Var2.l.c, wceVar2, 0);
                                    uhl uhlVarU6 = hvo.u((g1s) dlVar.g, wceVar2, 0);
                                    uhl uhlVarU7 = hvo.u((g1s) dlVar.i, wceVar2, 0);
                                    tv00 tv00Var = (tv00) uhlVarU.getValue();
                                    Set set = (Set) uhlVarU2.getValue();
                                    Map map = (Map) uhlVarU3.getValue();
                                    vt00 vt00Var = (vt00) uhlVarU4.getValue();
                                    boolean zBooleanValue = ((Boolean) uhlVarU5.getValue()).booleanValue();
                                    boolean zBooleanValue2 = ((Boolean) uhlVarU6.getValue()).booleanValue();
                                    boolean zJ4 = wceVar2.j(uw00Var2);
                                    Object objO3 = wceVar2.o0();
                                    if (zJ4 || objO3 == pk5Var) {
                                        cls = uw00.class;
                                        ou00 ou00Var2 = new ou00(0, uw00Var2, cls, "onBetaDisclaimerDismiss", "onBetaDisclaimerDismiss()V", 0, (byte) 5);
                                        wceVar2.R0(ou00Var2);
                                        objO3 = ou00Var2;
                                    } else {
                                        cls = uw00.class;
                                    }
                                    dfh dfhVar = (dfh) objO3;
                                    boolean zJ5 = wceVar2.j(uw00Var2);
                                    Object objO4 = wceVar2.o0();
                                    if (zJ5 || objO4 == pk5Var) {
                                        ou00 ou00Var3 = new ou00(0, uw00Var2, cls, "onResultRetryClick", "onResultRetryClick()V", 0, (byte) 7);
                                        wceVar2.R0(ou00Var3);
                                        objO4 = ou00Var3;
                                    }
                                    dfh dfhVar2 = (dfh) objO4;
                                    boolean zJ6 = wceVar2.j(uw00Var2);
                                    Object objO5 = wceVar2.o0();
                                    if (zJ6 || objO5 == pk5Var) {
                                        ou00 ou00Var4 = new ou00(0, uw00Var2, cls, "onShareClick", "onShareClick()V", 0, (byte) 8);
                                        wceVar2.R0(ou00Var4);
                                        objO5 = ou00Var4;
                                    }
                                    dfh dfhVar3 = (dfh) objO5;
                                    boolean zJ7 = wceVar2.j(uw00Var2);
                                    Object objO6 = wceVar2.o0();
                                    if (zJ7 || objO6 == pk5Var) {
                                        ou00 ou00Var5 = new ou00(0, uw00Var2, cls, "onResultSaveClick", "onResultSaveClick()V", 0, (byte) 9);
                                        wceVar2.R0(ou00Var5);
                                        objO6 = ou00Var5;
                                    }
                                    dfh dfhVar4 = (dfh) objO6;
                                    boolean zJ8 = wceVar2.j(uw00Var2);
                                    Object objO7 = wceVar2.o0();
                                    if (zJ8 || objO7 == pk5Var) {
                                        ou00 ou00Var6 = new ou00(0, uw00Var2, cls, "onSaveToListToastDismissed", "onSaveToListToastDismissed()V", 0, (byte) 10);
                                        wceVar2.R0(ou00Var6);
                                        objO7 = ou00Var6;
                                    }
                                    dfh dfhVar5 = (dfh) objO7;
                                    boolean zJ9 = wceVar2.j(uw00Var2);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ9 || objO8 == pk5Var) {
                                        nu00 nu00Var2 = new nu00(1, uw00Var2, cls, "onTrailSaveClick", "onTrailSaveClick-gfrnxcY(J)V", 0, (byte) 5);
                                        wceVar2.R0(nu00Var2);
                                        objO8 = nu00Var2;
                                    }
                                    dfh dfhVar6 = (dfh) objO8;
                                    boolean zJ10 = wceVar2.j(uw00Var2);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ10 || objO9 == pk5Var) {
                                        nu00 nu00Var3 = new nu00(1, uw00Var2, cls, "onTrailCompletedClick", "onTrailCompletedClick-gfrnxcY(J)V", 0, (byte) 6);
                                        wceVar2.R0(nu00Var3);
                                        objO9 = nu00Var3;
                                    }
                                    dfh dfhVar7 = (dfh) objO9;
                                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                                    float f = ((fp9) wceVar2.n(q7j.a)).b;
                                    v30 v30Var = ((su00) uhlVarU7.getValue()).c;
                                    boolean zJ11 = wceVar2.j(uw00Var2);
                                    Object objO10 = wceVar2.o0();
                                    if (zJ11 || objO10 == pk5Var) {
                                        ou00 ou00Var7 = new ou00(0, uw00Var2, cls, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 11);
                                        wceVar2.R0(ou00Var7);
                                        objO10 = ou00Var7;
                                    }
                                    dfh dfhVar8 = (dfh) objO10;
                                    Function0 function4 = (Function0) dfhVar;
                                    boolean zJ12 = wceVar2.j(uw00Var2) | wceVar2.j(uwlVar2);
                                    Object objO11 = wceVar2.o0();
                                    if (zJ12 || objO11 == pk5Var) {
                                        objO11 = new hny((Object) uw00Var2, (Object) uwlVar2, (byte) 20);
                                        wceVar2.R0(objO11);
                                    }
                                    Function0 function5 = (Function0) objO11;
                                    Function0 function6 = (Function0) dfhVar2;
                                    Function0 function7 = (Function0) dfhVar3;
                                    Function0 function8 = (Function0) dfhVar4;
                                    Function0 function9 = (Function0) dfhVar5;
                                    boolean zJ13 = wceVar2.j(uw00Var2);
                                    Object objO12 = wceVar2.o0();
                                    if (zJ13 || objO12 == pk5Var) {
                                        final byte b7 = 0;
                                        objO12 = new Function1() { // from class: xu00
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                switch (b7) {
                                                    case 0:
                                                        niu niuVar = (niu) obj6;
                                                        niuVar.getClass();
                                                        long j = niuVar.a;
                                                        long j2 = niuVar.b;
                                                        uw00 uw00Var3 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var3), null, null, new gdf(uw00Var3, j, j2, (Continuation) null), 3);
                                                        break;
                                                    default:
                                                        uv00 uv00Var = (uv00) obj6;
                                                        uv00Var.getClass();
                                                        long j3 = uv00Var.a.b;
                                                        uw00 uw00Var4 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var4), null, null, new rw00(uw00Var4, j3, null, (byte) 0), 3);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO12);
                                    }
                                    Function1 function10 = (Function1) objO12;
                                    boolean zJ14 = wceVar2.j(uw00Var2);
                                    Object objO13 = wceVar2.o0();
                                    if (zJ14 || objO13 == pk5Var) {
                                        final byte b8 = 1;
                                        objO13 = new Function1() { // from class: xu00
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                switch (b8) {
                                                    case 0:
                                                        niu niuVar = (niu) obj6;
                                                        niuVar.getClass();
                                                        long j = niuVar.a;
                                                        long j2 = niuVar.b;
                                                        uw00 uw00Var3 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var3), null, null, new gdf(uw00Var3, j, j2, (Continuation) null), 3);
                                                        break;
                                                    default:
                                                        uv00 uv00Var = (uv00) obj6;
                                                        uv00Var.getClass();
                                                        long j3 = uv00Var.a.b;
                                                        uw00 uw00Var4 = uw00Var2;
                                                        ln1.f0(a930.G(uw00Var4), null, null, new rw00(uw00Var4, j3, null, (byte) 0), 3);
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO13);
                                    }
                                    pv00.b(tv00Var, o7lVarD, set, map, vt00Var, uw00Var2, zBooleanValue, zBooleanValue2, function4, function5, function6, function7, function8, function9, function10, (Function1) objO13, (Function1) dfhVar6, (Function1) dfhVar7, f, v30Var, (Function0) dfhVar8, szr.K(-1411215121, wceVar2, new htz(tntVar2, uw00Var2, uhlVarU7, (byte) 2)), wceVar2, 262192, 48, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                        }
                    }
                }));
                return Unit.a;
            case 13:
                hu00 hu00Var = (hu00) this.c;
                Function1 function2 = (Function1) this.d;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                tfg tfgVar = ((fu00) hu00Var).a;
                m0iVar.f(tfgVar.b.size(), new gmu(new xhw((byte) 25), tfgVar, (byte) 8), new dlp(tfgVar, (byte) 16), new gh5(true, 2039820996, new fe8((List) tfgVar, function2, (Object) hu00Var, (byte) 9)));
                return Unit.a;
            case 14:
                euy euyVar = (euy) this.c;
                ((Function1) this.d).invoke(new euy(euyVar != null ? euyVar.a : null, ((Integer) obj).intValue()));
                return Unit.a;
            case 15:
                HashSet hashSet = (HashSet) this.c;
                zff zffVar = (zff) this.d;
                if (((wcg) obj) instanceof rox) {
                    hashSet.add(Long.valueOf(zffVar.a));
                }
                return Unit.a;
            case 16:
                ln1.f0((to6) this.c, null, null, new y01((exx) this.d, ((Float) obj).floatValue(), l, b2), 3);
                return Unit.a;
            case 17:
                n710 n710Var = (n710) this.c;
                v93 v93Var = (v93) this.d;
                n710Var.g.invoke();
                n710Var.d.y0(0);
                v93Var.g(new Pair(1, (v710) obj));
                return Unit.a;
            case 18:
                HashMap map = (HashMap) this.c;
                n710 n710Var2 = (n710) this.d;
                v710 v710Var = (v710) obj;
                v710Var.getClass();
                return new rew(new kty(map, v710Var, n710Var2), false ? 1 : 0).m();
            case 19:
                ge10 ge10Var = (ge10) this.c;
                Function1 function3 = (Function1) this.d;
                ((Long) obj).getClass();
                float f = ge10Var.e;
                ge10Var.e = 0.0f;
                function3.invoke(Float.valueOf(f));
                return Unit.a;
            case 20:
                c9j c9jVar = (c9j) this.c;
                ogk ogkVar = (ogk) this.d;
                ((Unit) obj).getClass();
                ya30 ya30Var = (ya30) c9jVar.d;
                long j = ogkVar.b;
                qty qtyVar = (qty) ya30Var;
                qtyVar.getClass();
                return new bnk(new hty(qtyVar, j, b5));
            case 21:
                rp10 rp10Var = (rp10) this.c;
                Function1 function4 = (Function1) this.d;
                xr xrVar = (xr) obj;
                xrVar.getClass();
                xr.a(xrVar, new gh5(true, 868120921, new el10(rp10Var, function4)), 63);
                return Unit.a;
            case 22:
                to6 to6Var2 = (to6) this.c;
                kp10 kp10Var = (kp10) this.d;
                uo10 uo10Var = (uo10) obj;
                uo10Var.getClass();
                ln1.f0(to6Var2, null, null, new qh10(kp10Var, uo10Var, l, b4), 3);
                return Unit.a;
            case 23:
                HorizontalMultiUserAvatar horizontalMultiUserAvatar = (HorizontalMultiUserAvatar) this.c;
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) this.d;
                Integer num = (Integer) obj;
                kmu kmuVar = UserDetailsFragment.z;
                num.getClass();
                horizontalMultiUserAvatar.setVisibility(num.intValue());
                userDetailsFragment.V().u.l.j.setVisibility(num.intValue());
                return Unit.a;
            case 24:
                jx10 jx10Var = (jx10) this.c;
                File file = (File) this.d;
                y.e("UserDetailsViewModel", "Photo uploaded for user");
                mhv mhvVar = jx10Var.n;
                long j2 = jx10Var.D6().a;
                mhvVar.getClass();
                uhj.b = new khv(j2, file);
                long jLastModified = file.lastModified();
                long length = file.length();
                StringBuilder sbP = fbu.p(jLastModified, "local-", "-");
                sbP.append(length);
                mhvVar.a.setValue(mhvVar, mhv.b[0], sbP.toString());
                e6x e6xVar = jx10Var.K;
                lx10 lx10Var = jx10Var.c;
                kx10 kx10Var = (kx10) e6xVar.getValue();
                lx10Var.getClass();
                kx10Var.getClass();
                e6xVar.m(null, kx10.a(kx10Var, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, new y5j(file), false, false, false, null, null, null, null, 0, 0, false, null, false, null, 1073676287));
                jx10Var.H.b(new lv10(!jx10Var.m.a.getBoolean("USER_PROFILE_IMAGE_IS_PLACEHOLDER", false), jx10Var.d.h));
                jx10Var.m.h("USER_PROFILE_IMAGE_IS_PLACEHOLDER", false);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                py10 py10Var = (py10) this.c;
                ArrayList<fy10> arrayList = (ArrayList) this.d;
                ((ofu) obj).getClass();
                py10Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (fy10 fy10Var : arrayList) {
                    if (((Number) khg.x0(py10Var.a, false, true, new ua5((Object) fy10Var.getOrder(), fy10Var.getLocalId(), fy10Var.getUserId(), (byte) 4))).intValue() > 0 && (m020VarB = py10Var.b(fy10Var.getLocalId())) != null) {
                        arrayList2.add(m020VarB.c());
                    }
                }
                return arrayList2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                py10 py10Var2 = (py10) this.c;
                m020 m020Var = (m020) this.d;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Long.valueOf(py10Var2.d.G(ofuVar2, m020Var));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Function1 function5 = (Function1) this.c;
                j120 j120Var = (j120) this.d;
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.h(mivVar, a.c(new r47("Delete item", new xp10(function5, j120Var, b4))));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                a120 a120Var = (a120) this.c;
                ofu ofuVar3 = (ofu) this.d;
                qjj qjjVar = (qjj) obj;
                qjjVar.getClass();
                a120Var.a(ofuVar3, qjjVar);
                return Unit.a;
            default:
                a420 a420Var = (a420) this.c;
                Function1 function6 = (Function1) this.d;
                laz lazVar = (laz) obj;
                lazVar.getClass();
                a420Var.h.startWith(a420Var.b, new tc00(a420Var, (byte) 19));
                a420Var.g = function6;
                if (a420Var.a()) {
                    qc2 qc2Var = new qc2(a420Var, lazVar, function6);
                    a420Var.e = qc2Var;
                    Context context = a420Var.a;
                    context.registerReceiver(qc2Var, new IntentFilter("com.qazaqtour.ACTION_ACTIVITY_RECOGNITION"), 4);
                    Intent intent = new Intent("com.qazaqtour.ACTION_ACTIVITY_RECOGNITION").setPackage(context.getPackageName());
                    intent.getClass();
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 5779, intent, 167772160);
                    a420Var.f = broadcast;
                    ActivityRecognition.getClient(context).requestActivityUpdates(a420Var.k, broadcast).addOnSuccessListener(new ozz(new z320(lazVar, a420Var, false ? 1 : 0), (byte) 26)).addOnFailureListener(new y320(lazVar, (byte) 1));
                } else {
                    tfj.i(lazVar.d, "UserMotionMonitorImpl", "Permission not granted, will not start user motion monitoring.", null, 12);
                }
                return Unit.a;
        }
    }
}
