package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ResourceResolutionException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.BaseResponse;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mapbox.maps.Style;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn3 {
    public static final we1 a = new we1(Float.POSITIVE_INFINITY);
    public static final xe1 b = new xe1(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ye1 c = new ye1(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ze1 d = new ze1(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final we1 e = new we1(Float.NEGATIVE_INFINITY);
    public static final xe1 f = new xe1(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ye1 g = new ye1(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final ze1 h = new ze1(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final c56 i = new c56(2);
    public static final Object j = new Object();
    public static Boolean k;
    public static Boolean l;
    public static Boolean m;
    public static Boolean n;
    public static Boolean o;
    public static Boolean p;

    public static void B(p61 p61Var, String str, Class cls) {
        if (p61Var == null) {
            if (!str.contains("%s")) {
                k530.l("errorMessageTemplate has no format specifiers");
            } else if (str.indexOf("%s") == str.lastIndexOf("%s")) {
                k530.j(str.replace("%s", String.valueOf(cls.getCanonicalName())));
            } else {
                k530.l("errorMessageTemplate has more than one format specifier");
            }
        }
    }

    public static void C(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void D(Object obj) {
        if (obj != null) {
            return;
        }
        k530.j("Cannot return null from a non-@Nullable @Provides method");
    }

    public static qgn E(Throwable th, yct yctVar, Class cls) {
        ErrorCollection errorCollection = null;
        if (th instanceof HttpException) {
            lbt lbtVar = ((HttpException) th).c;
            try {
                errorCollection = (ErrorCollection) yctVar.d(ErrorCollection.class, new Annotation[0]).Q(lbtVar.c);
            } catch (IOException unused) {
            }
        }
        if (errorCollection == null || errorCollection.getErrors() == null || errorCollection.getErrors().size() == 0) {
            return qgn.p(th);
        }
        try {
            BaseResponse baseResponse = (BaseResponse) cls.newInstance();
            baseResponse.setErrors(errorCollection);
            return qgn.u(baseResponse);
        } catch (Exception e2) {
            y.b("NetworkWorkerHelper", "Unable to create type T: %s", e2);
            return qgn.p(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    public static jos F(Class cls) throws InvocationTargetException {
        k3g k3gVar;
        llh ykgVar;
        blh blhVar;
        cls.getClass();
        j0s j0sVar = new j0s();
        j0sVar.b = null;
        j0sVar.c = null;
        j0sVar.d = 0;
        j0sVar.e = null;
        j0sVar.f = null;
        j0sVar.g = null;
        j0sVar.h = null;
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        declaredAnnotations.getClass();
        for (Annotation annotation : declaredAnnotations) {
            annotation.getClass();
            Class clsE = vbh.E(vbh.A(annotation));
            jn4 jn4VarA = zms.a(clsE);
            if (jn4VarA.a().equals(bbh.a)) {
                ykgVar = new c6j((Object) j0sVar, (byte) 12);
            } else if (j0s.i || j0sVar.h != null || (blhVar = (blh) j0s.j.get(jn4VarA)) == null) {
                ykgVar = null;
            } else {
                j0sVar.h = blhVar;
                ykgVar = new ykg((Object) j0sVar, (byte) 18);
            }
            if (ykgVar != null) {
                ln1.v0(ykgVar, annotation, clsE);
            }
        }
        b3l b3lVar = b3l.g;
        if (j0sVar.h == null || j0sVar.b == null) {
            k3gVar = null;
        } else {
            b3l b3lVar2 = new b3l(j0sVar.b, (j0sVar.d & 8) != 0);
            if (b3lVar2.b(b3lVar)) {
                blh blhVar2 = j0sVar.h;
                if ((blhVar2 == blh.CLASS || blhVar2 == blh.FILE_FACADE || blhVar2 == blh.MULTIFILE_CLASS_PART) && j0sVar.e == null) {
                    k3gVar = null;
                }
            } else {
                j0sVar.g = j0sVar.e;
                j0sVar.e = null;
            }
            k3gVar = new k3g(j0sVar.h, b3lVar2, j0sVar.e, j0sVar.g, j0sVar.f, j0sVar.c, j0sVar.d);
        }
        if (k3gVar == null) {
            return null;
        }
        return new jos(cls, k3gVar);
    }

    public static boolean G() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            a3d.c();
            a3d a3dVarC = a3d.c();
            a3dVarC.a();
            Context context = a3dVarC.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    public static final void H(se1 se1Var, long j2, float f2, be1 be1Var, ue1 ue1Var, Function1 function1) {
        long jE = f2 == 0.0f ? be1Var.e() : (long) ((j2 - se1Var.c) / f2);
        se1Var.g = j2;
        ((nqw) se1Var.e).setValue(be1Var.g(jE));
        se1Var.f = be1Var.c(jE);
        if (be1Var.d(jE)) {
            se1Var.h = se1Var.g;
            ((nqw) se1Var.i).setValue(Boolean.FALSE);
        }
        w0(se1Var, ue1Var);
        function1.invoke(se1Var);
    }

    public static final zis I(n7l n7lVar, boolean z, boolean z2) {
        if (!n7lVar.b.o) {
            return zis.e;
        }
        if (z) {
            return ln1.w0(n7lVar, 8).E1();
        }
        w4n w4nVarW0 = ln1.w0(n7lVar, 8);
        return szr.t(w4nVarW0).A(w4nVarW0, z2);
    }

    public static final void J(x5i x5iVar) {
        pmy pmyVarD = x5iVar.d();
        if (pmyVarD != null) {
            x5iVar.j().invoke(vly.a((vly) x5iVar.k().c, null, 0L, 3));
            jmy jmyVar = pmyVarD.a;
            AtomicReference atomicReference = jmyVar.b;
            while (!atomicReference.compareAndSet(pmyVarD, null)) {
                if (atomicReference.get() != pmyVarD) {
                }
            }
            jmyVar.a.b();
        }
        x5iVar.x(null);
    }

    public static final void K(CoroutineContext coroutineContext) {
        m7h m7hVar = (m7h) coroutineContext.get(hct.j);
        if (m7hVar != null && !m7hVar.isActive()) {
            throw m7hVar.f();
        }
    }

    public static final int L(int i2, jzh jzhVar, Object obj) {
        int iD;
        return (obj == null || jzhVar.a() == 0 || (i2 < jzhVar.a() && obj.equals(jzhVar.e(i2))) || (iD = jzhVar.d(obj)) == -1) ? i2 : iD;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object M(ycd ycdVar, Continuation continuation) {
        xed xedVar;
        els elsVar;
        AbortFlowException e2;
        ved vedVar;
        pq8 pq8Var = o41.c;
        if (continuation instanceof xed) {
            xedVar = (xed) continuation;
            int i2 = xedVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                xedVar.k = i2 - Level.ALL_INT;
            } else {
                xedVar = new xed(continuation);
            }
        } else {
            xedVar = new xed(continuation);
        }
        Object obj = xedVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = xedVar.k;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            elsVarC.b = pq8Var;
            ved vedVar2 = new ved(elsVarC, (byte) 0);
            try {
                xedVar.h = elsVarC;
                xedVar.i = vedVar2;
                xedVar.k = 1;
                if (ycdVar.collect(vedVar2, xedVar) == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
            } catch (AbortFlowException e3) {
                elsVar = elsVarC;
                e2 = e3;
                vedVar = vedVar2;
                if (e2.b == vedVar) {
                    throw e2;
                }
                K(xedVar.getContext());
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vedVar = xedVar.i;
            elsVar = xedVar.h;
            try {
                hzg.W(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.b == vedVar) {
                    throw e2;
                }
                K(xedVar.getContext());
            }
        }
        Object obj3 = elsVar.b;
        if (obj3 != pq8Var) {
            return obj3;
        }
        wg3.r("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object N(ycd ycdVar, Function2 function2, Continuation continuation) {
        yed yedVar;
        els elsVar;
        AbortFlowException e2;
        s23 s23Var;
        pq8 pq8Var = o41.c;
        if (continuation instanceof yed) {
            yedVar = (yed) continuation;
            int i2 = yedVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                yedVar.k = i2 - Level.ALL_INT;
            } else {
                yedVar = new yed(continuation);
            }
        } else {
            yedVar = new yed(continuation);
        }
        Object obj = yedVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = yedVar.k;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            elsVarC.b = pq8Var;
            s23 s23Var2 = new s23(function2, elsVarC, (byte) 4);
            try {
                yedVar.h = elsVarC;
                yedVar.i = s23Var2;
                yedVar.k = 1;
                if (ycdVar.collect(s23Var2, yedVar) == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
            } catch (AbortFlowException e3) {
                elsVar = elsVarC;
                e2 = e3;
                s23Var = s23Var2;
                if (e2.b == s23Var) {
                    throw e2;
                }
                K(yedVar.getContext());
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s23Var = yedVar.i;
            elsVar = yedVar.h;
            try {
                hzg.W(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.b == s23Var) {
                    throw e2;
                }
                K(yedVar.getContext());
            }
        }
        Object obj3 = elsVar.b;
        if (obj3 != pq8Var) {
            return obj3;
        }
        wg3.r("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object O(ycd ycdVar, Continuation continuation) {
        afd afdVar;
        els elsVar;
        AbortFlowException e2;
        ved vedVar;
        if (continuation instanceof afd) {
            afdVar = (afd) continuation;
            int i2 = afdVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                afdVar.k = i2 - Level.ALL_INT;
            } else {
                afdVar = new afd(continuation);
            }
        } else {
            afdVar = new afd(continuation);
        }
        Object obj = afdVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = afdVar.k;
        byte b2 = 1;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            ved vedVar2 = new ved(elsVarC, b2);
            try {
                afdVar.h = elsVarC;
                afdVar.i = vedVar2;
                afdVar.k = 1;
                if (ycdVar.collect(vedVar2, afdVar) == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
            } catch (AbortFlowException e3) {
                elsVar = elsVarC;
                e2 = e3;
                vedVar = vedVar2;
                if (e2.b == vedVar) {
                    throw e2;
                }
                K(afdVar.getContext());
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vedVar = afdVar.i;
            elsVar = afdVar.h;
            try {
                hzg.W(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.b == vedVar) {
                    throw e2;
                }
                K(afdVar.getContext());
            }
        }
        return elsVar.b;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object P(ycd ycdVar, Function2 function2, yk6 yk6Var) {
        bfd bfdVar;
        els elsVar;
        AbortFlowException e2;
        tcb tcbVar;
        if (yk6Var instanceof bfd) {
            bfdVar = (bfd) yk6Var;
            int i2 = bfdVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                bfdVar.k = i2 - Level.ALL_INT;
            } else {
                bfdVar = new bfd(yk6Var);
            }
        } else {
            bfdVar = new bfd(yk6Var);
        }
        Object obj = bfdVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = bfdVar.k;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            tcb tcbVar2 = new tcb(function2, elsVarC, (byte) 6);
            try {
                bfdVar.h = elsVarC;
                bfdVar.i = tcbVar2;
                bfdVar.k = 1;
                if (ycdVar.collect(tcbVar2, bfdVar) == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
            } catch (AbortFlowException e3) {
                elsVar = elsVarC;
                e2 = e3;
                tcbVar = tcbVar2;
                if (e2.b == tcbVar) {
                    throw e2;
                }
                K(bfdVar.getContext());
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tcbVar = bfdVar.i;
            elsVar = bfdVar.h;
            try {
                hzg.W(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.b == tcbVar) {
                    throw e2;
                }
                K(bfdVar.getContext());
            }
        }
        return elsVar.b;
    }

    public static final wje Q(String str) {
        str.getClass();
        return new vje(str).a();
    }

    public static final wje R(String str, Function1 function1) {
        str.getClass();
        vje vjeVar = new vje(str);
        function1.invoke(vjeVar);
        return vjeVar.a();
    }

    public static final float S(CoroutineContext coroutineContext) {
        zal zalVar = (zal) coroutineContext.get(ofj.t);
        float fH = zalVar != null ? zalVar.h() : 1.0f;
        if (fH >= 0.0f) {
            return fH;
        }
        hyq.b("negative scale factor");
        return fH;
    }

    public static String T(ErrorCollection errorCollection) {
        Error error;
        if (errorCollection == null || errorCollection.getErrors() == null || errorCollection.getErrors().isEmpty() || (error = errorCollection.getErrors().get(0)) == null) {
            return null;
        }
        return error.getCode();
    }

    public static final m7h U(CoroutineContext coroutineContext) {
        m7h m7hVar = (m7h) coroutineContext.get(hct.j);
        if (m7hVar != null) {
            return m7hVar;
        }
        lr6.i(coroutineContext, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final egh V(egh eghVar) {
        eghVar.getClass();
        return eghVar.getDescriptor().c() ? eghVar : new xen(eghVar);
    }

    public static final g6x W(SnapshotStateList snapshotStateList) {
        g6x g6xVar = snapshotStateList.b;
        g6xVar.getClass();
        return (g6x) cqw.s(g6xVar, snapshotStateList);
    }

    public static final int X(SnapshotStateList snapshotStateList) {
        g6x g6xVar = snapshotStateList.b;
        g6xVar.getClass();
        return ((g6x) cqw.f(g6xVar)).e();
    }

    public static boolean Y(BaseResponse baseResponse) {
        return (baseResponse == null || baseResponse.getErrors() == null || baseResponse.getErrors().getErrors() == null || baseResponse.getErrors().getErrors().isEmpty()) ? false : true;
    }

    public static o7l Z(o7l o7lVar, lgl lglVar) {
        return o7lVar.d(new s1g(lglVar));
    }

    public static hb1 a(float f2) {
        return new hb1(Float.valueOf(f2), szr.e, Float.valueOf(0.01f), 8);
    }

    public static final void a0(zhv zhvVar) {
        ln1.y0(zhvVar).G();
    }

    public static final hls b(ceh cehVar, egh eghVar) {
        cehVar.getClass();
        eghVar.getClass();
        return new hls(cehVar, eghVar);
    }

    public static ij9 b0(m7h m7hVar, p7h p7hVar) {
        return m7hVar instanceof u7h ? ((u7h) m7hVar).Q(true, p7hVar) : m7hVar.e(p7hVar.j(), true, new xef(p7hVar));
    }

    public static final CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final boolean c0(CoroutineContext coroutineContext) {
        m7h m7hVar = (m7h) coroutineContext.get(hct.j);
        if (m7hVar != null) {
            return m7hVar.isActive();
        }
        return true;
    }

    public static ge5 d() {
        ge5 ge5Var = new ge5(true);
        ge5Var.P(null);
        return ge5Var;
    }

    public static boolean d0(Context context) {
        Boolean boolValueOf = m;
        if (boolValueOf == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            m = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:192:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:196:0x03da  */
    /* JADX WARN: Code duplicated, block: B:203:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:206:0x0402  */
    /* JADX WARN: Code duplicated, block: B:209:0x040b  */
    /* JADX WARN: Code duplicated, block: B:212:0x041e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0422  */
    /* JADX WARN: Code duplicated, block: B:217:0x042e  */
    /* JADX WARN: Code duplicated, block: B:220:0x043d  */
    /* JADX WARN: Code duplicated, block: B:223:0x044e  */
    /* JADX WARN: Code duplicated, block: B:226:0x045e  */
    /* JADX WARN: Code duplicated, block: B:229:0x04de  */
    /* JADX WARN: Code duplicated, block: B:230:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:233:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:237:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:238:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:241:0x050b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0514  */
    /* JADX WARN: Code duplicated, block: B:245:0x0519  */
    /* JADX WARN: Code duplicated, block: B:248:0x0525 A[PHI: r11 r20 r21
  0x0525: PHI (r11v61 yeg) = (r11v50 yeg), (r11v62 yeg) binds: [B:247:0x0523, B:244:0x0514] A[DONT_GENERATE, DONT_INLINE]
  0x0525: PHI (r20v14 boolean) = (r20v8 boolean), (r20v16 boolean) binds: [B:247:0x0523, B:244:0x0514] A[DONT_GENERATE, DONT_INLINE]
  0x0525: PHI (r21v8 vmd) = (r21v2 vmd), (r21v9 vmd) binds: [B:247:0x0523, B:244:0x0514] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x0527  */
    /* JADX WARN: Code duplicated, block: B:252:0x0544 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x0566  */
    /* JADX WARN: Code duplicated, block: B:258:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:262:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:264:0x05de A[PHI: r30
  0x05de: PHI (r30v7 x5i) = (r30v2 x5i), (r30v9 x5i) binds: [B:263:0x05dc, B:261:0x05d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:265:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:268:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:274:0x0637  */
    /* JADX WARN: Code duplicated, block: B:275:0x0639  */
    /* JADX WARN: Code duplicated, block: B:278:0x064c  */
    /* JADX WARN: Code duplicated, block: B:279:0x064e  */
    /* JADX WARN: Code duplicated, block: B:282:0x065b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x0661  */
    /* JADX WARN: Code duplicated, block: B:288:0x069a  */
    /* JADX WARN: Code duplicated, block: B:294:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:297:0x06be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:298:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:301:0x06da  */
    /* JADX WARN: Code duplicated, block: B:302:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:305:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:307:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:313:0x06f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:316:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:319:0x0719  */
    /* JADX WARN: Code duplicated, block: B:320:0x071b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0738  */
    /* JADX WARN: Code duplicated, block: B:326:0x073c  */
    /* JADX WARN: Code duplicated, block: B:330:0x075a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:333:0x075f  */
    /* JADX WARN: Code duplicated, block: B:336:0x079d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:337:0x079f  */
    /* JADX WARN: Code duplicated, block: B:340:0x080d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0824  */
    /* JADX WARN: Code duplicated, block: B:349:0x0827  */
    /* JADX WARN: Code duplicated, block: B:351:0x0836  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(final vly vlyVar, final Function1 function1, final o7l o7lVar, final ioy ioyVar, final np20 np20Var, final Function1 function2, final lgl lglVar, final wrw wrwVar, final boolean z, final int i2, final int i3, final yeg yegVar, final dih dihVar, final boolean z2, final gh5 gh5Var, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        wce wceVar;
        e2o e2oVar;
        fqd fqdVar;
        j39 j39Var;
        boolean z3;
        boolean z4;
        long j2;
        s39 s39Var;
        vly vlyVarA;
        vly vlyVar2;
        Object objO0;
        final qa10 qa10Var;
        long jH0;
        Object objO1;
        final to6 to6Var;
        Object objO2;
        final ll3 ll3Var;
        Object objO3;
        final lly llyVar;
        int i9;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i10;
        yeg yegVar2;
        boolean z9;
        vmd vmdVar;
        boolean z10;
        boolean zJ;
        Object obj;
        final jmy jmyVar;
        final yeg yegVar3;
        final x5i x5iVar;
        wce wceVar2;
        vly vlyVar3;
        lly llyVar2;
        e2o e2oVar2;
        ll3 ll3Var2;
        boolean z11;
        l7l l7lVar;
        uhl uhlVarN0;
        Unit unit;
        x5i x5iVar2;
        boolean z12;
        boolean z13;
        Object kn6Var;
        l7l l7lVar2;
        Unit unit2;
        x5i x5iVar3;
        uhl uhlVar;
        final lly llyVar3;
        final e2o e2oVar3;
        x5i x5iVar4;
        boolean z14;
        boolean z15;
        boolean zJ2;
        Object objO4;
        jmy jmyVar2;
        final x5i x5iVar5;
        boolean z16;
        boolean zJ3;
        Object objO5;
        boolean z17;
        boolean z18;
        Object objO6;
        yeg yegVar4;
        final boolean z19;
        int i11;
        boolean z20;
        boolean zI;
        Object objO7;
        yl3 yl3VarC;
        boolean zJ4;
        Object objO8;
        byte b2;
        final o7l o7lVarP;
        Long l2;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(31062401);
        if ((i4 & 6) == 0) {
            i6 = (wceVar3.h(vlyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 = i6 | (wceVar3.j(function1) ? 32 : 16);
        } else {
            i7 = i6;
        }
        if ((i4 & 384) == 0) {
            i7 |= wceVar3.h(o7lVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= wceVar3.h(ioyVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= wceVar3.h(np20Var) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i7 |= wceVar3.j(function2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= wceVar3.h(lglVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= wceVar3.h(wrwVar) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= wceVar3.i(z) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i7 |= wceVar3.f(i2) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i8 = i5 | (wceVar3.f(i3) ? 4 : 2);
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= wceVar3.h(yegVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= wceVar3.h(dihVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= wceVar3.i(z2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= wceVar3.i(false) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i8 |= wceVar3.j(gh5Var) ? 131072 : 65536;
        }
        int i12 = i8 | 1572864;
        if (wceVar3.t0(i7 & 1, ((i7 & 306783379) == 306783378 && (599187 & i12) == 599186) ? false : true)) {
            wceVar3.y0();
            if ((i4 & 1) != 0 && !wceVar3.R()) {
                wceVar3.w0();
            }
            wceVar3.x();
            Object objO9 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (objO9 == pk5Var) {
                objO9 = new vmd();
                wceVar3.R0(objO9);
            }
            vmd vmdVar2 = (vmd) objO9;
            Object objO10 = wceVar3.o0();
            if (objO10 == pk5Var) {
                objO10 = t5i.a();
                wceVar3.R0(objO10);
            }
            t61 t61Var = (t61) objO10;
            Object objO11 = wceVar3.o0();
            if (objO11 == pk5Var) {
                objO11 = new jmy(t61Var);
                wceVar3.R0(objO11);
            }
            jmy jmyVar3 = (jmy) objO11;
            j39 j39Var2 = (j39) wceVar3.n(lm5.h);
            fqd fqdVar2 = (fqd) wceVar3.n(lm5.k);
            long j3 = ((boy) wceVar3.n(coy.a)).b;
            kmd kmdVar = (kmd) wceVar3.n(lm5.i);
            e430 e430Var = (e430) wceVar3.n(lm5.u);
            trw trwVar = (trw) wceVar3.n(lm5.q);
            lbo lboVar = (i2 == 1 && !z && yegVar.a) ? lbo.Horizontal : lbo.Vertical;
            wceVar3.F0(-213744626);
            Object[] objArr = {lboVar};
            fzq fzqVar = fly.g;
            boolean zF = wceVar3.f(lboVar.ordinal());
            Object objO12 = wceVar3.o0();
            if (zF || objO12 == pk5Var) {
                objO12 = new in3(lboVar, (byte) 27);
                wceVar3.R0(objO12);
            }
            final fly flyVar = (fly) al6.L0(objArr, fzqVar, (Function0) objO12, wceVar3, 0);
            wceVar3.C();
            if (((lbo) ((nqw) flyVar.f).getValue()) != lboVar) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(lboVar == lbo.Vertical ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i13 = i7 & 14;
            boolean z21 = ((i7 & 57344) == 16384) | (i13 == 4);
            Object objO13 = wceVar3.o0();
            if (z21 || objO13 == pk5Var) {
                uo00 uo00VarA = vb20.a(np20Var, vlyVar.a);
                e2o e2oVar4 = uo00VarA.b;
                tny tnyVar = vlyVar.c;
                if (tnyVar != null) {
                    long j4 = tnyVar.a;
                    int i14 = tny.c;
                    int iE = e2oVar4.e((int) (j4 >> 32));
                    int iE2 = e2oVar4.e((int) (j4 & 4294967295L));
                    int iMin = Math.min(iE, iE2);
                    int iMax = Math.max(iE, iE2);
                    tf1 tf1Var = new tf1(uo00VarA.a);
                    tf1Var.a(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439), iMin, iMax);
                    objO13 = new uo00(tf1Var.i(), e2oVar4);
                } else {
                    objO13 = uo00VarA;
                }
                wceVar3.R0(objO13);
            }
            uo00 uo00Var = (uo00) objO13;
            vf1 vf1Var = uo00Var.a;
            e2o e2oVar5 = uo00Var.b;
            f6s f6sVarV = wceVar3.V();
            if (f6sVarV == null) {
                k530.f("no recompose scope found");
                return;
            }
            wceVar3.n0(f6sVarV);
            boolean zH = wceVar3.h(trwVar);
            Object objO14 = wceVar3.o0();
            if (zH || objO14 == pk5Var) {
                e2oVar = e2oVar5;
                fqdVar = fqdVar2;
                j39Var = j39Var2;
                objO14 = new x5i(new xjy(vf1Var, ioyVar, z, j39Var2, fqdVar2, y9a.b), f6sVarV, trwVar);
                wceVar3.R0(objO14);
            } else {
                e2oVar = e2oVar5;
                j39Var = j39Var2;
                fqdVar = fqdVar2;
            }
            x5i x5iVar6 = (x5i) objO14;
            vf1 vf1Var2 = vlyVar.a;
            long j5 = vlyVar.b;
            x5iVar6.D(vf1Var2, vf1Var, ioyVar, z, j39Var, fqdVar, function1, dihVar, kmdVar, j3);
            s39 s39VarK = x5iVar6.k();
            pmy pmyVarD = x5iVar6.d();
            s39VarK.getClass();
            tny tnyVar2 = vlyVar.c;
            boolean zF2 = Intrinsics.f(tnyVar2, ((qz9) s39VarK.d).c());
            String str = ((vly) s39VarK.c).a.c;
            vf1 vf1Var3 = vlyVar.a;
            if (Intrinsics.f(str, vf1Var3.c)) {
                if (tny.b(((vly) s39VarK.c).b, j5)) {
                    z3 = false;
                } else {
                    ((qz9) s39VarK.d).f(tny.f(j5), tny.e(j5));
                    z3 = false;
                    z4 = true;
                }
                if (tnyVar2 == null) {
                    qz9 qz9Var = (qz9) s39VarK.d;
                    qz9Var.d = -1;
                    qz9Var.e = -1;
                    s39Var = s39VarK;
                } else {
                    j2 = tnyVar2.a;
                    if (tny.c(j2)) {
                        s39Var = s39VarK;
                    } else {
                        s39Var = s39VarK;
                        ((qz9) s39Var.d).e(tny.f(j2), tny.e(j2));
                    }
                }
                if (z3 && (z4 || zF2)) {
                    vlyVarA = vlyVar;
                } else {
                    qz9 qz9Var2 = (qz9) s39Var.d;
                    qz9Var2.d = -1;
                    qz9Var2.e = -1;
                    vlyVarA = vly.a(vlyVar, null, 0L, 3);
                }
                vlyVar2 = (vly) s39Var.c;
                s39Var.c = vlyVarA;
                if (pmyVarD != null) {
                    pmyVarD.a(vlyVar2, vlyVarA);
                }
                objO0 = wceVar3.o0();
                if (objO0 == pk5Var) {
                    objO0 = new qa10();
                    wceVar3.R0(objO0);
                }
                qa10Var = (qa10) objO0;
                jH0 = gfj.h0();
                if (qa10Var.e) {
                    qa10Var.d = Long.valueOf(jH0);
                    qa10Var.a(vlyVar);
                } else {
                    l2 = qa10Var.d;
                    if (jH0 > (l2 != null ? l2.longValue() : 0L) + 5000) {
                        qa10Var.d = Long.valueOf(jH0);
                        qa10Var.a(vlyVar);
                    }
                }
                objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    objO1 = isg.y(h.b, wceVar3);
                    wceVar3.R0(objO1);
                }
                to6Var = (to6) objO1;
                objO2 = wceVar3.o0();
                if (objO2 == pk5Var) {
                    objO2 = ml6.b();
                    wceVar3.R0(objO2);
                }
                ll3Var = (ll3) objO2;
                objO3 = wceVar3.o0();
                if (objO3 == pk5Var) {
                    objO3 = new lly(qa10Var);
                    wceVar3.R0(objO3);
                }
                llyVar = (lly) objO3;
                llyVar.b = e2oVar;
                llyVar.f = np20Var;
                llyVar.c = x5iVar6.j();
                llyVar.d = x5iVar6;
                ((nqw) llyVar.e).setValue(vlyVar);
                llyVar.w = new tny(j5);
                llyVar.h = (tq4) wceVar3.n(lm5.f);
                llyVar.i = to6Var;
                llyVar.k = (kif) wceVar3.n(lm5.l);
                llyVar.l = vmdVar2;
                ((nqw) llyVar.m).setValue(true);
                ((nqw) llyVar.n).setValue(Boolean.valueOf(z2));
                wceVar3.F0(1966756105);
                llyVar.j = qfq.b(jfv.EditableText, ioyVar.a.k, wceVar3, 6);
                wceVar3.C();
                x5iVar6.c();
                boolean zJ5 = wceVar3.j(x5iVar6);
                i9 = i12 & 7168;
                if (i9 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z22 = zJ5 | z5;
                if ((i12 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zJ6 = z6 | z22 | wceVar3.j(jmyVar3);
                if (i13 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zJ6 | z7;
                i10 = (i12 & SyslogConstants.LOG_ALERT) ^ 48;
                if (i10 > 32) {
                    yegVar2 = yegVar;
                    if (!wceVar3.h(yegVar2)) {
                        z9 = z8;
                        vmdVar = vmdVar2;
                    }
                    z10 = true;
                    zJ = z9 | z10 | wceVar3.j(e2oVar) | wceVar3.j(to6Var) | wceVar3.j(ll3Var) | wceVar3.j(llyVar);
                    Object objO15 = wceVar3.o0();
                    if (!zJ || objO15 == pk5Var) {
                        jmyVar = jmyVar3;
                        yegVar3 = yegVar2;
                        x5iVar = x5iVar6;
                        final e2o e2oVar6 = e2oVar;
                        wceVar2 = wceVar3;
                        obj = new Function1() { // from class: gn6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                fny fnyVarH;
                                and andVar = (and) obj2;
                                x5i x5iVar7 = x5iVar;
                                if (x5iVar7.c() == andVar.isFocused()) {
                                    return Unit.a;
                                }
                                ((nqw) x5iVar7.f).setValue(Boolean.valueOf(andVar.isFocused()));
                                boolean zC = x5iVar7.c();
                                vly vlyVar4 = vlyVar;
                                e2o e2oVar7 = e2oVar6;
                                if (zC && z2) {
                                    cn3.t0(jmyVar, x5iVar7, vlyVar4, yegVar3, e2oVar7);
                                } else {
                                    cn3.J(x5iVar7);
                                }
                                if (andVar.isFocused() && (fnyVarH = x5iVar7.h()) != null) {
                                    ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar7, (Object) fnyVarH, (Object) e2oVar7, (Continuation) null, (byte) 8), 3);
                                }
                                if (!andVar.isFocused()) {
                                    llyVar.d(null);
                                }
                                return Unit.a;
                            }
                        };
                        vlyVar3 = vlyVar;
                        llyVar2 = llyVar;
                        to6Var = to6Var;
                        e2oVar2 = e2oVar6;
                        ll3Var2 = ll3Var;
                        z11 = z2;
                        wceVar2.R0(obj);
                    } else {
                        yegVar3 = yegVar2;
                        obj = objO15;
                        x5iVar = x5iVar6;
                        e2oVar2 = e2oVar;
                        ll3Var2 = ll3Var;
                        vlyVar3 = vlyVar;
                        jmyVar = jmyVar3;
                        llyVar2 = llyVar;
                        wceVar2 = wceVar3;
                        z11 = z2;
                    }
                    l7lVar = l7l.b;
                    o7l o7lVarW = o41.w(uq50.T(p45.H(l7lVar, vmdVar), (Function1) obj), z11, lglVar);
                    uhlVarN0 = al6.N0(Boolean.valueOf(z11), wceVar2);
                    to6 to6Var2 = to6Var;
                    unit = Unit.a;
                    boolean zH2 = wceVar2.h(uhlVarN0) | wceVar2.j(x5iVar) | wceVar2.j(jmyVar) | wceVar2.j(llyVar2);
                    if (i10 > 32 || !wceVar2.h(yegVar3)) {
                        x5iVar2 = x5iVar;
                        if ((r15 & 48) != 32) {
                            z12 = false;
                        }
                        z13 = zH2 | z12;
                        Object objO16 = wceVar2.o0();
                        if (!z13 || objO16 == pk5Var) {
                            l7lVar2 = l7lVar;
                            unit2 = unit;
                            x5iVar3 = x5iVar2;
                            kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                            uhlVar = uhlVarN0;
                            wceVar2.R0(kn6Var);
                        } else {
                            kn6Var = objO16;
                            l7lVar2 = l7lVar;
                            unit2 = unit;
                            x5iVar3 = x5iVar2;
                            uhlVar = uhlVarN0;
                        }
                        isg.k(wceVar2, unit2, (Function2) kn6Var);
                        x5i x5iVar7 = x5iVar3;
                        llyVar3 = llyVar2;
                        e2oVar3 = e2oVar2;
                        o7l o7lVarO = l3j.O(llyVar3, z2, lglVar, x5iVar7, vmdVar, e2oVar3);
                        x5iVar4 = x5iVar7;
                        final o7l o7lVarG = nn1.G(x5iVar4, vlyVar3, e2oVar3);
                        boolean zJ7 = wceVar2.j(x5iVar4);
                        if (i9 == 2048) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean zH3 = zJ7 | z14 | wceVar2.h(e430Var) | wceVar2.j(llyVar3);
                        if (i13 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zJ2 = zH3 | z15 | wceVar2.j(e2oVar3);
                        objO4 = wceVar2.o0();
                        if (zJ2 || objO4 == pk5Var) {
                            hn6 hn6Var = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                            x5iVar4 = x5iVar4;
                            wceVar2.R0(hn6Var);
                            objO4 = hn6Var;
                        }
                        final o7l o7lVarF = eo1.F(l7lVar2, (Function1) objO4);
                        jmyVar2 = jmyVar;
                        x5iVar5 = x5iVar4;
                        on6 on6Var = new on6(uo00Var, vlyVar, x5iVar5, z2, np20Var instanceof lqp, e2oVar3, llyVar3, yegVar, vmdVar);
                        if (z2 || !((i2i) e430Var).c() || x5iVar5.r()) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        final o7l o7lVarF2 = nn1.F(x5iVar5, vlyVar, e2oVar3, wrwVar, z16);
                        zJ3 = wceVar2.j(llyVar3);
                        objO5 = wceVar2.o0();
                        if (zJ3 || objO5 == pk5Var) {
                            objO5 = new in6(llyVar3, (byte) 0);
                            wceVar2.R0(objO5);
                        }
                        isg.f(llyVar3, (Function1) objO5, wceVar2);
                        boolean zJ8 = wceVar2.j(x5iVar5) | wceVar2.j(jmyVar2);
                        if (i13 == 4) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        z18 = zJ8 | z17 | ((i10 <= 32 && wceVar2.h(yegVar)) || (i12 & 48) == 32);
                        objO6 = wceVar2.o0();
                        if (!z18 || objO6 == pk5Var) {
                            ai aiVar = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                            yegVar4 = yegVar;
                            wceVar2.R0(aiVar);
                            objO6 = aiVar;
                        } else {
                            yegVar4 = yegVar;
                        }
                        isg.f(yegVar4, (Function1) objO6, wceVar2);
                        final dn6 dn6VarJ = x5iVar5.j();
                        if (i2 == 1) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        final int i15 = yegVar4.e;
                        final boolean z23 = true;
                        o7l o7lVarP2 = e78.p(l7lVar2, new y3e() { // from class: uky
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                ((Integer) obj4).getClass();
                                wce wceVar4 = (wce) ((rk5) obj3);
                                wceVar4.F0(851809892);
                                Object objO17 = wceVar4.o0();
                                pk5 pk5Var2 = qk5.a;
                                if (objO17 == pk5Var2) {
                                    objO17 = new sny();
                                    wceVar4.R0(objO17);
                                }
                                sny snyVar = (sny) objO17;
                                Object objO18 = wceVar4.o0();
                                if (objO18 == pk5Var2) {
                                    objO18 = new re8();
                                    wceVar4.R0(objO18);
                                }
                                tky tkyVar = new tky(x5iVar5, llyVar3, vlyVar, z23, z19, snyVar, e2oVar3, qa10Var, (re8) objO18, dn6VarJ, i15);
                                boolean zJ9 = wceVar4.j(tkyVar);
                                Object objO19 = wceVar4.o0();
                                if (zJ9 || objO19 == pk5Var2) {
                                    ylx ylxVar = new ylx(1, tkyVar, tky.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 9);
                                    wceVar4.R0(ylxVar);
                                    objO19 = ylxVar;
                                }
                                o7l o7lVarG2 = e78.G(l7l.b, (Function1) ((dfh) objO19));
                                wceVar4.w(false);
                                return o7lVarG2;
                            }
                        });
                        i11 = yegVar4.d;
                        if (i11 == 7 && i11 != 8) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                        zI = wceVar2.i(z20) | wceVar2.j(t61Var);
                        objO7 = wceVar2.o0();
                        if (zI || objO7 == pk5Var) {
                            objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                            wceVar2.R0(objO7);
                        }
                        o7l o7lVarR = iym.R(zBooleanValue, z20, (Function0) objO7);
                        yl3VarC = cw2.c((yl3) wceVar2.n(cw2.a()), ((vz4) wceVar2.n(cw2.b())).a, e250.G());
                        zJ4 = wceVar2.j(x5iVar5) | wceVar2.h(yl3VarC);
                        objO8 = wceVar2.o0();
                        if (zJ4 || objO8 == pk5Var) {
                            objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                            wceVar2.R0(objO8);
                        }
                        o7l o7lVarV = k4q.v(eo1.F(e78.p(e78.H(e78.H(hj30.O(o7lVar.d(yg8.z(l7lVar2, (Function1) objO8)), t61Var, x5iVar5, llyVar3).d(o7lVarR).d(o7lVarW), new xk6(kmdVar, x5iVar5, (byte) 2)), new xk6(x5iVar5, llyVar3, (byte) 1)).d(o7lVarP2), new gi3((Object) flyVar, z2, (Object) lglVar, (byte) 4)).d(o7lVarO).d(on6Var), new dn6(x5iVar5, (byte) 0)), new kjy(llyVar3, to6Var2, (byte) 1));
                        b2 = (!z2 && x5iVar5.c() && x5iVar5.s() && r3.c()) ? (byte) 1 : (byte) 0;
                        if (b2 != 0) {
                            liv livVar = aoj.a;
                            o7lVarP = e78.p(l7lVar2, new km3((Object) llyVar3, (byte) 4));
                        } else {
                            o7lVarP = l7lVar2;
                        }
                        wce wceVar4 = wceVar2;
                        final j39 j39Var3 = j39Var;
                        final ll3 ll3Var3 = ll3Var2;
                        final boolean z24 = b2;
                        Function2 function3 = new Function2() { // from class: en6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                wce wceVar5 = (wce) rk5Var2;
                                if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    final x5i x5iVar8 = x5iVar5;
                                    final ioy ioyVar2 = ioyVar;
                                    final byte b3 = i3;
                                    final int i16 = i2;
                                    final fly flyVar2 = flyVar;
                                    final vly vlyVar4 = vlyVar;
                                    final np20 np20Var2 = np20Var;
                                    final o7l o7lVar2 = o7lVarF2;
                                    final o7l o7lVar3 = o7lVarG;
                                    final o7l o7lVar4 = o7lVarF;
                                    final o7l o7lVar5 = o7lVarP;
                                    final ll3 ll3Var4 = ll3Var3;
                                    final lly llyVar4 = llyVar3;
                                    final boolean z25 = z24;
                                    final Function1 function4 = function2;
                                    final e2o e2oVar7 = e2oVar3;
                                    final j39 j39Var4 = j39Var3;
                                    gh5Var.invoke(szr.K(-44346382, wceVar5, new Function2() { // from class: bn6
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            o7l bg20Var;
                                            rk5 rk5Var3 = (rk5) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            wce wceVar6 = (wce) rk5Var3;
                                            if (wceVar6.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                x5i x5iVar9 = x5iVar8;
                                                o7l o7lVarI = phw.i(l7l.b, ((fp9) ((nqw) x5iVar9.g).getValue()).b, 0.0f, 2);
                                                byte b4 = b3;
                                                int i17 = i16;
                                                bb20.P0(b4, i17);
                                                ioy ioyVar3 = ioyVar2;
                                                if (b4 != 1 || i17 != Integer.MAX_VALUE) {
                                                    o7lVarI = o7lVarI.d(new cnf(ioyVar3, b4, i17));
                                                }
                                                boolean zJ9 = wceVar6.j(x5iVar9);
                                                Object objO17 = wceVar6.o0();
                                                if (zJ9 || objO17 == qk5.a) {
                                                    objO17 = new in3(x5iVar9, (byte) 26);
                                                    wceVar6.R0(objO17);
                                                }
                                                Function0 function0 = (Function0) objO17;
                                                fly flyVar3 = flyVar2;
                                                lbo lboVar2 = (lbo) ((nqw) flyVar3.f).getValue();
                                                vly vlyVar5 = vlyVar4;
                                                long j6 = vlyVar5.b;
                                                int i18 = tny.c;
                                                int iF = (int) (j6 >> 32);
                                                long j7 = flyVar3.e;
                                                if (iF == ((int) (j7 >> 32)) && (iF = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                                    iF = tny.f(j6);
                                                }
                                                flyVar3.e = vlyVar5.b;
                                                uo00 uo00VarA2 = vb20.a(np20Var2, vlyVar5.a);
                                                int i19 = cly.a[lboVar2.ordinal()];
                                                if (i19 == 1) {
                                                    bg20Var = new bg20(flyVar3, iF, uo00VarA2, function0);
                                                } else {
                                                    if (i19 != 2) {
                                                        k530.a();
                                                        return null;
                                                    }
                                                    bg20Var = new t0g(flyVar3, iF, uo00VarA2, function0);
                                                }
                                                a930.j(48, szr.K(1412697320, wceVar6, new sz5(llyVar4, x5iVar9, z25, function4, vlyVar5, e2oVar7, j39Var4, i17)), wceVar6, ml6.w(hzg.j(o7lVarI).d(bg20Var).d(o7lVar2).d(o7lVar3).d(new qly(ioyVar3)).d(o7lVar4).d(o7lVar5), ll3Var4));
                                            } else {
                                                wceVar6.w0();
                                            }
                                            return Unit.a;
                                        }
                                    }), wceVar5, 6);
                                } else {
                                    wceVar5.w0();
                                }
                                return Unit.a;
                            }
                        };
                        wceVar = wceVar4;
                        f(o7lVarV, llyVar3, szr.K(-814563849, wceVar, function3), wceVar, 384);
                    } else {
                        x5iVar2 = x5iVar;
                    }
                    z12 = true;
                    z13 = zH2 | z12;
                    Object objO17 = wceVar2.o0();
                    if (z13) {
                        l7lVar2 = l7lVar;
                        unit2 = unit;
                        x5iVar3 = x5iVar2;
                        kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                        uhlVar = uhlVarN0;
                        wceVar2.R0(kn6Var);
                    } else {
                        l7lVar2 = l7lVar;
                        unit2 = unit;
                        x5iVar3 = x5iVar2;
                        kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                        uhlVar = uhlVarN0;
                        wceVar2.R0(kn6Var);
                    }
                    isg.k(wceVar2, unit2, (Function2) kn6Var);
                    x5i x5iVar8 = x5iVar3;
                    llyVar3 = llyVar2;
                    e2oVar3 = e2oVar2;
                    o7l o7lVarO2 = l3j.O(llyVar3, z2, lglVar, x5iVar8, vmdVar, e2oVar3);
                    x5iVar4 = x5iVar8;
                    final o7l o7lVarG2 = nn1.G(x5iVar4, vlyVar3, e2oVar3);
                    boolean zJ9 = wceVar2.j(x5iVar4);
                    if (i9 == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean zH4 = zJ9 | z14 | wceVar2.h(e430Var) | wceVar2.j(llyVar3);
                    if (i13 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zJ2 = zH4 | z15 | wceVar2.j(e2oVar3);
                    objO4 = wceVar2.o0();
                    if (zJ2) {
                        hn6 hn6Var2 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                        x5iVar4 = x5iVar4;
                        wceVar2.R0(hn6Var2);
                        objO4 = hn6Var2;
                    } else {
                        hn6 hn6Var3 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                        x5iVar4 = x5iVar4;
                        wceVar2.R0(hn6Var3);
                        objO4 = hn6Var3;
                    }
                    final o7l o7lVarF3 = eo1.F(l7lVar2, (Function1) objO4);
                    jmyVar2 = jmyVar;
                    x5iVar5 = x5iVar4;
                    on6 on6Var2 = new on6(uo00Var, vlyVar, x5iVar5, z2, np20Var instanceof lqp, e2oVar3, llyVar3, yegVar, vmdVar);
                    if (z2) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    final o7l o7lVarF4 = nn1.F(x5iVar5, vlyVar, e2oVar3, wrwVar, z16);
                    zJ3 = wceVar2.j(llyVar3);
                    objO5 = wceVar2.o0();
                    if (zJ3) {
                        objO5 = new in6(llyVar3, (byte) 0);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new in6(llyVar3, (byte) 0);
                        wceVar2.R0(objO5);
                    }
                    isg.f(llyVar3, (Function1) objO5, wceVar2);
                    boolean zJ10 = wceVar2.j(x5iVar5) | wceVar2.j(jmyVar2);
                    if (i13 == 4) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zJ10 | z17 | ((i10 <= 32 && wceVar2.h(yegVar)) || (i12 & 48) == 32);
                    objO6 = wceVar2.o0();
                    if (z18) {
                        ai aiVar2 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                        yegVar4 = yegVar;
                        wceVar2.R0(aiVar2);
                        objO6 = aiVar2;
                    } else {
                        ai aiVar3 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                        yegVar4 = yegVar;
                        wceVar2.R0(aiVar3);
                        objO6 = aiVar3;
                    }
                    isg.f(yegVar4, (Function1) objO6, wceVar2);
                    final Function1 dn6VarJ2 = x5iVar5.j();
                    if (i2 == 1) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    final int i16 = yegVar4.e;
                    final boolean z25 = true;
                    o7l o7lVarP3 = e78.p(l7lVar2, new y3e() { // from class: uky
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            ((Integer) obj4).getClass();
                            wce wceVar5 = (wce) ((rk5) obj3);
                            wceVar5.F0(851809892);
                            Object objO18 = wceVar5.o0();
                            pk5 pk5Var2 = qk5.a;
                            if (objO18 == pk5Var2) {
                                objO18 = new sny();
                                wceVar5.R0(objO18);
                            }
                            sny snyVar = (sny) objO18;
                            Object objO19 = wceVar5.o0();
                            if (objO19 == pk5Var2) {
                                objO19 = new re8();
                                wceVar5.R0(objO19);
                            }
                            tky tkyVar = new tky(x5iVar5, llyVar3, vlyVar, z25, z19, snyVar, e2oVar3, qa10Var, (re8) objO19, dn6VarJ2, i16);
                            boolean zJ11 = wceVar5.j(tkyVar);
                            Object objO110 = wceVar5.o0();
                            if (zJ11 || objO110 == pk5Var2) {
                                ylx ylxVar = new ylx(1, tkyVar, tky.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 9);
                                wceVar5.R0(ylxVar);
                                objO110 = ylxVar;
                            }
                            o7l o7lVarG3 = e78.G(l7l.b, (Function1) ((dfh) objO110));
                            wceVar5.w(false);
                            return o7lVarG3;
                        }
                    });
                    i11 = yegVar4.d;
                    if (i11 == 7) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
                    zI = wceVar2.i(z20) | wceVar2.j(t61Var);
                    objO7 = wceVar2.o0();
                    if (zI) {
                        objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                        wceVar2.R0(objO7);
                    } else {
                        objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                        wceVar2.R0(objO7);
                    }
                    o7l o7lVarR2 = iym.R(zBooleanValue2, z20, (Function0) objO7);
                    yl3VarC = cw2.c((yl3) wceVar2.n(cw2.a()), ((vz4) wceVar2.n(cw2.b())).a, e250.G());
                    zJ4 = wceVar2.j(x5iVar5) | wceVar2.h(yl3VarC);
                    objO8 = wceVar2.o0();
                    if (zJ4) {
                        objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                        wceVar2.R0(objO8);
                    } else {
                        objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                        wceVar2.R0(objO8);
                    }
                    o7l o7lVarV2 = k4q.v(eo1.F(e78.p(e78.H(e78.H(hj30.O(o7lVar.d(yg8.z(l7lVar2, (Function1) objO8)), t61Var, x5iVar5, llyVar3).d(o7lVarR2).d(o7lVarW), new xk6(kmdVar, x5iVar5, (byte) 2)), new xk6(x5iVar5, llyVar3, (byte) 1)).d(o7lVarP3), new gi3((Object) flyVar, z2, (Object) lglVar, (byte) 4)).d(o7lVarO2).d(on6Var2), new dn6(x5iVar5, (byte) 0)), new kjy(llyVar3, to6Var2, (byte) 1));
                    if (!z2) {
                    }
                    if (b2 != 0) {
                        liv livVar2 = aoj.a;
                        o7lVarP = e78.p(l7lVar2, new km3((Object) llyVar3, (byte) 4));
                    } else {
                        o7lVarP = l7lVar2;
                    }
                    wce wceVar5 = wceVar2;
                    final j39 j39Var4 = j39Var;
                    final ll3 ll3Var4 = ll3Var2;
                    final boolean z26 = b2;
                    Function2 function4 = new Function2() { // from class: en6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            wce wceVar6 = (wce) rk5Var2;
                            if (wceVar6.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final x5i x5iVar9 = x5iVar5;
                                final ioy ioyVar2 = ioyVar;
                                final int b3 = i3;
                                final int i17 = i2;
                                final fly flyVar2 = flyVar;
                                final vly vlyVar4 = vlyVar;
                                final np20 np20Var2 = np20Var;
                                final o7l o7lVar2 = o7lVarF4;
                                final o7l o7lVar3 = o7lVarG2;
                                final o7l o7lVar4 = o7lVarF3;
                                final o7l o7lVar5 = o7lVarP;
                                final ll3 ll3Var5 = ll3Var4;
                                final lly llyVar4 = llyVar3;
                                final boolean z27 = z26;
                                final Function1 function5 = function2;
                                final e2o e2oVar7 = e2oVar3;
                                final j39 j39Var5 = j39Var4;
                                gh5Var.invoke(szr.K(-44346382, wceVar6, new Function2() { // from class: bn6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        o7l bg20Var;
                                        rk5 rk5Var3 = (rk5) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        wce wceVar7 = (wce) rk5Var3;
                                        if (wceVar7.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            x5i x5iVar10 = x5iVar9;
                                            o7l o7lVarI = phw.i(l7l.b, ((fp9) ((nqw) x5iVar10.g).getValue()).b, 0.0f, 2);
                                            byte b4 = b3;
                                            int i18 = i17;
                                            bb20.P0(b4, i18);
                                            ioy ioyVar3 = ioyVar2;
                                            if (b4 != 1 || i18 != Integer.MAX_VALUE) {
                                                o7lVarI = o7lVarI.d(new cnf(ioyVar3, b4, i18));
                                            }
                                            boolean zJ11 = wceVar7.j(x5iVar10);
                                            Object objO18 = wceVar7.o0();
                                            if (zJ11 || objO18 == qk5.a) {
                                                objO18 = new in3(x5iVar10, (byte) 26);
                                                wceVar7.R0(objO18);
                                            }
                                            Function0 function0 = (Function0) objO18;
                                            fly flyVar3 = flyVar2;
                                            lbo lboVar2 = (lbo) ((nqw) flyVar3.f).getValue();
                                            vly vlyVar5 = vlyVar4;
                                            long j6 = vlyVar5.b;
                                            int i19 = tny.c;
                                            int iF = (int) (j6 >> 32);
                                            long j7 = flyVar3.e;
                                            if (iF == ((int) (j7 >> 32)) && (iF = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                                iF = tny.f(j6);
                                            }
                                            flyVar3.e = vlyVar5.b;
                                            uo00 uo00VarA2 = vb20.a(np20Var2, vlyVar5.a);
                                            int i110 = cly.a[lboVar2.ordinal()];
                                            if (i110 == 1) {
                                                bg20Var = new bg20(flyVar3, iF, uo00VarA2, function0);
                                            } else {
                                                if (i110 != 2) {
                                                    k530.a();
                                                    return null;
                                                }
                                                bg20Var = new t0g(flyVar3, iF, uo00VarA2, function0);
                                            }
                                            a930.j(48, szr.K(1412697320, wceVar7, new sz5(llyVar4, x5iVar10, z27, function5, vlyVar5, e2oVar7, j39Var5, i18)), wceVar7, ml6.w(hzg.j(o7lVarI).d(bg20Var).d(o7lVar2).d(o7lVar3).d(new qly(ioyVar3)).d(o7lVar4).d(o7lVar5), ll3Var5));
                                        } else {
                                            wceVar7.w0();
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar6, 6);
                            } else {
                                wceVar6.w0();
                            }
                            return Unit.a;
                        }
                    };
                    wceVar = wceVar5;
                    f(o7lVarV2, llyVar3, szr.K(-814563849, wceVar, function4), wceVar, 384);
                } else {
                    yegVar2 = yegVar;
                }
                z9 = z8;
                vmdVar = vmdVar2;
                if ((i12 & 48) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zJ = z9 | z10 | wceVar3.j(e2oVar) | wceVar3.j(to6Var) | wceVar3.j(ll3Var) | wceVar3.j(llyVar);
                Object objO18 = wceVar3.o0();
                if (zJ) {
                    jmyVar = jmyVar3;
                    yegVar3 = yegVar2;
                    x5iVar = x5iVar6;
                    final e2o e2oVar7 = e2oVar;
                    wceVar2 = wceVar3;
                    obj = new Function1() { // from class: gn6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fny fnyVarH;
                            and andVar = (and) obj2;
                            x5i x5iVar9 = x5iVar;
                            if (x5iVar9.c() == andVar.isFocused()) {
                                return Unit.a;
                            }
                            ((nqw) x5iVar9.f).setValue(Boolean.valueOf(andVar.isFocused()));
                            boolean zC = x5iVar9.c();
                            vly vlyVar4 = vlyVar;
                            e2o e2oVar8 = e2oVar7;
                            if (zC && z2) {
                                cn3.t0(jmyVar, x5iVar9, vlyVar4, yegVar3, e2oVar8);
                            } else {
                                cn3.J(x5iVar9);
                            }
                            if (andVar.isFocused() && (fnyVarH = x5iVar9.h()) != null) {
                                ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar9, (Object) fnyVarH, (Object) e2oVar8, (Continuation) null, (byte) 8), 3);
                            }
                            if (!andVar.isFocused()) {
                                llyVar.d(null);
                            }
                            return Unit.a;
                        }
                    };
                    vlyVar3 = vlyVar;
                    llyVar2 = llyVar;
                    to6Var = to6Var;
                    e2oVar2 = e2oVar7;
                    ll3Var2 = ll3Var;
                    z11 = z2;
                    wceVar2.R0(obj);
                } else {
                    jmyVar = jmyVar3;
                    yegVar3 = yegVar2;
                    x5iVar = x5iVar6;
                    final e2o e2oVar8 = e2oVar;
                    wceVar2 = wceVar3;
                    obj = new Function1() { // from class: gn6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fny fnyVarH;
                            and andVar = (and) obj2;
                            x5i x5iVar9 = x5iVar;
                            if (x5iVar9.c() == andVar.isFocused()) {
                                return Unit.a;
                            }
                            ((nqw) x5iVar9.f).setValue(Boolean.valueOf(andVar.isFocused()));
                            boolean zC = x5iVar9.c();
                            vly vlyVar4 = vlyVar;
                            e2o e2oVar9 = e2oVar8;
                            if (zC && z2) {
                                cn3.t0(jmyVar, x5iVar9, vlyVar4, yegVar3, e2oVar9);
                            } else {
                                cn3.J(x5iVar9);
                            }
                            if (andVar.isFocused() && (fnyVarH = x5iVar9.h()) != null) {
                                ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar9, (Object) fnyVarH, (Object) e2oVar9, (Continuation) null, (byte) 8), 3);
                            }
                            if (!andVar.isFocused()) {
                                llyVar.d(null);
                            }
                            return Unit.a;
                        }
                    };
                    vlyVar3 = vlyVar;
                    llyVar2 = llyVar;
                    to6Var = to6Var;
                    e2oVar2 = e2oVar8;
                    ll3Var2 = ll3Var;
                    z11 = z2;
                    wceVar2.R0(obj);
                }
                l7lVar = l7l.b;
                o7l o7lVarW2 = o41.w(uq50.T(p45.H(l7lVar, vmdVar), (Function1) obj), z11, lglVar);
                uhlVarN0 = al6.N0(Boolean.valueOf(z11), wceVar2);
                to6 to6Var3 = to6Var;
                unit = Unit.a;
                boolean zH5 = wceVar2.h(uhlVarN0) | wceVar2.j(x5iVar) | wceVar2.j(jmyVar) | wceVar2.j(llyVar2);
                if (i10 > 32) {
                    x5iVar2 = x5iVar;
                    if ((r15 & 48) != 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    x5iVar2 = x5iVar;
                    if ((r15 & 48) != 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                z13 = zH5 | z12;
                Object objO19 = wceVar2.o0();
                if (z13) {
                    l7lVar2 = l7lVar;
                    unit2 = unit;
                    x5iVar3 = x5iVar2;
                    kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                    uhlVar = uhlVarN0;
                    wceVar2.R0(kn6Var);
                } else {
                    l7lVar2 = l7lVar;
                    unit2 = unit;
                    x5iVar3 = x5iVar2;
                    kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                    uhlVar = uhlVarN0;
                    wceVar2.R0(kn6Var);
                }
                isg.k(wceVar2, unit2, (Function2) kn6Var);
                x5i x5iVar9 = x5iVar3;
                llyVar3 = llyVar2;
                e2oVar3 = e2oVar2;
                o7l o7lVarO3 = l3j.O(llyVar3, z2, lglVar, x5iVar9, vmdVar, e2oVar3);
                x5iVar4 = x5iVar9;
                final o7l o7lVarG3 = nn1.G(x5iVar4, vlyVar3, e2oVar3);
                boolean zJ11 = wceVar2.j(x5iVar4);
                if (i9 == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zH6 = zJ11 | z14 | wceVar2.h(e430Var) | wceVar2.j(llyVar3);
                if (i13 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zJ2 = zH6 | z15 | wceVar2.j(e2oVar3);
                objO4 = wceVar2.o0();
                if (zJ2) {
                    hn6 hn6Var4 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                    x5iVar4 = x5iVar4;
                    wceVar2.R0(hn6Var4);
                    objO4 = hn6Var4;
                } else {
                    hn6 hn6Var5 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                    x5iVar4 = x5iVar4;
                    wceVar2.R0(hn6Var5);
                    objO4 = hn6Var5;
                }
                final o7l o7lVarF5 = eo1.F(l7lVar2, (Function1) objO4);
                jmyVar2 = jmyVar;
                x5iVar5 = x5iVar4;
                on6 on6Var3 = new on6(uo00Var, vlyVar, x5iVar5, z2, np20Var instanceof lqp, e2oVar3, llyVar3, yegVar, vmdVar);
                if (z2) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final o7l o7lVarF6 = nn1.F(x5iVar5, vlyVar, e2oVar3, wrwVar, z16);
                zJ3 = wceVar2.j(llyVar3);
                objO5 = wceVar2.o0();
                if (zJ3) {
                    objO5 = new in6(llyVar3, (byte) 0);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new in6(llyVar3, (byte) 0);
                    wceVar2.R0(objO5);
                }
                isg.f(llyVar3, (Function1) objO5, wceVar2);
                boolean zJ12 = wceVar2.j(x5iVar5) | wceVar2.j(jmyVar2);
                if (i13 == 4) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zJ12 | z17 | ((i10 <= 32 && wceVar2.h(yegVar)) || (i12 & 48) == 32);
                objO6 = wceVar2.o0();
                if (z18) {
                    ai aiVar4 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                    yegVar4 = yegVar;
                    wceVar2.R0(aiVar4);
                    objO6 = aiVar4;
                } else {
                    ai aiVar5 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                    yegVar4 = yegVar;
                    wceVar2.R0(aiVar5);
                    objO6 = aiVar5;
                }
                isg.f(yegVar4, (Function1) objO6, wceVar2);
                final Function1 dn6VarJ3 = x5iVar5.j();
                if (i2 == 1) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                final int i17 = yegVar4.e;
                final boolean z27 = true;
                o7l o7lVarP4 = e78.p(l7lVar2, new y3e() { // from class: uky
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        wce wceVar6 = (wce) ((rk5) obj3);
                        wceVar6.F0(851809892);
                        Object objO110 = wceVar6.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO110 == pk5Var2) {
                            objO110 = new sny();
                            wceVar6.R0(objO110);
                        }
                        sny snyVar = (sny) objO110;
                        Object objO111 = wceVar6.o0();
                        if (objO111 == pk5Var2) {
                            objO111 = new re8();
                            wceVar6.R0(objO111);
                        }
                        tky tkyVar = new tky(x5iVar5, llyVar3, vlyVar, z27, z19, snyVar, e2oVar3, qa10Var, (re8) objO111, dn6VarJ3, i17);
                        boolean zJ13 = wceVar6.j(tkyVar);
                        Object objO112 = wceVar6.o0();
                        if (zJ13 || objO112 == pk5Var2) {
                            ylx ylxVar = new ylx(1, tkyVar, tky.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 9);
                            wceVar6.R0(ylxVar);
                            objO112 = ylxVar;
                        }
                        o7l o7lVarG4 = e78.G(l7l.b, (Function1) ((dfh) objO112));
                        wceVar6.w(false);
                        return o7lVarG4;
                    }
                });
                i11 = yegVar4.d;
                if (i11 == 7) {
                    z20 = false;
                } else {
                    z20 = true;
                }
                boolean zBooleanValue3 = ((Boolean) uhlVar.getValue()).booleanValue();
                zI = wceVar2.i(z20) | wceVar2.j(t61Var);
                objO7 = wceVar2.o0();
                if (zI) {
                    objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                    wceVar2.R0(objO7);
                } else {
                    objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                    wceVar2.R0(objO7);
                }
                o7l o7lVarR3 = iym.R(zBooleanValue3, z20, (Function0) objO7);
                yl3VarC = cw2.c((yl3) wceVar2.n(cw2.a()), ((vz4) wceVar2.n(cw2.b())).a, e250.G());
                zJ4 = wceVar2.j(x5iVar5) | wceVar2.h(yl3VarC);
                objO8 = wceVar2.o0();
                if (zJ4) {
                    objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                    wceVar2.R0(objO8);
                } else {
                    objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                    wceVar2.R0(objO8);
                }
                o7l o7lVarV3 = k4q.v(eo1.F(e78.p(e78.H(e78.H(hj30.O(o7lVar.d(yg8.z(l7lVar2, (Function1) objO8)), t61Var, x5iVar5, llyVar3).d(o7lVarR3).d(o7lVarW2), new xk6(kmdVar, x5iVar5, (byte) 2)), new xk6(x5iVar5, llyVar3, (byte) 1)).d(o7lVarP4), new gi3((Object) flyVar, z2, (Object) lglVar, (byte) 4)).d(o7lVarO3).d(on6Var3), new dn6(x5iVar5, (byte) 0)), new kjy(llyVar3, to6Var3, (byte) 1));
                if (!z2) {
                }
                if (b2 != 0) {
                    liv livVar3 = aoj.a;
                    o7lVarP = e78.p(l7lVar2, new km3((Object) llyVar3, (byte) 4));
                } else {
                    o7lVarP = l7lVar2;
                }
                wce wceVar6 = wceVar2;
                final j39 j39Var5 = j39Var;
                final ll3 ll3Var5 = ll3Var2;
                final boolean z28 = b2;
                Function2 function5 = new Function2() { // from class: en6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        wce wceVar7 = (wce) rk5Var2;
                        if (wceVar7.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final x5i x5iVar10 = x5iVar5;
                            final ioy ioyVar2 = ioyVar;
                            final int b3 = i3;
                            final int i18 = i2;
                            final fly flyVar2 = flyVar;
                            final vly vlyVar4 = vlyVar;
                            final np20 np20Var2 = np20Var;
                            final o7l o7lVar2 = o7lVarF6;
                            final o7l o7lVar3 = o7lVarG3;
                            final o7l o7lVar4 = o7lVarF5;
                            final o7l o7lVar5 = o7lVarP;
                            final ll3 ll3Var6 = ll3Var5;
                            final lly llyVar4 = llyVar3;
                            final boolean z29 = z28;
                            final Function1 function6 = function2;
                            final e2o e2oVar9 = e2oVar3;
                            final j39 j39Var6 = j39Var5;
                            gh5Var.invoke(szr.K(-44346382, wceVar7, new Function2() { // from class: bn6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    o7l bg20Var;
                                    rk5 rk5Var3 = (rk5) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    wce wceVar8 = (wce) rk5Var3;
                                    if (wceVar8.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        x5i x5iVar11 = x5iVar10;
                                        o7l o7lVarI = phw.i(l7l.b, ((fp9) ((nqw) x5iVar11.g).getValue()).b, 0.0f, 2);
                                        byte b4 = b3;
                                        int i19 = i18;
                                        bb20.P0(b4, i19);
                                        ioy ioyVar3 = ioyVar2;
                                        if (b4 != 1 || i19 != Integer.MAX_VALUE) {
                                            o7lVarI = o7lVarI.d(new cnf(ioyVar3, b4, i19));
                                        }
                                        boolean zJ13 = wceVar8.j(x5iVar11);
                                        Object objO110 = wceVar8.o0();
                                        if (zJ13 || objO110 == qk5.a) {
                                            objO110 = new in3(x5iVar11, (byte) 26);
                                            wceVar8.R0(objO110);
                                        }
                                        Function0 function0 = (Function0) objO110;
                                        fly flyVar3 = flyVar2;
                                        lbo lboVar2 = (lbo) ((nqw) flyVar3.f).getValue();
                                        vly vlyVar5 = vlyVar4;
                                        long j6 = vlyVar5.b;
                                        int i110 = tny.c;
                                        int iF = (int) (j6 >> 32);
                                        long j7 = flyVar3.e;
                                        if (iF == ((int) (j7 >> 32)) && (iF = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                            iF = tny.f(j6);
                                        }
                                        flyVar3.e = vlyVar5.b;
                                        uo00 uo00VarA2 = vb20.a(np20Var2, vlyVar5.a);
                                        int i111 = cly.a[lboVar2.ordinal()];
                                        if (i111 == 1) {
                                            bg20Var = new bg20(flyVar3, iF, uo00VarA2, function0);
                                        } else {
                                            if (i111 != 2) {
                                                k530.a();
                                                return null;
                                            }
                                            bg20Var = new t0g(flyVar3, iF, uo00VarA2, function0);
                                        }
                                        a930.j(48, szr.K(1412697320, wceVar8, new sz5(llyVar4, x5iVar11, z29, function6, vlyVar5, e2oVar9, j39Var6, i19)), wceVar8, ml6.w(hzg.j(o7lVarI).d(bg20Var).d(o7lVar2).d(o7lVar3).d(new qly(ioyVar3)).d(o7lVar4).d(o7lVar5), ll3Var6));
                                    } else {
                                        wceVar8.w0();
                                    }
                                    return Unit.a;
                                }
                            }), wceVar7, 6);
                        } else {
                            wceVar7.w0();
                        }
                        return Unit.a;
                    }
                };
                wceVar = wceVar6;
                f(o7lVarV3, llyVar3, szr.K(-814563849, wceVar, function5), wceVar, 384);
            } else {
                s39VarK.d = new qz9(vf1Var3, j5);
                z3 = true;
            }
            z4 = false;
            if (tnyVar2 == null) {
                qz9 qz9Var3 = (qz9) s39VarK.d;
                qz9Var3.d = -1;
                qz9Var3.e = -1;
                s39Var = s39VarK;
            } else {
                j2 = tnyVar2.a;
                if (tny.c(j2)) {
                    s39Var = s39VarK;
                    ((qz9) s39Var.d).e(tny.f(j2), tny.e(j2));
                } else {
                    s39Var = s39VarK;
                }
            }
            if (z3) {
                qz9 qz9Var4 = (qz9) s39Var.d;
                qz9Var4.d = -1;
                qz9Var4.e = -1;
                vlyVarA = vly.a(vlyVar, null, 0L, 3);
            } else {
                qz9 qz9Var5 = (qz9) s39Var.d;
                qz9Var5.d = -1;
                qz9Var5.e = -1;
                vlyVarA = vly.a(vlyVar, null, 0L, 3);
            }
            vlyVar2 = (vly) s39Var.c;
            s39Var.c = vlyVarA;
            if (pmyVarD != null) {
                pmyVarD.a(vlyVar2, vlyVarA);
            }
            objO0 = wceVar3.o0();
            if (objO0 == pk5Var) {
                objO0 = new qa10();
                wceVar3.R0(objO0);
            }
            qa10Var = (qa10) objO0;
            jH0 = gfj.h0();
            if (qa10Var.e) {
                qa10Var.d = Long.valueOf(jH0);
                qa10Var.a(vlyVar);
            } else {
                l2 = qa10Var.d;
                if (jH0 > (l2 != null ? l2.longValue() : 0L) + 5000) {
                    qa10Var.d = Long.valueOf(jH0);
                    qa10Var.a(vlyVar);
                }
            }
            objO1 = wceVar3.o0();
            if (objO1 == pk5Var) {
                objO1 = isg.y(h.b, wceVar3);
                wceVar3.R0(objO1);
            }
            to6Var = (to6) objO1;
            objO2 = wceVar3.o0();
            if (objO2 == pk5Var) {
                objO2 = ml6.b();
                wceVar3.R0(objO2);
            }
            ll3Var = (ll3) objO2;
            objO3 = wceVar3.o0();
            if (objO3 == pk5Var) {
                objO3 = new lly(qa10Var);
                wceVar3.R0(objO3);
            }
            llyVar = (lly) objO3;
            llyVar.b = e2oVar;
            llyVar.f = np20Var;
            llyVar.c = x5iVar6.j();
            llyVar.d = x5iVar6;
            ((nqw) llyVar.e).setValue(vlyVar);
            llyVar.w = new tny(j5);
            llyVar.h = (tq4) wceVar3.n(lm5.f);
            llyVar.i = to6Var;
            llyVar.k = (kif) wceVar3.n(lm5.l);
            llyVar.l = vmdVar2;
            ((nqw) llyVar.m).setValue(true);
            ((nqw) llyVar.n).setValue(Boolean.valueOf(z2));
            wceVar3.F0(1966756105);
            llyVar.j = qfq.b(jfv.EditableText, ioyVar.a.k, wceVar3, 6);
            wceVar3.C();
            x5iVar6.c();
            boolean zJ13 = wceVar3.j(x5iVar6);
            i9 = i12 & 7168;
            if (i9 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z29 = zJ13 | z5;
            if ((i12 & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zJ14 = z6 | z29 | wceVar3.j(jmyVar3);
            if (i13 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zJ14 | z7;
            i10 = (i12 & SyslogConstants.LOG_ALERT) ^ 48;
            if (i10 > 32) {
                yegVar2 = yegVar;
                if (!wceVar3.h(yegVar2)) {
                    z9 = z8;
                    vmdVar = vmdVar2;
                }
                z10 = true;
                zJ = z9 | z10 | wceVar3.j(e2oVar) | wceVar3.j(to6Var) | wceVar3.j(ll3Var) | wceVar3.j(llyVar);
                Object objO110 = wceVar3.o0();
                if (zJ) {
                    jmyVar = jmyVar3;
                    yegVar3 = yegVar2;
                    x5iVar = x5iVar6;
                    final e2o e2oVar9 = e2oVar;
                    wceVar2 = wceVar3;
                    obj = new Function1() { // from class: gn6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fny fnyVarH;
                            and andVar = (and) obj2;
                            x5i x5iVar10 = x5iVar;
                            if (x5iVar10.c() == andVar.isFocused()) {
                                return Unit.a;
                            }
                            ((nqw) x5iVar10.f).setValue(Boolean.valueOf(andVar.isFocused()));
                            boolean zC = x5iVar10.c();
                            vly vlyVar4 = vlyVar;
                            e2o e2oVar10 = e2oVar9;
                            if (zC && z2) {
                                cn3.t0(jmyVar, x5iVar10, vlyVar4, yegVar3, e2oVar10);
                            } else {
                                cn3.J(x5iVar10);
                            }
                            if (andVar.isFocused() && (fnyVarH = x5iVar10.h()) != null) {
                                ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar10, (Object) fnyVarH, (Object) e2oVar10, (Continuation) null, (byte) 8), 3);
                            }
                            if (!andVar.isFocused()) {
                                llyVar.d(null);
                            }
                            return Unit.a;
                        }
                    };
                    vlyVar3 = vlyVar;
                    llyVar2 = llyVar;
                    to6Var = to6Var;
                    e2oVar2 = e2oVar9;
                    ll3Var2 = ll3Var;
                    z11 = z2;
                    wceVar2.R0(obj);
                } else {
                    jmyVar = jmyVar3;
                    yegVar3 = yegVar2;
                    x5iVar = x5iVar6;
                    final e2o e2oVar10 = e2oVar;
                    wceVar2 = wceVar3;
                    obj = new Function1() { // from class: gn6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fny fnyVarH;
                            and andVar = (and) obj2;
                            x5i x5iVar10 = x5iVar;
                            if (x5iVar10.c() == andVar.isFocused()) {
                                return Unit.a;
                            }
                            ((nqw) x5iVar10.f).setValue(Boolean.valueOf(andVar.isFocused()));
                            boolean zC = x5iVar10.c();
                            vly vlyVar4 = vlyVar;
                            e2o e2oVar11 = e2oVar10;
                            if (zC && z2) {
                                cn3.t0(jmyVar, x5iVar10, vlyVar4, yegVar3, e2oVar11);
                            } else {
                                cn3.J(x5iVar10);
                            }
                            if (andVar.isFocused() && (fnyVarH = x5iVar10.h()) != null) {
                                ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar10, (Object) fnyVarH, (Object) e2oVar11, (Continuation) null, (byte) 8), 3);
                            }
                            if (!andVar.isFocused()) {
                                llyVar.d(null);
                            }
                            return Unit.a;
                        }
                    };
                    vlyVar3 = vlyVar;
                    llyVar2 = llyVar;
                    to6Var = to6Var;
                    e2oVar2 = e2oVar10;
                    ll3Var2 = ll3Var;
                    z11 = z2;
                    wceVar2.R0(obj);
                }
                l7lVar = l7l.b;
                o7l o7lVarW3 = o41.w(uq50.T(p45.H(l7lVar, vmdVar), (Function1) obj), z11, lglVar);
                uhlVarN0 = al6.N0(Boolean.valueOf(z11), wceVar2);
                to6 to6Var4 = to6Var;
                unit = Unit.a;
                boolean zH7 = wceVar2.h(uhlVarN0) | wceVar2.j(x5iVar) | wceVar2.j(jmyVar) | wceVar2.j(llyVar2);
                if (i10 > 32) {
                    x5iVar2 = x5iVar;
                    if ((r15 & 48) != 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    x5iVar2 = x5iVar;
                    if ((r15 & 48) != 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                z13 = zH7 | z12;
                Object objO111 = wceVar2.o0();
                if (z13) {
                    l7lVar2 = l7lVar;
                    unit2 = unit;
                    x5iVar3 = x5iVar2;
                    kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                    uhlVar = uhlVarN0;
                    wceVar2.R0(kn6Var);
                } else {
                    l7lVar2 = l7lVar;
                    unit2 = unit;
                    x5iVar3 = x5iVar2;
                    kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                    uhlVar = uhlVarN0;
                    wceVar2.R0(kn6Var);
                }
                isg.k(wceVar2, unit2, (Function2) kn6Var);
                x5i x5iVar10 = x5iVar3;
                llyVar3 = llyVar2;
                e2oVar3 = e2oVar2;
                o7l o7lVarO4 = l3j.O(llyVar3, z2, lglVar, x5iVar10, vmdVar, e2oVar3);
                x5iVar4 = x5iVar10;
                final o7l o7lVarG4 = nn1.G(x5iVar4, vlyVar3, e2oVar3);
                boolean zJ15 = wceVar2.j(x5iVar4);
                if (i9 == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zH8 = zJ15 | z14 | wceVar2.h(e430Var) | wceVar2.j(llyVar3);
                if (i13 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zJ2 = zH8 | z15 | wceVar2.j(e2oVar3);
                objO4 = wceVar2.o0();
                if (zJ2) {
                    hn6 hn6Var6 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                    x5iVar4 = x5iVar4;
                    wceVar2.R0(hn6Var6);
                    objO4 = hn6Var6;
                } else {
                    hn6 hn6Var7 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                    x5iVar4 = x5iVar4;
                    wceVar2.R0(hn6Var7);
                    objO4 = hn6Var7;
                }
                final o7l o7lVarF7 = eo1.F(l7lVar2, (Function1) objO4);
                jmyVar2 = jmyVar;
                x5iVar5 = x5iVar4;
                on6 on6Var4 = new on6(uo00Var, vlyVar, x5iVar5, z2, np20Var instanceof lqp, e2oVar3, llyVar3, yegVar, vmdVar);
                if (z2) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final o7l o7lVarF8 = nn1.F(x5iVar5, vlyVar, e2oVar3, wrwVar, z16);
                zJ3 = wceVar2.j(llyVar3);
                objO5 = wceVar2.o0();
                if (zJ3) {
                    objO5 = new in6(llyVar3, (byte) 0);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new in6(llyVar3, (byte) 0);
                    wceVar2.R0(objO5);
                }
                isg.f(llyVar3, (Function1) objO5, wceVar2);
                boolean zJ16 = wceVar2.j(x5iVar5) | wceVar2.j(jmyVar2);
                if (i13 == 4) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zJ16 | z17 | ((i10 <= 32 && wceVar2.h(yegVar)) || (i12 & 48) == 32);
                objO6 = wceVar2.o0();
                if (z18) {
                    ai aiVar6 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                    yegVar4 = yegVar;
                    wceVar2.R0(aiVar6);
                    objO6 = aiVar6;
                } else {
                    ai aiVar7 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                    yegVar4 = yegVar;
                    wceVar2.R0(aiVar7);
                    objO6 = aiVar7;
                }
                isg.f(yegVar4, (Function1) objO6, wceVar2);
                final Function1 dn6VarJ4 = x5iVar5.j();
                if (i2 == 1) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                final int i18 = yegVar4.e;
                final boolean z210 = true;
                o7l o7lVarP5 = e78.p(l7lVar2, new y3e() { // from class: uky
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        wce wceVar7 = (wce) ((rk5) obj3);
                        wceVar7.F0(851809892);
                        Object objO112 = wceVar7.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO112 == pk5Var2) {
                            objO112 = new sny();
                            wceVar7.R0(objO112);
                        }
                        sny snyVar = (sny) objO112;
                        Object objO113 = wceVar7.o0();
                        if (objO113 == pk5Var2) {
                            objO113 = new re8();
                            wceVar7.R0(objO113);
                        }
                        tky tkyVar = new tky(x5iVar5, llyVar3, vlyVar, z210, z19, snyVar, e2oVar3, qa10Var, (re8) objO113, dn6VarJ4, i18);
                        boolean zJ17 = wceVar7.j(tkyVar);
                        Object objO114 = wceVar7.o0();
                        if (zJ17 || objO114 == pk5Var2) {
                            ylx ylxVar = new ylx(1, tkyVar, tky.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 9);
                            wceVar7.R0(ylxVar);
                            objO114 = ylxVar;
                        }
                        o7l o7lVarG5 = e78.G(l7l.b, (Function1) ((dfh) objO114));
                        wceVar7.w(false);
                        return o7lVarG5;
                    }
                });
                i11 = yegVar4.d;
                if (i11 == 7) {
                    z20 = false;
                } else {
                    z20 = true;
                }
                boolean zBooleanValue4 = ((Boolean) uhlVar.getValue()).booleanValue();
                zI = wceVar2.i(z20) | wceVar2.j(t61Var);
                objO7 = wceVar2.o0();
                if (zI) {
                    objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                    wceVar2.R0(objO7);
                } else {
                    objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                    wceVar2.R0(objO7);
                }
                o7l o7lVarR4 = iym.R(zBooleanValue4, z20, (Function0) objO7);
                yl3VarC = cw2.c((yl3) wceVar2.n(cw2.a()), ((vz4) wceVar2.n(cw2.b())).a, e250.G());
                zJ4 = wceVar2.j(x5iVar5) | wceVar2.h(yl3VarC);
                objO8 = wceVar2.o0();
                if (zJ4) {
                    objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                    wceVar2.R0(objO8);
                } else {
                    objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                    wceVar2.R0(objO8);
                }
                o7l o7lVarV4 = k4q.v(eo1.F(e78.p(e78.H(e78.H(hj30.O(o7lVar.d(yg8.z(l7lVar2, (Function1) objO8)), t61Var, x5iVar5, llyVar3).d(o7lVarR4).d(o7lVarW3), new xk6(kmdVar, x5iVar5, (byte) 2)), new xk6(x5iVar5, llyVar3, (byte) 1)).d(o7lVarP5), new gi3((Object) flyVar, z2, (Object) lglVar, (byte) 4)).d(o7lVarO4).d(on6Var4), new dn6(x5iVar5, (byte) 0)), new kjy(llyVar3, to6Var4, (byte) 1));
                if (!z2) {
                }
                if (b2 != 0) {
                    liv livVar4 = aoj.a;
                    o7lVarP = e78.p(l7lVar2, new km3((Object) llyVar3, (byte) 4));
                } else {
                    o7lVarP = l7lVar2;
                }
                wce wceVar7 = wceVar2;
                final j39 j39Var6 = j39Var;
                final ll3 ll3Var6 = ll3Var2;
                final boolean z211 = b2;
                Function2 function6 = new Function2() { // from class: en6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        wce wceVar8 = (wce) rk5Var2;
                        if (wceVar8.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final x5i x5iVar11 = x5iVar5;
                            final ioy ioyVar2 = ioyVar;
                            final int b3 = i3;
                            final int i19 = i2;
                            final fly flyVar2 = flyVar;
                            final vly vlyVar4 = vlyVar;
                            final np20 np20Var2 = np20Var;
                            final o7l o7lVar2 = o7lVarF8;
                            final o7l o7lVar3 = o7lVarG4;
                            final o7l o7lVar4 = o7lVarF7;
                            final o7l o7lVar5 = o7lVarP;
                            final ll3 ll3Var7 = ll3Var6;
                            final lly llyVar4 = llyVar3;
                            final boolean z212 = z211;
                            final Function1 function7 = function2;
                            final e2o e2oVar11 = e2oVar3;
                            final j39 j39Var7 = j39Var6;
                            gh5Var.invoke(szr.K(-44346382, wceVar8, new Function2() { // from class: bn6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    o7l bg20Var;
                                    rk5 rk5Var3 = (rk5) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    wce wceVar9 = (wce) rk5Var3;
                                    if (wceVar9.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        x5i x5iVar12 = x5iVar11;
                                        o7l o7lVarI = phw.i(l7l.b, ((fp9) ((nqw) x5iVar12.g).getValue()).b, 0.0f, 2);
                                        byte b4 = b3;
                                        int i110 = i19;
                                        bb20.P0(b4, i110);
                                        ioy ioyVar3 = ioyVar2;
                                        if (b4 != 1 || i110 != Integer.MAX_VALUE) {
                                            o7lVarI = o7lVarI.d(new cnf(ioyVar3, b4, i110));
                                        }
                                        boolean zJ17 = wceVar9.j(x5iVar12);
                                        Object objO112 = wceVar9.o0();
                                        if (zJ17 || objO112 == qk5.a) {
                                            objO112 = new in3(x5iVar12, (byte) 26);
                                            wceVar9.R0(objO112);
                                        }
                                        Function0 function0 = (Function0) objO112;
                                        fly flyVar3 = flyVar2;
                                        lbo lboVar2 = (lbo) ((nqw) flyVar3.f).getValue();
                                        vly vlyVar5 = vlyVar4;
                                        long j6 = vlyVar5.b;
                                        int i111 = tny.c;
                                        int iF = (int) (j6 >> 32);
                                        long j7 = flyVar3.e;
                                        if (iF == ((int) (j7 >> 32)) && (iF = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                            iF = tny.f(j6);
                                        }
                                        flyVar3.e = vlyVar5.b;
                                        uo00 uo00VarA2 = vb20.a(np20Var2, vlyVar5.a);
                                        int i112 = cly.a[lboVar2.ordinal()];
                                        if (i112 == 1) {
                                            bg20Var = new bg20(flyVar3, iF, uo00VarA2, function0);
                                        } else {
                                            if (i112 != 2) {
                                                k530.a();
                                                return null;
                                            }
                                            bg20Var = new t0g(flyVar3, iF, uo00VarA2, function0);
                                        }
                                        a930.j(48, szr.K(1412697320, wceVar9, new sz5(llyVar4, x5iVar12, z212, function7, vlyVar5, e2oVar11, j39Var7, i110)), wceVar9, ml6.w(hzg.j(o7lVarI).d(bg20Var).d(o7lVar2).d(o7lVar3).d(new qly(ioyVar3)).d(o7lVar4).d(o7lVar5), ll3Var7));
                                    } else {
                                        wceVar9.w0();
                                    }
                                    return Unit.a;
                                }
                            }), wceVar8, 6);
                        } else {
                            wceVar8.w0();
                        }
                        return Unit.a;
                    }
                };
                wceVar = wceVar7;
                f(o7lVarV4, llyVar3, szr.K(-814563849, wceVar, function6), wceVar, 384);
            } else {
                yegVar2 = yegVar;
            }
            z9 = z8;
            vmdVar = vmdVar2;
            if ((i12 & 48) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zJ = z9 | z10 | wceVar3.j(e2oVar) | wceVar3.j(to6Var) | wceVar3.j(ll3Var) | wceVar3.j(llyVar);
            Object objO112 = wceVar3.o0();
            if (zJ) {
                jmyVar = jmyVar3;
                yegVar3 = yegVar2;
                x5iVar = x5iVar6;
                final e2o e2oVar11 = e2oVar;
                wceVar2 = wceVar3;
                obj = new Function1() { // from class: gn6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        fny fnyVarH;
                        and andVar = (and) obj2;
                        x5i x5iVar11 = x5iVar;
                        if (x5iVar11.c() == andVar.isFocused()) {
                            return Unit.a;
                        }
                        ((nqw) x5iVar11.f).setValue(Boolean.valueOf(andVar.isFocused()));
                        boolean zC = x5iVar11.c();
                        vly vlyVar4 = vlyVar;
                        e2o e2oVar12 = e2oVar11;
                        if (zC && z2) {
                            cn3.t0(jmyVar, x5iVar11, vlyVar4, yegVar3, e2oVar12);
                        } else {
                            cn3.J(x5iVar11);
                        }
                        if (andVar.isFocused() && (fnyVarH = x5iVar11.h()) != null) {
                            ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar11, (Object) fnyVarH, (Object) e2oVar12, (Continuation) null, (byte) 8), 3);
                        }
                        if (!andVar.isFocused()) {
                            llyVar.d(null);
                        }
                        return Unit.a;
                    }
                };
                vlyVar3 = vlyVar;
                llyVar2 = llyVar;
                to6Var = to6Var;
                e2oVar2 = e2oVar11;
                ll3Var2 = ll3Var;
                z11 = z2;
                wceVar2.R0(obj);
            } else {
                jmyVar = jmyVar3;
                yegVar3 = yegVar2;
                x5iVar = x5iVar6;
                final e2o e2oVar12 = e2oVar;
                wceVar2 = wceVar3;
                obj = new Function1() { // from class: gn6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        fny fnyVarH;
                        and andVar = (and) obj2;
                        x5i x5iVar11 = x5iVar;
                        if (x5iVar11.c() == andVar.isFocused()) {
                            return Unit.a;
                        }
                        ((nqw) x5iVar11.f).setValue(Boolean.valueOf(andVar.isFocused()));
                        boolean zC = x5iVar11.c();
                        vly vlyVar4 = vlyVar;
                        e2o e2oVar13 = e2oVar12;
                        if (zC && z2) {
                            cn3.t0(jmyVar, x5iVar11, vlyVar4, yegVar3, e2oVar13);
                        } else {
                            cn3.J(x5iVar11);
                        }
                        if (andVar.isFocused() && (fnyVarH = x5iVar11.h()) != null) {
                            ln1.f0(to6Var, null, null, new a01((Object) ll3Var, (Object) vlyVar4, (Object) x5iVar11, (Object) fnyVarH, (Object) e2oVar13, (Continuation) null, (byte) 8), 3);
                        }
                        if (!andVar.isFocused()) {
                            llyVar.d(null);
                        }
                        return Unit.a;
                    }
                };
                vlyVar3 = vlyVar;
                llyVar2 = llyVar;
                to6Var = to6Var;
                e2oVar2 = e2oVar12;
                ll3Var2 = ll3Var;
                z11 = z2;
                wceVar2.R0(obj);
            }
            l7lVar = l7l.b;
            o7l o7lVarW4 = o41.w(uq50.T(p45.H(l7lVar, vmdVar), (Function1) obj), z11, lglVar);
            uhlVarN0 = al6.N0(Boolean.valueOf(z11), wceVar2);
            to6 to6Var5 = to6Var;
            unit = Unit.a;
            boolean zH9 = wceVar2.h(uhlVarN0) | wceVar2.j(x5iVar) | wceVar2.j(jmyVar) | wceVar2.j(llyVar2);
            if (i10 > 32) {
                x5iVar2 = x5iVar;
                if ((r15 & 48) != 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            } else {
                x5iVar2 = x5iVar;
                if ((r15 & 48) != 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            z13 = zH9 | z12;
            Object objO113 = wceVar2.o0();
            if (z13) {
                l7lVar2 = l7lVar;
                unit2 = unit;
                x5iVar3 = x5iVar2;
                kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                uhlVar = uhlVarN0;
                wceVar2.R0(kn6Var);
            } else {
                l7lVar2 = l7lVar;
                unit2 = unit;
                x5iVar3 = x5iVar2;
                kn6Var = new kn6(x5iVar3, uhlVarN0, jmyVar, llyVar2, yegVar3, null, (byte) 0);
                uhlVar = uhlVarN0;
                wceVar2.R0(kn6Var);
            }
            isg.k(wceVar2, unit2, (Function2) kn6Var);
            x5i x5iVar11 = x5iVar3;
            llyVar3 = llyVar2;
            e2oVar3 = e2oVar2;
            o7l o7lVarO5 = l3j.O(llyVar3, z2, lglVar, x5iVar11, vmdVar, e2oVar3);
            x5iVar4 = x5iVar11;
            final o7l o7lVarG5 = nn1.G(x5iVar4, vlyVar3, e2oVar3);
            boolean zJ17 = wceVar2.j(x5iVar4);
            if (i9 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean zH10 = zJ17 | z14 | wceVar2.h(e430Var) | wceVar2.j(llyVar3);
            if (i13 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            zJ2 = zH10 | z15 | wceVar2.j(e2oVar3);
            objO4 = wceVar2.o0();
            if (zJ2) {
                hn6 hn6Var8 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                x5iVar4 = x5iVar4;
                wceVar2.R0(hn6Var8);
                objO4 = hn6Var8;
            } else {
                hn6 hn6Var9 = new hn6((byte) 0, x5iVar4, e430Var, llyVar3, vlyVar3, e2oVar3, z2);
                x5iVar4 = x5iVar4;
                wceVar2.R0(hn6Var9);
                objO4 = hn6Var9;
            }
            final o7l o7lVarF9 = eo1.F(l7lVar2, (Function1) objO4);
            jmyVar2 = jmyVar;
            x5iVar5 = x5iVar4;
            on6 on6Var5 = new on6(uo00Var, vlyVar, x5iVar5, z2, np20Var instanceof lqp, e2oVar3, llyVar3, yegVar, vmdVar);
            if (z2) {
                z16 = false;
            } else {
                z16 = false;
            }
            final o7l o7lVarF10 = nn1.F(x5iVar5, vlyVar, e2oVar3, wrwVar, z16);
            zJ3 = wceVar2.j(llyVar3);
            objO5 = wceVar2.o0();
            if (zJ3) {
                objO5 = new in6(llyVar3, (byte) 0);
                wceVar2.R0(objO5);
            } else {
                objO5 = new in6(llyVar3, (byte) 0);
                wceVar2.R0(objO5);
            }
            isg.f(llyVar3, (Function1) objO5, wceVar2);
            boolean zJ18 = wceVar2.j(x5iVar5) | wceVar2.j(jmyVar2);
            if (i13 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zJ18 | z17 | ((i10 <= 32 && wceVar2.h(yegVar)) || (i12 & 48) == 32);
            objO6 = wceVar2.o0();
            if (z18) {
                ai aiVar8 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                yegVar4 = yegVar;
                wceVar2.R0(aiVar8);
                objO6 = aiVar8;
            } else {
                ai aiVar9 = new ai((Object) x5iVar5, (Object) jmyVar2, (Object) vlyVar, (Object) yegVar, (byte) 8);
                yegVar4 = yegVar;
                wceVar2.R0(aiVar9);
                objO6 = aiVar9;
            }
            isg.f(yegVar4, (Function1) objO6, wceVar2);
            final Function1 dn6VarJ5 = x5iVar5.j();
            if (i2 == 1) {
                z19 = true;
            } else {
                z19 = false;
            }
            final int i19 = yegVar4.e;
            final boolean z212 = true;
            o7l o7lVarP6 = e78.p(l7lVar2, new y3e() { // from class: uky
                @Override // defpackage.y3e
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    wce wceVar8 = (wce) ((rk5) obj3);
                    wceVar8.F0(851809892);
                    Object objO114 = wceVar8.o0();
                    pk5 pk5Var2 = qk5.a;
                    if (objO114 == pk5Var2) {
                        objO114 = new sny();
                        wceVar8.R0(objO114);
                    }
                    sny snyVar = (sny) objO114;
                    Object objO115 = wceVar8.o0();
                    if (objO115 == pk5Var2) {
                        objO115 = new re8();
                        wceVar8.R0(objO115);
                    }
                    tky tkyVar = new tky(x5iVar5, llyVar3, vlyVar, z212, z19, snyVar, e2oVar3, qa10Var, (re8) objO115, dn6VarJ5, i19);
                    boolean zJ19 = wceVar8.j(tkyVar);
                    Object objO116 = wceVar8.o0();
                    if (zJ19 || objO116 == pk5Var2) {
                        ylx ylxVar = new ylx(1, tkyVar, tky.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 9);
                        wceVar8.R0(ylxVar);
                        objO116 = ylxVar;
                    }
                    o7l o7lVarG6 = e78.G(l7l.b, (Function1) ((dfh) objO116));
                    wceVar8.w(false);
                    return o7lVarG6;
                }
            });
            i11 = yegVar4.d;
            if (i11 == 7) {
                z20 = false;
            } else {
                z20 = true;
            }
            boolean zBooleanValue5 = ((Boolean) uhlVar.getValue()).booleanValue();
            zI = wceVar2.i(z20) | wceVar2.j(t61Var);
            objO7 = wceVar2.o0();
            if (zI) {
                objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                wceVar2.R0(objO7);
            } else {
                objO7 = new ru5(z20, (Object) t61Var, (byte) 2);
                wceVar2.R0(objO7);
            }
            o7l o7lVarR5 = iym.R(zBooleanValue5, z20, (Function0) objO7);
            yl3VarC = cw2.c((yl3) wceVar2.n(cw2.a()), ((vz4) wceVar2.n(cw2.b())).a, e250.G());
            zJ4 = wceVar2.j(x5iVar5) | wceVar2.h(yl3VarC);
            objO8 = wceVar2.o0();
            if (zJ4) {
                objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                wceVar2.R0(objO8);
            } else {
                objO8 = new nb4((Object) x5iVar5, (Object) yl3VarC, (byte) 21);
                wceVar2.R0(objO8);
            }
            o7l o7lVarV5 = k4q.v(eo1.F(e78.p(e78.H(e78.H(hj30.O(o7lVar.d(yg8.z(l7lVar2, (Function1) objO8)), t61Var, x5iVar5, llyVar3).d(o7lVarR5).d(o7lVarW4), new xk6(kmdVar, x5iVar5, (byte) 2)), new xk6(x5iVar5, llyVar3, (byte) 1)).d(o7lVarP6), new gi3((Object) flyVar, z2, (Object) lglVar, (byte) 4)).d(o7lVarO5).d(on6Var5), new dn6(x5iVar5, (byte) 0)), new kjy(llyVar3, to6Var5, (byte) 1));
            if (!z2) {
            }
            if (b2 != 0) {
                liv livVar5 = aoj.a;
                o7lVarP = e78.p(l7lVar2, new km3((Object) llyVar3, (byte) 4));
            } else {
                o7lVarP = l7lVar2;
            }
            wce wceVar8 = wceVar2;
            final j39 j39Var7 = j39Var;
            final ll3 ll3Var7 = ll3Var2;
            final boolean z213 = b2;
            Function2 function7 = new Function2() { // from class: en6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    wce wceVar9 = (wce) rk5Var2;
                    if (wceVar9.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final x5i x5iVar12 = x5iVar5;
                        final ioy ioyVar2 = ioyVar;
                        final int b3 = i3;
                        final int i110 = i2;
                        final fly flyVar2 = flyVar;
                        final vly vlyVar4 = vlyVar;
                        final np20 np20Var2 = np20Var;
                        final o7l o7lVar2 = o7lVarF10;
                        final o7l o7lVar3 = o7lVarG5;
                        final o7l o7lVar4 = o7lVarF9;
                        final o7l o7lVar5 = o7lVarP;
                        final ll3 ll3Var8 = ll3Var7;
                        final lly llyVar4 = llyVar3;
                        final boolean z214 = z213;
                        final Function1 function8 = function2;
                        final e2o e2oVar13 = e2oVar3;
                        final j39 j39Var8 = j39Var7;
                        gh5Var.invoke(szr.K(-44346382, wceVar9, new Function2() { // from class: bn6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                o7l bg20Var;
                                rk5 rk5Var3 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                wce wceVar10 = (wce) rk5Var3;
                                if (wceVar10.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    x5i x5iVar13 = x5iVar12;
                                    o7l o7lVarI = phw.i(l7l.b, ((fp9) ((nqw) x5iVar13.g).getValue()).b, 0.0f, 2);
                                    byte b4 = b3;
                                    int i111 = i110;
                                    bb20.P0(b4, i111);
                                    ioy ioyVar3 = ioyVar2;
                                    if (b4 != 1 || i111 != Integer.MAX_VALUE) {
                                        o7lVarI = o7lVarI.d(new cnf(ioyVar3, b4, i111));
                                    }
                                    boolean zJ19 = wceVar10.j(x5iVar13);
                                    Object objO114 = wceVar10.o0();
                                    if (zJ19 || objO114 == qk5.a) {
                                        objO114 = new in3(x5iVar13, (byte) 26);
                                        wceVar10.R0(objO114);
                                    }
                                    Function0 function0 = (Function0) objO114;
                                    fly flyVar3 = flyVar2;
                                    lbo lboVar2 = (lbo) ((nqw) flyVar3.f).getValue();
                                    vly vlyVar5 = vlyVar4;
                                    long j6 = vlyVar5.b;
                                    int i112 = tny.c;
                                    int iF = (int) (j6 >> 32);
                                    long j7 = flyVar3.e;
                                    if (iF == ((int) (j7 >> 32)) && (iF = (int) (j6 & 4294967295L)) == ((int) (j7 & 4294967295L))) {
                                        iF = tny.f(j6);
                                    }
                                    flyVar3.e = vlyVar5.b;
                                    uo00 uo00VarA2 = vb20.a(np20Var2, vlyVar5.a);
                                    int i113 = cly.a[lboVar2.ordinal()];
                                    if (i113 == 1) {
                                        bg20Var = new bg20(flyVar3, iF, uo00VarA2, function0);
                                    } else {
                                        if (i113 != 2) {
                                            k530.a();
                                            return null;
                                        }
                                        bg20Var = new t0g(flyVar3, iF, uo00VarA2, function0);
                                    }
                                    a930.j(48, szr.K(1412697320, wceVar10, new sz5(llyVar4, x5iVar13, z214, function8, vlyVar5, e2oVar13, j39Var8, i111)), wceVar10, ml6.w(hzg.j(o7lVarI).d(bg20Var).d(o7lVar2).d(o7lVar3).d(new qly(ioyVar3)).d(o7lVar4).d(o7lVar5), ll3Var8));
                                } else {
                                    wceVar10.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar9, 6);
                    } else {
                        wceVar9.w0();
                    }
                    return Unit.a;
                }
            };
            wceVar = wceVar8;
            f(o7lVarV5, llyVar3, szr.K(-814563849, wceVar, function7), wceVar, 384);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: fn6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    int iI1 = p45.i0(i5);
                    cn3.e(vlyVar, function1, o7lVar, ioyVar, np20Var, function2, lglVar, wrwVar, z, i2, i3, yegVar, dihVar, z2, gh5Var, (rk5) obj2, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static boolean e0() {
        String country = Locale.getDefault().getCountry();
        country.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = country.toUpperCase(locale);
        upperCase.getClass();
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 2438) {
            return !upperCase.equals("LR");
        }
        if (iHashCode != 2464) {
            return (iHashCode == 2718 && upperCase.equals("US")) ? false : true;
        }
        return !upperCase.equals("MM");
    }

    public static final void f(o7l o7lVar, lly llyVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2036174316);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2 | (wceVar.j(llyVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, true);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            eg4.d(llyVar, gh5Var, wceVar, (i3 >> 3) & 126);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq3(o7lVar, llyVar, gh5Var, i2, (byte) 1);
        }
    }

    public static boolean f0(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (k == null) {
            k = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return y0(context) && szr.B();
    }

    public static final n39 g(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        zqd zqdVarA = ard.a(f2);
        if (zqdVarA == null) {
            zqdVarA = new qci(f2);
        }
        return new n39(f3, f2, zqdVarA);
    }

    public static final s3 g0(Object[] objArr) {
        objArr.getClass();
        return new s3(objArr);
    }

    public static n7h h() {
        return new n7h(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object h0(nw3 nw3Var, yk6 yk6Var) {
        cfd cfdVar;
        els elsVar;
        pq8 pq8Var = o41.c;
        if (yk6Var instanceof cfd) {
            cfdVar = (cfd) yk6Var;
            int i2 = cfdVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                cfdVar.j = i2 - Level.ALL_INT;
            } else {
                cfdVar = new cfd(yk6Var);
            }
        } else {
            cfdVar = new cfd(yk6Var);
        }
        Object obj = cfdVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = cfdVar.j;
        if (i3 == 0) {
            els elsVarC = d6e.c(obj);
            elsVarC.b = pq8Var;
            add ofbVar = new ofb(elsVarC, (byte) 4);
            cfdVar.h = elsVarC;
            cfdVar.j = 1;
            if (nw3Var.collect(ofbVar, cfdVar) == obj2) {
                return obj2;
            }
            elsVar = elsVarC;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = cfdVar.h;
            hzg.W(obj);
        }
        Object obj3 = elsVar.b;
        if (obj3 != pq8Var) {
            return obj3;
        }
        wg3.r("Expected at least one element");
        return null;
    }

    public static final a52 i(egh eghVar) {
        eghVar.getClass();
        return new a52(eghVar, (byte) 0);
    }

    public static void i0(String str, String str2, Throwable th, List list) {
        if (r0(th)) {
            try {
                str2 = str2 + " - " + ((String) list.stream().map(new wc2((byte) 7)).collect(Collectors.joining(",")));
            } catch (Exception unused) {
            }
            y.b(str, str2, th);
        }
    }

    public static final ydi j(egh eghVar, egh eghVar2) {
        eghVar.getClass();
        eghVar2.getClass();
        return new ydi(eghVar, eghVar2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:101:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void j0(Intent intent) {
        int iIntValue;
        Object[] objArr;
        long j2;
        a3d a3dVarC;
        t3d t3dVar;
        String str;
        String str2;
        String[] strArrSplit;
        String str3;
        if (s0(intent)) {
            k0(intent.getExtras(), "_nr");
        }
        int i2 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : G()) {
            x1l x1lVar = x1l.MESSAGE_DELIVERED;
            sq00 transportFactory = FirebaseMessaging.getTransportFactory();
            if (transportFactory == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            byte b2 = 10;
            a2l a2lVarA = null;
            str = null;
            String str4 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                w1l w1lVarA = a2l.a();
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else if (obj instanceof String) {
                    try {
                        iIntValue = Integer.parseInt((String) obj);
                    } catch (NumberFormatException unused) {
                        Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                w1lVarA.n(iIntValue);
                w1lVarA.e(x1lVar);
                String string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    try {
                        a3d a3dVarC2 = a3d.c();
                        try {
                            Object obj2 = m3d.l;
                            string = (String) Tasks.await(((m3d) a3dVarC2.b(n3d.class)).c());
                        } catch (InterruptedException e2) {
                            e = e2;
                            i1f.q(e);
                            return;
                        }
                    } catch (InterruptedException | ExecutionException e3) {
                        e = e3;
                    }
                }
                w1lVarA.f(string);
                a3d a3dVarC3 = a3d.c();
                a3dVarC3.a();
                w1lVarA.i(a3dVarC3.a.getPackageName());
                w1lVarA.l(z1l.ANDROID);
                w1lVarA.h(hpk.C(extras) ? y1l.DISPLAY_NOTIFICATION : y1l.DATA_MESSAGE);
                String string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i2 = 5;
                } else if (objArr == 1) {
                    i2 = 10;
                }
                w1lVarA.j(i2);
                String string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    w1lVarA.g(string3);
                }
                String string4 = extras.getString("from");
                if (string4 != null && string4.startsWith("/topics/")) {
                    str4 = string4;
                }
                if (str4 != null) {
                    w1lVarA.m(str4);
                }
                String string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    w1lVarA.c(string5);
                }
                String string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    w1lVarA.b(string6);
                }
                String string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    w1lVarA.d(string7);
                }
                if (extras.containsKey("google.c.sender.id")) {
                    try {
                        j2 = Long.parseLong(extras.getString("google.c.sender.id"));
                    } catch (NumberFormatException e4) {
                        Log.w("FirebaseMessaging", "error parsing project number", e4);
                        a3dVarC = a3d.c();
                        t3dVar = a3dVarC.c;
                        a3dVarC.a();
                        str = t3dVar.e;
                        if (str != null) {
                            try {
                                j2 = Long.parseLong(str);
                            } catch (NumberFormatException e5) {
                                Log.w("FirebaseMessaging", "error parsing sender ID", e5);
                                a3dVarC.a();
                                str2 = t3dVar.b;
                                if (str2.startsWith("1:")) {
                                    strArrSplit = str2.split(ServerSentEventKt.COLON);
                                    if (strArrSplit.length < 2) {
                                        j2 = 0;
                                    } else {
                                        str3 = strArrSplit[1];
                                        if (str3.isEmpty()) {
                                            j2 = 0;
                                        } else {
                                            try {
                                                j2 = Long.parseLong(str3);
                                            } catch (NumberFormatException e6) {
                                                Log.w("FirebaseMessaging", "error parsing app ID", e6);
                                                j2 = 0;
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        j2 = Long.parseLong(str2);
                                    } catch (NumberFormatException e7) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e7);
                                        j2 = 0;
                                    }
                                }
                            }
                        } else {
                            a3dVarC.a();
                            str2 = t3dVar.b;
                            if (str2.startsWith("1:")) {
                                j2 = Long.parseLong(str2);
                            } else {
                                strArrSplit = str2.split(ServerSentEventKt.COLON);
                                if (strArrSplit.length < 2) {
                                    j2 = 0;
                                } else {
                                    str3 = strArrSplit[1];
                                    if (str3.isEmpty()) {
                                        j2 = 0;
                                    } else {
                                        j2 = Long.parseLong(str3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    a3dVarC = a3d.c();
                    t3dVar = a3dVarC.c;
                    a3dVarC.a();
                    str = t3dVar.e;
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    } else {
                        a3dVarC.a();
                        str2 = t3dVar.b;
                        if (str2.startsWith("1:")) {
                            j2 = Long.parseLong(str2);
                        } else {
                            strArrSplit = str2.split(ServerSentEventKt.COLON);
                            if (strArrSplit.length < 2) {
                                j2 = 0;
                            } else {
                                str3 = strArrSplit[1];
                                if (str3.isEmpty()) {
                                    j2 = 0;
                                } else {
                                    j2 = Long.parseLong(str3);
                                }
                            }
                        }
                    }
                }
                if (j2 > 0) {
                    w1lVarA.k(j2);
                }
                a2lVarA = w1lVarA.a();
            }
            if (a2lVarA == null) {
                return;
            }
            try {
                mu2 mu2Var = new mu2(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                g7 g7VarA = ((tq00) transportFactory).a("FCM_CLIENT_EVENT_LOGGING", new zaa("proto"), new rqk(b2));
                j3h j3hVarA = b2l.a();
                j3hVarA.B(a2lVarA);
                g7VarA.r(new ws2(j3hVarA.i(), n5r.DEFAULT, mu2Var), new qfu((byte) 23));
            } catch (RuntimeException e8) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e8);
            }
        }
    }

    public static final void k(lly llyVar, boolean z, rk5 rk5Var, int i2) {
        fny fnyVarH;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(626339208);
        int i3 = (wceVar.j(llyVar) ? 4 : 2) | i2 | (wceVar.i(z) ? 32 : 16);
        byte b2 = 0;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(1530097388);
            x5i x5iVar = llyVar.d;
            eny enyVar = null;
            if (x5iVar != null && (fnyVarH = x5iVar.h()) != null) {
                eny enyVar2 = fnyVarH.a;
                x5i x5iVar2 = llyVar.d;
                if (!(x5iVar2 != null ? x5iVar2.t() : true)) {
                    enyVar = enyVar2;
                }
            }
            if (enyVar == null) {
                wceVar.F0(1530097387);
                wceVar.C();
            } else {
                wceVar.F0(1530097388);
                if (tny.c(llyVar.l().b)) {
                    wceVar.F0(2110860558);
                    wceVar.C();
                } else {
                    wceVar.F0(2109807302);
                    int iE = llyVar.b.e((int) (llyVar.l().b >> 32));
                    int iE2 = llyVar.b.e((int) (llyVar.l().b & 4294967295L));
                    fat fatVarA = enyVar.a(iE);
                    fat fatVarA2 = enyVar.a(Math.max(iE2 - 1, 0));
                    x5i x5iVar3 = llyVar.d;
                    if (x5iVar3 == null || !x5iVar3.p()) {
                        wceVar.F0(2110490542);
                        wceVar.C();
                    } else {
                        wceVar.F0(2110225306);
                        ga20.a(true, fatVarA, llyVar, wceVar, ((i3 << 6) & 896) | 6);
                        wceVar.C();
                    }
                    x5i x5iVar4 = llyVar.d;
                    if (x5iVar4 == null || !x5iVar4.o()) {
                        wceVar.F0(2110838734);
                        wceVar.C();
                    } else {
                        wceVar.F0(2110574459);
                        ga20.a(false, fatVarA2, llyVar, wceVar, ((i3 << 6) & 896) | 6);
                        wceVar.C();
                    }
                    wceVar.C();
                }
                x5i x5iVar5 = llyVar.d;
                if (x5iVar5 != null) {
                    if (!Intrinsics.f(llyVar.u.a.c, llyVar.l().a.c)) {
                        x5iVar5.A(false);
                    }
                    if (x5iVar5.c()) {
                        if (x5iVar5.n()) {
                            llyVar.s();
                        } else {
                            llyVar.m();
                        }
                    }
                    Unit unit = Unit.a;
                }
                wceVar.C();
            }
            wceVar.C();
        } else {
            wceVar.F0(1989076778);
            wceVar.C();
            llyVar.m();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cn6(llyVar, z, i2, b2);
        }
    }

    public static void k0(Bundle bundle, String str) {
        try {
            a3d.c();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString(onh.MAP_MARKER_TYPE, string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e2);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e3) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e3);
                }
            }
            String str2 = hpk.C(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            ic0 ic0Var = (ic0) a3d.c().b(ic0.class);
            if (ic0Var != null) {
                ((lc0) ic0Var).a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static final void l(lly llyVar, rk5 rk5Var, int i2) {
        vf1 vf1VarK;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1436003720);
        byte b2 = 2;
        int i3 = (wceVar.j(llyVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            x5i x5iVar = llyVar.d;
            if (x5iVar == null || !x5iVar.m() || (vf1VarK = llyVar.k()) == null || vf1VarK.c.length() <= 0) {
                wceVar.F0(-2111042550);
                wceVar.C();
            } else {
                wceVar.F0(-2112351432);
                boolean zH = wceVar.h(llyVar);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new ily(llyVar);
                    wceVar.R0(objO0);
                }
                aky akyVar = (aky) objO0;
                j39 j39Var = (j39) wceVar.n(lm5.h);
                e2o e2oVar = llyVar.b;
                long j2 = llyVar.l().b;
                int i4 = tny.c;
                int iE = e2oVar.e((int) (j2 >> 32));
                x5i x5iVar2 = llyVar.d;
                fny fnyVarH = x5iVar2 != null ? x5iVar2.h() : null;
                fnyVarH.getClass();
                eny enyVar = fnyVarH.a;
                zis zisVarC = enyVar.c(ixr.d(iE, 0, enyVar.a.a.c.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((j39Var.x0(2.0f) / 2.0f) + zisVarC.a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(zisVarC.d)));
                boolean zG = wceVar.g(jFloatToRawIntBits);
                Object objO1 = wceVar.o0();
                if (zG || objO1 == pk5Var) {
                    objO1 = new mn6(jFloatToRawIntBits);
                    wceVar.R0(objO1);
                }
                g2o g2oVar = (g2o) objO1;
                boolean zJ = wceVar.j(akyVar) | wceVar.j(llyVar);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new y03(akyVar, llyVar, b2);
                    wceVar.R0(objO2);
                }
                o7l o7lVarA = owx.a(l7l.b, akyVar, (PointerInputEventHandler) objO2);
                boolean zG2 = wceVar.g(jFloatToRawIntBits);
                Object objO3 = wceVar.o0();
                if (zG2 || objO3 == pk5Var) {
                    objO3 = new n9(jFloatToRawIntBits, (byte) 8);
                    wceVar.R0(objO3);
                }
                g51.a(g2oVar, yhv.c(o7lVarA, false, (Function1) objO3), 0L, wceVar, 0);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(llyVar, i2, (byte) 27);
        }
    }

    public static final boolean l0(SnapshotStateList snapshotStateList, Function1 function1) {
        int iD;
        d5 d5VarC;
        Object objInvoke;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (j) {
                g6x g6xVar = snapshotStateList.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            g3q g3qVarN = d5VarC.n();
            objInvoke = function1.invoke(g3qVarN);
            d5 d5VarK = g3qVarN.k();
            if (Intrinsics.f(d5VarK, d5VarC)) {
                break;
            }
            g6x g6xVar3 = snapshotStateList.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = w((g6x) cqw.w(g6xVar3, snapshotStateList, wpwVarH), iD, d5VarK, true);
            }
            cqw.l(wpwVarH, snapshotStateList);
        } while (!zW);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static final void m(Style style, String str, int i2, Resources resources) {
        Bitmap bitmap;
        str.getClass();
        resources.getClass();
        if (style.getStyleImage(str) != null) {
            return;
        }
        Drawable drawable = resources.getDrawable(i2);
        drawable.getClass();
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
            bitmap.getClass();
        } else {
            Canvas canvas = new Canvas();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            canvas.setBitmap(bitmapCreateBitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        style.addImage(str, bitmap, false);
    }

    public static final void m0(x5i x5iVar, vly vlyVar, e2o e2oVar) {
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            fny fnyVarH = x5iVar.h();
            if (fnyVarH == null) {
                return;
            }
            pmy pmyVarD = x5iVar.d();
            if (pmyVarD == null) {
                return;
            }
            guh guhVarG = x5iVar.g();
            if (guhVarG == null) {
                return;
            }
            szr.G(vlyVar, x5iVar.q(), fnyVarH.a, guhVarG, pmyVarD, x5iVar.c(), e2oVar);
            Unit unit = Unit.a;
        } finally {
            eo1.H(wpwVarV, wpwVarC, function1E);
        }
    }

    public static final void n(Style style, String str, int i2, Resources resources, ms9 ms9Var) {
        Bitmap bitmapZ;
        style.getClass();
        str.getClass();
        resources.getClass();
        ms9Var.getClass();
        if (style.getStyleImage(str) != null) {
            return;
        }
        Drawable drawable = resources.getDrawable(i2, null);
        if (drawable == null) {
            k530.l(fbu.f(i2, "Unable to load resource "));
            return;
        }
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            bitmap.getClass();
            bitmapZ = szr.z(bitmap, ms9Var);
        } else {
            Canvas canvas = new Canvas();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            canvas.setBitmap(bitmapCreateBitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
            try {
                try {
                    bitmapZ = szr.z(bitmapCreateBitmap, ms9Var);
                    bitmapCreateBitmap.recycle();
                } catch (Exception e2) {
                    y.b("DrawableUtil", String.format(Locale.US, "getBitmapDescriptorForDrawableResource failed - %d - %s - %s", Arrays.copyOf(new Object[]{Integer.valueOf(i2), resources, drawable}, 3)), e2);
                    throw new IllegalArgumentException("Unable to convert resource " + i2 + " to BitmapDescriptor");
                }
            } catch (Throwable th) {
                bitmapCreateBitmap.recycle();
                throw th;
            }
        }
        style.addImage(str, bitmapZ, false);
    }

    public static final o7l n0(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new a7o(function1));
    }

    public static final b2p o0(int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
        TypedValue typedValueB = ((vat) wceVar.n(AndroidCompositionLocals_androidKt.e)).b(resources, i2);
        CharSequence charSequence = typedValueB.string;
        boolean z = true;
        if (charSequence != null && StringsKt.O(charSequence, ".xml")) {
            wceVar.F0(-1771798434);
            Resources.Theme theme = context.getTheme();
            int i4 = typedValueB.changingConfigurations;
            ueg uegVar = (ueg) wceVar.n(AndroidCompositionLocals_androidKt.d);
            teg tegVar = new teg(theme, i2);
            WeakReference weakReference = (WeakReference) uegVar.a.get(tegVar);
            seg segVarE = weakReference != null ? (seg) weakReference.get() : null;
            if (segVarE == null) {
                XmlResourceParser xml = resources.getXml(i2);
                go00.d(xml);
                if (!Intrinsics.f(xml.getName(), "vector")) {
                    k530.l("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                    return null;
                }
                segVarE = qpy.e(theme, resources, xml, i4);
                uegVar.a.put(tegVar, new WeakReference(segVarE));
            }
            sd20 sd20VarC = lpy.c(segVarE.a, wceVar);
            wceVar.C();
            return sd20VarC;
        }
        wceVar.F0(-1771643000);
        Resources.Theme theme2 = context.getTheme();
        boolean zH = wceVar.h(charSequence);
        if ((((i3 & 14) ^ 6) <= 4 || !wceVar.f(i2)) && (i3 & 6) != 4) {
            z = false;
        }
        boolean zH2 = zH | z | wceVar.h(theme2);
        Object objO0 = wceVar.o0();
        if (zH2 || objO0 == qk5.a) {
            try {
                objO0 = zi3.I(resources, i2);
                wceVar.R0(objO0);
            } catch (Exception e2) {
                throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e2);
            }
        }
        l61 l61Var = (l61) objO0;
        wc3 wc3Var = new wc3(l61Var, (((long) l61Var.a.getWidth()) << 32) | (((long) l61Var.a.getHeight()) & 4294967295L));
        wceVar.C();
        return wc3Var;
    }

    public static final Object p(float f2, float f3, float f4, te1 te1Var, Function2 function2, yk6 yk6Var) {
        o210 o210Var = szr.e;
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        Float f7 = new Float(f4);
        Function1 function1 = o210Var.a;
        af1 af1VarC = (af1) function1.invoke(f7);
        if (af1VarC == null) {
            af1VarC = ((af1) function1.invoke(f5)).c();
        }
        af1 af1Var = af1VarC;
        Object objQ = q(new ue1(o210Var, f5, af1Var, 56), new aey(te1Var, o210Var, f5, f6, af1Var), Long.MIN_VALUE, new mq9(function2, (byte) 26), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objQ != vo6Var) {
            objQ = Unit.a;
        }
        return objQ == vo6Var ? objQ : Unit.a;
    }

    public static vf3 p0(Function2 function2) {
        h hVar = h.b;
        hVar.getClass();
        return new vf3(new ueu(hVar, function2), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object q(ue1 ue1Var, be1 be1Var, long j2, final Function1 function1, yk6 yk6Var) {
        iwx iwxVar;
        final els elsVar;
        final ue1 ue1Var2;
        ue1 ue1Var3;
        els elsVar2;
        Object objJ;
        Function1 function2;
        se1 se1Var;
        se1 se1Var2;
        Object objJ2;
        final be1 be1Var2 = be1Var;
        if (yk6Var instanceof iwx) {
            iwxVar = (iwx) yk6Var;
            int i2 = iwxVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                iwxVar.m = i2 - Level.ALL_INT;
            } else {
                iwxVar = new iwx(yk6Var);
            }
        } else {
            iwxVar = new iwx(yk6Var);
        }
        iwx iwxVar2 = iwxVar;
        Object obj = iwxVar2.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = iwxVar2.m;
        byte b2 = 3;
        if (i3 == 0) {
            hzg.W(obj);
            final Object objG = be1Var2.g(0L);
            final af1 af1VarC = be1Var2.c(0L);
            elsVar = new els();
            if (j2 == Long.MIN_VALUE) {
                try {
                    final float fS = S(iwxVar2.getContext());
                    ue1Var2 = ue1Var;
                    try {
                        Function1 function3 = new Function1() { // from class: gwx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                long jLongValue = ((Long) obj2).longValue();
                                be1 be1Var3 = be1Var2;
                                o210 o210VarF = be1Var3.f();
                                Object objH = be1Var3.h();
                                ue1 ue1Var4 = ue1Var2;
                                se1 se1Var3 = new se1(objG, o210VarF, af1VarC, jLongValue, objH, jLongValue, new h0x(ue1Var4, (byte) 3));
                                cn3.H(se1Var3, jLongValue, fS, be1Var3, ue1Var4, function1);
                                elsVar.b = se1Var3;
                                return Unit.a;
                            }
                        };
                        elsVar2 = elsVar;
                        try {
                            iwxVar2.h = ue1Var2;
                            iwxVar2.i = be1Var2;
                            iwxVar2.j = function1;
                            iwxVar2.k = elsVar2;
                            iwxVar2.m = 1;
                            if (be1Var2.b()) {
                                objJ = e78.a0(function3, iwxVar2);
                            } else {
                                objJ = isg.F(iwxVar2.getContext()).j(new fq8(function3, b2), iwxVar2);
                            }
                            if (objJ != vo6Var) {
                                ue1Var3 = ue1Var2;
                                function2 = function1;
                                elsVar = elsVar2;
                            }
                            return vo6Var;
                        } catch (CancellationException e2) {
                            e = e2;
                            ue1Var3 = ue1Var2;
                            elsVar = elsVar2;
                            se1Var = (se1) elsVar.b;
                            if (se1Var != null) {
                                ((nqw) se1Var.i).setValue(Boolean.FALSE);
                            }
                            se1Var2 = (se1) elsVar.b;
                            if (se1Var2 != null) {
                                ue1Var3.g = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        ue1Var3 = ue1Var2;
                        se1Var = (se1) elsVar.b;
                        if (se1Var != null) {
                            ((nqw) se1Var.i).setValue(Boolean.FALSE);
                        }
                        se1Var2 = (se1) elsVar.b;
                        if (se1Var2 != null) {
                            ue1Var3.g = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    ue1Var2 = ue1Var;
                }
            } else {
                elsVar2 = elsVar;
                try {
                    se1 se1Var3 = new se1(objG, be1Var2.f(), af1VarC, j2, be1Var2.h(), j2, new de1(ue1Var, (byte) 29));
                    H(se1Var3, j2, S(iwxVar2.getContext()), be1Var2, ue1Var, function1);
                    elsVar2.b = se1Var3;
                    ue1Var3 = ue1Var;
                    be1Var2 = be1Var;
                    function2 = function1;
                    elsVar = elsVar2;
                } catch (CancellationException e5) {
                    e = e5;
                    ue1Var3 = ue1Var;
                    elsVar = elsVar2;
                    se1Var = (se1) elsVar.b;
                    if (se1Var != null) {
                        ((nqw) se1Var.i).setValue(Boolean.FALSE);
                    }
                    se1Var2 = (se1) elsVar.b;
                    if (se1Var2 != null) {
                        ue1Var3.g = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = iwxVar2.k;
            function2 = iwxVar2.j;
            be1Var2 = iwxVar2.i;
            ue1Var3 = iwxVar2.h;
            try {
                hzg.W(obj);
            } catch (CancellationException e6) {
                e = e6;
                se1Var = (se1) elsVar.b;
                if (se1Var != null) {
                    ((nqw) se1Var.i).setValue(Boolean.FALSE);
                }
                se1Var2 = (se1) elsVar.b;
                if (se1Var2 != null) {
                    ue1Var3.g = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = elsVar.b;
            obj2.getClass();
            if (!((Boolean) ((nqw) ((se1) obj2).i).getValue()).booleanValue()) {
                return Unit.a;
            }
            final float fS2 = S(iwxVar2.getContext());
            final els elsVar3 = elsVar;
            final Function1 function4 = function2;
            final be1 be1Var3 = be1Var2;
            final ue1 ue1Var4 = ue1Var3;
            try {
                Function1 function5 = new Function1() { // from class: hwx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        long jLongValue = ((Long) obj3).longValue();
                        Object obj4 = elsVar3.b;
                        obj4.getClass();
                        cn3.H((se1) obj4, jLongValue, fS2, be1Var3, ue1Var4, function4);
                        return Unit.a;
                    }
                };
                elsVar = elsVar3;
                be1Var2 = be1Var3;
                ue1Var3 = ue1Var4;
                function2 = function4;
                iwxVar2.h = ue1Var3;
                iwxVar2.i = be1Var2;
                iwxVar2.j = function2;
                iwxVar2.k = elsVar;
                iwxVar2.m = 2;
                if (be1Var2.b()) {
                    objJ2 = e78.a0(function5, iwxVar2);
                } else {
                    objJ2 = isg.F(iwxVar2.getContext()).j(new fq8(function5, b2), iwxVar2);
                }
            } catch (CancellationException e7) {
                e = e7;
                elsVar = elsVar3;
                ue1Var3 = ue1Var4;
                se1Var = (se1) elsVar.b;
                if (se1Var != null) {
                    ((nqw) se1Var.i).setValue(Boolean.FALSE);
                }
                se1Var2 = (se1) elsVar.b;
                if (se1Var2 != null && se1Var2.g == ue1Var3.e) {
                    ue1Var3.g = false;
                }
                throw e;
            }
        } while (objJ2 != vo6Var);
        return vo6Var;
    }

    public static final void q0(adx adxVar) {
        adxVar.getClass();
        gdx gdxVar = gdx.a;
    }

    public static /* synthetic */ Object r(float f2, float f3, te1 te1Var, Function2 function2, yk6 yk6Var, int i2) {
        if ((i2 & 8) != 0) {
            te1Var = uq50.b0(0.0f, 7, null);
        }
        return p(f2, f3, 0.0f, te1Var, function2, yk6Var);
    }

    public static boolean r0(Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof NoRouteToHostException) || (th instanceof SocketTimeoutException)) {
            return false;
        }
        if (!(th instanceof HttpException)) {
            return true;
        }
        int i2 = ((HttpException) th).b;
        return (i2 == 400 || i2 == 404) ? false : true;
    }

    public static final Object s(ue1 ue1Var, ch8 ch8Var, boolean z, Function1 function1, yk6 yk6Var) {
        Object objQ = q(ue1Var, new bh8(ch8Var, ue1Var.b, ((nqw) ue1Var.c).getValue(), ue1Var.d), z ? ue1Var.e : Long.MIN_VALUE, function1, yk6Var);
        return objQ == vo6.COROUTINE_SUSPENDED ? objQ : Unit.a;
    }

    public static boolean s0(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static final Object t(ue1 ue1Var, Object obj, te1 te1Var, boolean z, Function1 function1, yk6 yk6Var) {
        Object objQ = q(ue1Var, new aey(te1Var, ue1Var.b, ((nqw) ue1Var.c).getValue(), obj, ue1Var.d), z ? ue1Var.e : Long.MIN_VALUE, function1, yk6Var);
        return objQ == vo6.COROUTINE_SUSPENDED ? objQ : Unit.a;
    }

    public static final void t0(jmy jmyVar, x5i x5iVar, vly vlyVar, yeg yegVar, e2o e2oVar) {
        s39 s39VarK = x5iVar.k();
        dn6 dn6VarJ = x5iVar.j();
        dn6 dn6VarI = x5iVar.i();
        els elsVar = new els();
        qks qksVar = new qks(s39VarK, dn6VarJ, elsVar, (byte) 25);
        wfq wfqVar = jmyVar.a;
        wfqVar.g(vlyVar, yegVar, qksVar, dn6VarI);
        pmy pmyVar = new pmy(jmyVar, wfqVar);
        jmyVar.b.set(pmyVar);
        elsVar.b = pmyVar;
        x5iVar.x(pmyVar);
        m0(x5iVar, vlyVar, e2oVar);
    }

    public static /* synthetic */ Object u(ue1 ue1Var, Object obj, te1 te1Var, boolean z, Function1 function1, yk6 yk6Var, int i2) {
        if ((i2 & 2) != 0) {
            te1Var = uq50.b0(0.0f, 7, null);
        }
        te1 te1Var2 = te1Var;
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            function1 = new o0x((byte) 28);
        }
        return t(ue1Var, obj, te1Var2, z2, function1, yk6Var);
    }

    public static final List u0(AbstractList abstractList) {
        int size = abstractList.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(abstractList)) : Collections.singletonList(CollectionsKt.U(abstractList));
        }
        return y9a.b;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17881. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static void v(defpackage.x86 r39, defpackage.xci r40, java.util.ArrayList r41, int r42) {
        /*
            Method dump skipped, instruction units count: 1788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn3.v(x86, xci, java.util.ArrayList, int):void");
    }

    public static final Map v0(Map map) {
        int size = map.size();
        if (size == 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.T(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static final boolean w(g6x g6xVar, int i2, d5 d5Var, boolean z) {
        boolean z2;
        synchronized (j) {
            try {
                if (g6xVar.d() == i2) {
                    g6xVar.f(d5Var);
                    z2 = true;
                    if (z) {
                        g6xVar.h(g6xVar.e() + 1);
                    }
                    g6xVar.g(g6xVar.d() + 1);
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final void w0(se1 se1Var, ue1 ue1Var) {
        ((nqw) ue1Var.c).setValue(((nqw) se1Var.e).getValue());
        af1 af1Var = ue1Var.d;
        af1 af1Var2 = se1Var.f;
        int iB = af1Var.b();
        for (int i2 = 0; i2 < iB; i2++) {
            af1Var.e(i2, af1Var2.a(i2));
        }
        ue1Var.f = se1Var.h;
        ue1Var.e = se1Var.g;
        ue1Var.g = ((Boolean) ((nqw) se1Var.i).getValue()).booleanValue();
    }

    public static final void x(m7h m7hVar, String str, Throwable th) {
        m7hVar.a(c(str, th));
    }

    public static final void x0(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    public static final void y(CoroutineContext coroutineContext, CancellationException cancellationException) {
        m7h m7hVar = (m7h) coroutineContext.get(hct.j);
        if (m7hVar != null) {
            m7hVar.a(cancellationException);
        }
    }

    public static boolean y0(Context context) {
        Boolean boolValueOf = l;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            l = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static final Object z(m7h m7hVar, lwx lwxVar) {
        m7hVar.a(null);
        Object objW = m7hVar.w(lwxVar);
        return objW == vo6.COROUTINE_SUSPENDED ? objW : Unit.a;
    }

    public void A() {
    }
}
