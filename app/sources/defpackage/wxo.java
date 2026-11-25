package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import com.alltrails.alltrails.ui.parks.b;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wxo extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxo(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.m = ycdVar;
        this.l = obj;
        this.n = obj2;
    }

    private final Object b(Object obj) {
        s6w s6wVar = (s6w) this.m;
        to6 to6Var = (to6) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            nrv nrvVar = new nrv(new tr(ut3.N0(new fc4(s6wVar, (byte) 11)), (byte) 15), s6wVar, (byte) 3);
            zks zksVar = new zks();
            ycd ycdVarV = j740.v(((lgl) this.k).a);
            yc6 yc6Var = new yc6(zksVar, (jxs) this.l, s6wVar, (els) this.n, to6Var, nrvVar, (Continuation) null);
            this.j = null;
            this.i = true;
            if (uq50.r(ycdVarV, yc6Var, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0061  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:17:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0077 -> B:15:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object e(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wxo.e(java.lang.Object):java.lang.Object");
    }

    private final Object f(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            l8i l8iVar = (l8i) ((un8) this.j).c;
            k7i k7iVar = (k7i) this.k;
            lhy lhyVar = new lhy((ycd) this.m, (Continuation) null, (w7f) this.l, (TrailDetailsRecordingListFragment) this.n);
            this.i = true;
            if (e78.Q(l8iVar, k7iVar, lhyVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    private final Object g(Object obj) {
        Function0 function0;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            b200 b200Var = (b200) this.k;
            if (b200Var != null) {
                pow powVar = (pow) this.m;
                Function0 function1 = (Function0) this.l;
                ((uhl) this.n).setValue(b200Var);
                this.j = function1;
                this.i = true;
                if (pow.b(powVar, "", null, this, 6) == vo6Var) {
                    return vo6Var;
                }
                function0 = function1;
            }
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function0 = (Function0) this.j;
        hzg.W(obj);
        function0.invoke();
        return Unit.a;
    }

    private final Object h(Object obj) {
        h0p h0pVar = (h0p) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            w8b w8bVar = new w8b(ut3.g0(ut3.N0(new b000((uhl) this.j, (byte) 4)), ut3.N0(new bg(h0pVar, HttpConstants.CR)), ut3.N0(new bg(h0pVar, (byte) 14)), new f800(4, null)), (byte) 3);
            cxc cxcVar = new cxc((l9z) this.m, (kif) this.l, (Function1) this.n, (uhl) this.j, (Continuation) null);
            this.i = true;
            if (uq50.r(w8bVar, cxcVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    private final Object j(Object obj) {
        kf10 kf10Var;
        oil oilVar;
        mcn mcnVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            kf10Var = (kf10) this.l;
            oil oilVar2 = kf10Var.e;
            mcn mcnVar2 = (mcn) this.n;
            this.j = oilVar2;
            this.k = kf10Var;
            this.m = mcnVar2;
            this.i = true;
            if (oilVar2.a(this) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
            mcnVar = mcnVar2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mcnVar = (mcn) this.m;
            kf10Var = (kf10) this.k;
            oilVar = (oil) this.j;
            hzg.W(obj);
        }
        try {
            kf10Var.f.put(mcnVar.a, Boolean.valueOf(mcnVar.b));
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    private final Object k(Object obj) {
        Object fctVar;
        bn bnVar;
        kvw kvwVar = ((lvw) this.n).d;
        to6 to6Var = (to6) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            this.j = to6Var;
            this.i = true;
            if (cn1.I(5000L, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) this.k;
        a420 a420Var = (a420) this.m;
        Function1 function1 = (Function1) this.l;
        try {
            ect ectVar = gct.c;
            DetectedActivity detectedActivity = (DetectedActivity) activityRecognitionResult.b.get(0);
            int iE0 = detectedActivity.e0();
            if (iE0 == 0) {
                bnVar = bn.InVehicle;
            } else if (iE0 == 1) {
                bnVar = bn.OnBicycle;
            } else if (iE0 == 2) {
                bnVar = bn.OnFoot;
            } else if (iE0 == 3) {
                bnVar = bn.Stationary;
            } else if (iE0 != 7) {
                bnVar = iE0 != 8 ? bn.Unknown : bn.Running;
            } else {
                bnVar = bn.Walking;
            }
            bn bnVar2 = a420Var.j;
            if (bnVar != bnVar2 && detectedActivity.c >= 15) {
                if (bnVar2 != null) {
                    function1.invoke(new ym(bnVar2, eq00.Exit));
                    tfj.c(kvwVar, "UserMotionMonitorImpl", "exit event: activity=" + bnVar2, null, 12);
                }
                function1.invoke(new ym(bnVar, eq00.Enter));
                tfj.c(kvwVar, "UserMotionMonitorImpl", "enter event: activity=" + bnVar, null, 12);
                a420Var.j = bnVar;
            }
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            if ((thB instanceof CancellationException ? null : thB) != null) {
                tfj.h(kvwVar, "UserMotionMonitorImpl", "Exception when emitting a user motion event", thB, null, null, 24);
            }
        }
        return Unit.a;
    }

    private final Object l(Object obj) {
        Looper mainLooper;
        Pair pair = (Pair) this.m;
        zgj zgjVar = (zgj) this.k;
        View view = (View) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            Handler handler = view.getHandler();
            if ((handler == null || (mainLooper = handler.getLooper()) == null) && (mainLooper = Looper.getMainLooper()) == null) {
                zgjVar.error("Unable to get main looper");
                return null;
            }
            boolean zF = Intrinsics.f(mainLooper.getThread(), Thread.currentThread());
            Object obj2 = this.n;
            Object obj3 = this.l;
            if (zF) {
                return f9j.t(zgjVar, (en20) obj3, view, (List) obj2, pair);
            }
            pi9 pi9Var = pi9.a;
            zhf zhfVar = boj.a;
            mc2 mc2Var = new mc2(view, pair, (en20) obj3, (List) obj2, (zgj) this.k, null, (byte) 11);
            this.i = true;
            obj = ln1.K0(zhfVar, mc2Var, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return (fn20) obj;
    }

    private final Object m(Object obj) throws Throwable {
        Throwable th;
        AtomicReference atomicReference;
        add addVar = (add) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (z) {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            atomicReference = (AtomicReference) this.j;
            try {
                hzg.W(obj);
                atomicReference.set(null);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                atomicReference.set(null);
                throw th;
            }
        }
        hzg.W(obj);
        AtomicReference atomicReference2 = new AtomicReference(null);
        try {
            try {
                ov4 ov4Var = new ov4((ycd) this.m, (ycd) this.l, atomicReference2, addVar, (y3e) this.n, (Continuation) null);
                this.k = null;
                this.j = atomicReference2;
                this.i = true;
                if (al6.a0(ov4Var, this) == vo6Var) {
                    return vo6Var;
                }
                atomicReference = atomicReference2;
                atomicReference.set(null);
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
                atomicReference = atomicReference2;
                atomicReference.set(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new wxo((un8) this.j, (k7i) this.k, (ycd) this.m, continuation, obj3, obj2, (byte) 0);
            case 1:
                return new wxo((un8) this.j, (k7i) this.k, (ycd) this.m, continuation, obj3, obj2, (byte) 1);
            case 2:
                return new wxo((b) this.j, continuation, (b) this.k, (String) this.m, (g2l) obj3, (ntk) obj2);
            case 3:
                return new wxo((un8) this.j, (k7i) this.k, (ycd) this.m, continuation, obj3, obj2, (byte) 3);
            case 4:
                wxo wxoVar = new wxo(this.k, this.m, obj3, obj2, continuation, (byte) 4);
                wxoVar.j = obj;
                return wxoVar;
            case 5:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 5);
            case 6:
                wxo wxoVar2 = new wxo((File) obj3, (xme) obj2, continuation, (byte) 6);
                wxoVar2.m = obj;
                return wxoVar2;
            case 7:
                wxo wxoVar3 = new wxo(this.k, this.m, obj3, obj2, continuation, (byte) 7);
                wxoVar3.j = obj;
                return wxoVar3;
            case 8:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 8);
            case 9:
                return new wxo((un8) this.j, (k7i) this.k, (ycd) this.m, continuation, obj3, obj2, (byte) 9);
            case 10:
                wxo wxoVar4 = new wxo((File) obj3, (zdk) obj2, continuation, (byte) 10);
                wxoVar4.m = obj;
                return wxoVar4;
            case 11:
                wxo wxoVar5 = new wxo(this.k, this.m, obj3, obj2, continuation, (byte) 11);
                wxoVar5.j = obj;
                return wxoVar5;
            case 12:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 12);
            case 13:
                wxo wxoVar6 = new wxo((lgl) this.k, (s6w) this.m, (jxs) obj3, (els) obj2, continuation, HttpConstants.CR);
                wxoVar6.j = obj;
                return wxoVar6;
            case 14:
                wxo wxoVar7 = new wxo((jfz) this.m, (uzu) obj3, (els) obj2, continuation, (byte) 14);
                wxoVar7.k = obj;
                return wxoVar7;
            case 15:
                return new wxo((un8) this.j, (k7i) this.k, (ycd) this.m, continuation, obj3, obj2, (byte) 15);
            case 16:
                return new wxo(this.k, this.m, obj3, obj2, continuation, (byte) 16);
            case 17:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 17);
            case 18:
                return new wxo((kf10) obj3, (mcn) obj2, continuation, (byte) 18);
            case 19:
                wxo wxoVar8 = new wxo(this.k, this.m, obj3, obj2, continuation, (byte) 19);
                wxoVar8.j = obj;
                return wxoVar8;
            case 20:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 20);
            case 21:
                wxo wxoVar9 = new wxo((ycd) this.m, (ycd) obj3, (y3e) obj2, continuation, (byte) 21);
                wxoVar9.k = obj;
                return wxoVar9;
            default:
                return new wxo(this.j, this.k, this.m, obj3, obj2, continuation, (byte) 22);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((wxo) create((ec00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((wxo) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((wxo) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((wxo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        kbr kbrVar;
        wq10 wq10Var;
        String region;
        String country;
        Long cityId;
        String city;
        Object fctVar;
        File file;
        Object objL;
        xme xmeVar;
        Object fctVar2;
        Object objK0;
        zdk zdkVar;
        File file2;
        Object objO;
        Object objN;
        byte b = this.h;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        byte b3 = 10;
        Object obj2 = this.n;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) ((un8) this.j).c;
                    k7i k7iVar = (k7i) this.k;
                    qcm qcmVar = new qcm(this.m, (Continuation) null, obj3, obj2, (byte) 22);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, qcmVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) ((un8) this.j).c;
                    k7i k7iVar2 = (k7i) this.k;
                    qcm qcmVar2 = new qcm(this.m, (Continuation) null, obj3, obj2, (byte) 23);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar2, qcmVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    sm3 sm3Var = ((b) this.j).x;
                    mlp mlpVar = new mlp(new z6p(((b) this.k).C6(), (String) this.m, ((g2l) obj3).c.c, (ntk) obj2, yo0.ParkDetailsPage));
                    this.i = true;
                    if (sm3Var.send(mlpVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    l8i l8iVar3 = (l8i) ((un8) this.j).c;
                    k7i k7iVar3 = (k7i) this.k;
                    gmq gmqVar = new gmq((ucb) this.m, (Continuation) null, (ihm) obj3, (m7t) obj2);
                    this.i = true;
                    if (e78.Q(l8iVar3, k7iVar3, gmqVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                UserCollectionResponse userCollectionResponse = (UserCollectionResponse) this.k;
                to6 to6Var = (to6) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    userCollectionResponse.getClass();
                    List<wq10> users = userCollectionResponse.getUsers();
                    if (users == null || (wq10Var = (wq10) CollectionsKt.U(users)) == null) {
                        kbrVar = null;
                    } else {
                        k8j location = wq10Var.getLocation();
                        String str = (location == null || (city = location.getCity()) == null) ? "" : city;
                        k8j location2 = wq10Var.getLocation();
                        long jLongValue = (location2 == null || (cityId = location2.getCityId()) == null) ? 0L : cityId.longValue();
                        int completed = wq10Var.getCompleted();
                        k8j location3 = wq10Var.getLocation();
                        String str2 = (location3 == null || (country = location3.getCountry()) == null) ? "" : country;
                        String createdDate = wq10Var.getCreatedDate();
                        String str3 = createdDate == null ? "" : createdDate;
                        boolean displaySpeed = wq10Var.getDisplaySpeed();
                        String email = wq10Var.getEmail();
                        String str4 = email == null ? "" : email;
                        int favorites = wq10Var.getFavorites();
                        List<String> featureAudiences = wq10Var.getFeatureAudiences();
                        if (featureAudiences == null) {
                            featureAudiences = y9a.b;
                        }
                        List<String> list = featureAudiences;
                        String firstName = wq10Var.getFirstName();
                        String str5 = firstName == null ? "" : firstName;
                        Integer followers = wq10Var.getFollowers();
                        int iIntValue = followers != null ? followers.intValue() : 0;
                        Integer following = wq10Var.getFollowing();
                        int iIntValue2 = following != null ? following.intValue() : 0;
                        boolean zIsPro = wq10Var.isPro();
                        boolean zIsPromoEligible = wq10Var.isPromoEligible();
                        boolean zIsPlusToPeakDiscountEligible = wq10Var.isPlusToPeakDiscountEligible();
                        boolean canPurchaseNewSubscription = wq10Var.getCanPurchaseNewSubscription();
                        String subscriptionTier = wq10Var.getSubscriptionTier();
                        subscriptionTier.getClass();
                        List<String> featureEntitlements = wq10Var.getFeatureEntitlements();
                        featureEntitlements.getClass();
                        List<String> serverPreviewableFeatures = wq10Var.getServerPreviewableFeatures();
                        serverPreviewableFeatures.getClass();
                        boolean isUnsubscribed = wq10Var.getIsUnsubscribed();
                        String lastName = wq10Var.getLastName();
                        String str6 = lastName == null ? "" : lastName;
                        int lists = wq10Var.getLists();
                        int maps = wq10Var.getMaps();
                        String marketingLanguagePreference = wq10Var.getMarketingLanguagePreference();
                        String str7 = marketingLanguagePreference == null ? "" : marketingLanguagePreference;
                        boolean zIsMetric = wq10Var.isMetric();
                        int photos = wq10Var.getPhotos();
                        String referralCode = wq10Var.getReferralCode();
                        String str8 = referralCode == null ? "" : referralCode;
                        Long reiMemberId = wq10Var.getReiMemberId();
                        String phoneNumber = wq10Var.getPhoneNumber();
                        k8j location4 = wq10Var.getLocation();
                        String str9 = (location4 == null || (region = location4.getRegion()) == null) ? "" : region;
                        int reputation = wq10Var.getReputation();
                        int reviews = wq10Var.getReviews();
                        String slug = wq10Var.getSlug();
                        String str10 = slug == null ? "" : slug;
                        int tracks = wq10Var.getTracks();
                        long localId = wq10Var.getLocalId();
                        long remoteId = wq10Var.getRemoteId();
                        List<na9> devices = wq10Var.getDevices();
                        devices.getClass();
                        List<na9> list2 = devices;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                        for (na9 na9Var : list2) {
                            String name = na9Var.getName();
                            if (name == null) {
                                name = "";
                            }
                            boolean zIsConnected = na9Var.isConnected();
                            List<String> permissions = na9Var.getPermissions();
                            if (permissions == null) {
                                permissions = y9a.b;
                            }
                            arrayList.add(new jbr(name, zIsConnected, permissions, na9Var.getActivityPrivacyDefault()));
                        }
                        kbrVar = new kbr(str, jLongValue, completed, str2, str3, displaySpeed, str4, favorites, list, str5, iIntValue, iIntValue2, zIsPro, zIsPromoEligible, zIsPlusToPeakDiscountEligible, canPurchaseNewSubscription, subscriptionTier, featureEntitlements, serverPreviewableFeatures, isUnsubscribed, str6, lists, maps, str7, zIsMetric, photos, str8, reiMemberId, phoneNumber, str9, reputation, reviews, str10, tracks, localId, remoteId, arrayList);
                    }
                    fr10 fr10Var = (fr10) this.m;
                    ibr ibrVar = (kbrVar == null || fr10Var == null) ? null : new ibr(kbrVar, fr10Var);
                    if (ibrVar != null) {
                        fr10 fr10Var2 = ibrVar.b;
                        zdk zdkVar2 = (zdk) obj3;
                        ha30 ha30Var = (ha30) zdkVar2.c;
                        List<wq10> users2 = userCollectionResponse.getUsers();
                        users2.getClass();
                        Object objU = CollectionsKt.U(users2);
                        objU.getClass();
                        ha30Var.getClass();
                        String str11 = fr10Var2.a;
                        kbr kbrVar2 = ibrVar.a;
                        ixp ixpVar = new ixp(str11, "", kbrVar2.j, kbrVar2.u, kbrVar2.g, "", false, false, false, false);
                        nm2 nm2Var = fr10Var2.b;
                        ha30Var.getClass();
                        ha30Var.b.g((wq10) ha30Var.a.i0((wq10) objU).f(), ixpVar, nm2Var);
                        ((pyx) zdkVar2.d).c(p2y.PostLogin);
                        c6j c6jVar = (c6j) zdkVar2.b;
                        this.j = to6Var;
                        this.i = true;
                        fhz.p((m930) c6jVar.c, new egn((Object) ibrVar, (byte) (z ? 1 : 0)));
                        if (Unit.a == vo6Var5) {
                            return vo6Var5;
                        }
                    } else {
                        ((Function1) obj2).invoke(new Exception() { // from class: com.alltrails.infra.auth.alltrails.usecase.ProcessRefreshedUser$MeRequestFailure
                        });
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.j;
                    cv5 cv5Var = RecordingDetailFragment.P;
                    g1s g1sVarG0 = recordingDetailFragment.g0();
                    whf whfVar = new whf((MenuItem) this.k, (RecordingDetailFragment) this.j, (MenuItem) this.m, (MenuItem) obj3, (MenuItem) obj2, (byte) 3);
                    this.i = true;
                    if (g1sVarG0.b.collect(whfVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                xme xmeVar2 = (xme) obj2;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                try {
                    if (z9) {
                        if (z9) {
                            File file3 = (File) this.k;
                            xme xmeVar3 = (xme) this.j;
                            hzg.W(obj);
                            file = file3;
                            xmeVar = xmeVar3;
                            objL = obj;
                        } else {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    hzg.W(obj);
                    file = (File) obj3;
                    ect ectVar = gct.c;
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ymg ymgVar = (ymg) xmeVar2.b;
                    this.m = null;
                    this.j = xmeVar2;
                    this.k = file;
                    this.i = true;
                    objL = ymgVar.l();
                    if (objL == vo6Var7) {
                        return vo6Var7;
                    }
                    xmeVar = xmeVar2;
                    Iterable<ogs> iterable = (Iterable) objL;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
                    for (ogs ogsVar : iterable) {
                        String str12 = ogsVar.a;
                        xmeVar.getClass();
                        str12.getClass();
                        File file4 = new File(file, "nav_recording_" + str12 + ".gpx");
                        zxc.d(file4, xmeVar.h(ogsVar));
                        tfj.b(((ofy) xmeVar.c).a(), "RecordingGpxWriter", "Wrote GPX file: " + file4.getAbsolutePath(), null, 12);
                        arrayList2.add(file4);
                    }
                    ect ectVar2 = gct.c;
                    fctVar = arrayList2;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.k(((ofy) xmeVar2.c).a(), "RecordingGpxWriter", "Failed to write GPX recordings", thB, null, null, 24);
                }
                if (!(fctVar instanceof fct)) {
                    return fctVar;
                }
                return null;
            case 7:
                ec00 ec00Var = (ec00) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
                        hzg.W(obj);
                    } else {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                hzg.W(obj);
                f2w f2wVar = (f2w) ((k3l) this.k).g;
                lvw lvwVar = (lvw) this.m;
                Set setB = luv.b(new jc00(ec00Var, (kpc) obj3));
                this.j = ec00Var;
                this.i = true;
                if (f2wVar.G(lvwVar, setB, this) == vo6Var8) {
                    return vo6Var8;
                }
                Long canonicalId = ec00Var.getCanonicalId();
                if (canonicalId != null) {
                    return new v30(canonicalId.longValue());
                }
                bwm.v((String) obj2, "TrailPageApiModel did not return a canonicalId for slug=");
                return null;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(ut3.N0(new sxs((e1i) this.j, (tfg) this.k, (uhl) this.m, (uhl) obj3, (byte) 3)));
                    gm gmVar = new gm((uhl) obj2, b3);
                    this.i = true;
                    if (ycdVarV.collect(gmVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    l8i l8iVar4 = (l8i) ((un8) this.j).c;
                    k7i k7iVar4 = (k7i) this.k;
                    k3v k3vVar = new k3v((ged) this.m, (Continuation) null, (b8v) obj3, (SelfReviewsFragment) obj2);
                    this.i = true;
                    if (e78.Q(l8iVar4, k7iVar4, k3vVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                zdk zdkVar3 = (zdk) obj2;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                try {
                    if (z13) {
                        if (z13) {
                            File file5 = (File) this.k;
                            zdk zdkVar4 = (zdk) this.j;
                            hzg.W(obj);
                            file2 = file5;
                            zdkVar = zdkVar4;
                            objK0 = obj;
                        } else {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    hzg.W(obj);
                    File file6 = (File) obj3;
                    ect ectVar4 = gct.c;
                    if (!file6.exists()) {
                        file6.mkdirs();
                    }
                    File file7 = new File(file6, "sessionData.json");
                    yuf yufVar = (yuf) zdkVar3.b;
                    this.m = null;
                    this.j = zdkVar3;
                    this.k = file7;
                    this.i = true;
                    pi9 pi9Var = pi9.a;
                    objK0 = ln1.K0(yn8.b, new dpu((Object) yufVar, z2 ? 1 : 0, (Continuation) null, (byte) 3), this);
                    if (objK0 == vo6Var11) {
                        return vo6Var11;
                    }
                    zdkVar = zdkVar3;
                    file2 = file7;
                    zxc.d(file2, ((t9h) zdkVar.e).c(hrv.Companion.serializer(), (hrv) objK0));
                    tfj.b(((ofy) zdkVar.c).a(), "SessionDataWriter", "Wrote sessionData.json: " + file2.getAbsolutePath(), null, 12);
                    ect ectVar5 = gct.c;
                    fctVar2 = file2;
                    break;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    tfj.k(((ofy) zdkVar3.c).a(), "SessionDataWriter", "Failed to write session data", thB2, null, null, 24);
                }
                if (!(fctVar2 instanceof fct)) {
                    return fctVar2;
                }
                return null;
            case 11:
                ntv ntvVar = (ntv) obj3;
                to6 to6Var2 = (to6) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    List list3 = (List) this.k;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(ln1.f0(to6Var2, ntvVar.d, null, new g5t((Object) ntvVar, it.next(), (Continuation) null, (byte) 29), 2));
                    }
                    ArrayList arrayList4 = (ArrayList) this.m;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(ln1.f0(to6Var2, ntvVar.d, null, new mtv(ntvVar, (ggc) it2.next(), (Continuation) null, b2), 2));
                    }
                    ArrayList arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(arrayList3, arrayList5), a.c(ln1.f0(to6Var2, ntvVar.d, null, new sno(ntvVar, null, (byte) 20), 2)));
                    this.j = null;
                    this.i = true;
                    if (gn1.K(arrayListS0, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function0) obj2).invoke();
                tfj.i(ntvVar.c.a(), "SetAutomationDefaultsUseCase", "Setting defaults complete", null, 12);
                return Unit.a;
            case 12:
                d3w d3wVar = (d3w) this.k;
                gyv gyvVar = d3wVar.b;
                mxt mxtVar = (mxt) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    zt9 zt9Var = (zt9) mxtVar.b;
                    Bitmap bitmap = d3wVar.a;
                    et3 et3VarJ = z7j.J(gyvVar);
                    this.i = true;
                    objO = zt9Var.O(bitmap, et3VarJ, this);
                    if (objO == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = ((gct) obj).b;
                }
                esu esuVar = (esu) this.m;
                djv djvVar = (djv) obj3;
                ect ectVar7 = gct.c;
                if (!(objO instanceof fct)) {
                    esuVar.invoke(new uh4(null, null, z7j.G(gyvVar), qyv.e.d));
                    djvVar.invoke();
                }
                djv djvVar2 = (djv) obj2;
                Throwable thB3 = gct.b(objO);
                if (thB3 != null) {
                    mxtVar.v("Failed to save trail share image", thB3);
                    djvVar2.invoke();
                }
                return Unit.a;
            case 13:
                return b(obj);
            case 14:
                return e(obj);
            case 15:
                return f(obj);
            case 16:
                return g(obj);
            case 17:
                return h(obj);
            case 18:
                return j(obj);
            case 19:
                return k(obj);
            case 20:
                return l(obj);
            case 21:
                return m(obj);
            default:
                ht3 ht3Var = (ht3) obj3;
                UUID uuid = ((o8o) this.k).a;
                tg30 tg30Var = (tg30) this.j;
                dl30 dl30Var = tg30Var.u;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                try {
                    if (!z16) {
                        hzg.W(obj);
                        dl30.f(dl30Var, "Observing work progress for ID: " + uuid, null, 62);
                        ycd ycdVarD = s9j.D(y830.d((Context) this.m).c.E(), uuid);
                        lpn lpnVar = new lpn(2, null, (byte) 29);
                        this.i = true;
                        objN = cn3.N(ycdVarD, lpnVar, this);
                        if (objN == vo6Var14) {
                            return vo6Var14;
                        }
                    } else {
                        if (!z16) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objN = obj;
                    }
                    u830 u830Var = (u830) objN;
                    dl30.f(dl30Var, "Work status changed: " + (u830Var != null ? u830Var.b : null) + ", ID: " + uuid, null, 62);
                    if (u830Var == null) {
                        dl30.i(tg30Var.u, "WorkInfo is null", null, "Work ID: " + uuid, null, 58);
                        ht3Var.invoke(new uh30(new IllegalStateException("WorkInfo is null")));
                        return Unit.a;
                    }
                    z58 z58Var = u830Var.d;
                    t830 t830Var = u830Var.b;
                    int i = mg30.a[t830Var.ordinal()];
                    if (i == 1) {
                        String strD = z58Var.d("file name");
                        dl30.f(dl30Var, "Encoding succeeded with output: " + strD, null, 62);
                        if (strD != null) {
                            try {
                                URL url = new File(strD).toURI().toURL();
                                url.getClass();
                                ht3Var.invoke(new yh30(url, (ArrayList) obj2));
                            } catch (Exception e) {
                                dl30.i(tg30Var.u, "Error creating URL from output path", null, "Path: " + strD + ", Error: " + e.getMessage(), lza.b(e), 50);
                                ht3Var.invoke(new uh30(e));
                            }
                        } else {
                            dl30.i(tg30Var.u, "Encoding succeeded but output path is null", null, "Work ID: " + uuid, null, 58);
                            ht3Var.invoke(new uh30(new IllegalStateException("Missing output path")));
                        }
                        break;
                    } else if (i != 2) {
                        dl30 dl30Var2 = tg30Var.u;
                        if (i != 3) {
                            dl30.f(dl30Var2, "Work state: " + t830Var + " for ID: " + uuid, null, 62);
                        } else {
                            dl30.i(dl30Var2, "Encoding work was cancelled", null, "Work ID: " + uuid, null, 58);
                            ht3Var.invoke(new uh30(new IllegalStateException("Encoding work was cancelled")));
                        }
                    } else {
                        dl30.i(tg30Var.u, "Encoding work failed", null, "Work ID: " + uuid + ", Output data: " + z58Var, null, 58);
                        ht3Var.invoke(new uh30(new IllegalStateException("Encoding work failed")));
                    }
                } catch (Exception e2) {
                    dl30 dl30Var3 = tg30Var.u;
                    String message = e2.getMessage();
                    dl30.i(dl30Var3, "Error setting up work observation", null, message == null ? "" : message, lza.b(e2), 50);
                    ht3Var.invoke(new uh30(e2));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxo(b bVar, Continuation continuation, b bVar2, String str, g2l g2lVar, ntk ntkVar) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = bVar;
        this.k = bVar2;
        this.m = str;
        this.l = g2lVar;
        this.n = ntkVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.m = obj3;
        this.l = obj4;
        this.n = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxo(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.m = obj2;
        this.l = obj3;
        this.n = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxo(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.l = obj2;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxo(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.n = obj2;
    }
}
