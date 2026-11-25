package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class isg {
    public static String a = null;
    public static boolean b = false;
    public static final k54 c = new k54();
    public static final gj9 d = new gj9();
    public static final pq8 e = new pq8("KotlinTypeRefiner", (byte) 2);
    public static final egh[] f = new egh[0];
    public static final int[] g = {R.attr.colorPrimary};
    public static final int[] h = {R.attr.colorPrimaryVariant};
    public static String i;
    public static Boolean j;

    public static final od10 A(vcw vcwVar, vcw vcwVar2) {
        vcwVar.getClass();
        vcwVar2.getClass();
        return vcwVar.equals(vcwVar2) ? vcwVar : new bbd(vcwVar, vcwVar2);
    }

    public static final Cancelable B(e9k e9kVar, CameraOptions cameraOptions, soj sojVar, Animator.AnimatorListener animatorListener) {
        e9kVar.getClass();
        cameraOptions.getClass();
        Object objCameraAnimationsPlugin = e9kVar.cameraAnimationsPlugin(new na1(cameraOptions, sojVar, animatorListener));
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? c : cancelable;
    }

    public static iif C(SSLSession sSLSession) throws IOException {
        List listL;
        sSLSession.getClass();
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            k530.f("cipherSuite == null");
            return null;
        }
        byte b2 = 1;
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            k530.n("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        zl4 zl4VarT = zl4.b.t(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            k530.f("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            k530.n("tlsVersion == NONE");
            return null;
        }
        zvy.Companion.getClass();
        zvy zvyVarA = yvy.a(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listL = peerCertificates != null ? ua20.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : y9a.b;
        } catch (SSLPeerUnverifiedException unused) {
            listL = y9a.b;
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new iif(zvyVarA, zl4VarT, localCertificates != null ? ua20.l(Arrays.copyOf(localCertificates, localCertificates.length)) : y9a.b, new hif(listL, b2));
    }

    public static final m04 D(f9k f9kVar) {
        f9kVar.getClass();
        d9k plugin = f9kVar.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        plugin.getClass();
        return (m04) plugin;
    }

    public static final float E(yiy yiyVar, rk5 rk5Var, int i2) {
        yiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(269800670);
        f39 f39Var = f39.LineHeightDefault;
        DisplayMetrics displayMetrics = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics();
        long jK0 = al6.k0(wceVar, yiyVar.getSize());
        float fC = qoy.c(f39Var.m407getValueXSAIIZE());
        roy.a(jK0);
        float fApplyDimension = TypedValue.applyDimension(2, qoy.c(roy.l(1095216660480L & jK0, qoy.c(jK0) * fC)), displayMetrics) / displayMetrics.density;
        wceVar.C();
        return fApplyDimension;
    }

    public static final lal F(CoroutineContext coroutineContext) {
        lal lalVar = (lal) coroutineContext.get(vlf.n);
        if (lalVar != null) {
            return lalVar;
        }
        k530.f("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final tfg G(Object obj) {
        return new tfg(a.c(obj));
    }

    public static final tfg H(Object... objArr) {
        return new tfg(iz4.j(Arrays.copyOf(objArr, objArr.length)));
    }

    public static final bgg I(Object... objArr) {
        return new bgg(w52.a0(Arrays.copyOf(objArr, objArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void J(Fragment fragment) {
        ejf ejfVar;
        cn3.C(fragment, "fragment");
        Fragment parentFragment = fragment;
        while (true) {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                q activity = fragment.getActivity();
                if (activity instanceof ejf) {
                    ejfVar = (ejf) activity;
                    break;
                } else if (activity.getApplication() instanceof ejf) {
                    ejfVar = (ejf) activity.getApplication();
                    break;
                } else {
                    k530.l(rr4.l("No injector was found for ", fragment.getClass().getCanonicalName()));
                    return;
                }
            }
            if (parentFragment instanceof ejf) {
                ejfVar = (ejf) parentFragment;
                break;
            }
        }
        if (Log.isLoggable("dagger.android.support", 3)) {
            Log.d("dagger.android.support", "An injector for " + fragment.getClass().getCanonicalName() + " was found in " + ejfVar.getClass().getCanonicalName());
        }
        p61 p61VarAndroidInjector = ejfVar.androidInjector();
        cn3.B(p61VarAndroidInjector, "%s.androidInjector() returned null", ejfVar.getClass());
        p61VarAndroidInjector.t(fragment);
    }

    public static final egh K(Object obj, egh... eghVarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (eghVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = eghVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i2 = 0; i2 < length; i2++) {
                    clsArr2[i2] = egh.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(eghVarArr, eghVarArr.length));
            if (objInvoke instanceof egh) {
                return (egh) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e2.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static od10 L(od10 od10Var) {
        od10Var.getClass();
        kt8 kt8VarG = vs5.g(od10Var, false);
        if (kt8VarG != null) {
            return kt8VarG;
        }
        vcw vcwVarM = M(od10Var);
        return vcwVarM != null ? vcwVarM : od10Var.h0(false);
    }

    public static final vcw M(od10 od10Var) {
        iyg iygVar;
        y210 y210VarC0 = od10Var.c0();
        iyg iygVar2 = y210VarC0 instanceof iyg ? (iyg) y210VarC0 : null;
        if (iygVar2 != null) {
            LinkedHashSet<vmh> linkedHashSet = iygVar2.c;
            ArrayList arrayList = new ArrayList(jz4.q(10, linkedHashSet));
            boolean z = false;
            for (vmh vmhVarL : linkedHashSet) {
                if (t410.e(vmhVarL)) {
                    vmhVarL = L(vmhVarL.g0());
                    z = true;
                }
                arrayList.add(vmhVarL);
            }
            if (z) {
                vmh vmhVarL2 = iygVar2.b;
                if (vmhVarL2 == null) {
                    vmhVarL2 = null;
                } else if (t410.e(vmhVarL2)) {
                    vmhVarL2 = L(vmhVarL2.g0());
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                iygVar = new iyg(linkedHashSet2);
                iygVar.b = vmhVarL2;
            } else {
                iygVar = null;
            }
            if (iygVar != null) {
                return iygVar.a();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void N(n7l n7lVar, Function0 function0) {
        pzn pznVar = n7lVar.h;
        if (pznVar == null) {
            pznVar = new pzn((ozn) n7lVar);
            n7lVar.h = pznVar;
        }
        cro snapshotObserver = ((a41) ln1.z0(n7lVar)).getSnapshotObserver();
        snapshotObserver.a.d(pznVar, ja1.F, function0);
    }

    public static TypedArray O(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        s(context, attributeSet, i2, i3);
        t(context, attributeSet, iArr, i2, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
    }

    public static c9j P(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        s(context, attributeSet, i2, i3);
        t(context, attributeSet, iArr, i2, i3, iArr2);
        return new c9j((Object) context, (Object) context.obtainStyledAttributes(attributeSet, iArr, i2, i3), (byte) 17);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x006b A[EDGE_INSN: B:109:0x006b->B:22:0x006b BREAK  A[LOOP:2: B:16:0x004d->B:20:0x005e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e A[LOOP:2: B:16:0x004d->B:20:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:69:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0185  */
    /* JADX WARN: Code duplicated, block: B:81:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0194  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b6  */
    public static at3 S(vkf vkfVar) {
        int i2;
        int length;
        boolean z;
        int length2;
        int i3;
        String string;
        String string2;
        vkf vkfVar2 = vkfVar;
        vkfVar2.getClass();
        int size = vkfVar2.size();
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int iY = -1;
        int iY2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int iY3 = -1;
        int iY4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i4 < size) {
            String strK = vkfVar2.k(i4);
            String strP = vkfVar2.p(i4);
            if (c.n(strK, "Cache-Control", z2)) {
                if (str == null) {
                    str = strP;
                }
                i2 = 0;
                while (i2 < strP.length()) {
                    length = strP.length();
                    z = z2;
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            i3 = size;
                            length2 = strP.length();
                            break;
                        }
                        i3 = size;
                        if (StringsKt.M("=,;", strP.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i3;
                    }
                    string = StringsKt.r0(strP.substring(i2, length2)).toString();
                    if (length2 != strP.length() || strP.charAt(length2) == ',' || strP.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = ua20.a;
                        int length4 = strP.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strP.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strP.length();
                                break;
                            }
                        }
                        if (length3 >= strP.length() || strP.charAt(length3) != '\"') {
                            int length5 = strP.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strP.length();
                                    break;
                                }
                                int i5 = length5;
                                if (StringsKt.M(",;", strP.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            int i6 = length6;
                            string2 = StringsKt.r0(strP.substring(length3, length6)).toString();
                            i2 = i6;
                        } else {
                            int i7 = length3 + 1;
                            int iQ = StringsKt.Q(strP, '\"', i7, 4);
                            string2 = strP.substring(i7, iQ);
                            i2 = iQ + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = z;
                        z4 = z2;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z2 = z;
                        z5 = z2;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iY = ua20.y(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iY2 = ua20.y(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z2 = z;
                            z6 = z2;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z2 = z;
                            z7 = z2;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z2 = z;
                            z8 = z2;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iY3 = ua20.y(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iY4 = ua20.y(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z2 = z;
                            z9 = z2;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z2 = z;
                            z10 = z2;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z2 = z;
                            z11 = z2;
                        }
                        z2 = z;
                    }
                    size = i3;
                }
                i4++;
                vkfVar2 = vkfVar;
                z2 = z2;
                size = size;
            } else {
                if (c.n(strK, HttpHeaders.Names.PRAGMA, z2)) {
                }
                i4++;
                vkfVar2 = vkfVar;
                z2 = z2;
                size = size;
            }
            z3 = false;
            i2 = 0;
            while (i2 < strP.length()) {
                length = strP.length();
                z = z2;
                length2 = i2;
                while (true) {
                    if (length2 < length) {
                        i3 = size;
                        length2 = strP.length();
                        break;
                    }
                    i3 = size;
                    if (StringsKt.M("=,;", strP.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i3;
                }
                string = StringsKt.r0(strP.substring(i2, length2)).toString();
                if (length2 != strP.length()) {
                    i2 = length2 + 1;
                    string2 = null;
                } else {
                    i2 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = z;
                    z4 = z2;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z2 = z;
                    z5 = z2;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        iY = ua20.y(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iY2 = ua20.y(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z2 = z;
                        z6 = z2;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z2 = z;
                        z7 = z2;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z2 = z;
                        z8 = z2;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iY3 = ua20.y(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iY4 = ua20.y(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z2 = z;
                        z9 = z2;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z2 = z;
                        z10 = z2;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z2 = z;
                        z11 = z2;
                    }
                    z2 = z;
                }
                size = i3;
            }
            i4++;
            vkfVar2 = vkfVar;
            z2 = z2;
            size = size;
        }
        return new at3(z4, z5, iY, iY2, z6, z7, z8, iY3, iY4, z9, z10, z11, !z3 ? null : str);
    }

    public static void T(AtomicLong atomicLong, long j2) {
        long j3;
        long j4;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return;
            }
            j4 = j3 - j2;
            if (j4 < 0) {
                eo1.E(new IllegalStateException(d6e.i(j4, "More produced than requested: ")));
                j4 = 0;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
    }

    public static String U(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        randomAccessFile.readFully(bArr);
        randomAccessFile.close();
        return new String(bArr);
    }

    public static final o7l W(o7l o7lVar, float f2, float f3) {
        return (f2 == 1.0f && f3 == 1.0f) ? o7lVar : ln1.b0(o7lVar, f2, f3, 0.0f, 0.0f, 0L, null, 524284);
    }

    public static o7l X(o7l o7lVar, float f2, rwv rwvVar, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            rwvVar = bb20.k;
        }
        rwv rwvVar2 = rwvVar;
        if ((i2 & 4) != 0) {
            z = fp9.a(f2, 0.0f) > 0;
        }
        boolean z2 = z;
        long j2 = q4f.a;
        return (fp9.a(f2, 0.0f) > 0 || z2) ? o7lVar.d(new gwv(f2, rwvVar2, z2, j2, j2)) : o7lVar;
    }

    public static final vcw Y(t210 t210Var, x9l x9lVar, List list) {
        t210Var.getClass();
        x9lVar.getClass();
        list.getClass();
        y210 y210VarF = x9lVar.f();
        y210VarF.getClass();
        return Z(t210Var, y210VarF, list, false);
    }

    public static vcw Z(t210 t210Var, y210 y210Var, List list, boolean z) {
        kuk kukVarW;
        x9l x9lVar;
        kuk kukVarA0;
        kuk kukVar;
        kuk kukVarI0;
        t210Var.getClass();
        y210Var.getClass();
        list.getClass();
        if (t210Var.isEmpty() && list.isEmpty() && !z && y210Var.C() != null) {
            do4 do4VarC = y210Var.C();
            do4VarC.getClass();
            vcw vcwVarH = do4VarC.H();
            vcwVarH.getClass();
            return vcwVarH;
        }
        do4 do4VarC2 = y210Var.C();
        if (do4VarC2 instanceof t310) {
            kukVarW = ((t310) do4VarC2).H().w();
        } else {
            if (do4VarC2 instanceof x9l) {
                int i2 = y69.a;
                z9l z9lVarC = w69.c(do4VarC2);
                z9lVarC.getClass();
                y69.h(z9lVarC);
                boolean zIsEmpty = list.isEmpty();
                bnh bnhVar = bnh.k;
                if (zIsEmpty) {
                    x9l x9lVar2 = (x9l) do4VarC2;
                    x9lVar = x9lVar2 instanceof x9l ? x9lVar2 : null;
                    if (x9lVar == null || (kukVarI0 = x9lVar.i0(bnhVar)) == null) {
                        kukVarW = x9lVar2.h0();
                        kukVarW.getClass();
                    } else {
                        kukVar = kukVarI0;
                    }
                } else {
                    x9l x9lVar3 = (x9l) do4VarC2;
                    i410 i410VarB = a310.b.b(y210Var, list);
                    x9lVar = x9lVar3 instanceof x9l ? x9lVar3 : null;
                    if (x9lVar == null || (kukVarA0 = x9lVar.a0(i410VarB, bnhVar)) == null) {
                        kukVarW = x9lVar3.R(i410VarB);
                        kukVarW.getClass();
                    } else {
                        kukVar = kukVarA0;
                    }
                }
                return b0(t210Var, y210Var, list, z, kukVar, new ymh(t210Var, y210Var, list, z));
            }
            if (do4VarC2 instanceof b89) {
                gua guaVar = gua.SCOPE_FOR_ABBREVIATION_TYPE;
                String str = ((b89) do4VarC2).getName().b;
                str.getClass();
                kukVarW = oua.a(guaVar, true, str);
            } else {
                if (!(y210Var instanceof iyg)) {
                    wg3.o("Unsupported classifier: ", do4VarC2, " for constructor: ", y210Var);
                    return null;
                }
                kukVarW = b3j.w(((iyg) y210Var).c, "member scope for intersection type");
            }
        }
        kukVar = kukVarW;
        return b0(t210Var, y210Var, list, z, kukVar, new ymh(t210Var, y210Var, list, z));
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
    public static final void a(final boolean z, final boolean z2, final Function0 function0, final Function0 function1, final int i2, final long j2, rk5 rk5Var, final int i3) {
        ia3 ia3Var = jy9.o;
        jy9 jy9Var = al6.f;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-426404650);
        int i4 = i3 | (wceVar.i(z) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.f(i2) ? 16384 : 8192) | (wceVar.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1492603306);
                String strD0 = uq50.d0(wceVar, R.string.no_results_clear_search_button_text);
                o7l o7lVarC = phw.c(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(o7lVarC, y29.D, 0.0f, y29.C, 0.0f, 10);
                x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 6);
                int iHashCode = Long.hashCode(wceVar.N());
                q2q q2qVarP = wceVar.P();
                o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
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
                o7l o7lVarN = phw.n(l7lVar, 32.0f);
                owt owtVar = pwt.a;
                byte b2 = 0;
                o7l o7lVarC2 = b.c(yg8.n(hzg.i(o7lVarN, owtVar), py8.d.d(wceVar), owtVar), false, null, null, function0, 15);
                boolean zH = wceVar.h(strD0);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new to4(strD0, b2);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC3 = yhv.c(o7lVarC2, false, (Function1) objO0);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode2 = Long.hashCode(wceVar.N());
                q2q q2qVarP2 = wceVar.P();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarC3);
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.r(bx8.D, null, null, m8g.ExtraSmall, wceVar, 3120, 20);
                wceVar.z();
                wceVar.z();
                wceVar.C();
            } else if (z2) {
                wceVar.F0(1493755297);
                o7l o7lVarC4 = phw.c(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarJ1 = ut3.J0(o7lVarC4, y29.D, 0.0f, y29.C, 0.0f, 10);
                x05 x05VarA2 = v05.a(jy9Var, ia3Var, wceVar, 6);
                int iHashCode3 = Long.hashCode(wceVar.N());
                q2q q2qVarP3 = wceVar.P();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarJ1);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                ryc.a(i2, function1, j2, phw.x(phw.g(l7lVar, 32.0f), 3), wceVar, ((i4 >> 12) & 14) | 3072 | ((i4 >> 6) & SyslogConstants.LOG_ALERT) | ((i4 >> 9) & 896));
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(1494288652);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, z2, function0, function1, i2, j2, i3) { // from class: uo4
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ int f;
                public final /* synthetic */ long g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    isg.a(this.b, this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final vcw a0(kuk kukVar, t210 t210Var, y210 y210Var, List list, boolean z) {
        t210Var.getClass();
        y210Var.getClass();
        list.getClass();
        kukVar.getClass();
        wcw wcwVar = new wcw(y210Var, list, z, kukVar, new ymh(kukVar, t210Var, y210Var, list, z));
        return t210Var.isEmpty() ? wcwVar : new ycw(wcwVar, t210Var);
    }

    public static final void b(cor corVar, Function2 function2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-149765515);
        wceVar.C0(corVar);
        function2.invoke(wceVar, Integer.valueOf((i2 >> 3) & 14));
        wceVar.A();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(corVar, function2, i2, (byte) 2);
        }
    }

    public static final vcw b0(t210 t210Var, y210 y210Var, List list, boolean z, kuk kukVar, Function1 function1) {
        t210Var.getClass();
        y210Var.getClass();
        list.getClass();
        kukVar.getClass();
        wcw wcwVar = new wcw(y210Var, list, z, kukVar, function1);
        return t210Var.isEmpty() ? wcwVar : new ycw(wcwVar, t210Var);
    }

    public static final void c(cor[] corVarArr, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(415205898);
        wceVar.D0(corVarArr);
        gh5Var.invoke(wceVar, Integer.valueOf((i2 >> 3) & 14));
        wceVar.B();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(corVarArr, gh5Var, i2, (byte) 3);
        }
    }

    public static final tfg c0(Collection collection) {
        collection.getClass();
        return new tfg(CollectionsKt.M0(collection));
    }

    public static final void d(Object obj, Object obj2, Object obj3, Function1 function1, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(obj) | wceVar.h(obj2) | wceVar.h(obj3);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new ej9(function1);
            wceVar.R0(objO0);
        }
    }

    public static final bgg d0(Collection collection) {
        collection.getClass();
        return new bgg(CollectionsKt.Q0(collection));
    }

    public static final void e(Object obj, Object obj2, Function1 function1, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(obj) | wceVar.h(obj2);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new ej9(function1);
            wceVar.R0(objO0);
        }
    }

    public static final u7k e0(v7k v7kVar, Resources resources) {
        v7kVar.getClass();
        resources.getClass();
        Integer num = v7kVar.a;
        int dimensionPixelOffset = num != null ? resources.getDimensionPixelOffset(num.intValue()) : 0;
        Integer num2 = v7kVar.b;
        int dimensionPixelOffset2 = num2 != null ? resources.getDimensionPixelOffset(num2.intValue()) : 0;
        Integer num3 = v7kVar.c;
        int dimensionPixelOffset3 = num3 != null ? resources.getDimensionPixelOffset(num3.intValue()) : 0;
        Integer num4 = v7kVar.d;
        return new u7k(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3, num4 != null ? resources.getDimensionPixelOffset(num4.intValue()) : 0);
    }

    public static final void f(Object obj, Function1 function1, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(obj);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new ej9(function1);
            wceVar.R0(objO0);
        }
    }

    public static void f0(fqu fquVar, m7i m7iVar) {
        k7i k7iVarB = m7iVar.b();
        if (k7iVarB == k7i.INITIALIZED || k7iVarB.isAtLeast(k7i.STARTED)) {
            fquVar.a();
        } else {
            m7iVar.a(new jo8(m7iVar, fquVar, (byte) 1));
        }
    }

    public static final void g(Object[] objArr, Function1 function1, rk5 rk5Var) {
        boolean zH = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zH |= ((wce) rk5Var).h(obj);
        }
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            wceVar.R0(new ej9(function1));
        }
    }

    public static final void g0(e14 e14Var, Object obj, CameraOptions.Builder builder) {
        builder.getClass();
        if (e14Var instanceof f24) {
            builder.center(obj instanceof Point ? (Point) obj : null);
            return;
        }
        if (e14Var instanceof r54) {
            builder.zoom(obj instanceof Double ? (Double) obj : null);
            return;
        }
        if (e14Var instanceof j04) {
            builder.anchor(obj instanceof ScreenCoordinate ? (ScreenCoordinate) obj : null);
            return;
        }
        if (e14Var instanceof g44) {
            builder.padding(obj instanceof EdgeInsets ? (EdgeInsets) obj : null);
        } else if (e14Var instanceof k14) {
            builder.bearing(obj instanceof Double ? (Double) obj : null);
        } else if (e14Var instanceof i44) {
            builder.pitch(obj instanceof Double ? (Double) obj : null);
        }
    }

    public static final long h(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final vcw h0(vcw vcwVar, vcw vcwVar2) {
        vcwVar.getClass();
        vcwVar2.getClass();
        return hzg.D(vcwVar) ? vcwVar : new p0(vcwVar, vcwVar2);
    }

    public static final long i(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final cmg j(egh eghVar, String str) {
        return new cmg(str, new dmg(eghVar));
    }

    public static final void k(rk5 rk5Var, Object obj, Function2 function2) {
        wce wceVar = (wce) rk5Var;
        CoroutineContext coroutineContextL = wceVar.L();
        boolean zH = wceVar.h(obj);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new nrh(coroutineContextL, function2);
            wceVar.R0(objO0);
        }
    }

    public static final void l(Object obj, Object obj2, Object obj3, Function2 function2, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        CoroutineContext coroutineContextL = wceVar.L();
        boolean zH = wceVar.h(obj) | wceVar.h(obj2) | wceVar.h(obj3);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new nrh(coroutineContextL, function2);
            wceVar.R0(objO0);
        }
    }

    public static final void m(Object obj, Object obj2, Function2 function2, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        CoroutineContext coroutineContextL = wceVar.L();
        boolean zH = wceVar.h(obj) | wceVar.h(obj2);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new nrh(coroutineContextL, function2);
            wceVar.R0(objO0);
        }
    }

    public static final void n(Object[] objArr, Function2 function2, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        CoroutineContext coroutineContextL = wceVar.L();
        boolean zH = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zH |= wceVar.h(obj);
        }
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            wceVar.R0(new nrh(coroutineContextL, function2));
        }
    }

    public static long o(AtomicLong atomicLong, long j2) {
        long j3;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j3, p(j3, j2)));
        return j3;
    }

    public static long p(long j2, long j3) {
        long j4 = j2 + j3;
        if (j4 < 0) {
            return Long.MAX_VALUE;
        }
        return j4;
    }

    public static final void q(bl20 bl20Var, fqu fquVar, m7i m7iVar) {
        fquVar.getClass();
        m7iVar.getClass();
        tpu tpuVar = (tpu) bl20Var.b.d("androidx.lifecycle.savedstate.vm.tag");
        if (tpuVar == null || tpuVar.d) {
            return;
        }
        tpuVar.a(fquVar, m7iVar);
        f0(fquVar, m7iVar);
    }

    public static void s(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.Q, i2, i3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                u(context, h, "Theme.MaterialComponents");
            }
        }
        u(context, g, "Theme.AppCompat");
    }

    public static void t(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.Q, i2, i3);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            int length = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i4], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i4++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        k530.l("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void u(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
                typedArrayObtainStyledAttributes.recycle();
                k530.l(d6e.B("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    public static final egh v(Class cls, egh... eghVarArr) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        egh eghVar;
        Field field;
        Object obj2;
        egh eghVarK;
        Field field2;
        if (cls.isEnum() && cls.getAnnotation(lmv.class) == null && cls.getAnnotation(suq.class) == null) {
            Object[] enumConstants = cls.getEnumConstants();
            String canonicalName = cls.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            return new esa(canonicalName, (Enum[]) enumConstants);
        }
        egh[] eghVarArr2 = (egh[]) Arrays.copyOf(eghVarArr, eghVarArr.length);
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        egh eghVarK2 = obj == null ? null : K(obj, (egh[]) Arrays.copyOf(eghVarArr2, eghVarArr2.length));
        if (eghVarK2 != null) {
            return eghVarK2;
        }
        String canonicalName2 = cls.getCanonicalName();
        if (canonicalName2 == null || c.t(canonicalName2, "java.", false) || c.t(canonicalName2, "kotlin.", false)) {
            eghVar = null;
        } else {
            Field[] declaredFields = cls.getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            Field field3 = null;
            int i2 = 0;
            boolean z = false;
            while (true) {
                if (i2 >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Field field4 = declaredFields[i2];
                if (Intrinsics.f(field4.getName(), "INSTANCE") && Intrinsics.f(field4.getType(), cls) && Modifier.isStatic(field4.getModifiers())) {
                    if (!z) {
                        z = true;
                        field3 = field4;
                    }
                }
                i2++;
                field3 = null;
                break;
            }
            if (field3 == null) {
                eghVar = null;
            } else {
                Object obj3 = field3.get(null);
                Method[] methods = cls.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    if (i3 >= length2) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i3];
                    if (Intrinsics.f(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && Intrinsics.f(method2.getReturnType(), egh.class)) {
                            if (!z2) {
                                z2 = true;
                                method = method2;
                            }
                        }
                    }
                    i3++;
                    method = null;
                    break;
                }
                if (method == null) {
                    eghVar = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof egh) {
                        eghVar = (egh) objInvoke;
                    } else {
                        eghVar = null;
                    }
                }
            }
        }
        if (eghVar != null) {
            return eghVar;
        }
        egh[] eghVarArr3 = (egh[]) Arrays.copyOf(eghVarArr, eghVarArr.length);
        Field[] declaredFields2 = cls.getDeclaredFields();
        declaredFields2.getClass();
        int length3 = declaredFields2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length3) {
                field = null;
                break;
            }
            field = declaredFields2[i4];
            if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(hkl.class) != null) {
                break;
            }
            i4++;
        }
        if (field == null) {
            obj2 = null;
        } else {
            try {
                field.setAccessible(true);
                obj2 = field.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (eghVarK = K(obj2, (egh[]) Arrays.copyOf(eghVarArr3, eghVarArr3.length))) == null) {
            try {
                Class<?>[] declaredClasses = cls.getDeclaredClasses();
                declaredClasses.getClass();
                int length4 = declaredClasses.length;
                Class<?> cls2 = null;
                int i5 = 0;
                boolean z3 = false;
                while (true) {
                    if (i5 < length4) {
                        Class<?> cls3 = declaredClasses[i5];
                        if (cls3.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls2 = cls3;
                            }
                        }
                        i5++;
                    } else if (!z3) {
                    }
                    cls2 = null;
                    break;
                }
                Object obj4 = (cls2 == null || (field2 = cls2.getField("INSTANCE")) == null) ? null : field2.get(null);
                eghVarK = obj4 instanceof egh ? (egh) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        if (eghVarK != null) {
            return eghVarK;
        }
        if (cls.getAnnotation(suq.class) == null) {
            lmv lmvVar = (lmv) cls.getAnnotation(lmv.class);
            if (lmvVar == null) {
                return null;
            }
            Class clsWith = lmvVar.with();
            uos uosVar = tos.a;
            if (!uosVar.b(clsWith).equals(uosVar.b(xuq.class))) {
                return null;
            }
        }
        return new xuq(tos.a.b(cls));
    }

    public static final boolean w(zis zisVar, float f2, float f3) {
        float f4 = zisVar.a;
        if (f2 > zisVar.c || f4 > f2) {
            return false;
        }
        return f3 <= zisVar.d && zisVar.b <= f3;
    }

    public static final tpu x(fqu fquVar, m7i m7iVar, String str, Bundle bundle) {
        spu spuVar;
        fquVar.getClass();
        m7iVar.getClass();
        Bundle bundleA = fquVar.a.a(str);
        if (bundleA != null) {
            bundle = bundleA;
        }
        if (bundle == null) {
            spuVar = new spu();
        } else {
            ClassLoader classLoader = spu.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            spuVar = new spu(x9j.h0(bundle));
        }
        tpu tpuVar = new tpu(spuVar, str);
        tpuVar.a(fquVar, m7iVar);
        f0(fquVar, m7iVar);
        return tpuVar;
    }

    public static final to6 y(h hVar, rk5 rk5Var) {
        hVar.getClass();
        return new yxs(((wce) rk5Var).L(), hVar);
    }

    public static final hqd z(Context context) {
        return new hqd(new a61(context, (byte) 0), new b61(zvz.F(context)));
    }

    public abstract void R(Typeface typeface);

    public zmh V(zmh zmhVar) {
        zmhVar.getClass();
        return zmhVar;
    }

    public void r(final int i2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: fbt
            @Override // java.lang.Runnable
            public final void run() {
                this.b.Q(i2);
            }
        });
    }

    public void Q(int i2) {
    }
}
