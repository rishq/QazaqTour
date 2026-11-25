package defpackage;

import android.app.Activity;
import android.os.Build;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dsm implements esm {
    public final hpk A;
    public final j3h B;
    public final kvf C;
    public final xvh D;
    public final NavigatorComposeFragment a;
    public final y b;
    public final ugm c;
    public final ofm d;
    public final qfm e;
    public final g0k f;
    public final xak g;
    public final a h;
    public final g0r i;
    public final r7s j;
    public final swp k;
    public final nhf l;
    public final vwh m;
    public final ofy n;
    public final baw o;
    public final pxn p;
    public final tab q;
    public final ipl r;
    public final ykg s;
    public final lzv t;
    public final io6 u;
    public final u8h v;
    public final qim w;
    public opv x;
    public final yuf y;
    public final ykg z;

    public dsm(NavigatorComposeFragment navigatorComposeFragment, y yVar, ugm ugmVar, ofm ofmVar, qfm qfmVar, g0k g0kVar, xak xakVar, a aVar, g0r g0rVar, r7s r7sVar, swp swpVar, nhf nhfVar, vwh vwhVar, ofy ofyVar, baw bawVar, pxn pxnVar, tab tabVar, ipl iplVar, ykg ykgVar, lzv lzvVar, io6 io6Var, u8h u8hVar, qim qimVar) {
        yVar.getClass();
        g0kVar.getClass();
        aVar.getClass();
        swpVar.getClass();
        vwhVar.getClass();
        ofyVar.getClass();
        pxnVar.getClass();
        tabVar.getClass();
        iplVar.getClass();
        ykgVar.getClass();
        lzvVar.getClass();
        io6Var.getClass();
        qimVar.getClass();
        this.a = navigatorComposeFragment;
        this.b = yVar;
        this.c = ugmVar;
        this.d = ofmVar;
        this.e = qfmVar;
        this.f = g0kVar;
        this.g = xakVar;
        this.h = aVar;
        this.i = g0rVar;
        this.j = r7sVar;
        this.k = swpVar;
        this.l = nhfVar;
        this.m = vwhVar;
        this.n = ofyVar;
        this.o = bawVar;
        this.p = pxnVar;
        this.q = tabVar;
        this.r = iplVar;
        this.s = ykgVar;
        this.t = lzvVar;
        this.u = io6Var;
        this.v = u8hVar;
        this.w = qimVar;
        this.y = new yuf(this, (byte) 9);
        this.z = new ykg((Object) this, (byte) 10);
        this.A = new hpk(this, (byte) 2);
        this.B = new j3h((Object) this, (byte) 8);
        this.C = new kvf(this);
        this.D = myh.a(f2i.NONE, new trm(this, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x018f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
    
        if (r14 == r1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d9, code lost:
    
        if (r12.f(r13, r0) == r1) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(defpackage.dsm r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsm.b(dsm, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        wrm wrmVar;
        if (yk6Var instanceof wrm) {
            wrmVar = (wrm) yk6Var;
            int i = wrmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wrmVar.j = i - Level.ALL_INT;
            } else {
                wrmVar = new wrm(this, yk6Var);
            }
        } else {
            wrmVar = new wrm(this, yk6Var);
        }
        Object objK0 = wrmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wrmVar.j;
        byte b = 3;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            vrm vrmVar = new vrm(this, continuation, b);
            wrmVar.j = 1;
            objK0 = ln1.K0(this.u, vrmVar, wrmVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        Double d = (Double) objK0;
        nzl nzlVar = nzl.b;
        a aVar = this.h;
        if (d == null) {
            y.h("NavigatorUIBehaviorDelegate", "Timeout waiting for user distance to trail, proceeding anyway");
            aVar.B6(nzlVar);
        } else if (d.doubleValue() >= 2.0d) {
            y.e("NavigatorUIBehaviorDelegate", "User tapped start button and is not near trail");
            aVar.B6(new jzl(new trm(this, (byte) 1), new trm(this, (byte) 2), new trm(this, (byte) 3)));
        } else {
            aVar.B6(nzlVar);
        }
        return Unit.a;
    }

    public final void c(Activity activity) {
        ofy ofyVar = this.n;
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                activity.registerScreenCaptureCallback(activity.getMainExecutor(), yll.d(this.D.getValue()));
                Unit unit = Unit.a;
                tfj.b(ofyVar.a(), "NavigatorUIBehaviorDelegate", "registering screenshot detection callback", null, 12);
            } catch (IllegalStateException e) {
                tfj.h(ofyVar.a(), "NavigatorUIBehaviorDelegate", e.toString(), null, null, null, 28);
            }
        }
    }

    public final void d(Activity activity) {
        ofy ofyVar = this.n;
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                activity.unregisterScreenCaptureCallback(yll.d(this.D.getValue()));
                Unit unit = Unit.a;
                tfj.b(ofyVar.a(), "NavigatorUIBehaviorDelegate", "unregistering screenshot detection callback", null, 12);
            } catch (IllegalStateException e) {
                tfj.h(ofyVar.a(), "NavigatorUIBehaviorDelegate", e.toString(), null, null, null, 28);
            }
        }
    }

    public final void e(Activity activity, yb7 yb7Var) {
        int i = CustomRouteEditorActivity.z;
        activity.startActivity(vs5.i(activity, mg0.Navigator, this.v, yb7Var, 16));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (a(r0) == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r11, defpackage.yk6 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.asm
            if (r0 == 0) goto L13
            r0 = r12
            asm r0 = (defpackage.asm) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            asm r0 = new asm
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            nzl r3 = defpackage.nzl.b
            com.qazaqtour.qazaqtour.ui.navigator.a r4 = r10.h
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L46
            if (r2 == r7) goto L40
            if (r2 == r6) goto L38
            if (r2 != r5) goto L32
            defpackage.hzg.W(r12)
            goto L90
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r8
        L38:
            int r11 = r0.i
            boolean r2 = r0.h
            defpackage.hzg.W(r12)
            goto L79
        L40:
            boolean r11 = r0.h
            defpackage.hzg.W(r12)
            goto L58
        L46:
            defpackage.hzg.W(r12)
            r7s r12 = r10.j
            ycd r12 = r12.q
            r0.h = r11
            r0.l = r7
            java.lang.Object r12 = defpackage.cn3.O(r12, r0)
            if (r12 != r1) goto L58
            goto L8f
        L58:
            com.qazaqtour.qazaqtour.track.util.SimpleRecorderContent r12 = (com.qazaqtour.qazaqtour.track.util.SimpleRecorderContent) r12
            boolean r12 = r12 instanceof com.qazaqtour.qazaqtour.track.util.RouteLoaded
            if (r11 == 0) goto L97
            if (r12 == 0) goto L97
            vrm r2 = new vrm
            r7 = 6
            r2.<init>(r10, r8, r7)
            r0.h = r11
            r0.i = r12
            r0.l = r6
            io6 r6 = r10.u
            java.lang.Object r2 = defpackage.ln1.K0(r6, r2, r0)
            if (r2 != r1) goto L75
            goto L8f
        L75:
            r9 = r2
            r2 = r11
            r11 = r12
            r12 = r9
        L79:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r12 = kotlin.jvm.internal.Intrinsics.f(r12, r6)
            if (r12 == 0) goto L93
            r0.h = r2
            r0.i = r11
            r0.l = r5
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r1) goto L90
        L8f:
            return r1
        L90:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L93:
            r4.B6(r3)
            goto L9a
        L97:
            r4.B6(r3)
        L9a:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsm.f(boolean, yk6):java.lang.Object");
    }
}
