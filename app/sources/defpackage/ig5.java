package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.f;
import androidx.fragment.app.y;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.facebook.login.DeviceAuthDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ig5 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ig5(v2b v2bVar, wiq wiqVar) {
        this.b = (byte) 25;
        this.c = wiqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        fww fwwVar;
        v2b v2bVar;
        Object fctVar;
        Object obj;
        byte b = this.b;
        byte b2 = 0;
        boolean z = true;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                jg5 jg5Var = (jg5) obj2;
                Runnable runnable = jg5Var.c;
                if (runnable != null) {
                    runnable.run();
                    jg5Var.c = null;
                    return;
                }
                return;
            case 1:
                pg5.c((pg5) obj2);
                return;
            case 2:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) obj2;
                if (constraintTrackingWorker.i.b instanceof p2) {
                    return;
                }
                String strD = constraintTrackingWorker.getInputData().d("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                tgj tgjVarD = tgj.d();
                tgjVarD.getClass();
                if (strD == null || strD.length() == 0) {
                    tgjVarD.b(t86.a, "No worker to delegate to.");
                    puv puvVar = constraintTrackingWorker.i;
                    puvVar.getClass();
                    puvVar.h(new mpi());
                    return;
                }
                qpi qpiVarB = constraintTrackingWorker.getWorkerFactory().b(constraintTrackingWorker.getApplicationContext(), strD, constraintTrackingWorker.f);
                constraintTrackingWorker.j = qpiVarB;
                if (qpiVarB == null) {
                    tgjVarD.a(t86.a, "No worker to delegate to.");
                    puv puvVar2 = constraintTrackingWorker.i;
                    puvVar2.getClass();
                    puvVar2.h(new mpi());
                    return;
                }
                y830 y830VarD = y830.d(constraintTrackingWorker.getApplicationContext());
                y830VarD.getClass();
                x930 x930VarE = y830VarD.c.E();
                String string = constraintTrackingWorker.getId().toString();
                string.getClass();
                t930 t930VarM = x930VarE.m(string);
                if (t930VarM == null) {
                    puv puvVar3 = constraintTrackingWorker.i;
                    puvVar3.getClass();
                    String str = t86.a;
                    puvVar3.h(new mpi());
                    return;
                }
                bfz bfzVar = y830VarD.j;
                bfzVar.getClass();
                p410 p410Var = new p410(bfzVar);
                io6 io6Var = ((i930) y830VarD.d).b;
                io6Var.getClass();
                constraintTrackingWorker.i.k(new ig5((Object) k830.a(p410Var, t930VarM, io6Var, constraintTrackingWorker), (byte) 3), new og9((byte) 2));
                if (!p410Var.a(t930VarM)) {
                    tgjVarD.a(t86.a, "Constraints not met for delegate " + strD + ". Requesting retry.");
                    puv puvVar4 = constraintTrackingWorker.i;
                    puvVar4.getClass();
                    puvVar4.h(new npi());
                    return;
                }
                tgjVarD.a(t86.a, "Constraints met for delegate ".concat(strD));
                try {
                    qpi qpiVar = constraintTrackingWorker.j;
                    qpiVar.getClass();
                    lpi lpiVarStartWork = qpiVar.startWork();
                    lpiVarStartWork.getClass();
                    lpiVarStartWork.k(new s41(constraintTrackingWorker, lpiVarStartWork, (byte) 28), constraintTrackingWorker.getBackgroundExecutor());
                    return;
                } catch (Throwable th) {
                    String str2 = t86.a;
                    String strB = d6e.B("Delegated worker ", strD, " threw exception in startWork.");
                    if (tgjVarD.a <= 3) {
                        Log.d(str2, strB, th);
                    }
                    synchronized (constraintTrackingWorker.g) {
                        try {
                            if (!constraintTrackingWorker.h) {
                                puv puvVar5 = constraintTrackingWorker.i;
                                puvVar5.getClass();
                                puvVar5.h(new mpi());
                                return;
                            } else {
                                tgjVarD.a(str2, "Constraints were unmet, Retrying.");
                                puv puvVar6 = constraintTrackingWorker.i;
                                puvVar6.getClass();
                                puvVar6.h(new npi());
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            case 3:
                ((n7h) obj2).a(null);
                return;
            case 4:
                ContentListFragment contentListFragment = (ContentListFragment) obj2;
                pw5 pw5Var = ContentListFragment.i1;
                contentListFragment.i0(contentListFragment.d0());
                return;
            case 5:
                CoroutineWorker coroutineWorker = (CoroutineWorker) obj2;
                if (coroutineWorker.g.b instanceof p2) {
                    coroutineWorker.f.a(null);
                    return;
                }
                return;
            case 6:
                ye8.o((ye8) obj2);
                return;
            case 7:
                cl8 cl8Var = (cl8) obj2;
                cl8Var.O(cl8Var.o(), 1028, new xk8((byte) 0));
                cl8Var.g.e();
                return;
            case 8:
                ll8 ll8Var = (ll8) obj2;
                if (ll8Var.d0 >= 300000) {
                    ((ipk) ll8Var.n.c).r2 = true;
                    ll8Var.d0 = 0L;
                    return;
                }
                return;
            case 9:
                Function0 function0 = (Function0) ((els) obj2).b;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 10:
                nzd.b(4, (ArrayList) obj2);
                return;
            case 11:
                f fVar = (f) obj2;
                if (y.P(2)) {
                    Log.v("FragmentManager", "Transition for all operations has completed");
                }
                Iterator it = fVar.c.iterator();
                while (it.hasNext()) {
                    ((zq8) it.next()).a.c(fVar);
                }
                return;
            case 12:
                ((ttx) obj2).close();
                return;
            case 13:
                gr8 gr8Var = (gr8) obj2;
                gr8Var.k = true;
                gr8Var.c();
                return;
            case 14:
                ((pr8) obj2).d(false);
                return;
            case 15:
                ds8 ds8Var = (ds8) obj2;
                if (!ds8Var.f.B || Build.VERSION.SDK_INT < 32 || (fwwVar = ds8Var.h) == null || !fwwVar.b || (v2bVar = ds8Var.a) == null) {
                    return;
                }
                v2bVar.h.c(10, null).b();
                return;
            case 16:
                ((ns8) obj2).i.d();
                return;
            case 17:
                ((ww3) obj2).cancel(true);
                return;
            case 18:
                ((DeviceAuthDialog) obj2).h0();
                return;
            case 19:
                as9 as9Var = (as9) obj2;
                if (as9Var.n || as9Var.p || as9Var.o) {
                    return;
                }
                as9Var.p = true;
                MotionEvent motionEventObtain = MotionEvent.obtain(as9Var.k, SystemClock.uptimeMillis(), 0, as9Var.i, as9Var.j, 0);
                View view = as9Var.b;
                if (view != null) {
                    view.dispatchTouchEvent(motionEventObtain);
                }
                motionEventObtain.recycle();
                return;
            case 20:
                su9 su9Var = (su9) obj2;
                su9Var.g = true;
                su9Var.c();
                return;
            case 21:
                tu9 tu9Var = (tu9) ((zt9) obj2).f;
                if (tu9Var != null) {
                    Iterator it2 = tu9Var.values().iterator();
                    while (it2.hasNext()) {
                        ((otx) it2.next()).b();
                    }
                    return;
                }
                return;
            case 22:
                j7a.a((j7a) obj2);
                return;
            case 23:
                k7a k7aVar = (k7a) obj2;
                v2y v2yVar = k7aVar.e;
                AtomicBoolean atomicBoolean = k7aVar.i;
                if (v2yVar.getValue() == null || atomicBoolean.getAndSet(true)) {
                    return;
                }
                try {
                    ect ectVar = gct.c;
                    fctVar = k7aVar.b.registerReceiver(k7aVar, k7aVar.f);
                    break;
                } catch (Throwable th3) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th3);
                }
                if (gct.b(fctVar) != null) {
                    atomicBoolean.set(false);
                    return;
                }
                return;
            case 24:
                m2b m2bVar = (m2b) obj2;
                uy2 uy2Var = m2bVar.C;
                Context context = m2bVar.e;
                String str3 = va20.a;
                int iGenerateAudioSessionId = cd2.u(context).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                uy2Var.getClass();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == ((n3y) uy2Var.c).a.getLooper()) {
                    obj = uy2Var.e;
                } else {
                    ln1.F(looperMyLooper == ((n3y) uy2Var.b).a.getLooper());
                    obj = uy2Var.f;
                }
                if (((Integer) obj).intValue() != iGenerateAudioSessionId) {
                    Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    uy2Var.f = numValueOf;
                    ty2 ty2Var = new ty2(uy2Var, numValueOf, b2);
                    n3y n3yVar = (n3y) uy2Var.c;
                    if (n3yVar.a.getLooper().getThread().isAlive()) {
                        n3yVar.e(ty2Var);
                    }
                    n3y n3yVar2 = m2bVar.l.h;
                    m3y m3yVarB = n3yVar2.b(40, iGenerateAudioSessionId, 0);
                    Handler handler = n3yVar2.a;
                    Message message = m3yVarB.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    m3yVarB.a();
                    return;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                wiq wiqVar = (wiq) obj2;
                try {
                    synchronized (wiqVar) {
                    }
                    try {
                        wiqVar.a.a(wiqVar.c, wiqVar.d);
                        return;
                    } finally {
                        wiqVar.a(true);
                    }
                } catch (ExoPlaybackException e) {
                    sm30.u("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    i1f.q(e);
                    return;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                d9c.g((d9c) obj2);
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ga) obj2).invoke();
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                u4d u4dVar = (u4d) obj2;
                View view2 = u4dVar.b;
                if (view2.getViewTreeObserver().isAlive()) {
                    view2.getViewTreeObserver().removeOnDrawListener(u4dVar);
                    return;
                }
                return;
            default:
                Iterator it3 = ((y) obj2).o.iterator();
                while (it3.hasNext()) {
                    ((uwd) it3.next()).getClass();
                }
                return;
        }
    }

    public /* synthetic */ ig5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
