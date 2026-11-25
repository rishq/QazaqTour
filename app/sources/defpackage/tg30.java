package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import ch.qos.logback.classic.Level;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.sessions.util.RedactorsKt;
import com.userleap.internal.sessions.util.ReplayEncoderWorker;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tg30 implements ti30 {
    public static final /* synthetic */ int y = 0;
    public final ReplayRequest a;
    public long b;
    public final byte c;
    public final byte d;
    public final Handler e;
    public final v2y f;
    public y1x g;
    public boolean h;
    public y1x i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final mj6 m;
    public sb60 n;
    public long o;
    public long p;
    public final t6k q;
    public final f000 r;
    public final e6x s;
    public final cl30 t;
    public final dl30 u;
    public final ArrayList v;
    public int w;
    public boolean x;

    static {
        a.c(RedactorsKt.a());
    }

    public tg30(ReplayRequest replayRequest) {
        pi9 pi9Var = pi9.a;
        yn8 yn8Var = yn8.b;
        yn8Var.getClass();
        this.a = replayRequest;
        this.b = 60L;
        this.c = (byte) 2;
        this.d = (byte) 50;
        new WeakReference(null);
        this.e = new Handler(Looper.getMainLooper());
        this.f = myh.b(new xh30(this, HttpConstants.CR));
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setAntiAlias(false);
        Paint paint2 = new Paint();
        paint2.setColor(Color.rgb(250, 209, 51));
        paint2.setAntiAlias(true);
        this.j = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(Color.rgb(249, 198, 0));
        paint3.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        this.k = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(Color.rgb(250, 209, 51));
        paint4.setStrokeWidth(8.0f);
        paint4.setStyle(style);
        paint4.setAntiAlias(true);
        this.l = paint4;
        this.m = al6.J(yn8Var.plus(ln1.f()));
        int i = 0;
        int i2 = 0;
        Class<tg30> cls = tg30.class;
        this.q = new t6k(new lg30(i2, this, cls, "onBackground", "onBackground()V", i, (byte) 0), new lg30(i2, this, cls, "onForeground", "onForeground()V", i, (byte) 1), (byte) 1);
        this.r = new f000(new mng(this, (byte) 22));
        this.s = al6.O(Boolean.FALSE);
        this.t = new cl30("screenshot", new zb10(this, (byte) 10), new f820(1, this, cls, "onMainThreadThresholdExceeded", "onMainThreadThresholdExceeded(Ljava/lang/String;)V", i, (byte) 12));
        this.u = new dl30();
        this.v = new ArrayList();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inMutable = false;
    }

    public static boolean u(View view) {
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x(tg30 tg30Var, Point point, int i) {
        Exception exc;
        tg30 tg30Var2;
        Object obj;
        Continuation continuation = null;
        Point point2 = (i & 1) != 0 ? null : point;
        try {
            if (!(tg30Var.h && !tg30Var.t.i)) {
                return;
            }
            try {
                pi30 pi30Var = pi30.b;
                View viewN = pi30.n();
                if (viewN == null) {
                    return;
                }
                try {
                    Size sizeV = tg30Var.v();
                    obj = "PRIVACY-SAFE screen capture";
                    dl30.f(tg30Var.u, "PRIVACY-SAFE screen capture", "View size: " + viewN.getWidth() + "x" + viewN.getHeight() + ", Screen size: " + (sizeV != null ? Integer.valueOf(sizeV.getWidth()) : null) + "x" + (sizeV != null ? Integer.valueOf(sizeV.getHeight()) : null), 60);
                    try {
                        if (viewN.getWidth() == 0 || viewN.getHeight() == 0) {
                            dl30.i(tg30Var.u, "Cannot capture screenshot", "View dimensions are zero", null, null, 60);
                            return;
                        }
                        mj6 mj6Var = tg30Var.m;
                        pi9 pi9Var = pi9.a;
                        ln1.f0(mj6Var, boj.a, null, new lhy(tg30Var, viewN, point2, continuation, (byte) 26), 2);
                        return;
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    obj = tg30Var;
                }
                exc = e;
                tg30Var2 = obj;
            } catch (Exception e3) {
                tg30Var2 = tg30Var;
                exc = e3;
            }
        } catch (Exception e4) {
            exc = e4;
            tg30Var2 = tg30Var;
        }
        dl30 dl30Var = tg30Var2.u;
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        dl30.i(dl30Var, "Error capturing privacy-safe screenshot", null, message, lza.b(exc), 50);
    }

    public final dg30 A(View view) {
        Object objM = lwi.M(view);
        Throwable thB = gct.b(objM);
        if (thB != null) {
            si30 si30Var = si30.a;
            si30.c(u.j("Error capturing modal bitmap: ", view.getClass().getSimpleName(), " - ", thB.getMessage()), ezw.WARNING, 0, 4);
            return null;
        }
        String simpleName = view.getClass().getSimpleName();
        int width = view.getWidth();
        int height = view.getHeight();
        StringBuilder sbS = u.s(width, "View: ", simpleName, ", Size: ", "x");
        sbS.append(height);
        dl30.f(this.u, "Modal bitmap captured", sbS.toString(), 60);
        return new dg30((Bitmap) objM, view.getWidth(), view.getHeight());
    }

    public final Context B(String str, ArrayList arrayList) {
        zk30.b.getClass();
        Context context = zk30.j;
        if (context == null) {
            context = null;
        }
        if (context == null) {
            dl30.i(this.u, "Cannot perform encoding - context is null", null, "Path: " + str + ", Events: " + arrayList.size(), null, 58);
        }
        return context;
    }

    public final Size a(Activity activity) {
        try {
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            dl30.f(this.u, "DisplayMetrics", "Width: " + displayMetrics.widthPixels + ", Height: " + displayMetrics.heightPixels, 60);
            return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        } catch (Exception e) {
            dl30.i(this.u, "getDisplayMetricsSize failed", e.getMessage(), null, null, 60);
            return null;
        }
    }

    @Override // defpackage.ti30
    public final void b(Function1 function1) {
        this.i = ln1.f0(this.m, null, null, new f0j(this, function1, null), 3);
    }

    @Override // defpackage.ti30
    public final void c(vh30 vh30Var) {
        try {
            this.v.add(vh30Var);
        } catch (Exception e) {
            dl30.i(this.u, "Failed to add event digest", e.getMessage(), null, null, 60);
        }
    }

    @Override // defpackage.ti30
    public final void d(long j) {
        this.b = j;
    }

    @Override // defpackage.ti30
    public final void e() {
        if (this.h || this.t.i) {
            return;
        }
        z0f z0fVar = z0f.b;
        pi9 pi9Var = pi9.a;
        Continuation continuation = null;
        ln1.f0(z0fVar, boj.a, null, new gg30(this, continuation, (byte) 1), 2);
        y1x y1xVar = this.g;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.p = 0L;
        this.o = 0L;
        this.w = 0;
        this.h = true;
        try {
            si30.a.a(new SprigEvent(EventName.REPLAY_CAPTURE_STARTED, null));
        } catch (Exception e) {
            dl30.i(this.u, "Failed to notify event", e.getMessage(), null, null, 60);
        }
        this.g = ln1.f0(this.m, null, null, new moq(this, continuation, (byte) 28), 3);
    }

    @Override // defpackage.ti30
    public final void f(ji30 ji30Var) {
        c(new vh30(System.currentTimeMillis(), hi30.SWIPE, null, null, 12));
    }

    @Override // defpackage.ti30
    public final void g(Point point) {
        c(new vh30(System.currentTimeMillis(), hi30.TOUCH, null, null, 12));
        ln1.f0(this.m, null, null, new qh10(this, point, null, (byte) 15), 3);
    }

    @Override // defpackage.ti30
    public final void h(ni30 ni30Var) {
        ni30Var.getClass();
        this.h = false;
        pi9 pi9Var = pi9.a;
        Continuation continuation = null;
        ln1.f0(z0f.b, boj.a, null, new gg30(this, continuation, (byte) 0), 2);
        y1x y1xVar = this.i;
        if (y1xVar != null) {
            y1xVar.u(new CancellationException("Recording cancelled: " + ni30Var));
        }
        this.i = null;
        ln1.f0(this.m, null, null, new mf10(this, continuation, (byte) 3), 3);
    }

    public final View i(Activity activity, View view) {
        View rootView;
        View decorView;
        try {
            Window window = activity.getWindow();
            dl30 dl30Var = this.u;
            if (window != null && (decorView = window.getDecorView()) != null) {
                if (!u(decorView)) {
                    decorView = null;
                }
                if (decorView != null) {
                    dl30.f(dl30Var, "Using DecorView for privacy-safe capture", "Size: " + decorView.getWidth() + "x" + decorView.getHeight(), 60);
                    return decorView;
                }
            }
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById != null && (rootView = viewFindViewById.getRootView()) != null) {
                View view2 = u(rootView) ? rootView : null;
                if (view2 != null) {
                    dl30.f(dl30Var, "Using root view for privacy-safe capture", "Size: " + view2.getWidth() + "x" + view2.getHeight(), 60);
                    return view2;
                }
            }
            y(view);
            return view;
        } catch (Exception e) {
            dl30.i(this.u, "Failed to get top-level views", e.getMessage(), null, null, 60);
            return view;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[PHI: r2 r10 r12 r13 r14
  0x005b: PHI (r2v9 tg30) = (r2v2 tg30), (r2v8 tg30), (r2v1 tg30), (r2v11 tg30), (r2v12 tg30) binds: [B:73:0x0189, B:40:0x0096, B:28:0x0058, B:17:0x0046, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r10v9 int) = (r10v5 int), (r10v8 int), (r10v0 int), (r10v0 int), (r10v0 int) binds: [B:73:0x0189, B:40:0x0096, B:28:0x0058, B:17:0x0046, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r12v5 int) = (r12v3 int), (r12v4 int), (r12v0 int), (r12v0 int), (r12v0 int) binds: [B:73:0x0189, B:40:0x0096, B:28:0x0058, B:17:0x0046, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r13v4 ??) = 
  (r13v2 ??)
  (r13v9 ??)
  (r13v5 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
  (r13v7 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
  (r13v8 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
 binds: [B:73:0x0189, B:40:0x0096, B:28:0x0058, B:17:0x0046, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r14v5 boolean) = (r14v3 boolean), (r14v4 boolean), (r14v6 boolean), (r14v8 boolean), (r14v9 boolean) binds: [B:73:0x0189, B:40:0x0096, B:28:0x0058, B:17:0x0046, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[Catch: Exception -> 0x004a, CancellationException -> 0x004c, OutOfMemoryError -> 0x004f, PHI: r2 r10 r12 r13 r14
  0x0073: PHI (r2v8 tg30) = (r2v9 tg30), (r2v10 tg30) binds: [B:34:0x006f, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r10v8 int) = (r10v9 int), (r10v0 int) binds: [B:34:0x006f, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r12v4 int) = (r12v5 int), (r12v0 int) binds: [B:34:0x006f, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r13v3 ??) = (r13v10 ??), (r13v6 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:34:0x006f, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r14v4 boolean) = (r14v5 boolean), (r14v7 boolean) binds: [B:34:0x006f, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {OutOfMemoryError -> 0x004f, CancellationException -> 0x004c, Exception -> 0x004a, blocks: (B:33:0x0065, B:36:0x0073, B:38:0x0084, B:39:0x0087, B:17:0x0046, B:26:0x0054), top: B:82:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0084 A[Catch: Exception -> 0x004a, CancellationException -> 0x004c, OutOfMemoryError -> 0x004f, TryCatch #2 {OutOfMemoryError -> 0x004f, CancellationException -> 0x004c, Exception -> 0x004a, blocks: (B:33:0x0065, B:36:0x0073, B:38:0x0084, B:39:0x0087, B:17:0x0046, B:26:0x0054), top: B:82:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0096 -> B:29:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0189 -> B:29:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.yk6 r27) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg30.j(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(bg30 bg30Var, yk6 yk6Var) {
        hg30 hg30Var;
        if (yk6Var instanceof hg30) {
            hg30Var = (hg30) yk6Var;
            int i = hg30Var.j;
            if ((i & Level.ALL_INT) != 0) {
                hg30Var.j = i - Level.ALL_INT;
            } else {
                hg30Var = new hg30(this, yk6Var);
            }
        } else {
            hg30Var = new hg30(this, yk6Var);
        }
        Object objZ = hg30Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hg30Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objZ);
            at20 at20Var = new at20(this, bg30Var, continuation, (byte) 2);
            hg30Var.j = 1;
            objZ = isi.Z(5000L, at20Var, hg30Var);
            if (objZ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ);
        }
        List list = (List) objZ;
        return list == null ? y9a.b : list;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    public final Object l(View view, bg30 bg30Var, ig30 ig30Var) {
        View viewI;
        Size sizeV;
        Integer numValueOf;
        Integer numValueOf2;
        View view2;
        try {
            pi30 pi30Var = pi30.b;
            Activity activityM = pi30.m();
            if (activityM != null) {
                view2 = view;
                viewI = i(activityM, view2);
                if (viewI == null) {
                }
                if (viewI == null) {
                    return null;
                }
                if (!u(viewI)) {
                    dl30.i(this.u, "View not ready for privacy-safe capture", d6e.l("Size: ", viewI.getWidth(), viewI.getHeight(), "x"), null, null, 60);
                    return null;
                }
                sizeV = v();
                if (sizeV != null && viewI.getHeight() < sizeV.getHeight() - 50) {
                    int width = viewI.getWidth();
                    int height = viewI.getHeight();
                    int width2 = sizeV.getWidth();
                    int height2 = sizeV.getHeight();
                    StringBuilder sbS = d6e.s(width, height, "View: ", "x", ", Screen: ");
                    sbS.append(width2);
                    sbS.append("x");
                    sbS.append(height2);
                    dl30.i(this.u, "View appears to be missing status bar", sbS.toString(), null, null, 60);
                }
                int width3 = viewI.getWidth();
                int height3 = viewI.getHeight();
                if (sizeV != null) {
                    numValueOf = Integer.valueOf(sizeV.getWidth());
                } else {
                    numValueOf = null;
                }
                if (sizeV != null) {
                    numValueOf2 = Integer.valueOf(sizeV.getHeight());
                } else {
                    numValueOf2 = null;
                }
                String simpleName = viewI.getClass().getSimpleName();
                StringBuilder sbS2 = d6e.s(width3, height3, "View: ", "x", ", Screen: ");
                sh5.x(sbS2, numValueOf, "x", numValueOf2, ", ViewType: ");
                sbS2.append(simpleName);
                dl30.f(this.u, "Privacy-safe capture comparison", sbS2.toString(), 60);
                return isi.Z(5000L, new lo00(this, bg30Var, viewI, null), ig30Var);
            }
            view2 = view;
            y(view);
            viewI = view2;
        } catch (Exception e) {
            dl30.i(this.u, "Error selecting view to capture", e.getMessage(), null, null, 60);
            viewI = null;
        }
        if (viewI == null) {
            return null;
        }
        if (!u(viewI)) {
            dl30.i(this.u, "View not ready for privacy-safe capture", d6e.l("Size: ", viewI.getWidth(), viewI.getHeight(), "x"), null, null, 60);
            return null;
        }
        sizeV = v();
        if (sizeV != null) {
            int width4 = viewI.getWidth();
            int height4 = viewI.getHeight();
            int width5 = sizeV.getWidth();
            int height5 = sizeV.getHeight();
            StringBuilder sbS3 = d6e.s(width4, height4, "View: ", "x", ", Screen: ");
            sbS3.append(width5);
            sbS3.append("x");
            sbS3.append(height5);
            dl30.i(this.u, "View appears to be missing status bar", sbS3.toString(), null, null, 60);
        }
        int width6 = viewI.getWidth();
        int height6 = viewI.getHeight();
        if (sizeV != null) {
            numValueOf = Integer.valueOf(sizeV.getWidth());
        } else {
            numValueOf = null;
        }
        if (sizeV != null) {
            numValueOf2 = Integer.valueOf(sizeV.getHeight());
        } else {
            numValueOf2 = null;
        }
        String simpleName2 = viewI.getClass().getSimpleName();
        StringBuilder sbS4 = d6e.s(width6, height6, "View: ", "x", ", Screen: ");
        sh5.x(sbS4, numValueOf, "x", numValueOf2, ", ViewType: ");
        sbS4.append(simpleName2);
        dl30.f(this.u, "Privacy-safe capture comparison", sbS4.toString(), 60);
        return isi.Z(5000L, new lo00(this, bg30Var, viewI, null), ig30Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be A[Catch: Exception -> 0x00bb, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bb, blocks: (B:32:0x00a7, B:36:0x00be), top: B:66:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a A[LOOP:0: B:59:0x0124->B:61:0x012a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(View view, Point point, yk6 yk6Var) {
        ig30 ig30Var;
        tg30 tg30Var;
        List list;
        Point point2;
        bg30 bg30Var;
        List list2;
        ji30 ji30Var;
        Bitmap bitmap;
        bg30 bg30Var2;
        Point point3;
        ji30 ji30Var2;
        Bitmap bitmap2;
        String message;
        Iterator it;
        List list3;
        tg30 tg30Var2 = this;
        if (yk6Var instanceof ig30) {
            ig30Var = (ig30) yk6Var;
            int i = ig30Var.p;
            if ((i & Level.ALL_INT) != 0) {
                ig30Var.p = i - Level.ALL_INT;
            } else {
                ig30Var = new ig30(tg30Var2, yk6Var);
            }
        } else {
            ig30Var = new ig30(tg30Var2, yk6Var);
        }
        Object objK = ig30Var.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ig30Var.p;
        Bitmap bitmap3 = null;
        if (i2 != 0) {
            if (i2 == 1) {
                bg30 bg30Var3 = (bg30) ig30Var.l;
                List list4 = (List) ig30Var.k;
                ji30 ji30Var3 = ig30Var.j;
                Point point4 = ig30Var.i;
                tg30 tg30Var3 = ig30Var.h;
                try {
                    hzg.W(objK);
                    bg30Var = bg30Var3;
                    tg30Var2 = tg30Var3;
                    ji30Var = ji30Var3;
                    point2 = point4;
                    list2 = list4;
                    try {
                        bitmap = (Bitmap) objK;
                        try {
                            if (bitmap == null) {
                                tg30Var2.o(bg30Var, 0);
                                dl30.i(tg30Var2.u, "Privacy-safe capture failed", "Cannot capture screen with redaction - failing safely to protect privacy", null, null, 60);
                                return Unit.a;
                            }
                            ig30Var.h = tg30Var2;
                            ig30Var.i = point2;
                            ig30Var.j = ji30Var;
                            ig30Var.k = bitmap;
                            ig30Var.l = list2;
                            ig30Var.m = bg30Var;
                            ig30Var.p = 2;
                            objK = tg30Var2.k(bg30Var, ig30Var);
                            if (objK != vo6Var) {
                                tg30Var = tg30Var2;
                                bg30Var2 = bg30Var;
                                point3 = point2;
                                list = list2;
                                ji30Var2 = ji30Var;
                                bitmap2 = bitmap;
                                list3 = (List) objK;
                                tg30Var.o(bg30Var2, list3.size() + 1);
                                ln1.f0(tg30Var.m, pi9.b, null, new mc2(tg30Var, list3, bitmap2, point3, ji30Var2, null, (byte) 12), 2);
                            }
                            return vo6Var;
                        } catch (Exception e) {
                            e = e;
                            bitmap3 = bitmap;
                            tg30Var = tg30Var2;
                            list = list2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    list = list4;
                    tg30Var = tg30Var3;
                }
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bg30Var2 = ig30Var.m;
                list = (List) ig30Var.l;
                Bitmap bitmap4 = (Bitmap) ig30Var.k;
                ji30 ji30Var4 = ig30Var.j;
                Point point5 = ig30Var.i;
                tg30 tg30Var4 = ig30Var.h;
                try {
                    hzg.W(objK);
                    tg30Var = tg30Var4;
                    bitmap2 = bitmap4;
                    ji30Var2 = ji30Var4;
                    point3 = point5;
                    try {
                        list3 = (List) objK;
                        try {
                            tg30Var.o(bg30Var2, list3.size() + 1);
                            ln1.f0(tg30Var.m, pi9.b, null, new mc2(tg30Var, list3, bitmap2, point3, ji30Var2, null, (byte) 12), 2);
                        } catch (Exception e4) {
                            e = e4;
                            list = list3;
                            bitmap3 = bitmap2;
                            dl30 dl30Var = tg30Var.u;
                            message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            dl30.i(dl30Var, "Error in captureViewWithRedaction", null, message, lza.b(e), 50);
                            if (bitmap3 != null) {
                                tg30Var.p(bitmap3);
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                tg30Var.p(((dg30) it.next()).a);
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    tg30Var = tg30Var4;
                    bitmap3 = bitmap4;
                }
            }
            dl30 dl30Var2 = tg30Var.u;
            message = e.getMessage();
            if (message == null) {
                message = "";
            }
            dl30.i(dl30Var2, "Error in captureViewWithRedaction", null, message, lza.b(e), 50);
            if (bitmap3 != null) {
                tg30Var.p(bitmap3);
            }
            it = list.iterator();
            while (it.hasNext()) {
                tg30Var.p(((dg30) it.next()).a);
            }
        } else {
            hzg.W(objK);
            y9a y9aVar = y9a.b;
            bg30 bg30Var4 = new bg30();
            try {
                dl30.f(tg30Var2.u, "Using ONLY view-based capture with redaction", "NEVER using PixelCopy for privacy protection", 60);
                ig30Var.h = tg30Var2;
                point2 = point;
                ig30Var.i = point2;
                ig30Var.j = null;
                ig30Var.k = y9aVar;
                ig30Var.l = bg30Var4;
                ig30Var.p = 1;
                Object objL = tg30Var2.l(view, bg30Var4, ig30Var);
                if (objL != vo6Var) {
                    bg30Var = bg30Var4;
                    objK = objL;
                    list2 = y9aVar;
                    ji30Var = null;
                    bitmap = (Bitmap) objK;
                    if (bitmap == null) {
                        tg30Var2.o(bg30Var, 0);
                        dl30.i(tg30Var2.u, "Privacy-safe capture failed", "Cannot capture screen with redaction - failing safely to protect privacy", null, null, 60);
                        return Unit.a;
                    }
                    ig30Var.h = tg30Var2;
                    ig30Var.i = point2;
                    ig30Var.j = ji30Var;
                    ig30Var.k = bitmap;
                    ig30Var.l = list2;
                    ig30Var.m = bg30Var;
                    ig30Var.p = 2;
                    objK = tg30Var2.k(bg30Var, ig30Var);
                    if (objK != vo6Var) {
                        tg30Var = tg30Var2;
                        bg30Var2 = bg30Var;
                        point3 = point2;
                        list = list2;
                        ji30Var2 = ji30Var;
                        bitmap2 = bitmap;
                        list3 = (List) objK;
                        tg30Var.o(bg30Var2, list3.size() + 1);
                        ln1.f0(tg30Var.m, pi9.b, null, new mc2(tg30Var, list3, bitmap2, point3, ji30Var2, null, (byte) 12), 2);
                    }
                }
                return vo6Var;
            } catch (Exception e7) {
                e = e7;
                tg30Var = tg30Var2;
                list = y9aVar;
            }
        }
        return Unit.a;
    }

    public final void n(long j) {
        try {
            oz4.A(this.v, new kg30(System.currentTimeMillis(), j));
        } catch (Exception e) {
            dl30.i(this.u, "Failed to cleanup touch events", e.getMessage(), null, null, 60);
        }
    }

    public final void o(bg30 bg30Var, int i) {
        CharSequence title;
        String string;
        if (bg30Var.a == 0) {
            return;
        }
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        long j = bg30Var.a;
        String simpleName = activityM != null ? activityM.getClass().getSimpleName() : null;
        this.t.c(j, simpleName == null ? "" : simpleName, (activityM == null || (title = activityM.getTitle()) == null || (string = title.toString()) == null) ? "" : string, i);
    }

    public final void p(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bitmap.recycle();
            } catch (Exception e) {
                dl30.i(this.u, "Failed to recycle bitmap", e.getMessage(), null, null, 60);
            }
        }
    }

    public final void q(Canvas canvas, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dg30 dg30Var = (dg30) it.next();
            try {
                try {
                    if (dg30Var.a.isRecycled()) {
                        dl30.i(this.u, "Modal bitmap already recycled", "Skipping draw", null, null, 60);
                    } else {
                        canvas.drawBitmap(dg30Var.a, (canvas.getWidth() - dg30Var.b) / 2, canvas.getHeight() - dg30Var.c, (Paint) null);
                        dl30.f(this.u, "Modal bitmap drawn", "Size: " + dg30Var.b + "x" + dg30Var.c, 60);
                    }
                } catch (Exception e) {
                    dl30.i(this.u, "Error drawing modal bitmap", e.getMessage(), null, null, 60);
                }
                p(dg30Var.a);
            } catch (Throwable th) {
                p(dg30Var.a);
                throw th;
            }
        }
    }

    public final void r(String str, ArrayList arrayList, ht3 ht3Var) {
        dl30 dl30Var = this.u;
        byte b = this.c;
        try {
            Context contextB = B(str, arrayList);
            if (contextB == null) {
                ht3Var.invoke(new uh30(new IllegalStateException("Context is null")));
                return;
            }
            dl30.f(dl30Var, "Starting encoding with path: " + str + ", events: " + arrayList.size() + ", frameRate: " + ((int) b), null, 62);
            oh9 oh9Var = new oh9(ReplayEncoderWorker.class);
            ((Set) oh9Var.d).add("ReplayEncoderWorker");
            Pair[] pairArr = {new Pair("directory", str), new Pair("frame rate", Integer.valueOf(b))};
            an1 an1Var = new an1((byte) 1);
            for (int i = 0; i < 2; i++) {
                Pair pair = pairArr[i];
                an1Var.e(pair.c, (String) pair.b);
            }
            ((t930) oh9Var.b).e = an1Var.b();
            o8o o8oVarB = oh9Var.b();
            dl30.f(dl30Var, "Enqueuing work with ID: " + o8oVarB.a, null, 62);
            y830.d(contextB).b(o8oVarB);
            z0f z0fVar = z0f.b;
            pi9 pi9Var = pi9.a;
            ln1.f0(z0fVar, boj.a, null, new wxo((Object) this, (Object) o8oVarB, (Object) contextB, (Object) ht3Var, (Object) arrayList, (Continuation) null, (byte) 22), 2);
        } catch (Exception e) {
            int size = arrayList.size();
            String message = e.getMessage();
            StringBuilder sbS = u.s(size, "Path: ", str, ", Events: ", ", Error: ");
            sbS.append(message);
            dl30.i(this.u, "Error in performEncoding setup", null, sbS.toString(), lza.b(e), 50);
            ht3Var.invoke(new uh30(e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object s(long j, yk6 yk6Var) {
        jg30 jg30Var;
        if (yk6Var instanceof jg30) {
            jg30Var = (jg30) yk6Var;
            int i = jg30Var.k;
            if ((i & Level.ALL_INT) != 0) {
                jg30Var.k = i - Level.ALL_INT;
            } else {
                jg30Var = new jg30(this, yk6Var);
            }
        } else {
            jg30Var = new jg30(this, yk6Var);
        }
        jg30 jg30Var2 = jg30Var;
        Object obj = jg30Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jg30Var2.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                sb60 sb60VarZ = z();
                jg30Var2.h = this;
                jg30Var2.k = 1;
                Object objZ = sb60VarZ.z(jCurrentTimeMillis, j, jg30Var2);
                this = objZ;
                if (objZ == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tg30 tg30Var = jg30Var2.h;
                hzg.W(obj);
                this = tg30Var;
            }
        } catch (Exception e) {
            dl30.i(this.u, "Failed to cleanup screenshots", e.getMessage(), null, null, 60);
        }
        return Unit.a;
    }

    public final void t(Bitmap bitmap) {
        Bitmap bitmap2;
        try {
            sb60 sb60VarZ = z();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            byte b = this.d;
            f000 f000Var = this.r;
            strValueOf.getClass();
            f000Var.getClass();
            bitmap2 = bitmap;
            try {
                ln1.f0((mj6) sb60VarZ.e, null, null, new c1w(f000Var, sb60VarZ, strValueOf, bitmap2, b, null), 3);
            } catch (Exception e) {
                e = e;
                dl30.i(this.u, "Failed to save bitmap to file", e.getMessage(), null, null, 60);
                p(bitmap2);
            }
        } catch (Exception e2) {
            e = e2;
            bitmap2 = bitmap;
        }
    }

    public final Size v() {
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activityM == null) {
            return null;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            dl30 dl30Var = this.u;
            if (i < 30) {
                try {
                    Configuration configuration = activityM.getResources().getConfiguration();
                    DisplayMetrics displayMetrics = activityM.getResources().getDisplayMetrics();
                    dl30.f(dl30Var, "Using configuration metrics", "Config: " + configuration.screenWidthDp + "x" + configuration.screenHeightDp + "dp, Display: " + displayMetrics.widthPixels + "x" + displayMetrics.heightPixels + "px", 60);
                    return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
                } catch (Exception e) {
                    dl30.i(this.u, "Configuration metrics failed", e.getMessage(), null, null, 60);
                    return a(activityM);
                }
            }
            try {
                WindowManager windowManager = activityM.getWindowManager();
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                currentWindowMetrics.getClass();
                Rect bounds = currentWindowMetrics.getBounds();
                bounds.getClass();
                WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                maximumWindowMetrics.getClass();
                Rect bounds2 = maximumWindowMetrics.getBounds();
                bounds2.getClass();
                dl30.f(dl30Var, "WindowMetrics bounds", "Current: " + bounds.width() + "x" + bounds.height() + ", Max: " + bounds2.width() + "x" + bounds2.height(), 60);
                return new Size(Math.max(bounds.width(), bounds2.width()), Math.max(bounds.height(), bounds2.height()));
            } catch (Exception e2) {
                dl30.i(this.u, "WindowMetrics failed", e2.getMessage(), null, null, 60);
                return a(activityM);
            }
        } catch (Exception e3) {
            dl30.i(this.u, "getActualScreenSize failed", e3.getMessage(), null, null, 60);
            return null;
        }
        dl30.i(this.u, "getActualScreenSize failed", e3.getMessage(), null, null, 60);
        return null;
    }

    public final boolean w(View view) {
        boolean zC0;
        if (view.getClass().getName().equals("com.android.internal.policy.DecorView") && (!view.isAttachedToWindow() || !view.isLaidOut())) {
            return false;
        }
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        dl30 dl30Var = this.u;
        if (!zIsAttachedToWindow || !u(view)) {
            dl30.f(dl30Var, "Modal view not ready, skipping", "View: ".concat(view.getClass().getSimpleName()), 60);
            return false;
        }
        try {
            zC0 = lwi.c0(view);
        } catch (Exception e) {
            dl30.i(this.u, "Failed to check isRedacted for modal", e.getMessage(), null, null, 60);
            zC0 = true;
        }
        if (!zC0) {
            return true;
        }
        dl30.f(dl30Var, "Modal view is redacted, skipping", "View: ".concat(view.getClass().getSimpleName()), 60);
        return false;
    }

    public final void y(View view) {
        dl30.f(this.u, "Using provided rootView for privacy-safe capture", d6e.l("Size: ", view.getWidth(), view.getHeight(), "x"), 60);
    }

    public final sb60 z() {
        sb60 sb60Var = this.n;
        if (sb60Var != null) {
            return sb60Var;
        }
        Intrinsics.l("fileManager");
        throw null;
    }
}
