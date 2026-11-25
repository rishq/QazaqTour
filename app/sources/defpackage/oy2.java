package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.util.Xml;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.bumptech.glide.a;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oy2 {
    public static final nb40 A;
    public static final nb40 B;
    public static final nb40 C;
    public static final nb40 D;
    public static final String[] E;
    public static final /* synthetic */ int F = 0;
    public static l61 G;
    public static d31 H;
    public static m74 I;
    public static ExecutorService a;
    public static final Object b = new Object();
    public static final gh5 c = new gh5(false, 183322149, new qh5(10));
    public static final gh5 d = new gh5(false, 2079751217, new zh5(18));
    public static final gh5 e = new gh5(false, 77240136, new hi5(17));
    public static final gh5 f;
    public static final gh5 g;
    public static final exq h;
    public static final hh5 i;
    public static final nb40 j;
    public static final nb40 k;
    public static final nb40 l;
    public static final nb40 m;
    public static final nb40 n;
    public static final nb40 o;
    public static final nb40 p;
    public static final nb40 q;
    public static final nb40 r;
    public static final nb40 s;
    public static final nb40 t;
    public static final nb40 u;
    public static final nb40 v;
    public static final nb40 w;
    public static final nb40 x;
    public static final nb40 y;
    public static final nb40 z;

    static {
        new gh5(false, 1899798712, new hi5((byte) 18));
        f = new gh5(false, -982735551, new hi5((byte) 19));
        g = new gh5(false, 875021078, new qi5((byte) 15));
        h = new exq((byte) 15);
        i = new hh5((byte) 3);
        j = new nb40(4, "gads:afs:csa:experiment_id", "");
        k = new nb40(4, "gads:app_index:experiment_id", "");
        l = new nb40(4, "gads:block_autoclicks_experiment_id", "");
        m = new nb40(4, "gads:sdk_core_experiment_id", "");
        n = new nb40(4, "gads:spam_app_context:experiment_id", "");
        o = new nb40(4, "gads:temporary_experiment_id:1", "");
        p = new nb40(4, "gads:temporary_experiment_id:10", "");
        q = new nb40(4, "gads:temporary_experiment_id:11", "");
        r = new nb40(4, "gads:temporary_experiment_id:12", "");
        s = new nb40(4, "gads:temporary_experiment_id:13", "");
        t = new nb40(4, "gads:temporary_experiment_id:14", "");
        u = new nb40(4, "gads:temporary_experiment_id:15", "");
        v = new nb40(4, "gads:temporary_experiment_id:2", "");
        w = new nb40(4, "gads:temporary_experiment_id:3", "");
        x = new nb40(4, "gads:temporary_experiment_id:4", "");
        y = new nb40(4, "gads:temporary_experiment_id:5", "");
        z = new nb40(4, "gads:temporary_experiment_id:6", "");
        A = new nb40(4, "gads:temporary_experiment_id:7", "");
        B = new nb40(4, "gads:temporary_experiment_id:8", "");
        C = new nb40(4, "gads:temporary_experiment_id:9", "");
        D = new nb40(4, "gads:corewebview:experiment_id", "");
        E = new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
    }

    public static final void A(m0i m0iVar, xg4 xg4Var, iom iomVar, Function1 function1, Function2 function2, Function1 function3, Function1 function4) {
        if (iomVar != null) {
            m0i.e(m0iVar, "segments", null, new gh5(true, 1016624148, new vr(iomVar, function1, (byte) 7)), 2);
        }
        for (wg4 wg4Var : xg4Var.a.b) {
            z8v z8vVar = wg4Var.a;
            m0i.e(m0iVar, "header-" + z8vVar, null, new gh5(true, 624518591, new vr(wg4Var, function4, (byte) 8)), 2);
            mom momVar = wg4Var.e;
            if (momVar != null) {
                m0i.e(m0iVar, "upsell-" + z8vVar, null, new gh5(true, 1087174616, new uu1(momVar, (byte) 6)), 2);
            }
            for (tg4 tg4Var : wg4Var.c.b) {
                m0i.e(m0iVar, z8vVar + "-" + tg4Var.c(), null, new gh5(true, 905860171, new kzh((Object) tg4Var, (Object) function2, (Object) wg4Var, (Object) function3, (byte) 2)), 2);
            }
        }
        if (xg4Var.b && iomVar == null) {
            m0i.e(m0iVar, "null-state", null, hvo.a, 2);
        }
    }

    public static final u1s B(Context context) {
        return new dr5(context, (byte) 4).a();
    }

    public static final o7l C(o7l o7lVar, Object obj, Function0 function0) {
        o7lVar.getClass();
        function0.getClass();
        return e78.p(o7lVar, new l3h(100, obj, new qk(function0, (byte) 21), true, new hpg((byte) 3)));
    }

    public static final void D(xd5 xd5Var, Object obj, k930 k930Var) {
        obj.getClass();
        k930Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) k930Var.d;
        cj9 cj9Var = (cj9) concurrentHashMap.get(obj);
        if (cj9Var != null && !cj9Var.isDisposed()) {
            ((ConcurrentHashMap) k930Var.c).put(obj, xd5Var);
        } else {
            byte b2 = 21;
            concurrentHashMap.put(obj, cn1.i0(xd5Var, new uxd(obj, k930Var, b2), new y2e(k930Var, obj, b2)));
        }
    }

    public static final Integer E(zjw zjwVar, wl5 wl5Var, int i2, int i3) {
        Integer numE;
        int[] iArr = zjwVar.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (zjwVar.j(i2) && zjwVar.i(i2) == 206 && Intrinsics.f(zjwVar.p(i2, iArr), wk5.e)) {
                Object objH = zjwVar.h(i2, 0);
                uxs uxsVar = objH instanceof uxs ? (uxs) objH : null;
                txs txsVar = uxsVar != null ? ((ade) uxsVar).a : null;
                uce uceVar = txsVar instanceof uce ? (uce) txsVar : null;
                if (uceVar != null && uceVar.b == wl5Var) {
                    return Integer.valueOf(i2);
                }
            }
            if (zjwVar.d(i2) && (numE = E(zjwVar, wl5Var, i2 + 1, i4)) != null) {
                return Integer.valueOf(numE.intValue());
            }
            i2 = i4;
        }
    }

    public static synchronized Executor F() {
        ExecutorService executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor = a;
        if (executorServiceNewSingleThreadExecutor == null) {
            String str = va20.a;
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new pa20("ExoPlayer:BackgroundExecutor"));
            a = executorServiceNewSingleThreadExecutor;
        }
        return executorServiceNewSingleThreadExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d0a G(hjc hjcVar) {
        try {
            d0a d0aVarL = coj.H(hjcVar.b).L();
            bwa bwaVar = new bwa((byte) 9, "a", false);
            g0a g0aVar = new g0a();
            swi.Q(new pl40(d0aVarL, g0aVar, bwaVar, (byte) 10), d0aVarL);
            g0a g0aVarQ = thj.Q("a[href=" + hjcVar.a + "]", g0aVar);
            if (g0aVarQ.isEmpty()) {
                return null;
            }
            return (d0a) g0aVarQ.get(0);
        } catch (Throwable th) {
            y.b("", String.valueOf(th.getMessage()), th);
            return null;
        }
    }

    public static fzq H() {
        return yp8.H;
    }

    public static final int I(s0i s0iVar) {
        return (int) (s0iVar.o == lbo.Vertical ? s0iVar.f() & 4294967295L : s0iVar.f() >> 32);
    }

    public static final void J(CoroutineContext coroutineContext, Throwable th) {
        Throwable runtimeException;
        Iterator it = lo6.a.iterator();
        while (it.hasNext()) {
            try {
                ((ko6) it.next()).handleException(coroutineContext, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    lza.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            lza.a(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused2) {
        }
    }

    public static final boolean K(Context context) {
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static o7l L(o7l o7lVar, boolean z2, int i2, Function1 function1) {
        o7lVar.getClass();
        function1.getClass();
        return e78.p(o7lVar, new l3h(i2, null, function1, z2, new hpg((byte) 3)));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void M(Context context, String str) {
        synchronized (b) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e2);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    public static final void N(ImageView imageView, Bitmap bitmap, Function0 function0) {
        imageView.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context)) {
            a.c(imageView.getContext()).b(Drawable.class).B(bitmap).a((q7t) new q7t().d(kh9.c)).z(new k0f(function0)).y(imageView);
        }
    }

    public static final void O(ImageView imageView, File file, Function0 function0, String str, ProgressBar progressBar, Function0 function1) {
        imageView.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context)) {
            boolean z2 = false;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            w6t w6tVarB = a.c(imageView.getContext()).b(Drawable.class).B(file);
            w6tVarB.getClass();
            w6t w6tVar = (w6t) w6tVarB.k(ap9.b, new d5d(), true);
            ls9 ls9Var = new ls9();
            ls9Var.b = new owm((byte) 18, z2);
            w6tVar.E(ls9Var).z(new l0f(str, imageView, function1, progressBar, function0)).y(imageView);
        }
    }

    public static /* synthetic */ void P(ImageView imageView, File file, Function0 function0, String str, Function0 function1, int i2) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        O(imageView, file, function0, str, null, (i2 & 16) != 0 ? null : function1);
    }

    public static final void Q(ImageView imageView, Uri uri, Integer num) {
        imageView.getClass();
        uri.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context)) {
            q7t q7tVar = (num == null || num.intValue() <= 0) ? new q7t() : (q7t) new q7t().q(new ofl(new nc4(), new rwt(num.intValue())), true);
            q7tVar.getClass();
            m7t m7tVarC = a.c(imageView.getContext());
            boolean zIsAbsolute = uri.isAbsolute();
            Object file = uri;
            if (!zIsAbsolute) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                file = new File(path);
            }
            m7tVarC.b(Drawable.class).B(file).a(q7tVar).y(imageView);
        }
    }

    public static void R(ImageView imageView, String[] strArr, String str, ProgressBar progressBar, tck tckVar, Function0 function0, Function0 function1, Integer num, File file, Integer num2, Object obj, int i2) {
        String str2;
        w6t w6tVar;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            progressBar = null;
        }
        if ((i2 & 16) != 0) {
            tckVar = null;
        }
        if ((i2 & 32) != 0) {
            function0 = null;
        }
        if ((i2 & 64) != 0) {
            function1 = null;
        }
        Integer num3 = (i2 & 256) != 0 ? null : num;
        File file2 = (i2 & 512) != 0 ? null : file;
        Integer num4 = (i2 & 1024) != 0 ? null : num2;
        if ((i2 & 2048) != 0) {
            obj = null;
        }
        imageView.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context) && (str2 = (String) w52.x(strArr)) != null) {
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            h63 h63VarD = a.c(imageView.getContext()).b(Drawable.class).B(str2).D(str != null ? a.c(imageView.getContext()).b(Drawable.class).B(str) : null).d(kh9.b);
            h63VarD.getClass();
            w6t w6tVar2 = (w6t) h63VarD;
            if (obj != null) {
                h63 h63VarN = w6tVar2.n(new jgn(obj));
                h63VarN.getClass();
                w6tVar2 = (w6t) h63VarN;
            }
            w6t w6tVarZ = w6tVar2.z(new n0f(strArr, imageView, null, file2, progressBar, tckVar, function1, function0));
            if (num4 != null && num4.intValue() > 0) {
                po00[] po00VarArr = {new nc4(), new rwt(num4.intValue())};
                w6tVarZ.getClass();
                w6tVarZ = (w6t) w6tVarZ.q(new ofl(po00VarArr), true);
            }
            if (num3 == null || (w6tVar = (w6t) w6tVarZ.e(num3.intValue())) == null) {
                w6tVarZ.getClass();
            } else {
                w6tVarZ = w6tVar;
            }
            w6tVarZ.y(imageView);
        }
    }

    public static final void S(ImageView imageView, String str, mv3 mv3Var) {
        w6t w6tVar;
        imageView.getClass();
        str.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context)) {
            m7t m7tVarC = a.c(imageView.getContext());
            khv khvVar = uhj.b;
            Object obj = null;
            if (khvVar != null) {
                File file = khvVar.b;
                if (aij.G(khvVar.a, str)) {
                    obj = file;
                }
            }
            if (obj == null) {
                obj = str;
            }
            w6t w6tVar2 = (w6t) m7tVarC.b(Drawable.class).B(obj).q(new cm4(), true);
            ls9 ls9Var = new ls9();
            ls9Var.b = new owm((byte) 18, false);
            w6t w6tVarE = w6tVar2.E(ls9Var);
            w6tVarE.getClass();
            w6t w6tVarS = cd2.s(w6tVarE, mv3Var);
            w6tVarS.getClass();
            String strB = si3.i.b(str);
            if (strB != null && (w6tVar = (w6t) w6tVarS.n(new jgn(strB))) != null) {
                w6tVarS = w6tVar;
            }
            w6tVarS.y(imageView);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    public static void T(ImageView imageView, String str, float f2, int i2) {
        Object obj;
        lv3 lv3Var = lv3.b;
        imageView.getClass();
        str.getClass();
        Context context = imageView.getContext();
        context.getClass();
        if (K(context)) {
            w6t w6tVarF = a.c(imageView.getContext()).f();
            khv khvVar = uhj.b;
            if (khvVar == null) {
                obj = null;
            } else {
                obj = khvVar.b;
                if (!aij.G(khvVar.a, str)) {
                    obj = null;
                }
            }
            if (obj == null) {
                obj = str;
            }
            h63 h63VarQ = w6tVarF.B(obj).q(new cm4(), true);
            h63VarQ.getClass();
            w6t w6tVarS = cd2.s((w6t) h63VarQ, lv3Var);
            w6tVarS.getClass();
            String strB = si3.i.b(str);
            w6t w6tVar = w6tVarS;
            if (strB != null) {
                w6t w6tVar2 = (w6t) w6tVarS.n(new jgn(strB));
                w6tVar = w6tVarS;
                if (w6tVar2 != null) {
                    w6tVar = w6tVar2;
                }
            }
            w6tVar.x(new o0f(imageView, f2, i2), null, w6tVar, yqk.l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0046 A[EXC_TOP_SPLITTER, PHI: r1
  0x0046: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:29:0x0053, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String U(Context context) {
        String attributeValue;
        synchronized (b) {
            attributeValue = "";
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (Throwable th) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
                return "";
            }
        }
        return attributeValue;
    }

    public static final wyd V(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(-496803845);
        wyd wydVar = (wyd) al6.K0(new Object[0], new fzq(azd.h, bzd.h, (byte) 19), null, qp.z, wceVar, 3072, 4);
        wceVar.w(false);
        return wydVar;
    }

    public static final hpw W(e1i e1iVar, rk5 rk5Var, int i2) {
        boolean z2 = (((i2 & 14) ^ 6) > 4 && ((wce) rk5Var).h(e1iVar)) || (i2 & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z2 || objO0 == qk5.a) {
            objO0 = new v0i(e1iVar);
            wceVar.R0(objO0);
        }
        return x2j.e0((npw) objO0, wceVar);
    }

    public static final qrw X(fd4 fd4Var) {
        if (fd4Var == null) {
            return prw.a;
        }
        List list = fd4Var.a;
        list.getClass();
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (String str : list2) {
            str.getClass();
            arrayList.add(new uw2("", false, new sw2(str)));
        }
        return new orw(fd4Var.b, arrayList);
    }

    public static final wyw Y(hd4 hd4Var) {
        if (hd4Var != null) {
            String str = hd4Var.b;
            String str2 = hd4Var.a;
            gd4 gd4Var = hd4Var.d;
            vyw vywVar = null;
            tyw tywVar = (str2 == null || gd4Var == null) ? null : new tyw(str2, str, gd4Var.a, gd4Var.b);
            if (tywVar != null) {
                return tywVar;
            }
            if (str2 != null && str != null) {
                vywVar = new vyw(str2, str);
            }
            if (vywVar != null) {
                return vywVar;
            }
        }
        return uyw.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c1s, k83] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList Z(zjw zjwVar, int i2, Integer num) {
        ?? c1sVar = new c1s(zjwVar);
        i2 = zjwVar.q(i2);
        rce rceVarA = zjwVar.a(i2);
        while (i2 >= 0) {
            c1sVar.e(zjwVar.i(i2), zjwVar.k(i2) ? zjwVar.p(i2, zjwVar.b) : qk5.a, zjwVar.a.B(i2), num);
            if (i2 >= 0) {
                rce rceVar = rceVarA;
                rceVarA = zjwVar.a(i2);
                i2 = zjwVar.q(i2);
                num = rceVar;
            } else {
                num = rceVarA;
            }
        }
        return c1sVar.a;
    }

    public static final void a(boolean z2, Set set, boolean z3, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        set.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2142803153);
        int i3 = i2 | (wceVar.i(z2) ? 4 : 2) | (wceVar.h(set) ? 32 : 16) | (wceVar.i(z3) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z4 = (i3 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new q0(function1, (byte) 6);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            l7l l7lVar = l7l.b;
            c5q.e(z2, l7lVar, 0.0f, false, function0, null, szr.K(-838443003, wceVar, new bj(set, z3, function1, function0)), wceVar, (i3 & 14) | 1575984, 36);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(z2, set, z3, function1, o7lVar2, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(Set set, boolean z2, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(677281614);
        int i3 = i2 | (wceVar2.h(set) ? 4 : 2) | (wceVar2.i(z2) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | 196608;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            Resources resources = (Resources) wceVar2.n(AndroidCompositionLocals_androidKt.c);
            boolean zH = wceVar2.h((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (zH || objO0 == pk5Var) {
                wra entries = u90.getEntries();
                int iA = rjk.a(jz4.q(10, entries));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj2 : entries) {
                    u90 u90Var = (u90) obj2;
                    String string = resources.getString(u90Var.getTitleRes());
                    string.getClass();
                    linkedHashMap.put(obj2, new jl4(string, new w8g(u90Var.getIconRes())));
                }
                wceVar2.R0(linkedHashMap);
                obj = linkedHashMap;
            }
            Map map = (Map) obj;
            boolean zH2 = wceVar2.h(map);
            Object objO1 = wceVar2.o0();
            Object obj3 = objO1;
            if (zH2 || objO1 == pk5Var) {
                Set<Map.Entry> setEntrySet = map.entrySet();
                int iA2 = rjk.a(jz4.q(10, setEntrySet));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                for (Map.Entry entry : setEntrySet) {
                    linkedHashMap2.put((jl4) entry.getValue(), (u90) entry.getKey());
                }
                wceVar2.R0(linkedHashMap2);
                obj3 = linkedHashMap2;
            }
            Map map2 = (Map) obj3;
            boolean zH3 = wceVar2.h(map);
            Object objO2 = wceVar2.o0();
            if (zH3 || objO2 == pk5Var) {
                objO2 = isg.c0(map.values());
                wceVar2.R0(objO2);
            }
            tfg tfgVar = (tfg) objO2;
            boolean zH4 = wceVar2.h(map) | ((i3 & 14) == 4);
            Object objO3 = wceVar2.o0();
            if (zH4 || objO3 == pk5Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    jl4 jl4Var = (jl4) map.get((u90) it.next());
                    if (jl4Var != null) {
                        arrayList.add(jl4Var);
                    }
                }
                objO3 = isg.d0(arrayList);
                wceVar2.R0(objO3);
            }
            bgg bggVar = (bgg) objO3;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            c((i3 >> 12) & 14, wceVar2, null, function2);
            egc egcVar = egc.j;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVarE2, f2, y29.E, f2, 0.0f, 8);
            boolean zJ = ((i3 & 896) == 256) | wceVar2.j(map2);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                objO4 = new ha0(function1, map2);
                wceVar2.R0(objO4);
            }
            egcVar.r(tfgVar, o7lVarJ0, (Function1) objO4, bggVar, c9g.b, wceVar2, 196608, 4);
            jy9.r.E(new bpy(R.string.navigator_map_search_sheet_search_button), new bpy(R.string.navigator_map_search_sheet_search_button), function0, ut3.I0(phw.e(l7lVar, 1.0f), f2, y29.H, f2, f2), null, z2, false, null, null, 0, 0, wceVar2, ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 4048);
            wce wceVar3 = wceVar2;
            wceVar3.w(true);
            o7lVar2 = l7lVar;
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0(set, z2, function1, function0, function2, o7lVar2, i2);
        }
    }

    public static final void c(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        byte b2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1003887633);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.C;
            float f3 = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, f3, f2, f3, 0.0f, 8);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.navigator_map_search_sheet_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            e78.d(wceVar, new uvh(1.0f, true));
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            b2 = 2;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar, 196608 | ((i4 << 24) & 234881024), 216);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            b2 = 2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i2, b2);
        }
    }

    public static final void d(tfg tfgVar, g6d g6dVar, Function1 function1, tfg tfgVar2, o7l o7lVar, rk5 rk5Var, int i2) {
        Object next;
        float f2;
        g6dVar.getClass();
        sqw sqwVar = g6dVar.a;
        function1.getClass();
        tfgVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1161989462);
        int i3 = (i2 & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(g6dVar) : wceVar.j(g6dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(tfgVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            float f3 = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).fontScale;
            int i4 = i3 & 7168;
            boolean zE = (i4 == 2048) | wceVar.e(f3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zE || objO0 == pk5Var) {
                objO0 = Float.valueOf(f3 * 70.0f);
                wceVar.R0(objO0);
            }
            float fFloatValue = ((Number) objO0).floatValue();
            boolean zE2 = ((i3 & SyslogConstants.LOG_ALERT) == 32 || ((i3 & 64) != 0 && wceVar.h(g6dVar))) | ((i3 & 14) == 4) | (i4 == 2048) | wceVar.e(fFloatValue);
            Object objO1 = wceVar.o0();
            if (zE2 || objO1 == pk5Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = tfgVar.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((sv1) next).d.isActive());
                sv1 sv1Var = (sv1) next;
                if (sv1Var != null) {
                    arrayList.add(sv1Var);
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
                Iterator it2 = tfgVar2.b.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((yr4) it2.next()).a());
                }
                Iterator it3 = arrayList2.iterator();
                if (!it3.hasNext()) {
                    k530.o("Empty collection can't be reduced.");
                    return;
                }
                Object next2 = it3.next();
                while (it3.hasNext()) {
                    next2 = ((Comparator) next2).thenComparing((Comparator) it3.next());
                    next2.getClass();
                }
                for (sv1 sv1Var2 : CollectionsKt.B0(tfgVar, (Comparator) next2)) {
                    e6d e6dVar = (e6d) sqwVar.get(new gz1(sv1Var2.a));
                    if (e6dVar != null) {
                        ixu ixuVar = e6dVar.b;
                        float f4 = ixuVar.a;
                        ixu ixuVar2 = e6dVar.a;
                        float f5 = ixuVar2.a;
                        float f6 = ixuVar2.b;
                        float f7 = ixuVar.b;
                        float f8 = f4 - f5;
                        float f9 = f7 - f6;
                        if (((float) Math.sqrt((f9 * f9) + (f8 * f8))) > 1.0f) {
                            if (arrayList.isEmpty()) {
                                arrayList.add(sv1Var2);
                                break;
                            }
                            Iterator it4 = arrayList.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    arrayList.add(sv1Var2);
                                    break;
                                }
                                Iterator it5 = it4;
                                e6d e6dVar2 = (e6d) sqwVar.get(new gz1(((sv1) it4.next()).a));
                                if (e6dVar2 != null) {
                                    ixu ixuVar3 = e6dVar2.b;
                                    float f10 = f4 - ixuVar3.a;
                                    float f11 = f7 - ixuVar3.b;
                                    if (((float) Math.sqrt((f11 * f11) + (f10 * f10))) < fFloatValue) {
                                        break;
                                    }
                                }
                                it4 = it5;
                            }
                        }
                    }
                }
                f2 = 1.0f;
                objO1 = isg.c0(arrayList);
                wceVar.R0(objO1);
            } else {
                f2 = 1.0f;
            }
            tfg tfgVar3 = (tfg) objO1;
            o7l o7lVarD = phw.d(o7lVar, f2);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(920438086, wceVar, new oa((Object) tfgVar, (Object) tfgVar3, (Object) g6dVar, (Object) function1, (byte) 2)), wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(tfgVar, g6dVar, function1, tfgVar2, o7lVar, i2);
        }
    }

    public static final void e(d9v d9vVar, rk5 rk5Var, int i2) {
        d9vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(200183282);
        int i3 = (i2 & 6) == 0 ? (wceVar.h(d9vVar) ? 4 : 2) | i2 : i2;
        int i4 = i2 & 48;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        boolean z2 = false;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zyu zyuVarL = szr.L(wceVar);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.H;
            w5x w5xVarB = ub1.b(zyuVarL.c() ? 1.0f : 0.0f, null, "startFade", wceVar, 3072, 22);
            w5x w5xVarB2 = ub1.b(zyuVarL.d() ? 1.0f : 0.0f, null, "endFade", wceVar, 3072, 22);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new gq3((byte) 3);
                wceVar.R0(objO0);
            }
            o7l o7lVarZ = ln1.Z(o7lVarE, (Function1) objO0);
            boolean zE = wceVar.e(f2) | wceVar.h(w5xVarB) | wceVar.h(w5xVarB2);
            Object objO1 = wceVar.o0();
            if (zE || objO1 == pk5Var) {
                objO1 = new f51(f2, w5xVarB, w5xVarB2, b2);
                wceVar.R0(objO1);
            }
            o7l o7lVarG0 = ut3.G0(szr.Q(yg8.z(o7lVarZ, (Function1) objO1), zyuVarL, true, false), y29.E, y29.A);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(24820719);
            for (c9v c9vVar : d9vVar.a.b) {
                wce wceVar2 = wceVar;
                l7l l7lVar2 = l7lVar;
                jy9.r.E(dpy.f(c9vVar.a), null, c9vVar.b, l7lVar2, c9vVar.e, false, false, c9vVar.d, c9vVar.c, 0, 0, wceVar2, 3120, 3680);
                b2 = 1;
                z2 = z2;
                l7lVar = l7lVar2;
                wceVar = wceVar2;
            }
            wceVar.w(z2);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(d9vVar, i2);
        }
    }

    public static final void f(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(441102343);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(jq6.n(1.0f, o7lVar, false), 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            Object objValueOf = Integer.valueOf((i3 & SyslogConstants.LOG_ALERT) | 6);
            fk3 fk3Var = fk3.a;
            gh5Var.invoke(fk3Var, wceVar, objValueOf);
            o7l o7lVarO = a930.o(fk3Var.a(phw.e(phw.g(l7l.b, 32.0f), 1.0f), jy9.j));
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            float f2 = y29.G;
            e78.d(wceVar, yg8.n(o7lVarO, jD, pwt.d(f2, f2, 0.0f, 0.0f, 12)));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar, gh5Var, i2, b2);
        }
    }

    public static final void g(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2101304899);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), y29.I);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            elv elvVar = elv.i;
            w8g w8gVar = new w8g(R.drawable.illustration_denali_sign);
            n8g n8gVar = n8g.Large;
            float f2 = y29.E;
            elvVar.D(w8gVar, null, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), n8gVar, null, wceVar, 3120, 16);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.navigator_routes_null_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.C(new bpy(R.string.navigator_routes_null_message), tiy.Size200, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, null, null, 0, 0, null, wceVar, 48, 0, 1016);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [l7l] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r8v1, types: [o7l] */
    public static final void h(zg4 zg4Var, Function0 function0, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function0 function5, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        ?? r2;
        zg4Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-390540308);
        int i3 = (wceVar2.h(zg4Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = 12582912 | i3;
        if (wceVar2.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarT = o41.T(yg8.n(o7lVarD, py8.d.d(wceVar2), bb20.k));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarT);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            s(function0, wceVar2, (i4 >> 3) & 14);
            if (zg4Var.equals(yg4.a)) {
                wceVar2.F0(-752053082);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                if (!(zg4Var instanceof xg4)) {
                    throw yjx.p(wceVar2, -752054263, false);
                }
                wceVar2.F0(-1838735466);
                uvh uvhVar = new uvh(1.0f, true);
                boolean z2 = ((i4 & 14) == 4) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((458752 & i4) == 131072);
                Object objO0 = wceVar2.o0();
                if (z2 || objO0 == qk5.a) {
                    gk gkVar = new gk(zg4Var, function1, function2, function3, function4, (byte) 3);
                    wceVar2.R0(gkVar);
                    objO0 = gkVar;
                }
                p45.d(uvhVar, null, null, null, null, null, false, null, (Function1) objO0, wceVar2, 0, 510);
                wceVar = wceVar2;
                if (((xg4) zg4Var).c) {
                    i(yjx.h(-1838248673, R.string.clear_map, wceVar), function5, wceVar, (i4 >> 15) & SyslogConstants.LOG_ALERT);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1838063200);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
            r2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            r2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(zg4Var, function0, function1, function2, function3, function4, function5, (o7l) r2, i2);
        }
    }

    public static final void i(bpy bpyVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(11559152);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3;
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            float f2 = y29.E;
            jy9Var.E(bpyVar, null, function0, ut3.I0(o7lVarE, f2, y29.G, f2, y29.H), null, false, false, null, null, 0, 0, wceVar, (i4 & 14) | 48 | ((i4 << 3) & 896), 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(bpyVar, function0, i2, (byte) 9);
        }
    }

    public static final void j(rn5 rn5Var, boolean z2, Function0 function0, sn5 sn5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1890003560);
        int i3 = i2 | (wceVar.h(rn5Var) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.f(sn5Var.ordinal()) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            kn knVar = new kn(function0, (byte) 7);
            int i4 = (i3 & SyslogConstants.LOG_ALERT) | 6;
            l7l l7lVar = l7l.b;
            o7l o7lVarQ = yg8.Q(l7lVar, z2, knVar, wceVar, i4);
            ja3 ja3Var = jy9.l;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ofj ofjVar = ofj.p;
            ofjVar.o(rn5Var.b(), null, ut3.H0(l7lVar, 0.0f, y29.A, 1), m8g.Small, sn5Var.getTextColor(), wceVar, 3120, 0);
            o7l o7lVarJ0 = ut3.J0(l7lVar, y29.E, 0.0f, 0.0f, 0.0f, 14);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 2.0f, 7);
            idu iduVarA2 = hdu.a(h42Var, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarJ1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(rn5Var.getText(), null, null, sn5Var.getTextColor(), uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            if (z2) {
                wceVar.F0(-1930322537);
                mx8 mx8Var = mx8.a;
                ofjVar.o(bx8.w, null, null, m8g.ExtraSmall, sn5Var.getTextColor(), wceVar, 3120, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(-1930011576);
                wceVar.w(false);
            }
            wceVar.w(true);
            cpy cpyVarA = rn5Var.a();
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var2 = zfx.a;
            vlfVar.I(cpyVarA, null, null, y09.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) rn5Var, z2, (Object) function0, (Object) sn5Var, i2, (byte) 9);
        }
    }

    public static final void k(nr7 nr7Var, e1i e1iVar, t77 t77Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        nr7Var.getClass();
        e1iVar.getClass();
        t77Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1249470559);
        int i3 = (wceVar.h(nr7Var) ? 4 : 2) | i2 | (wceVar.h(e1iVar) ? 32 : 16) | (wceVar.h(t77Var) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            gh5 gh5VarK = szr.K(-1435497953, wceVar, new a87(e1iVar, nr7Var, function1, t77Var));
            l7l l7lVar = l7l.b;
            f(54, gh5VarK, wceVar, l7lVar);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mr7(nr7Var, e1iVar, t77Var, function1, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void l(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(695158031);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            f(48, kf60.c, wceVar, phw.e(l7lVar, 1.0f));
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 21);
        }
    }

    public static final void m(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1498733266);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarG = phw.g(phw.e(ut3.H0(l7l.b, 0.0f, y29.E, 1), 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 12);
        }
    }

    public static final void n(q4i q4iVar, oy5 oy5Var, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-774647731);
        int i3 = i2 | (wceVar2.h(q4iVar) ? 4 : 2) | (wceVar2.j(oy5Var) ? 32 : 16) | 384;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            float fW = yg8.w(wceVar2, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, fW, 0.0f, 2);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            e78.d(wceVar2, phw.n(l7lVar, 135.0f));
            wceVar2.F0(-332792704);
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = q4iVar.b;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Large, wceVar2, 6);
            wceVar2.w(false);
            zfx.b.getClass();
            e78.d(wceVar2, phw.n(l7lVar, y29.E));
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(q4iVar.c, null, null, l29.d, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            e78.d(wceVar2, phw.g(l7lVar, y29.C));
            vlfVar.C(q4iVar.d, tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar2, 48, 0, 972);
            wceVar2.w(true);
            e78.d(wceVar2, phw.g(l7lVar, y29.G));
            jy9.r.E(q4iVar.e, null, oy5Var, null, null, false, false, null, null, 0, 0, wceVar2, ((i3 << 3) & 896) | 48, 4088);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(q4iVar, oy5Var, o7lVar2, i2, (byte) 21);
        }
    }

    public static final void o(un5 un5Var, Function0 function0, Function0 function1, Function1 function2, o7l o7lVar, boolean z2, rk5 rk5Var, int i2) {
        int i3;
        un5Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1742832342);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(un5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b2 = 1;
        if (!wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar.w0();
        } else if (un5Var instanceof tn5) {
            wceVar.F0(1141671935);
            t((tn5) un5Var, function0, function1, z2, o7lVar, wceVar, (i3 & 1022) | ((i3 >> 6) & 7168) | (i3 & 57344));
            wceVar.w(false);
        } else if (un5Var instanceof nn5) {
            wceVar.F0(175383914);
            si3.g(o7lVar, wceVar, (i3 >> 12) & 14);
            wceVar.w(false);
        } else {
            if (!(un5Var instanceof mn5)) {
                throw yjx.p(wceVar, 175374074, false);
            }
            wceVar.F0(1142061388);
            gdt gdtVar = ((mn5) un5Var).a;
            cpy title = gdtVar.getTitle();
            cpy description = gdtVar.getDescription();
            cpy cta = gdtVar.getCta();
            adt adtVar = adt.Default;
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, ry8.d.d(wceVar), pwt.b(y29.m));
            boolean z3 = ((i3 & 14) == 4) | ((i3 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new p2a(function2, un5Var, b2);
                wceVar.R0(objO0);
            }
            f6j.i(R.drawable.illustration_denali_tent, title, description, cta, o7lVarN, (Function0) objO0, adtVar, 0.0f, wceVar, 1572864, 128);
            wceVar = wceVar;
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(un5Var, function0, function1, function2, o7lVar, z2, i2);
        }
    }

    public static final void p(tn5 tn5Var, Function0 function0, Function0 function1, boolean z2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-420741494);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tn5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            rzi.z(tn5Var.e.getWeatherCardBackgroundTheme(), phw.e(l7l.b, 1.0f), szr.K(1763488540, wceVar, new ml((Object) tn5Var, z2, function1, function0, (byte) 2)), wceVar, 432);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) tn5Var, (Object) function0, (Object) function1, z2, i2, (byte) 6);
        }
    }

    public static final void q(yib yibVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        yib yibVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(920591339);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(yibVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            float f2 = y29.J;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f2));
            o7l o7lVarN = phw.n(l7lVar, 150.0f);
            b2p b2pVarO0 = cn3.o0(R.drawable.illustration_denali_tent, wceVar, 0);
            l29 l29Var = l29.d;
            oo3.h(b2pVarO0, null, o7lVarN, null, null, 0.0f, new ee3(l29Var.d(wceVar), 5), wceVar, 440, 56);
            float f3 = y29.E;
            o7l o7lVarE = jwo.e(l7lVar, f3, wceVar, l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            yibVar2 = yibVar;
            vlfVar.y(yibVar2.a, null, new uhy(3), l29Var, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlfVar.C(yibVar2.b, tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 972);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, f3));
            jy9.r.E(yibVar2.c, null, yibVar2.d, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            yibVar2 = yibVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(yibVar2, o7lVar, i2, (byte) 23);
        }
    }

    public static final void r(c4i c4iVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        c4iVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(321918239);
        int i3 = (wceVar.h(c4iVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            yib yibVar = c4iVar.a ? new yib(new bpy(R.string.explore_offline_null_state_title), new bpy(R.string.explore_offline_null_state_body_plus), new bpy(R.string.explore_offline_null_state_cta_plus), function1) : new yib(new bpy(R.string.explore_offline_null_state_title), c4iVar.b, c4iVar.c, function0);
            l7l l7lVar = l7l.b;
            q(yibVar, l7lVar, wceVar, 48);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) c4iVar, function0, function1, o7lVar2, i2, HttpConstants.CR);
        }
    }

    public static final void s(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1317676175);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarE, f2, f2);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i4 = i3;
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.l, cy3.h(R.string.button_back_content_description, 0, wceVar), null, null, false, a8g.SMALL, null, null, function0, wceVar, ((i4 << 24) & 234881024) | 196992, 216);
            e78.d(wceVar, phw.r(l7lVar, f2));
            b2 = 0;
            vlf.u.y(new bpy(R.string.label_change_route), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, b2);
        }
    }

    public static final void t(tn5 tn5Var, Function0 function0, Function0 function1, boolean z2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function2;
        Function0 function3;
        boolean z3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1415321360);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tn5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function0;
            i3 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i2 & 384) == 0) {
            function3 = function1;
            i3 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i2 & 3072) == 0) {
            z3 = z2;
            i3 |= wceVar.i(z3) ? 2048 : 1024;
        } else {
            z3 = z2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            lz20 lz20Var = tn5Var.a;
            ln5 ln5Var = tn5Var.b;
            t2j.N(lz20Var, null, wceVar, 0);
            float f2 = y29.G;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f2));
            if (ln5Var != null) {
                wceVar.F0(-1008716651);
                oie.i(ln5Var, null, wceVar, 0);
                jwo.t(l7lVar, y29.E, wceVar, false);
            } else {
                wceVar.F0(-1008556164);
                wceVar.w(false);
            }
            p(tn5Var, function2, function3, z3, wceVar, i3 & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) tn5Var, function0, function1, z2, (Object) o7lVar, i2, (byte) 2);
        }
    }

    public static final void u(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1190554008);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            float f2 = y29.C;
            float f3 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, f3, f2, f3, 0.0f, 8);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.navigator_bottom_sheet_action_switch_route), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 196608, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i2, (byte) 5);
        }
    }

    public static final void v(boolean z2, zg4 zg4Var, iom iomVar, Function0 function0, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function0 function5, o7l o7lVar, rk5 rk5Var, int i2) {
        boolean z3;
        int i3;
        Function1 function6;
        zg4Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1652333892);
        if ((i2 & 6) == 0) {
            z3 = z2;
            i3 = (wceVar.i(z3) ? 4 : 2) | i2;
        } else {
            z3 = z2;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(zg4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(iomVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            function6 = function3;
            i3 |= wceVar.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function6 = function3;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.j(function4) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.j(function5) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            c5q.e(z3, o7lVar, 0.0f, true, function0, function0, szr.K(2046348152, wceVar, new ff(function0, zg4Var, iomVar, function1, function2, function6, function4, function5, (byte) 3)), wceVar, (i3 & 14) | 1575936 | ((i3 >> 24) & SyslogConstants.LOG_ALERT) | ((i3 << 3) & 57344) | ((i3 << 6) & 458752), 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vg4(z2, zg4Var, iomVar, function0, function1, function2, function3, function4, function5, o7lVar, i2);
        }
    }

    public static final jx2 w(ScheduledExecutorService scheduledExecutorService, xy2 xy2Var, ge geVar) {
        scheduledExecutorService.getClass();
        xy2Var.getClass();
        xy2Var.getClass();
        scheduledExecutorService.getClass();
        jx2 jx2Var = new jx2();
        jx2Var.e = xy2Var;
        jx2Var.f = scheduledExecutorService;
        jx2Var.b = new Object();
        synchronized (jx2Var.b) {
            if (jx2Var.c) {
                return jx2Var;
            }
            jx2Var.c = true;
            jx2Var.m(0, 500L, geVar);
            Unit unit = Unit.a;
            return jx2Var;
        }
    }

    public static final void x(ImageView imageView, String str) {
        imageView.getClass();
        y(imageView, str, lv3.c);
    }

    public static final void y(ImageView imageView, String str, mv3 mv3Var) {
        imageView.getClass();
        if (str == null || str.length() == 0) {
            imageView.setTag(R.id.TAG_DATA_HOLDER, null);
            imageView.setImageResource(R.drawable.profile_placeholder_icon);
            return;
        }
        String strB = si3.i.b(str);
        String strB2 = strB != null ? d6e.B(str, "|", strB) : str;
        Object tag = imageView.getTag(R.id.TAG_DATA_HOLDER);
        if (Intrinsics.f(tag instanceof String ? (String) tag : null, strB2)) {
            return;
        }
        imageView.setTag(R.id.TAG_DATA_HOLDER, strB2);
        imageView.setImageResource(R.drawable.profile_placeholder_icon);
        S(imageView, str, mv3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [c1s, k83] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [rce] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List z(ekw ekwVar, Integer num, int i2, Integer num2) {
        int iL;
        int iV;
        ygl yglVar;
        if (ekwVar.w || ekwVar.s() == 0) {
            return y9a.b;
        }
        ?? c1sVar = new c1s(ekwVar);
        if (num2 != null) {
            iL = num2.intValue();
        } else {
            iL = ekwVar.v;
            if (iL < 0) {
                iL = ekwVar.L(i2, ekwVar.b);
            }
        }
        if (num == 0) {
            int iV2 = ekwVar.i - ekwVar.V(ekwVar.u(i2), ekwVar.b);
            jgl jglVar = ekwVar.s;
            num = Integer.valueOf(iV2 + ((jglVar == null || (yglVar = (ygl) jglVar.b(i2)) == null) ? 0 : yglVar.b));
        }
        int iU = ekwVar.u(i2) * 5;
        int[] iArr = ekwVar.b;
        if (iU < iArr.length) {
            iV = ekwVar.v(i2);
        } else {
            int iL2 = iL >= 0 ? ekwVar.L(iL, iArr) : iL;
            iV = ekwVar.v(iL);
            int i3 = iL;
            iL = iL2;
            i2 = i3;
        }
        while (i2 >= 0) {
            c1sVar.e(iV, (ekwVar.b[(ekwVar.u(i2) * 5) + 1] & 536870912) != 0 ? ekwVar.w(i2) : qk5.a, ekwVar.W(i2), num);
            num = ekwVar.b(i2);
            if (iL >= 0) {
                int iL3 = ekwVar.L(iL, ekwVar.b);
                iV = ekwVar.v(iL);
                int i4 = iL;
                iL = iL3;
                i2 = i4;
            } else {
                i2 = iL;
            }
        }
        return c1sVar.a;
    }
}
