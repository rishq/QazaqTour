package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.zzauv;
import io.netty.handler.codec.http.multipart.DefaultHttpDataFactory;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w340 implements q340 {
    public static boolean A = false;
    public static long B;
    public static z340 C;
    public static p440 D;
    public static gb3 E;
    public static a340 F;
    public static qvy G;
    public static volatile k440 y;
    public static final Object z = new Object();
    public MotionEvent b;
    public double k;
    public double l;
    public double m;
    public float n;
    public float o;
    public float p;
    public float q;
    public final DisplayMetrics t;
    public final cc4 u;
    public final wgw v;
    public n440 w;
    public final HashMap x;
    public final LinkedList c = new LinkedList();
    public long d = 0;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public boolean r = false;
    public boolean s = false;

    public w340(Context context, wgw wgwVar) {
        try {
            h340.b();
            this.t = context.getResources().getDisplayMetrics();
            if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
                this.u = new cc4();
            }
        } catch (Throwable unused) {
        }
        this.x = new HashMap();
        this.v = wgwVar;
    }

    public static k440 o(Context context, boolean z2) {
        if (y == null) {
            synchronized (z) {
                try {
                    if (y == null) {
                        k440 k440VarC = k440.c(context, z2, G);
                        if (k440VarC.n) {
                            try {
                                if (((Boolean) qb40.d.c.a(xa40.k3)).booleanValue()) {
                                    k440VarC.e("3QMMpCe3Qy9aYX2r/1o9gJHE8Rt5JbC6r/4TeFP7LHfGQR6I5KVhalpBn617MkoW", "cV7riXklhJH/xAMJcQHHgi0RuQdff9KlzD154MzJj7E=", new Class[0]);
                                }
                            } catch (IllegalStateException unused) {
                            }
                            k440VarC.e("et8uPyL5T+C9G7db91HT+54L67vy53kJ7QvLyyKfZ2S4wLJkebrerUv1JU1b6VFp", "VUIqRmurDsSBl7wrZq151AWetpj7hiVUMSXs8mnIJPg=", Context.class);
                            k440VarC.e("Ao1l1J/gSn9Cy+MApMOTpHsBjuoY9zqSxq1+8qf+G4tKnVjUtrc2evw0XGJczOw/", "2yEUF0yl11FlF7CO4+/ZW6XNRqnQG1tr8tD2OdUjlVM=", Context.class);
                            k440VarC.e("bG+XqwiSuuiSQqDJYzFySEsAbIA1H8uMEv4Fq5XreeaHTwzYlb/A5xSXvgG7+Sns", "APVOkq0Gz4B2bIz+C2PxrsnZ7/n2oTnYdV7sM1bdTS4=", Context.class);
                            k440VarC.e("4Zf4Tomu37/6FX0mX97agkSMasRCdYamHdKukE8saU8mPNW4t6cVjcP7DSXNReFp", "eWfhPdiS5v8GxFs0Hf2vsL2scmctLu9oVNuwcH5ilps=", Context.class);
                            k440VarC.e("8+bnXO0i9kO3xwCEHXMjyf9ln6VuKyoHadWIYgHrTDSR3502XIoOPihKg4JaPkpy", "29l8g2/DuOCfkwwmtU7hAHVUPxWQHPSz3q8jo0Ypjjw=", Context.class);
                            Class cls = Boolean.TYPE;
                            k440VarC.e("+jpQfteoKsU8e0zyijBR7fCe8dkksM9fUkUT9joGU+rL3xYgFRn32AvsBncipL+0", "R4HkotAAh59bRbUUwmdsoAeKcxVOJxYSFLLWUd6Flbw=", Context.class, cls);
                            k440VarC.e("qcIEHLTfCREySmhTcfhBykVOucbCVf1J7ci0US35SgegClSZdV4T0wPo3J98WqQi", "bWwqZRSWUz53lqOJOzvFWLzapmrfK2QHVsSIKaZ59UU=", Context.class);
                            k440VarC.e("paWE2wqxriEOnjKmZda4l7aMFrHfqXX/fY1F1oJ1dgH9mE52a/hg9qIyflHpJMem", "tie4Nx2Rx4mPGYaXTS6CVbCX9qOpzvyYTYhXBAGWcg8=", Context.class);
                            k440VarC.e("HN4+C2dRVVgLApw7a0dbJrH83vlko+Zsas4+4R/mHjPZUxg1LlrxRp2aHTt6rjWT", "fgSlfs1AoVvWmFAI0L4bM8sFhtzKGlVmiCeUjqNNClc=", MotionEvent.class, DisplayMetrics.class);
                            k440VarC.e("y+uLRwaT38j+5Ojt0jNg8CP1INRTonNdKS21hXvuLWzXCPn6BT5lkjoTtfL8eaRY", "jeMb2SkjUriMmOO9zB/cHdgODJP8JUTLeTYJGbZkKtI=", MotionEvent.class, DisplayMetrics.class);
                            k440VarC.e("ZFQ8Usl03GVbm6FFMmeSH7p/f/dDlZfuQw0gtftw4j1XaHWjVibn46gmN/WjoCN2", "nES3L8mGkoWrH5JqEq3hlXv3CaWWC5TytOWxYGABsdE=", new Class[0]);
                            k440VarC.e("dA064m2ZUYG0yhXwELrkTlzdvl2eO4aE5sy5cB8j/bTSuEue0U48dVh9pkXbFiE1", "F2M5z4XeTn27F5LKy6wt7Gr39E0q7FeQyL+BvA48crs=", new Class[0]);
                            k440VarC.e("496dpPiVBlKLJl+6GqQcdxxWKnNUTzi6YOwAhFFFD6beVSeyQO/1LvIZEYZZJ0Qz", "c4v1i/raIY0Ei0Tuq9iaU99feAhkgfxr3x1mgUKZTmQ=", new Class[0]);
                            k440VarC.e("rg86u8Eiqxk6VzSfgrKDoC73JsO3wASlPs0PLBruSPSI51JFquvfLwP4MA3jyAkS", "9xZbPfpRHpBIYpyLBUW5yIyQeOU6mHT//sEzHeVaxyc=", new Class[0]);
                            k440VarC.e("lCB1qsaFUgDlpQrt2rxj7m3A5YhpggpEdNl1gJJq1my0pJeHpAUzwbqaBzvZY/fJ", "bxqysg92iiyTrXcgOUndsxm+L6ljg9XZlLWW9ddD2SQ=", new Class[0]);
                            k440VarC.e("9izW6FUFLtk62QdjeeyIqMl6xfXLTARD/lNnuQcL/Hc/sSg4XbTVIcokF7QF16TK", "RjTdzEksaRWw8AKKv6gPwS/gYbKt5UcAWH2+r4IISBo=", new Class[0]);
                            k440VarC.e("Ve21h85y8zyXmD7mYX40CbhQPgnShWjzbHE4yCJKJ6FL+RV7KGtw6p1aNaOQtQCP", "DdaQauG5oPDgpLWEm8FjS9mWezFUY9FDIRvqk+aVXxI=", Context.class, cls, String.class);
                            k440VarC.e("DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b", "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA=", StackTraceElement[].class);
                            k440VarC.e("qdXdYKGIDEc2nBTvoPjz+CgR+4W5sp2yvVwp3UKT3AUX5lHNEM0A4zI5MI07tN9G", "GvtK8JGCkHfavcPlTIA1koV/bSO3r4QwG/aY/ttYw/o=", View.class, DisplayMetrics.class, cls, cls);
                            k440VarC.e("lX7Ros7P0iIUcvtNHUv4w251LjEysSeKk+GMaeRlDGSoAtFhlMV2cZDKW9all6MA", "Nja0+UFQndq3CGvmIApKkpLrE9ayFb3u5RBufCtuuPA=", Context.class, cls);
                            k440VarC.e("rbM1+IJKml7pK+8stsIEoLVWU08Pr9FbdEoZJlCacgPQDaiImdRY7YZ1yR+usDwp", "qIQ8RScVvIrhv3pJZgjHxMU1QEZI7Qp5PW5iOiVriA8=", View.class, Activity.class, cls);
                            k440VarC.e("mL/M8ecQGt8RmCRDQPcbWEE+oWeZ4Wc+YCIErjOqEy2nibA6S7moTyTBkn8UDgvs", "KC/lBg1nYoL5pL7BWJbzywoEHmWUpTVVfaLhnCVLguw=", Long.TYPE);
                            k440VarC.e("PLWAGuc9eGGkB7fEv1NSIajm88gMwmW2vJ/BB7MwKDlAJ1VFMqlNlChGdi0N36Sv", "5Fpil0dFD8MdA8flm91gm9c/in15QVcQqRGYAh4ho8A=", new Class[0]);
                            try {
                                if (((Boolean) qb40.d.c.a(xa40.n3)).booleanValue()) {
                                    k440VarC.e("ZQuMSqLu1gdm/gMzUvHWBkU0Sn7gMow0arYusmUfoGeG+b5t8M6fSL0HewVMmbAc", "fXma+90wsiayVNPFngiOIHN3H33XPFacSJs09CpdE6Q=", Context.class);
                                }
                            } catch (IllegalStateException unused2) {
                            }
                            k440VarC.e("7zfYtAYfU8RyLus3pTVYiDJZ+HZczufrX20ZdBdGVmDih6KBiQM6OEgKKEP314sw", "NM3DZxyt5wBACuHNvWC61IN6UcTfsvsHrZGmwiAWSWg=", Context.class);
                            try {
                                if (((Boolean) qb40.d.c.a(xa40.o3)).booleanValue()) {
                                    Class cls2 = Long.TYPE;
                                    k440VarC.e("KjFacdNn5PPWCLQokyVsHYZkpB7lI2vjo8OL1Ig4+GFqroO1kDAlu4WZvBEp2Hv+", "4bybCIkxTAtnHNWCdmL1dmda4M1ht3MZm0TchEEbK5g=", NetworkCapabilities.class, cls2, cls2);
                                }
                            } catch (IllegalStateException unused3) {
                            }
                            try {
                                if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
                                    k440VarC.e("YKQeaDOOJVYHYUK9Ci1tFvlnBAOpZht8/yLFuhAxLhcKuJay9vHjP+2zexHIKVEK", "wbzNkREEDJTKf6ocL1NI4RyoZkRM8VXZy0kVyFaQp5o=", List.class);
                                }
                            } catch (IllegalStateException unused4) {
                            }
                            try {
                                if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
                                    Class cls3 = Long.TYPE;
                                    k440VarC.e("mkxT9wGwpYvc37eJUy/mO8MzFK5vy/fyoqxDYyLTauyqugfjwzRoZnGwCYMOffWM", "yrKApWIiogD/j2z8LlUnSlw79Wsq7FxRW56QjqqoswM=", cls3, cls3, cls3, cls3);
                                } else {
                                    try {
                                        if (((Boolean) qb40.d.c.a(xa40.C2)).booleanValue()) {
                                            k440VarC.e("W0Fet8GxcnKamBNZPK56yKE5tlEUkRkhJrfykhnxCthEGE3dgE5YcOONa3GOhJDD", "RFqgxDe56AlBv7LhYOQj7p8AeiYxusgi8LK0zEO/OSM=", long[].class, Context.class, View.class);
                                        }
                                    } catch (IllegalStateException unused5) {
                                    }
                                }
                            } catch (IllegalStateException unused6) {
                            }
                        }
                        y = k440VarC;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return y;
    }

    public static l440 r(k440 k440Var, MotionEvent motionEvent, DisplayMetrics displayMetrics) throws zzauv {
        Method methodD = k440Var.d("HN4+C2dRVVgLApw7a0dbJrH83vlko+Zsas4+4R/mHjPZUxg1LlrxRp2aHTt6rjWT", "fgSlfs1AoVvWmFAI0L4bM8sFhtzKGlVmiCeUjqNNClc=");
        if (methodD == null || motionEvent == null) {
            throw new zzauv();
        }
        try {
            return new l440((String) methodD.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzauv(e);
        }
    }

    public static final void t(List list) {
        ExecutorService executorService;
        if (y == null || (executorService = y.b) == null || list.isEmpty()) {
            return;
        }
        try {
            executorService.invokeAll(list, ((Long) qb40.d.c.a(xa40.y2)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            Log.d("w340", "class methods got exception: " + stringWriter.toString());
        }
    }

    public static w340 u(Context context, wgw wgwVar) {
        synchronized (w340.class) {
            try {
                if (!A) {
                    B = System.currentTimeMillis() / 1000;
                    y = o(context, wgwVar.c);
                    qa40 qa40Var = xa40.o3;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        C = z340.A(context);
                    }
                    ExecutorService executorService = y.b;
                    if (((Boolean) qb40Var.c.a(xa40.p3)).booleanValue() && executorService != null) {
                        D = p440.a(context, executorService);
                    }
                    if (((Boolean) qb40Var.c.a(xa40.D2)).booleanValue()) {
                        E = new gb3();
                    }
                    if (((Boolean) qb40Var.c.a(xa40.I2)).booleanValue() || ((x140) wgwVar.e).E()) {
                        G = new qvy(context, executorService);
                    }
                    if (((Boolean) qb40Var.c.a(xa40.E2)).booleanValue() || ((x140) wgwVar.e).D()) {
                        F = new a340(context, executorService, (x140) wgwVar.e, G);
                    }
                    A = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new w340(context, wgwVar);
    }

    @Override // defpackage.q340
    public final void a(View view) {
        if (((Boolean) qb40.d.c.a(xa40.B2)).booleanValue()) {
            n440 n440Var = this.w;
            if (n440Var == null) {
                k440 k440Var = y;
                n440 n440Var2 = new n440(k440Var.a, k440Var.o);
                this.w = n440Var2;
                n440Var = n440Var2;
            }
            n440Var.a(view);
        }
    }

    @Override // defpackage.q340
    public final String b(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return q(context, null, 1, null, null);
        }
        k530.f("The caller must not be called from the UI thread.");
        return null;
    }

    @Override // defpackage.q340
    public final String c(Context context) {
        return "19";
    }

    @Override // defpackage.q340
    public final synchronized void d(int i, int i2, int i3) {
        try {
            if (this.b != null) {
                if (((Boolean) qb40.d.c.a(xa40.v2)).booleanValue()) {
                    p();
                } else {
                    this.b.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.t;
            if (displayMetrics != null) {
                float f = displayMetrics.density;
                this.b = MotionEvent.obtain(0L, i3, 1, i * f, i2 * f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            } else {
                this.b = null;
            }
            this.s = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.q340
    public final synchronized void e(MotionEvent motionEvent) {
        Long l;
        try {
            if (this.r) {
                p();
                this.r = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.k = 0.0d;
                this.l = motionEvent.getRawX();
                this.m = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d = rawX - this.l;
                double d2 = rawY - this.m;
                this.k += Math.sqrt((d2 * d2) + (d * d));
                this.l = rawX;
                this.m = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        this.b = motionEventObtain;
                        this.c.add(motionEventObtain);
                        if (this.c.size() > 6) {
                            ((MotionEvent) this.c.remove()).recycle();
                        }
                        this.f++;
                        this.h = j(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.e += (long) (motionEvent.getHistorySize() + 1);
                        l440 l440VarN = n(motionEvent);
                        Long l2 = l440VarN.g;
                        if (l2 != null && l440VarN.j != null) {
                            this.i = l2.longValue() + l440VarN.j.longValue() + this.i;
                        }
                        if (this.t != null && (l = l440VarN.h) != null && l440VarN.k != null) {
                            this.j = l.longValue() + l440VarN.k.longValue() + this.j;
                        }
                    } else if (action2 == 3) {
                        this.g++;
                    }
                } catch (zzauv unused) {
                }
            } else {
                this.n = motionEvent.getX();
                this.o = motionEvent.getY();
                this.p = motionEvent.getRawX();
                this.q = motionEvent.getRawY();
                this.d++;
            }
            this.s = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.q340
    public final void f(StackTraceElement[] stackTraceElementArr) {
        cc4 cc4Var;
        if (!((Boolean) qb40.d.c.a(xa40.L2)).booleanValue() || (cc4Var = this.u) == null) {
            return;
        }
        cc4Var.b = new ArrayList(Arrays.asList(stackTraceElementArr));
    }

    @Override // defpackage.q340
    public final String g(Context context, String str, View view) {
        return q(context, str, 3, view, null);
    }

    @Override // defpackage.q340
    public final String h(Context context, String str, View view, Activity activity) {
        return q(context, str, 3, view, activity);
    }

    @Override // defpackage.q340
    public final String i(Context context, View view, Activity activity) {
        return q(context, null, 2, view, activity);
    }

    public final long j(StackTraceElement[] stackTraceElementArr) throws zzauv {
        Method methodD = y.d("DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b", "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA=");
        if (methodD == null || stackTraceElementArr == null) {
            throw new zzauv();
        }
        try {
            return new y340((String) methodD.invoke(null, stackTraceElementArr)).e.longValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzauv(e);
        }
    }

    public final z140 k(Context context, View view, Activity activity) {
        p440 p440Var = D;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
            gb3 gb3Var = E;
            gb3Var.h = gb3Var.g;
            gb3Var.g = SystemClock.uptimeMillis();
        }
        z140 z140VarZ = m240.Z();
        wgw wgwVar = this.v;
        if (!TextUtils.isEmpty((String) wgwVar.d)) {
            String str = (String) wgwVar.d;
            z140VarZ.d();
            m240.z0((m240) z140VarZ.c, str);
        }
        s(o(context, wgwVar.c), z140VarZ, view, activity, true, context);
        return z140VarZ;
    }

    public final z140 l(Context context) {
        long j;
        long j2;
        p440 p440Var = D;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        qa40 qa40Var = xa40.D2;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            gb3 gb3Var = E;
            gb3Var.b = gb3Var.a;
            gb3Var.a = SystemClock.uptimeMillis();
        }
        wgw wgwVar = this.v;
        String str = (String) wgwVar.d;
        z140 z140VarZ = m240.Z();
        if (!TextUtils.isEmpty(str)) {
            String str2 = (String) wgwVar.d;
            z140VarZ.d();
            m240.z0((m240) z140VarZ.c, str2);
        }
        k440 k440VarO = o(context, wgwVar.c);
        if (k440VarO.b == null) {
            return z140VarZ;
        }
        int iA = k440VarO.a();
        ArrayList arrayList = new ArrayList();
        if (k440VarO.n) {
            arrayList.add(new s440(k440VarO, z140VarZ, iA, context, (x140) wgwVar.e, F));
            arrayList.add(new u440(k440VarO, z140VarZ, B, iA));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 2));
            arrayList.add(new q440(k440VarO, z140VarZ, iA, context));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 3));
            arrayList.add(new r440(k440VarO, z140VarZ, iA, context));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 6));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 8));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 9));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 0));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 1));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 12));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 5));
            arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 11));
            arrayList.add(new a540(k440VarO, z140VarZ, iA));
            if (((Boolean) wa40Var2.a(xa40.o3)).booleanValue()) {
                p440 p440Var2 = D;
                if (p440Var2 != null) {
                    long j3 = p440Var2.d ? p440Var2.b - p440Var2.a : -1L;
                    long j4 = p440Var2.c;
                    p440Var2.c = -1L;
                    j2 = j3;
                    j = j4;
                } else {
                    j = -1;
                    j2 = -1;
                }
                arrayList.add(new z440(k440VarO, z140VarZ, iA, C, j2, j));
            }
            if (((Boolean) wa40Var2.a(xa40.n3)).booleanValue()) {
                arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 10));
            }
            t440 t440Var = new t440(k440VarO, "7zfYtAYfU8RyLus3pTVYiDJZ+HZczufrX20ZdBdGVmDih6KBiQM6OEgKKEP314sw", "NM3DZxyt5wBACuHNvWC61IN6UcTfsvsHrZGmwiAWSWg=", z140VarZ, iA, 76);
            z140VarZ = z140VarZ;
            arrayList.add(t440Var);
            if (((Boolean) wa40Var2.a(xa40.r3)).booleanValue()) {
                arrayList.add(new t440(k440VarO, z140VarZ, iA, (byte) 4));
            }
        } else {
            z140VarZ.d();
            m240.H((m240) z140VarZ.c, DefaultHttpDataFactory.MINSIZE);
        }
        t(arrayList);
        return z140VarZ;
    }

    public final z140 m(Context context, View view, Activity activity) {
        p440 p440Var = D;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
            E.c(context, view);
        }
        z140 z140VarZ = m240.Z();
        wgw wgwVar = this.v;
        String str = (String) wgwVar.d;
        z140VarZ.d();
        m240.z0((m240) z140VarZ.c, str);
        s(o(context, wgwVar.c), z140VarZ, view, activity, false, context);
        return z140VarZ;
    }

    public final l440 n(MotionEvent motionEvent) throws zzauv {
        Method methodD = y.d("y+uLRwaT38j+5Ojt0jNg8CP1INRTonNdKS21hXvuLWzXCPn6BT5lkjoTtfL8eaRY", "jeMb2SkjUriMmOO9zB/cHdgODJP8JUTLeTYJGbZkKtI=");
        if (methodD == null || motionEvent == null) {
            throw new zzauv();
        }
        try {
            return new l440((String) methodD.invoke(null, motionEvent, this.t));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzauv(e);
        }
    }

    public final void p() {
        this.h = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.i = 0L;
        this.j = 0L;
        LinkedList linkedList = this.c;
        if (linkedList.isEmpty()) {
            MotionEvent motionEvent = this.b;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        }
        this.b = null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa A[Catch: Exception -> 0x010a, TryCatch #2 {Exception -> 0x010a, blocks: (B:47:0x009d, B:50:0x00aa, B:52:0x00bc, B:54:0x00e5, B:63:0x00fd, B:53:0x00db, B:66:0x010e), top: B:83:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc A[Catch: Exception -> 0x010a, TryCatch #2 {Exception -> 0x010a, blocks: (B:47:0x009d, B:50:0x00aa, B:52:0x00bc, B:54:0x00e5, B:63:0x00fd, B:53:0x00db, B:66:0x010e), top: B:83:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00db A[Catch: Exception -> 0x010a, TryCatch #2 {Exception -> 0x010a, blocks: (B:47:0x009d, B:50:0x00aa, B:52:0x00bc, B:54:0x00e5, B:63:0x00fd, B:53:0x00db, B:66:0x010e), top: B:83:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String q(Context context, String str, int i, View view, Activity activity) {
        p340 p340Var;
        String str2;
        int i2;
        Exception exc;
        z140 z140VarL;
        int i3;
        int i4;
        long jCurrentTimeMillis;
        int i5;
        v240 v240VarA;
        byte[] bArrC;
        String strEncodeToString;
        int i6;
        int i7;
        int i8 = i;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.x2)).booleanValue();
        if (zBooleanValue) {
            p340Var = y != null ? y.k : null;
            str2 = "be";
        } else {
            p340Var = null;
            str2 = null;
        }
        try {
            if (i8 == 3) {
                z140VarL = k(context, view, activity);
                try {
                    this.r = true;
                    i7 = 1002;
                } catch (Exception e) {
                    exc = e;
                    i2 = 3;
                    if (zBooleanValue) {
                        if (i8 == i2) {
                            i4 = 1003;
                        } else {
                            if (i8 == 2) {
                                i4 = 1009;
                            } else {
                                i3 = 1001;
                                i8 = 1;
                            }
                            p340Var.a(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                        }
                        i3 = i4;
                        p340Var.a(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (z140VarL != null) {
                        try {
                            if (((m240) z140VarL.c()).a(null) == 0) {
                                m240 m240Var = (m240) z140VarL.c();
                                boolean z2 = h340.a;
                                v240VarA = h340.a(str, m240Var.c());
                                if (v240VarA == null) {
                                    z140 z140VarZ = m240.Z();
                                    z140VarZ.d();
                                    m240.H((m240) z140VarZ.c, 4096L);
                                    bArrC = h340.d(str, true, ((m240) z140VarZ.c()).c());
                                } else {
                                    bArrC = ((w240) v240VarA.c()).c();
                                }
                                strEncodeToString = Base64.encodeToString(bArrC, 11);
                                return !zBooleanValue ? strEncodeToString : strEncodeToString;
                            }
                        } catch (Exception e2) {
                            String string = Integer.toString(7);
                            if (!zBooleanValue || p340Var == null) {
                                return string;
                            }
                            if (i8 == i2) {
                                i5 = 1007;
                            } else {
                                i5 = i8 == 2 ? 1011 : 1005;
                            }
                            p340Var.a(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e2);
                            return string;
                        }
                    }
                    return Integer.toString(5);
                }
            } else if (i8 == 2) {
                z140VarL = m(context, view, activity);
                i7 = 1008;
            } else {
                z140VarL = l(context);
                i7 = 1000;
            }
            if (!zBooleanValue || p340Var == null) {
                i2 = 3;
            } else {
                try {
                    i2 = 3;
                    try {
                        p340Var.a(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                    } catch (Exception e3) {
                        e = e3;
                        exc = e;
                        if (zBooleanValue && p340Var != null) {
                            if (i8 == i2) {
                                i4 = 1003;
                            } else {
                                if (i8 == 2) {
                                    i4 = 1009;
                                } else {
                                    i3 = 1001;
                                    i8 = 1;
                                }
                                p340Var.a(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                            }
                            i3 = i4;
                            p340Var.a(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = 3;
                }
            }
        } catch (Exception e5) {
            i2 = 3;
            exc = e5;
            z140VarL = null;
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        if (z140VarL != null) {
            if (((m240) z140VarL.c()).a(null) == 0) {
                m240 m240Var2 = (m240) z140VarL.c();
                boolean z3 = h340.a;
                v240VarA = h340.a(str, m240Var2.c());
                if (v240VarA == null) {
                    z140 z140VarZ2 = m240.Z();
                    z140VarZ2.d();
                    m240.H((m240) z140VarZ2.c, 4096L);
                    bArrC = h340.d(str, true, ((m240) z140VarZ2.c()).c());
                } else {
                    bArrC = ((w240) v240VarA.c()).c();
                }
                strEncodeToString = Base64.encodeToString(bArrC, 11);
                if (!zBooleanValue && p340Var != null) {
                    if (i8 == i2) {
                        i6 = 1006;
                    } else {
                        i6 = i8 == 2 ? 1010 : 1004;
                    }
                    p340Var.a(i6, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                    return strEncodeToString;
                }
            }
        }
        return Integer.toString(5);
    }

    public final void s(k440 k440Var, z140 z140Var, View view, Activity activity, boolean z2, Context context) {
        Context context2;
        long j;
        long j2;
        MotionEvent motionEvent;
        List listAsList;
        byte b = 1;
        if (k440Var.n) {
            synchronized (this) {
                try {
                    try {
                        l440 l440VarR = r(k440Var, this.b, this.t);
                        Long l = l440VarR.d;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            z140Var.d();
                            m240.R((m240) z140Var.c, jLongValue);
                        }
                        Long l2 = l440VarR.e;
                        if (l2 != null) {
                            long jLongValue2 = l2.longValue();
                            z140Var.d();
                            m240.S((m240) z140Var.c, jLongValue2);
                        }
                        Long l3 = l440VarR.f;
                        if (l3 != null) {
                            long jLongValue3 = l3.longValue();
                            z140Var.d();
                            m240.P((m240) z140Var.c, jLongValue3);
                        }
                        if (this.s) {
                            Long l4 = l440VarR.g;
                            if (l4 != null) {
                                long jLongValue4 = l4.longValue();
                                z140Var.d();
                                m240.O((m240) z140Var.c, jLongValue4);
                            }
                            Long l5 = l440VarR.h;
                            if (l5 != null) {
                                long jLongValue5 = l5.longValue();
                                z140Var.d();
                                m240.L((m240) z140Var.c, jLongValue5);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (zzauv unused) {
                }
                f240 f240VarZ = g240.z();
                if (this.d > 0) {
                    DisplayMetrics displayMetrics = this.t;
                    if ((displayMetrics == null || displayMetrics.density == 0.0f) ? false : true) {
                        long J = nn1.J(this.k, displayMetrics);
                        f240VarZ.d();
                        g240.D((g240) f240VarZ.c, J);
                        long J2 = nn1.J(this.p - this.n, this.t);
                        f240VarZ.d();
                        g240.Q((g240) f240VarZ.c, J2);
                        long J3 = nn1.J(this.q - this.o, this.t);
                        f240VarZ.d();
                        g240.R((g240) f240VarZ.c, J3);
                        long J4 = nn1.J(this.n, this.t);
                        f240VarZ.d();
                        g240.J((g240) f240VarZ.c, J4);
                        long J5 = nn1.J(this.o, this.t);
                        f240VarZ.d();
                        g240.L((g240) f240VarZ.c, J5);
                        if (this.s && (motionEvent = this.b) != null) {
                            long J6 = nn1.J(((this.n - this.p) + motionEvent.getRawX()) - this.b.getX(), this.t);
                            if (J6 != 0) {
                                f240VarZ.d();
                                g240.O((g240) f240VarZ.c, J6);
                            }
                            long J7 = nn1.J(((this.o - this.q) + this.b.getRawY()) - this.b.getY(), this.t);
                            if (J7 != 0) {
                                f240VarZ.d();
                                g240.P((g240) f240VarZ.c, J7);
                            }
                        }
                    }
                }
                try {
                    l440 l440VarN = n(this.b);
                    Long l6 = l440VarN.d;
                    if (l6 != null) {
                        long jLongValue6 = l6.longValue();
                        f240VarZ.d();
                        g240.K((g240) f240VarZ.c, jLongValue6);
                    }
                    Long l7 = l440VarN.e;
                    if (l7 != null) {
                        long jLongValue7 = l7.longValue();
                        f240VarZ.d();
                        g240.M((g240) f240VarZ.c, jLongValue7);
                    }
                    long jLongValue8 = l440VarN.f.longValue();
                    f240VarZ.d();
                    g240.I((g240) f240VarZ.c, jLongValue8);
                    if (this.s) {
                        Long l8 = l440VarN.h;
                        if (l8 != null) {
                            long jLongValue9 = l8.longValue();
                            f240VarZ.d();
                            g240.G((g240) f240VarZ.c, jLongValue9);
                        }
                        Long l9 = l440VarN.g;
                        if (l9 != null) {
                            long jLongValue10 = l9.longValue();
                            f240VarZ.d();
                            g240.H((g240) f240VarZ.c, jLongValue10);
                        }
                        Long l10 = l440VarN.i;
                        if (l10 != null) {
                            int i = l10.longValue() != 0 ? 2 : 1;
                            f240VarZ.d();
                            g240.T((g240) f240VarZ.c, i);
                        }
                        long j3 = this.e;
                        if (j3 > 0) {
                            DisplayMetrics displayMetrics2 = this.t;
                            Long lValueOf = displayMetrics2 != null && (displayMetrics2.density > 0.0f ? 1 : (displayMetrics2.density == 0.0f ? 0 : -1)) != 0 ? Long.valueOf(Math.round(this.j / j3)) : null;
                            if (lValueOf != null) {
                                long jLongValue11 = lValueOf.longValue();
                                f240VarZ.d();
                                g240.B((g240) f240VarZ.c, jLongValue11);
                            } else {
                                f240VarZ.d();
                                g240.A((g240) f240VarZ.c);
                            }
                            long jRound = Math.round(this.i / this.e);
                            f240VarZ.d();
                            g240.C((g240) f240VarZ.c, jRound);
                        }
                        Long l11 = l440VarN.l;
                        if (l11 != null) {
                            long jLongValue12 = l11.longValue();
                            f240VarZ.d();
                            g240.E((g240) f240VarZ.c, jLongValue12);
                        }
                        Long l12 = l440VarN.m;
                        if (l12 != null) {
                            long jLongValue13 = l12.longValue();
                            f240VarZ.d();
                            g240.N((g240) f240VarZ.c, jLongValue13);
                        }
                        Long l13 = l440VarN.n;
                        if (l13 != null) {
                            int i2 = l13.longValue() != 0 ? 2 : 1;
                            f240VarZ.d();
                            g240.S((g240) f240VarZ.c, i2);
                        }
                    }
                } catch (zzauv unused2) {
                }
                long j4 = this.h;
                if (j4 > 0) {
                    f240VarZ.d();
                    g240.F((g240) f240VarZ.c, j4);
                }
                g240 g240Var = (g240) f240VarZ.c();
                z140Var.d();
                m240.V((m240) z140Var.c, g240Var);
                long j5 = this.d;
                if (j5 > 0) {
                    z140Var.d();
                    m240.M((m240) z140Var.c, j5);
                }
                long j6 = this.e;
                if (j6 > 0) {
                    z140Var.d();
                    m240.N((m240) z140Var.c, j6);
                }
                long j7 = this.f;
                if (j7 > 0) {
                    z140Var.d();
                    m240.Q((m240) z140Var.c, j7);
                }
                long j8 = this.g;
                if (j8 > 0) {
                    z140Var.d();
                    m240.K((m240) z140Var.c, j8);
                }
                try {
                    int size = this.c.size() - 1;
                    if (size > 0) {
                        z140Var.d();
                        ((m240) z140Var.c).zzai = rh60.g();
                        for (int i3 = 0; i3 < size; i3++) {
                            l440 l440VarR2 = r(y, (MotionEvent) this.c.get(i3), this.t);
                            f240 f240VarZ2 = g240.z();
                            long jLongValue14 = l440VarR2.d.longValue();
                            f240VarZ2.d();
                            g240.K((g240) f240VarZ2.c, jLongValue14);
                            long jLongValue15 = l440VarR2.e.longValue();
                            f240VarZ2.d();
                            g240.M((g240) f240VarZ2.c, jLongValue15);
                            g240 g240Var2 = (g240) f240VarZ2.c();
                            z140Var.d();
                            m240.s0((m240) z140Var.c, g240Var2);
                        }
                    }
                } catch (zzauv unused3) {
                    z140Var.d();
                    ((m240) z140Var.c).zzai = rh60.g();
                }
            }
            ArrayList arrayList = new ArrayList();
            listAsList = arrayList;
            if (k440Var.b != null) {
                int iA = k440Var.a();
                qa40 qa40Var = xa40.K2;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    context2 = context;
                    arrayList.add(new s440(k440Var, z140Var, iA, context, (x140) this.v.e, F));
                    arrayList.add(new r440(k440Var, z140Var, iA, context2));
                    arrayList.add(new q440(k440Var, z140Var, iA, context2));
                    arrayList.add(new t440(k440Var, z140Var, iA, (byte) 3));
                    p440 p440Var = D;
                    if (p440Var != null) {
                        long j9 = p440Var.d ? p440Var.b - p440Var.a : -1L;
                        long j10 = p440Var.c;
                        p440Var.c = -1L;
                        j2 = j9;
                        j = j10;
                    } else {
                        qb40Var = qb40Var;
                        j = -1;
                        j2 = -1;
                    }
                    arrayList.add(new z440(k440Var, z140Var, iA, C, j2, j));
                    arrayList.add(new t440(k440Var, z140Var, iA, (byte) 10));
                } else {
                    context2 = context;
                    qb40Var = qb40Var;
                }
                arrayList.add(new y240(k440Var, z140Var, b));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 2));
                arrayList.add(new u440(k440Var, z140Var, B, iA));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 0));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 8));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 9));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 1));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 6));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 12));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 5));
                arrayList.add(new t440(k440Var, z140Var, iA, (byte) 11));
                arrayList.add(new v440(k440Var, z140Var, iA, new Throwable().getStackTrace()));
                arrayList.add(new v440(k440Var, z140Var, iA, view));
                arrayList.add(new a540(k440Var, z140Var, iA));
                qb40 qb40Var2 = qb40Var;
                if (((Boolean) qb40Var2.c.a(xa40.z2)).booleanValue()) {
                    arrayList.add(new q440(k440Var, z140Var, iA, view, activity));
                }
                if (((Boolean) qb40Var2.c.a(xa40.r3)).booleanValue()) {
                    arrayList.add(new t440(k440Var, z140Var, iA, (byte) 4));
                }
                if (z2) {
                    listAsList = arrayList;
                    if (((Boolean) qb40Var2.c.a(xa40.B2)).booleanValue()) {
                        arrayList.add(new b540(k440Var, z140Var, iA, this.w));
                        listAsList = arrayList;
                    }
                } else {
                    try {
                        if (((Boolean) qb40Var2.c.a(xa40.C2)).booleanValue()) {
                            arrayList.add(new w440(k440Var, z140Var, iA, this.x, view, context2));
                        }
                    } catch (IllegalStateException unused4) {
                    }
                    try {
                        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
                            arrayList.add(new v440(k440Var, z140Var, iA, E));
                        }
                    } catch (IllegalStateException unused5) {
                    }
                    listAsList = arrayList;
                    if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
                        arrayList.add(new v440(k440Var, z140Var, iA, this.u));
                        listAsList = arrayList;
                    }
                }
            }
        } else {
            z140Var.d();
            m240.H((m240) z140Var.c, DefaultHttpDataFactory.MINSIZE);
            listAsList = Arrays.asList(new y240(k440Var, z140Var, b));
        }
        t(listAsList);
    }
}
