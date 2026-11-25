package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.qazaqtour.ui.authentication.AuthActivity;
import com.qazaqtour.ar.finder.ui.ArFinderPermissionFragment;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.qazaqtour.navigator.ui.changeroute.ChangeRouteFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8 implements add {
    public final /* synthetic */ byte b;
    public final Object c;

    public w8(yiv yivVar) {
        this.b = (byte) 19;
        yivVar.getClass();
        this.c = yivVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public Object b(Pair pair, Continuation continuation) {
        oe9 oe9Var;
        long jLongValue;
        int i;
        Iterator it;
        boolean z;
        long j;
        re9 re9Var = (re9) this.c;
        Set set = re9Var.d;
        y4r y4rVar = re9Var.c;
        if (continuation instanceof oe9) {
            oe9Var = (oe9) continuation;
            int i2 = oe9Var.o;
            if ((i2 & Level.ALL_INT) != 0) {
                oe9Var.o = i2 - Level.ALL_INT;
            } else {
                oe9Var = new oe9(this, continuation);
            }
        } else {
            oe9Var = new oe9(this, continuation);
        }
        Object obj = oe9Var.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = oe9Var.o;
        if (i3 == 0) {
            hzg.W(obj);
            long j2 = ((w30) pair.b).a;
            boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
            v0s v0sVar = y4rVar.a;
            dgh[] dghVarArr = y4r.b;
            jLongValue = ((Number) v0sVar.getValue(y4rVar, dghVarArr[0])).longValue();
            i = (!zBooleanValue || j2 == 0 || jLongValue == -1 || w30.b(j2, jLongValue)) ? 0 : 1;
            if (i != 0) {
                y4rVar.a.setValue(y4rVar, dghVarArr[0], -1L);
                tfj.i(re9Var.f.a(), "UserAuthenticationStatusChangedObserver", d6e.h(set.size(), "Detected that authenticated user id changed, performing ", " actions."), null, 12);
                it = set.iterator();
                z = zBooleanValue;
                j = j2;
            }
            return Unit.a;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = oe9Var.k;
        long j3 = oe9Var.i;
        z = oe9Var.j;
        long j4 = oe9Var.h;
        Iterator it2 = oe9Var.l;
        hzg.W(obj);
        jLongValue = j3;
        j = j4;
        it = it2;
        while (it.hasNext()) {
            x7o x7oVar = (x7o) it.next();
            oe9Var.l = it;
            oe9Var.h = j;
            oe9Var.j = z;
            oe9Var.i = jLongValue;
            oe9Var.k = i;
            oe9Var.o = 1;
            if (x7oVar.a(j, jLongValue, oe9Var) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.r(r7, r1) == r8) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.collections.IndexedValue r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.c
            xs4 r0 = (defpackage.xs4) r0
            boolean r1 = r8 instanceof defpackage.zu3
            if (r1 == 0) goto L17
            r1 = r8
            zu3 r1 = (defpackage.zu3) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.k = r2
            goto L1c
        L17:
            zu3 r1 = new zu3
            r1.<init>(r6, r8)
        L1c:
            java.lang.Object r6 = r1.i
            vo6 r8 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r1.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            defpackage.hzg.W(r6)
            goto L5c
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L35:
            kotlin.collections.IndexedValue r7 = r1.h
            defpackage.hzg.W(r6)
            goto L4d
        L3b:
            defpackage.hzg.W(r6)
            java.lang.Object r6 = r0.e
            m4w r6 = (defpackage.m4w) r6
            r1.h = r7
            r1.k = r5
            java.lang.Object r6 = r6.emit(r7, r1)
            if (r6 != r8) goto L4d
            goto L5b
        L4d:
            java.lang.Object r6 = r0.d
            t040 r6 = (defpackage.t040) r6
            r1.h = r3
            r1.k = r4
            java.lang.Object r6 = r6.r(r7, r1)
            if (r6 != r8) goto L5c
        L5b:
            return r8
        L5c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8.d(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Exception {
        Object value;
        Object value2;
        Object obj2;
        Object value3;
        Object value4;
        byte b = this.b;
        byte b2 = 29;
        ?? r9 = 0;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                j8 j8Var = (j8) obj;
                b6x b6xVar = ((b9) obj3).c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((j8) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, j8Var));
                return Unit.a;
            case 1:
                fzq fzqVar = e1i.y;
                Object objF = ((e1i) obj3).f(0, 0, continuation);
                return objF == vo6.COROUTINE_SUSPENDED ? objF : Unit.a;
            case 2:
                jm jmVar = (jm) obj3;
                al alVar = ((im) jmVar.f.getValue()).b;
                if (alVar != null) {
                    jmVar.h.a(alVar);
                }
                return Unit.a;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                e6x e6xVar2 = ((i75) obj3).r;
                do {
                    value2 = e6xVar2.getValue();
                    ((Boolean) value2).getClass();
                } while (!e6xVar2.k(value2, bool));
                return Unit.a;
            case 4:
                f7w f7wVar = (f7w) obj;
                jw8 jw8Var = (jw8) obj3;
                if (((qw8) CollectionsKt.d0(jw8Var.b)) instanceof pw8) {
                    int i = hr.a[f7wVar.ordinal()];
                    lw8 lw8Var = lw8.a;
                    if (i == 1) {
                        obj2 = nw8.a;
                    } else if (i == 2) {
                        obj2 = lw8Var;
                    } else if (i == 3) {
                        obj2 = ow8.a;
                    } else {
                        if (i != 4) {
                            k530.a();
                            return null;
                        }
                        obj2 = mw8.a;
                    }
                    SnapshotStateList snapshotStateList = jw8Var.b;
                    Object objD0 = CollectionsKt.d0(snapshotStateList);
                    r9 = objD0 instanceof pw8 ? (pw8) objD0 : 0;
                    if (r9 != 0 && !r9.equals(obj2)) {
                        if (obj2.equals(lw8Var)) {
                            while (snapshotStateList.size() > 1) {
                                snapshotStateList.remove(snapshotStateList.size() - 1);
                            }
                        } else if (r9.equals(lw8Var)) {
                            snapshotStateList.add(obj2);
                        } else {
                            snapshotStateList.set(snapshotStateList.size() - 1, obj2);
                        }
                    }
                }
                return Unit.a;
            case 5:
                lw lwVar = (lw) obj3;
                switch (kw.a[((jw) obj).ordinal()]) {
                    case 1:
                        break;
                    case 2:
                        ka kaVar = lwVar.e;
                        if (kaVar == null) {
                            Intrinsics.l("performExchangeToken");
                            throw null;
                        }
                        kaVar.a(a930.G(lwVar));
                        break;
                        break;
                    case 3:
                        k930 k930Var = lwVar.f;
                        if (k930Var == null) {
                            Intrinsics.l("authTokenHandler");
                            throw null;
                        }
                        Instant instantPlus = Instant.now().plus((TemporalAmount) Duration.of(5L, ChronoUnit.MINUTES));
                        instantPlus.getClass();
                        k930Var.y(new apv("invalid", instantPlus));
                        break;
                        break;
                    case 4:
                        k930 k930Var2 = lwVar.f;
                        if (k930Var2 == null) {
                            Intrinsics.l("authTokenHandler");
                            throw null;
                        }
                        k930Var2.z("invalid");
                        break;
                        break;
                    case 5:
                        k930 k930Var3 = lwVar.f;
                        if (k930Var3 == null) {
                            Intrinsics.l("authTokenHandler");
                            throw null;
                        }
                        m930 m930Var = (m930) k930Var3.c;
                        try {
                            ct10 ct10VarI = m930Var.i();
                            if (ct10VarI != null) {
                                bt10 bt10Var = (bt10) ct10VarI.u();
                                bt10Var.k();
                                ((ct10) bt10Var.c).z0("invalid");
                                m930Var.n((ct10) bt10Var.i());
                            }
                        } catch (Exception e) {
                            y.b("UserDataManagerProto", "cannot performUpdateUserData", e);
                        }
                        break;
                        break;
                    case 6:
                        ka kaVar2 = lwVar.e;
                        if (kaVar2 == null) {
                            Intrinsics.l("performExchangeToken");
                            throw null;
                        }
                        ((u9) kaVar2.d.get()).a(false);
                        break;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                Unit unit = Unit.a;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                return unit;
            case 6:
                qy qyVar = (qy) obj;
                b6x b6xVar2 = ((ty) obj3).c;
                b6xVar2.getClass();
                e6x e6xVar3 = b6xVar2.c;
                do {
                    value3 = e6xVar3.getValue();
                    ((qy) b6xVar2.U4()).getClass();
                } while (!e6xVar3.k(value3, qyVar));
                return Unit.a;
            case 7:
                tz00 tz00Var = (tz00) obj;
                boolean zBooleanValue = ((Boolean) tz00Var.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) tz00Var.c).booleanValue();
                boolean zBooleanValue3 = ((Boolean) tz00Var.d).booleanValue();
                e6x e6xVar4 = ((ka0) obj3).e;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, la0.a(la0.j, zBooleanValue, zBooleanValue3, zBooleanValue2, false, null, null, 56)));
                return Unit.a;
            case 8:
                lxm lxmVar = (lxm) obj;
                lz0 lz0Var = (lz0) obj3;
                if (lxmVar.a()) {
                    lz0Var.a();
                } else if (lxmVar.b == mwm.Full) {
                    lz0Var.b();
                }
                return Unit.a;
            case 9:
                lng lngVar = (lng) obj3;
                if (Build.VERSION.SDK_INT >= 34) {
                    w7.y(lngVar.i(), (View) lngVar.c);
                }
                return Unit.a;
            case 10:
                jk jkVarRequireActivity = ((ArFinderPermissionFragment) obj3).requireActivity();
                hph hphVar = jkVarRequireActivity instanceof hph ? (hph) jkVarRequireActivity : null;
                if (hphVar != null) {
                    OutdoorLensActivity outdoorLensActivity = (OutdoorLensActivity) hphVar;
                    mg5.a(outdoorLensActivity, new gh5(true, 651472660, new fdo(outdoorLensActivity, (byte) 0)));
                }
                return Unit.a;
            case 11:
                ((sxn) obj3).invoke((wnq) obj);
                return Unit.a;
            case 12:
                n640 n640Var = (n640) obj3;
                ((AreaDownloadWorker) n640Var.e).c();
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new v30(((Number) it.next()).longValue()));
                }
                Object objB = ((pgm) ((mgm) n640Var.c)).b(arrayList, continuation);
                return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
            case 13:
                a42 a42Var = (a42) obj3;
                if (!((Boolean) obj).booleanValue()) {
                    tfj.i(a42Var.l, "AreaTrailListViewModel", "User does not have access to downloads, closing area details", null, 12);
                    dl20 dl20Var = a42Var.d;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    q32 q32Var = q32.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(q32Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, q32Var, (Continuation) r9, b2), 3);
                }
                return Unit.a;
            case 14:
                yl2 yl2Var = (yl2) obj;
                AuthActivity authActivity = (AuthActivity) obj3;
                if (Intrinsics.f(yl2Var, vl2.a)) {
                    authActivity.finish();
                } else if (yl2Var instanceof xl2) {
                    nj8 nj8Var = authActivity.f;
                    if (nj8Var == null) {
                        Intrinsics.l("deepLinkRouter");
                        throw null;
                    }
                    nj8Var.a(((xl2) yl2Var).a);
                    authActivity.finish();
                } else {
                    if (!(yl2Var instanceof wl2)) {
                        k530.a();
                        return null;
                    }
                    sol solVar = authActivity.g;
                    if (solVar == null) {
                        Intrinsics.l("navStackRouter");
                        throw null;
                    }
                    solVar.a(((wl2) yl2Var).a);
                    authActivity.finish();
                }
                return Unit.a;
            case 15:
                dj2 dj2Var = (dj2) obj;
                pk2 pk2Var = (pk2) obj3;
                if (!Intrinsics.f(dj2Var, zi2.a)) {
                    if (dj2Var instanceof yi2) {
                        pk2Var.B6(new ve2(((yi2) dj2Var).a));
                    } else if (dj2Var instanceof aj2) {
                        pk2Var.B6(new we2(new pm2(((aj2) dj2Var).a)));
                    } else if (dj2Var instanceof bj2) {
                        pk2Var.B6(new we2(new qm2(((bj2) dj2Var).a)));
                    } else if (!(dj2Var instanceof cj2)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 16:
                dp2 dp2Var = (dp2) obj;
                ip2 ip2Var = (ip2) obj3;
                a420 a420Var = ip2Var.d;
                ofy ofyVar = ip2Var.h;
                e6x e6xVar5 = ip2Var.i;
                pp2 pp2Var = (pp2) e6xVar5.getValue();
                boolean z = dp2Var.a;
                boolean z2 = dp2Var.b;
                eez eezVar = dp2Var.c;
                if (!z || eezVar == eez.OFF) {
                    ip2Var.e();
                } else {
                    mp2 mp2Var = mp2.a;
                    op2 op2Var = op2.a;
                    if (z && z2 && eezVar.isRecording() && Intrinsics.f(pp2Var, mp2Var)) {
                        tfj.i(ofyVar.a(), "AutoPauseController", "Preference and flag enabled, starting transitions", null, 12);
                        if (!ip2Var.l) {
                            ip2Var.l = true;
                            z0 z0Var = new z0(1, ip2Var, ip2.class, "onActivityTransitionEvent", "onActivityTransitionEvent(Lcom/qazaqtour/navigator/recorder/autopause/ActivityTransitionEvent;)V", 0, (byte) 20);
                            a420Var.getClass();
                            a420Var.h.startWith(a420Var.b, new zd00(a420Var, z0Var, b2));
                        }
                        e6xVar5.m(null, op2Var);
                    } else if (!dp2Var.a || !z2) {
                        tfj.i(ofyVar.a(), "AutoPauseController", "Preference or flag disabled, pausing transitions", null, 12);
                        if (ip2Var.l) {
                            ip2Var.l = false;
                            a420Var.h.startWith(a420Var.b, new tc00(a420Var, (byte) 19));
                        }
                        e6xVar5.m(null, mp2Var);
                    } else if (eezVar == eez.PAUSED && Intrinsics.f(pp2Var, op2Var)) {
                        tfj.i(ofyVar.a(), "AutoPauseController", "Manual pause detected while monitoring", null, 12);
                        e6xVar5.m(null, np2.a);
                    } else if (eezVar == eez.RECORDING) {
                        tfj.i(ofyVar.a(), "AutoPauseController", "Resume detected, returning to monitoring", null, 12);
                        e6xVar5.m(null, op2Var);
                    }
                }
                return Unit.a;
            case 17:
                return d((IndexedValue) obj, continuation);
            case 18:
                ((jg4) obj).a((ChangeRouteFragment) obj3);
                return Unit.a;
            case 19:
                Object objSend = ((yiv) obj3).send(obj, continuation);
                return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
            case 20:
                m45 m45Var = (m45) obj3;
                cc8 cc8Var = (cc8) m45Var.c;
                if (cc8Var.a.b) {
                    throw new CancellationException("PagingSource is invalid");
                }
                if (((AtomicBoolean) m45Var.h).get()) {
                    cc8Var.b();
                }
                return Unit.a;
            case 21:
                s2l s2lVar = CommunityFeedPagesFragment.B;
                ((c55) ((CommunityFeedPagesFragment) obj3).t.getValue()).c.b(t45.a);
                return Unit.a;
            case 22:
                qy6 qy6Var = (qy6) obj;
                CropRecordingActivity cropRecordingActivity = (CropRecordingActivity) obj3;
                if (qy6Var instanceof my6) {
                    cropRecordingActivity.setResult(-1);
                    cropRecordingActivity.finish();
                } else if (qy6Var instanceof ny6) {
                    rie rieVar = ((ny6) qy6Var).a;
                    List listJ = iz4.j(rieVar.a, rieVar.b, rieVar.c, rieVar.d);
                    int i2 = CropRecordingActivity.i;
                    cropRecordingActivity.s().J4(new m7d(listJ));
                    cropRecordingActivity.s().k.c(new pc4(listJ), "FlexMap.center_point");
                } else if (Intrinsics.f(qy6Var, py6.a)) {
                    int i3 = CropRecordingActivity.i;
                    cropRecordingActivity.s().J4(t7d.a);
                } else {
                    if (!Intrinsics.f(qy6Var, oy6.a)) {
                        k530.a();
                        return null;
                    }
                    cropRecordingActivity.finish();
                }
                return Unit.a;
            case 23:
                tfg tfgVar = (tfg) obj;
                ((lf7) obj3).D5(tfgVar != null ? (t2a) mri.F(tfgVar) : null);
                return Unit.a;
            case 24:
                ca8 ca8Var = (ca8) obj3;
                if (ca8Var.h.e() instanceof r1d) {
                    return Unit.a;
                }
                Object objG = ca8Var.g(true, continuation);
                return objG == vo6.COROUTINE_SUSPENDED ? objG : Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object objA = ((eb9) obj3).a(continuation);
                return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return b((Pair) obj, continuation);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object objC = ((m2a) obj3).c((d2a) obj, continuation);
                return objC == vo6.COROUTINE_SUSPENDED ? objC : Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                v5a v5aVar = (v5a) obj;
                Activity activity = (Activity) obj3;
                if (activity != null) {
                    s7j.N(activity, new gh5(true, 179614752, new uu1(v5aVar, (byte) 17)));
                }
                return Unit.a;
            default:
                ((z7b) obj3).invoke();
                return Unit.a;
        }
    }

    public /* synthetic */ w8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
