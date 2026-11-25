package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.preference.EditTextPreferenceDialogFragmentCompat;
import androidx.preference.PreferenceFragmentCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.ui.util.HackyViewPager;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.timepicker.ClockFaceView;
import java.lang.ref.ReferenceQueue;
import java.util.Date;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vd implements Runnable {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ vd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r1 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        r3.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        defpackage.chj.G("SequentialExecutor", "Exception while executing runnable " + r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r9.c     // Catch: java.lang.Throwable -> L51
            dmv r2 = (defpackage.dmv) r2     // Catch: java.lang.Throwable -> L51
            java.util.ArrayDeque r2 = r2.b     // Catch: java.lang.Throwable -> L51
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L51
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r9.c     // Catch: java.lang.Throwable -> L20
            dmv r0 = (defpackage.dmv) r0     // Catch: java.lang.Throwable -> L20
            bmv r3 = r0.e     // Catch: java.lang.Throwable -> L20
            bmv r4 = defpackage.bmv.RUNNING     // Catch: java.lang.Throwable -> L20
            if (r3 != r4) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.interrupt()
            goto L46
        L20:
            r9 = move-exception
            goto L6b
        L22:
            long r5 = r0.f     // Catch: java.lang.Throwable -> L20
            r7 = 1
            long r5 = r5 + r7
            r0.f = r5     // Catch: java.lang.Throwable -> L20
            r0.e = r4     // Catch: java.lang.Throwable -> L20
            r0 = 1
        L2c:
            java.lang.Object r3 = r9.c     // Catch: java.lang.Throwable -> L20
            dmv r3 = (defpackage.dmv) r3     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r3 = r3.b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
            if (r3 != 0) goto L47
            java.lang.Object r9 = r9.c     // Catch: java.lang.Throwable -> L20
            dmv r9 = (defpackage.dmv) r9     // Catch: java.lang.Throwable -> L20
            bmv r0 = defpackage.bmv.IDLE     // Catch: java.lang.Throwable -> L20
            r9.e = r0     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L51
            r1 = r1 | r2
            r3.run()     // Catch: java.lang.Throwable -> L51 java.lang.RuntimeException -> L53
            goto L2
        L51:
            r9 = move-exception
            goto L6d
        L53:
            r2 = move-exception
            java.lang.String r4 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r5.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L51
            r5.append(r3)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L51
            defpackage.chj.G(r4, r3, r2)     // Catch: java.lang.Throwable -> L51
            goto L2
        L6b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r9     // Catch: java.lang.Throwable -> L51
        L6d:
            if (r1 == 0) goto L76
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L76:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd.a():void");
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:107:0x01b5  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        View viewD;
        int width;
        int iInterpolateOutOfBoundsScroll;
        byte b = 3;
        byte b2 = 0;
        iInterpolateOutOfBoundsScroll = 0;
        iInterpolateOutOfBoundsScroll = 0;
        int iInterpolateOutOfBoundsScroll2 = 0;
        switch (this.b) {
            case 0:
                n640 n640Var = (n640) this.c;
                while (true) {
                    try {
                        n640Var.p((wd) ((ReferenceQueue) n640Var.e).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 1:
                il1 il1Var = (il1) this.c;
                il1Var.x.showAtLocation(il1Var.w, 55, 0, 0);
                om20 om20Var = il1Var.z;
                if (om20Var != null) {
                    om20Var.b();
                }
                if (!il1Var.A || (viewGroup = il1Var.B) == null || !viewGroup.isLaidOut()) {
                    il1Var.w.setAlpha(1.0f);
                    il1Var.w.setVisibility(0);
                    return;
                }
                il1Var.w.setAlpha(0.0f);
                om20 om20VarB = tj20.b(il1Var.w);
                om20VarB.a(1.0f);
                il1Var.z = om20VarB;
                om20VarB.d(new zk1(this, b2));
                return;
            case 2:
                joi joiVar = (joi) this.c;
                ut9 ut9Var = joiVar.d;
                cq2 cq2Var = joiVar.b;
                if (joiVar.o) {
                    if (joiVar.m) {
                        joiVar.m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        cq2Var.e = jCurrentAnimationTimeMillis;
                        cq2Var.g = -1L;
                        cq2Var.f = jCurrentAnimationTimeMillis;
                        cq2Var.h = 0.5f;
                    }
                    if ((cq2Var.g > 0 && AnimationUtils.currentAnimationTimeMillis() > cq2Var.g + ((long) cq2Var.i)) || !joiVar.i()) {
                        joiVar.o = false;
                        return;
                    }
                    if (joiVar.n) {
                        joiVar.n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        ut9Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (cq2Var.f == 0) {
                        k530.m("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = cq2Var.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - cq2Var.f;
                    cq2Var.f = jCurrentAnimationTimeMillis2;
                    joiVar.q.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * cq2Var.d));
                    WeakHashMap weakHashMap = tj20.a;
                    ut9Var.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                ss5 ss5Var = (ss5) this.c;
                ScheduledExecutorService scheduledExecutorService = ss5Var.f;
                if (ss5Var.a()) {
                    if (new Date(System.currentTimeMillis()).before(ss5Var.n.b().b)) {
                        ss5Var.h();
                        return;
                    }
                    m3d m3dVar = (m3d) ss5Var.i;
                    w470 w470VarD = m3dVar.d();
                    w470 w470VarC = m3dVar.c();
                    Task taskContinueWithTask = Tasks.f(w470VarD, w470VarC).continueWithTask(scheduledExecutorService, new v90(ss5Var, w470VarD, w470VarC, b));
                    Tasks.f(taskContinueWithTask).continueWith(scheduledExecutorService, new e30((Object) ss5Var, (Object) taskContinueWithTask, (byte) 9));
                    return;
                }
                return;
            case 4:
                xs9 xs9Var = (xs9) this.c;
                DrawerLayout drawerLayout = xs9Var.d;
                int i = xs9Var.b.o;
                byte b3 = xs9Var.a;
                boolean z = b3 == 3;
                if (z) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i;
                }
                if (viewD != null) {
                    if (((!z || viewD.getLeft() >= width) && (z || viewD.getLeft() <= width)) || drawerLayout.f(viewD) != 0) {
                        return;
                    }
                    ws9 ws9Var = (ws9) viewD.getLayoutParams();
                    xs9Var.b.s(viewD, width, viewD.getTop());
                    ws9Var.c = true;
                    drawerLayout.invalidate();
                    View viewD2 = drawerLayout.d(b3 == 3 ? (byte) 5 : (byte) 3);
                    if (viewD2 != null) {
                        drawerLayout.b(viewD2);
                    }
                    if (drawerLayout.r) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    while (b2 < childCount) {
                        drawerLayout.getChildAt(b2).dispatchTouchEvent(motionEventObtain2);
                        b2++;
                    }
                    motionEventObtain2.recycle();
                    drawerLayout.r = true;
                    return;
                }
                return;
            case 5:
                ut9 ut9Var2 = (ut9) this.c;
                ut9Var2.m = null;
                ut9Var2.drawableStateChanged();
                return;
            case 6:
                ((EditTextPreferenceDialogFragmentCompat) this.c).g0();
                return;
            case 7:
                nbc nbcVar = (nbc) this.c;
                ValueAnimator valueAnimator = nbcVar.z;
                byte b4 = nbcVar.A;
                if (b4 == 1) {
                    valueAnimator.cancel();
                } else if (b4 != 2) {
                    return;
                }
                nbcVar.A = (byte) 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 8:
                ((Fragment) this.c).callStartTransitionListener(false);
                return;
            case 9:
                g gVar = (g) this.c;
                if (gVar.b.isEmpty()) {
                    return;
                }
                gVar.e();
                return;
            case 10:
                zyd zydVar = (zyd) this.c;
                zydVar.i = false;
                zydVar.k();
                return;
            case 11:
                ((lpi) this.c).cancel(true);
                return;
            case 12:
                tuc tucVar = (tuc) this.c;
                cif cifVar = (cif) tucVar.d;
                if (cifVar.b.getAndSet(null) != null) {
                    ((Handler) tucVar.b).removeCallbacks(cifVar);
                    return;
                }
                return;
            case 13:
                f4h f4hVar = (f4h) this.c;
                c4h c4hVar = f4hVar.m;
                if (f4hVar.c != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = f4hVar.B;
                    long j3 = j2 != Long.MIN_VALUE ? jCurrentTimeMillis - j2 : 0L;
                    e layoutManager = f4hVar.r.getLayoutManager();
                    Rect rect = f4hVar.A;
                    if (rect == null) {
                        rect = new Rect();
                        f4hVar.A = rect;
                    }
                    layoutManager.n(rect, f4hVar.c.itemView);
                    if (layoutManager.o()) {
                        int i2 = (int) (f4hVar.j + f4hVar.h);
                        int paddingLeft = (i2 - f4hVar.A.left) - f4hVar.r.getPaddingLeft();
                        float f = f4hVar.h;
                        if ((f >= 0.0f || paddingLeft >= 0) && (f <= 0.0f || (paddingLeft = ((f4hVar.c.itemView.getWidth() + i2) + f4hVar.A.right) - (f4hVar.r.getWidth() - f4hVar.r.getPaddingRight())) <= 0)) {
                            iInterpolateOutOfBoundsScroll = 0;
                        } else {
                            iInterpolateOutOfBoundsScroll = paddingLeft;
                        }
                    } else {
                        iInterpolateOutOfBoundsScroll = 0;
                    }
                    if (layoutManager.p()) {
                        int i3 = (int) (f4hVar.k + f4hVar.i);
                        int paddingTop = (i3 - f4hVar.A.top) - f4hVar.r.getPaddingTop();
                        float f2 = f4hVar.i;
                        if ((f2 < 0.0f && paddingTop < 0) || (f2 > 0.0f && (paddingTop = ((f4hVar.c.itemView.getHeight() + i3) + f4hVar.A.bottom) - (f4hVar.r.getHeight() - f4hVar.r.getPaddingBottom())) > 0)) {
                            iInterpolateOutOfBoundsScroll2 = paddingTop;
                        }
                    }
                    if (iInterpolateOutOfBoundsScroll != 0) {
                        iInterpolateOutOfBoundsScroll = c4hVar.interpolateOutOfBoundsScroll(f4hVar.r, f4hVar.c.itemView.getWidth(), iInterpolateOutOfBoundsScroll, f4hVar.r.getWidth(), j3);
                    }
                    int i4 = iInterpolateOutOfBoundsScroll;
                    if (iInterpolateOutOfBoundsScroll2 != 0) {
                        iInterpolateOutOfBoundsScroll2 = c4hVar.interpolateOutOfBoundsScroll(f4hVar.r, f4hVar.c.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, f4hVar.r.getHeight(), j3);
                    }
                    if (i4 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
                        f4hVar.B = Long.MIN_VALUE;
                        return;
                    }
                    if (f4hVar.B == Long.MIN_VALUE) {
                        f4hVar.B = jCurrentTimeMillis;
                    }
                    f4hVar.r.scrollBy(i4, iInterpolateOutOfBoundsScroll2);
                    h hVar = f4hVar.c;
                    if (hVar != null) {
                        f4hVar.m(hVar);
                    }
                    f4hVar.r.removeCallbacks(f4hVar.s);
                    RecyclerView recyclerView = f4hVar.r;
                    WeakHashMap weakHashMap2 = tj20.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                wgi wgiVar = (wgi) this.c;
                wgiVar.c = null;
                wgiVar.b = null;
                return;
            case 15:
                ((a2j) this.c).i();
                return;
            case 16:
                ((MotionLayout) this.c).L1.a();
                return;
            case 17:
                umk umkVar = (umk) this.c;
                pvu pvuVar = (pvu) umkVar.e;
                try {
                    ((mzn) umkVar.c).a();
                    return;
                } finally {
                    pvuVar.dispose();
                }
            case 18:
                RecyclerView recyclerView2 = ((PreferenceFragmentCompat) this.c).d;
                recyclerView2.focusableViewAvailable(recyclerView2);
                return;
            case 19:
                ((szq) this.c).k();
                return;
            case 20:
                ((ClockFaceView) this.c).r();
                return;
            case 21:
                m7t m7tVar = (m7t) this.c;
                m7tVar.d.b(m7tVar);
                return;
            case 22:
                try {
                    a();
                    return;
                } catch (Error e) {
                    synchronized (((dmv) this.c).b) {
                        ((dmv) this.c).e = bmv.IDLE;
                        throw e;
                    }
                }
            case 23:
                ((StaggeredGridLayoutManager) this.c).L0();
                return;
            case 24:
                HackyViewPager hackyViewPager = (HackyViewPager) this.c;
                hackyViewPager.setScrollState(0);
                hackyViewPager.q();
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((hn30) this.c).a();
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                qh1 qh1Var = ((hn30) ((gfz) this.c).c).c;
                qh1Var.disconnect(qh1Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                jq20 jq20Var = (jq20) this.c;
                synchronized (jq20Var.a) {
                    try {
                        if (jq20Var.b()) {
                            Log.e("WakeLock", String.valueOf(jq20Var.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            jq20Var.d();
                            if (jq20Var.b()) {
                                jq20Var.c = 1;
                                jq20Var.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                x0 x0Var = (x0) this.c;
                Thread.currentThread();
                x0Var.A1();
                return;
            default:
                synchronized (((n340) this.c).o) {
                    if (((n340) this.c).p) {
                        return;
                    }
                    ((n340) this.c).p = true;
                    try {
                        n340.j((n340) this.c);
                        break;
                    } catch (Exception e2) {
                        ((n340) this.c).g.u(2023, -1L, e2);
                    }
                    synchronized (((n340) this.c).o) {
                        ((n340) this.c).p = false;
                        break;
                    }
                    return;
                }
        }
    }
}
