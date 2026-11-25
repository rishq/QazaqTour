package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uqd {
    public static final onj a = new onj(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final obw d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ud((byte) 2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new obw(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((pqd) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static tqd b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceC;
        onj onjVar = a;
        Trace.beginSection(u9z.f("getFontSync"));
        try {
            Typeface typeface = (Typeface) onjVar.c(str);
            if (typeface != null) {
                tqd tqdVar = new tqd(typeface);
                Trace.endSection();
                return tqdVar;
            }
            try {
                uf3 uf3VarA = oqd.a(context, list);
                List list2 = (List) uf3VarA.c;
                boolean z = uf3VarA.b;
                if (!z) {
                    ird[] irdVarArr = (ird[]) list2.get(0);
                    if (irdVarArr == null || irdVarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = irdVarArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i4 = irdVarArr[i3].f;
                            if (i4 != 0) {
                                if (i4 >= 0) {
                                    i2 = i4;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    if (!z) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    tqd tqdVar2 = new tqd(i2);
                    Trace.endSection();
                    return tqdVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    ird[] irdVarArr2 = (ird[]) list2.get(0);
                    roy royVar = c510.a;
                    Trace.beginSection(u9z.f("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceC = c510.a.c(context, irdVarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    roy royVar2 = c510.a;
                    Trace.beginSection(u9z.f("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceC = c510.a.d(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceC == null) {
                    tqd tqdVar3 = new tqd(-3);
                    Trace.endSection();
                    return tqdVar3;
                }
                onjVar.d(str, typefaceC);
                tqd tqdVar4 = new tqd(typefaceC);
                Trace.endSection();
                return tqdVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                tqd tqdVar5 = new tqd(-1);
                Trace.endSection();
                return tqdVar5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public static Typeface c(Context context, List list, int i, i550 i550Var) {
        String strA = a(i, list);
        Typeface typeface = (Typeface) a.c(strA);
        byte b2 = 2;
        if (typeface != null) {
            ((c71) i550Var.d).execute(new b6e((swf) i550Var.c, typeface, b2));
            return typeface;
        }
        xx9 xx9Var = new xx9(i550Var, (byte) 1);
        synchronized (c) {
            try {
                obw obwVar = d;
                ArrayList arrayList = (ArrayList) obwVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(xx9Var);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(xx9Var);
                obwVar.put(strA, arrayList2);
                sqd sqdVar = new sqd(strA, context, list, i, (byte) 1);
                ThreadPoolExecutor threadPoolExecutor = b;
                xx9 xx9Var2 = new xx9(strA, (byte) 2);
                Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                c86 c86Var = new c86();
                c86Var.c = sqdVar;
                c86Var.d = xx9Var2;
                c86Var.e = handler;
                threadPoolExecutor.execute(c86Var);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface d(Context context, pqd pqdVar, i550 i550Var, int i, int i2) {
        swf swfVar = (swf) i550Var.c;
        c71 c71Var = (c71) i550Var.d;
        ArrayList arrayList = new ArrayList(1);
        byte b2 = 0;
        Object obj = new Object[]{pqdVar}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String strA = a(i, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            c71Var.execute(new b6e(swfVar, typeface, (byte) 2));
            return typeface;
        }
        if (i2 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{pqdVar}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            tqd tqdVarB = b(strA, context, Collections.unmodifiableList(arrayList2), i);
            i550Var.v(tqdVarB);
            return tqdVarB.a;
        }
        try {
            try {
                try {
                    tqd tqdVar = (tqd) b.submit(new sqd(strA, context, pqdVar, i, (byte) 0)).get(i2, TimeUnit.MILLISECONDS);
                    i550Var.v(tqdVar);
                    return tqdVar.a;
                } catch (InterruptedException e) {
                    throw e;
                }
            } catch (ExecutionException e2) {
                throw new RuntimeException(e2);
            } catch (TimeoutException unused) {
                throw new InterruptedException(RtspHeaders.Values.TIMEOUT);
            }
        } catch (InterruptedException unused2) {
            c71Var.execute(new xw3(swfVar, -3, b2));
            return null;
        }
    }
}
