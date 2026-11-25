package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.work.Worker;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.perf.metrics.AppStartTrace;
import java.lang.ref.Reference;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v31 implements Runnable {
    public final /* synthetic */ byte b;
    public Object c;

    public /* synthetic */ v31() {
        this.b = (byte) 17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        Object obj;
        dey deyVarB;
        long jNanoTime;
        r250 r250Var;
        xv40 xv40Var;
        switch (this.b) {
            case 0:
                a41 a41Var = (a41) this.c;
                a41Var.removeCallbacks(this);
                MotionEvent motionEvent = a41Var.U1;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                a41Var.H(motionEvent, (actionMasked == 7 || actionMasked == 9) ? 7 : 2, a41Var.V1, false);
                return;
            case 1:
                il1 il1Var = (il1) this.c;
                if ((il1Var.i1 & 1) != 0) {
                    il1Var.w(0);
                }
                if ((il1Var.i1 & 4096) != 0) {
                    il1Var.w(108);
                }
                il1Var.Z = false;
                il1Var.i1 = 0;
                return;
            case 2:
                AppStartTrace appStartTrace = (AppStartTrace) this.c;
                if (appStartTrace.j == null) {
                    appStartTrace.s = true;
                    return;
                }
                return;
            case 3:
                kh3 kh3Var = (kh3) this.c;
                kh3Var.b = false;
                BottomSheetBehavior bottomSheetBehavior = kh3Var.d;
                gk20 gk20Var = bottomSheetBehavior.K;
                if (gk20Var != null && gk20Var.g()) {
                    kh3Var.a(kh3Var.a);
                    return;
                } else {
                    if (bottomSheetBehavior.J == 2) {
                        bottomSheetBehavior.G(kh3Var.a);
                        return;
                    }
                    return;
                }
            case 4:
                DialogFragment dialogFragment = (DialogFragment) this.c;
                dialogFragment.e.onDismiss(dialogFragment.m);
                return;
            case 5:
                ((Fragment) this.c).startPostponedEnterTransition();
                return;
            case 6:
                ((y) this.c).z(true);
                return;
            case 7:
                synchronized (((xqi) this.c).a) {
                    obj = ((xqi) this.c).f;
                    ((xqi) this.c).f = xqi.k;
                    break;
                }
                ((xqi) this.c).k(obj);
                return;
            case 8:
                break;
            case 9:
                ((Toolbar) this.c).u();
                return;
            case 10:
                z0z z0zVar = (z0z) this.c;
                Window.Callback callback = z0zVar.b;
                Menu menuC = z0zVar.C();
                dzk dzkVar = menuC instanceof dzk ? (dzk) menuC : null;
                if (dzkVar != null) {
                    dzkVar.y();
                }
                try {
                    menuC.clear();
                    if (!callback.onCreatePanelMenu(0, menuC) || !callback.onPreparePanel(0, null, menuC)) {
                        menuC.clear();
                    }
                    if (dzkVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (dzkVar != null) {
                        dzkVar.x();
                    }
                }
                break;
            case 11:
                synchronized (this) {
                    ((ek20) this.c).b = false;
                    break;
                }
                while (true) {
                    Reference referencePoll = ek20.q.poll();
                    if (referencePoll == null) {
                        boolean zIsAttachedToWindow = ((ek20) this.c).d.isAttachedToWindow();
                        ek20 ek20Var = (ek20) this.c;
                        if (zIsAttachedToWindow) {
                            ek20Var.f();
                            return;
                        }
                        View view = ek20Var.d;
                        ak20 ak20Var = ek20.r;
                        view.removeOnAttachStateChangeListener(ak20Var);
                        ((ek20) this.c).d.addOnAttachStateChangeListener(ak20Var);
                        return;
                    }
                    if (referencePoll instanceof tv20) {
                        ((tv20) referencePoll).a();
                    }
                }
                break;
            case 12:
                ((gk20) this.c).p(0);
                return;
            case 13:
                Worker worker = (Worker) this.c;
                try {
                    worker.f.h(worker.doWork());
                    return;
                } catch (Throwable th) {
                    worker.f.i(th);
                    return;
                }
            case 14:
                ((d9b) ((xn30) this.c).d4()).n(new ConnectionResult(4, null, null));
                return;
            case 15:
                ((hey) this.c).c(new TimeoutException());
                return;
            case 16:
                nd40.a((nd40) this.c);
                return;
            case 17:
                z450 z450Var = (z450) this.c;
                if (z450Var == null || (r250Var = z450Var.i) == null) {
                    return;
                }
                this.c = null;
                if (r250Var.isDone()) {
                    Object obj2 = z450Var.b;
                    if (obj2 == null) {
                        if (r250Var.isDone()) {
                            if (nw40.h.j(z450Var, null, z450.g(r250Var))) {
                                z450.i(z450Var);
                                return;
                            }
                            return;
                        }
                        vv40 vv40Var = new vv40(z450Var, r250Var);
                        if (nw40.h.j(z450Var, null, vv40Var)) {
                            try {
                                r250Var.l(vv40Var, uy40.zza);
                                return;
                            } catch (Throwable th2) {
                                try {
                                    xv40Var = new xv40(th2);
                                    break;
                                } catch (Error | Exception unused) {
                                    xv40Var = xv40.b;
                                }
                                nw40.h.j(z450Var, vv40Var, xv40Var);
                                return;
                            }
                        }
                        obj2 = z450Var.b;
                    }
                    if (obj2 instanceof uv40) {
                        r250Var.cancel(((uv40) obj2).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = z450Var.j;
                    z450Var.j = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                            }
                        } catch (Throwable th3) {
                            z450Var.f(new l450(str));
                            throw th3;
                        }
                    }
                    z450Var.f(new l450(str + ": " + r250Var.toString()));
                    r250Var.cancel(true);
                    return;
                } catch (Throwable th4) {
                    r250Var.cancel(true);
                    throw th4;
                }
            default:
                Context context = (Context) ((rt60) this.c).b;
                long j = rt60.P(context).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (j2 == -1 || System.currentTimeMillis() <= j2) {
                    return;
                }
                if (!rt60.P(context).edit().remove("app_set_id").commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
                }
                if (context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                    return;
                }
                String strValueOf2 = String.valueOf(context.getPackageName());
                Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
                return;
        }
        while (true) {
            mey meyVar = (mey) this.c;
            synchronized (meyVar) {
                deyVarB = meyVar.b();
            }
            if (deyVarB == null) {
                return;
            }
            ley leyVar = deyVarB.c;
            leyVar.getClass();
            mey meyVar2 = (mey) this.c;
            boolean zIsLoggable = mey.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                bti.H(deyVarB, leyVar, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                meyVar2.e(deyVarB);
                try {
                    Unit unit = Unit.a;
                    if (zIsLoggable) {
                        bti.H(deyVarB, leyVar, "finished run in ".concat(bti.O(System.nanoTime() - jNanoTime)));
                    }
                } catch (Throwable th5) {
                    if (!zIsLoggable) {
                        throw th5;
                    }
                    bti.H(deyVarB, leyVar, "failed a run in ".concat(bti.O(System.nanoTime() - jNanoTime)));
                    throw th5;
                }
            } catch (Throwable th6) {
                ((ThreadPoolExecutor) meyVar2.a.c).execute(this);
                throw th6;
            }
        }
    }

    public /* synthetic */ v31(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
