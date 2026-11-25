package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.runtime.tooling.DiagnosticComposeException;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.AbstractSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.h;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class si3 {
    public static final float[] a = new float[91];
    public static final gh5 b = new gh5(false, -274826561, new qh5(11));
    public static final gh5 c = new gh5(false, 1917687232, new qh5(12));
    public static final gh5 d = new gh5(false, -782292893, new zh5(19));
    public static final gh5 e = new gh5(false, -1293229790, new zh5(20));
    public static final gh5 f = new gh5(false, -296313060, new hi5(20));
    public static final gh5 g = new gh5(false, -1601811045, new hi5(21));
    public static final gh5 h = new gh5(false, 1899216199, new ti5(9));
    public static volatile qdr i = new ziq(10);
    public static final nb40 j = new nb40(4, "gads:sdk_core_location", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html");
    public static final String[] k = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] l = {"ad_impression"};
    public static final String[] m = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] n = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};
    public static final /* synthetic */ int o = 0;

    public static String A() {
        StringBuilder sb = new StringBuilder(32);
        long jR = R();
        k610 k610Var = l610.c;
        sb.append(StringsKt.X(h.a(jR), 16, '0'));
        sb.append(StringsKt.X(h.a(R()), 16, '0'));
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append(StringsKt.X(h.a(R()), 16, '0'));
        return u.k("00-", string, "-", sb2.toString(), "-01");
    }

    public static Object B(AbstractSet abstractSet, String str) {
        Iterator it = abstractSet.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object C(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        ea20.f();
        return null;
    }

    public static long D(double d2) {
        ln1.v("not a normal value", F(d2));
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static final void E(CoroutineContext coroutineContext, Throwable th) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).b;
        }
        try {
            ko6 ko6Var = (ko6) coroutineContext.get(jo6.b);
            if (ko6Var != null) {
                ko6Var.handleException(coroutineContext, th);
            } else {
                oy2.J(coroutineContext, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                lza.a(runtimeException, th);
                th = runtimeException;
            }
            oy2.J(coroutineContext, th);
        }
    }

    public static boolean F(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static final boolean G(e1i e1iVar, String str) {
        e1iVar.getClass();
        List listZ = z(e1iVar);
        ArrayList arrayList = new ArrayList(jz4.q(10, listZ));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((t0i) it.next()).k);
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.f(it2.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean H(vr7 vr7Var) {
        return vr7Var.d().size() > 1 && !Intrinsics.f(CollectionsKt.U(vr7Var.d()), CollectionsKt.d0(vr7Var.d()));
    }

    public static boolean I() {
        return ti3.d;
    }

    public static imk J(bjh bjhVar, double d2) {
        double d3;
        bjhVar.getClass();
        int iVariableCount = bjhVar.variableCount();
        String str = "Matrix.zeros: n, m must be positive integers";
        if (iVariableCount < 1 || iVariableCount < 1) {
            k530.l("Matrix.zeros: n, m must be positive integers");
            return null;
        }
        int i2 = iVariableCount * iVariableCount;
        double[] dArr = new double[i2];
        int i3 = 0;
        while (true) {
            d3 = 0.0d;
            if (i3 >= i2) {
                break;
            }
            dArr[i3] = 0.0d;
            i3++;
        }
        imk imkVar = new imk(iVariableCount, iVariableCount, dArr);
        for (int i4 = 0; i4 < iVariableCount; i4++) {
            int i5 = 0;
            while (i5 < iVariableCount) {
                if (i5 >= i4) {
                    int i6 = i5 - i4;
                    double dPow = Math.pow(d2, i6);
                    long j2 = i6;
                    if (j2 < 0) {
                        k530.l("Cannot take the factorial of a negative number");
                        return null;
                    }
                    Iterator it = new njj(2L, j2).iterator();
                    long jNextLong = 1;
                    while (((ljj) it).c) {
                        jNextLong *= ((yij) it).nextLong();
                    }
                    imkVar.d(i4, i5, Double.valueOf(dPow / jNextLong));
                }
                i5++;
                str = str;
                d3 = d3;
            }
        }
        String str2 = str;
        double d4 = d3;
        int i7 = 3 * iVariableCount;
        if (i7 < 1 || i7 < 1) {
            k530.l(str2);
            return null;
        }
        int i8 = i7 * i7;
        double[] dArr2 = new double[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            dArr2[i9] = d4;
        }
        imk imkVar2 = new imk(i7, i7, dArr2);
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = i10 * iVariableCount;
            int i12 = i11 + iVariableCount;
            imkVar2.e(i11, i12, i11, i12, imkVar);
        }
        return imkVar2;
    }

    public static void K(List list, oyq oyqVar, int i2, int i3) {
        for (int size = list.size() - 1; size > i3; size--) {
            if (oyqVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            list.remove(i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List L(List list) {
        vmw vmwVar;
        list.getClass();
        ArrayList<List> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            vr7 vr7Var = (vr7) obj;
            if (vr7Var.getType() != ur7.SmartTap) {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(arrayList2);
                }
                arrayList2 = new ArrayList();
            } else if (H(vr7Var)) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        for (List list2 : arrayList) {
            ArrayList arrayListL = iz4.l(CollectionsKt.U(((vr7) list.get(((Number) CollectionsKt.U(list2)).intValue())).d()));
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vmwVar = new vmw(arrayListL, list2);
                    break;
                }
                ArrayList arrayListD = ((vr7) list.get(((Number) it.next()).intValue())).d();
                if (!Intrinsics.f(CollectionsKt.U(arrayListD), CollectionsKt.d0(arrayListL))) {
                    vmwVar = null;
                    break;
                }
                arrayListL.add(CollectionsKt.d0(arrayListD));
            }
            if (vmwVar == null) {
                return y9a.b;
            }
            arrayList3.add(vmwVar);
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x019f A[LOOP:3: B:41:0x0116->B:58:0x019f, LOOP_END] */
    public static final ArrayList M(List list, List list2) {
        ArrayList arrayList;
        ArrayList<Pair> arrayListU0;
        ArrayList arrayList2;
        RandomAccess randomAccess;
        int size;
        ArrayList arrayListT0;
        Object next;
        Integer num;
        list.getClass();
        list2.getClass();
        List listL = L(list);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList3, ((vmw) it.next()).b);
        }
        if (arrayList3.size() == list2.size()) {
            arrayListU0 = CollectionsKt.U0(arrayList3, list2);
            arrayList = null;
        } else {
            if (listL.isEmpty() || listL.size() != list2.size()) {
                arrayList = null;
            } else {
                List list3 = listL;
                List list4 = list2;
                Iterator it2 = list3.iterator();
                Iterator it3 = list4.iterator();
                ArrayList arrayList4 = new ArrayList(Math.min(jz4.q(10, list3), jz4.q(10, list4)));
                while (it2.hasNext() && it3.hasNext()) {
                    Object next2 = it2.next();
                    List list5 = (List) it3.next();
                    vmw vmwVar = (vmw) next2;
                    vie vieVar = (vie) CollectionsKt.U(vmwVar.a);
                    ArrayList arrayList5 = vmwVar.a;
                    vie vieVar2 = (vie) CollectionsKt.d0(arrayList5);
                    if (Intrinsics.f(vieVar, vieVar2)) {
                        it3 = it3;
                        randomAccess = null;
                    } else {
                        int i2 = 1;
                        if (list5.size() <= 1) {
                            list5 = null;
                        } else {
                            boolean z = ((vie) CollectionsKt.U(list5)).b(vieVar) < ((vie) CollectionsKt.U(list5)).b(vieVar2);
                            boolean z2 = ((vie) CollectionsKt.d0(list5)).b(vieVar2) < ((vie) CollectionsKt.d0(list5)).b(vieVar);
                            if (!z || !z2) {
                                list5 = null;
                            }
                        }
                        if (list5 == null || 1 > (size = arrayList5.size() - 1) || size >= list5.size()) {
                            it3 = it3;
                            arrayList2 = null;
                        } else {
                            List listR = CollectionsKt.R(1, CollectionsKt.Q(1, arrayList5));
                            ArrayList arrayListL = iz4.l(0);
                            Iterator it4 = listR.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    it3 = it3;
                                    arrayList2 = null;
                                    arrayListT0 = CollectionsKt.t0(arrayListL, Integer.valueOf(list5.size() - 1));
                                    break;
                                }
                                vie vieVar3 = (vie) it4.next();
                                Iterator it5 = new IntRange(((Number) CollectionsKt.d0(arrayListL)).intValue() + i2, (list5.size() - i2) - (size - arrayListL.size()), i2).iterator();
                                oug ougVar = (oug) it5;
                                if (ougVar.d) {
                                    hug hugVar = (hug) it5;
                                    next = hugVar.next();
                                    if (ougVar.d) {
                                        it3 = it3;
                                        double dB = vieVar3.b((vie) list5.get(((Number) next).intValue()));
                                        arrayList2 = null;
                                        while (true) {
                                            Object next3 = hugVar.next();
                                            i2 = i2;
                                            hug hugVar2 = hugVar;
                                            double dB2 = vieVar3.b((vie) list5.get(((Number) next3).intValue()));
                                            if (Double.compare(dB, dB2) > 0) {
                                                dB = dB2;
                                                next = next3;
                                            }
                                            if (!ougVar.d) {
                                                break;
                                            }
                                            hugVar = hugVar2;
                                            i2 = i2;
                                        }
                                    }
                                    num = (Integer) next;
                                    if (num != null) {
                                        arrayListT0 = arrayList2;
                                        break;
                                    }
                                    arrayListL.add(num);
                                    it3 = it3;
                                    i2 = i2;
                                } else {
                                    next = null;
                                }
                                arrayList2 = null;
                                num = (Integer) next;
                                if (num != null) {
                                    arrayListT0 = arrayList2;
                                    break;
                                }
                                arrayListL.add(num);
                                it3 = it3;
                                i2 = i2;
                            }
                            if (arrayListT0 != null) {
                                Iterator it6 = arrayListT0.iterator();
                                if (it6.hasNext()) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Object next4 = it6.next();
                                    while (it6.hasNext()) {
                                        Object next5 = it6.next();
                                        arrayList6.add(CollectionsKt.M0(list5.subList(((Number) next4).intValue(), ((Number) next5).intValue() + 1)));
                                        next4 = next5;
                                    }
                                    randomAccess = arrayList6;
                                } else {
                                    randomAccess = y9a.b;
                                }
                            }
                        }
                        randomAccess = arrayList2;
                    }
                    arrayList4.add(randomAccess);
                    it3 = it3;
                }
                arrayList = null;
                if (!arrayList4.isEmpty()) {
                    Iterator it7 = arrayList4.iterator();
                    while (it7.hasNext()) {
                        if (((List) it7.next()) == null) {
                            arrayList4 = null;
                            break;
                        }
                    }
                }
                ArrayList arrayListR = arrayList4 != null ? jz4.r(CollectionsKt.S(arrayList4)) : null;
                if (arrayListR != null) {
                    arrayListU0 = CollectionsKt.U0(arrayList3, arrayListR);
                }
            }
            arrayListU0 = arrayList;
        }
        if (arrayListU0 == null) {
            return arrayList;
        }
        ArrayList arrayList7 = new ArrayList(list);
        for (Pair pair : arrayListU0) {
            int iIntValue = ((Number) pair.b).intValue();
            List listS0 = (List) pair.c;
            if (listS0.size() >= 2) {
                ArrayList arrayListD = ((vr7) list.get(iIntValue)).d();
                vr7 vr7Var = (vr7) list.get(iIntValue);
                vie vieVar4 = (vie) CollectionsKt.U(arrayListD);
                vie vieVar5 = (vie) CollectionsKt.d0(arrayListD);
                if (!Intrinsics.f(CollectionsKt.U(listS0), vieVar4)) {
                    vieVar4.getClass();
                    listS0 = CollectionsKt.s0(x2j.S(vieVar4, (vie) CollectionsKt.U(listS0)), listS0);
                }
                if (!Intrinsics.f(CollectionsKt.d0(listS0), vieVar5)) {
                    vieVar5.getClass();
                    listS0 = CollectionsKt.s0(listS0, x2j.S((vie) CollectionsKt.d0(listS0), vieVar5));
                }
                arrayList7.set(iIntValue, vr7.c(vr7Var, listS0));
            }
        }
        return arrayList7;
    }

    public static Object[] N(Iterable iterable) {
        Collection collection;
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            zi3.k(arrayList, it);
            collection = arrayList;
        }
        return collection.toArray();
    }

    public static byte[] O(nr3 nr3Var) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i2 = 0;
        while (i2 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i2);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i3 = 0;
            while (i3 < iMin2) {
                int i4 = nr3Var.read(bArr, i3, iMin2 - i3);
                if (i4 == -1) {
                    return x(arrayDeque, i2);
                }
                i3 += i4;
                i2 += i4;
            }
            long j2 = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j2 > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j2 < -2147483648L ? Level.ALL_INT : (int) j2;
            }
        }
        if (nr3Var.read() == -1) {
            return x(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static String P(String str) {
        return d6e.B("FeedLocationId(value=", str, ")");
    }

    public static final boolean Q(Function0 function0, Throwable th) {
        DiagnosticComposeException diagnosticComposeException;
        th.getClass();
        List listB = e78.c.b(th);
        int size = listB.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listB.get(i2)) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            ak5 ak5Var = (ak5) function0.invoke();
            if (ak5Var != null) {
                boolean z2 = ak5Var.b;
                List list = ak5Var.a;
                if (z2) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((bk5) list.get(i3)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                ak5Var.getClass();
                diagnosticComposeException = new DiagnosticComposeException(ak5Var);
            } else {
                diagnosticComposeException = null;
            }
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (diagnosticComposeException != null) {
            lza.a(th, diagnosticComposeException);
        }
        return z;
    }

    public static long R() {
        long jG;
        do {
            cxr.b.getClass();
            jG = cxr.c.g();
        } while (jG == 0);
        return jG;
    }

    public static final float S(e1i e1iVar, t0i t0iVar) {
        e1iVar.getClass();
        t0iVar.getClass();
        int iMax = Integer.max(0, e1iVar.h().l - t0iVar.o);
        int i2 = t0iVar.o;
        int i3 = t0iVar.p;
        return Float.max(0.0f, 100.0f - (((Integer.max(0, (i2 + i3) - e1iVar.h().m) + iMax) * 100.0f) / i3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object T(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) throws Throwable {
        ih4 ih4Var;
        Object objC;
        Object objInvoke;
        if (continuation instanceof ih4) {
            ih4Var = (ih4) continuation;
            int i2 = ih4Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                ih4Var.m = i2 - Level.ALL_INT;
            } else {
                ih4Var = new ih4(continuation);
            }
        } else {
            ih4Var = new ih4(continuation);
        }
        Object obj3 = ih4Var.l;
        Object obj4 = vo6.COROUTINE_SUSPENDED;
        int i3 = ih4Var.m;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj5 = ih4Var.k;
            CoroutineContext coroutineContext2 = ih4Var.j;
            try {
                hzg.W(obj3);
                objC = obj5;
                coroutineContext = coroutineContext2;
                dry.a(coroutineContext, objC);
                return obj3;
            } catch (Throwable th) {
                objC = obj5;
                coroutineContext = coroutineContext2;
                th = th;
                dry.a(coroutineContext, objC);
                throw th;
            }
        }
        hzg.W(obj3);
        objC = dry.c(coroutineContext, obj2);
        try {
            ih4Var.h = coroutineContext;
            ih4Var.i = obj;
            ih4Var.j = coroutineContext;
            ih4Var.k = objC;
            ih4Var.m = 1;
            a0x a0xVar = new a0x(ih4Var, coroutineContext);
            if (function2 == null) {
                objInvoke = ozg.c(function2, obj, a0xVar);
            } else {
                p310.e(2, function2);
                objInvoke = function2.invoke(obj, a0xVar);
            }
            obj3 = objInvoke;
            if (obj3 == obj4) {
                return obj4;
            }
            dry.a(coroutineContext, objC);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            dry.a(coroutineContext, objC);
            throw th;
        }
    }

    public static String V(String str) {
        return d160.b(str, m, k);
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
    public static final void a(uy0 uy0Var, rk5 rk5Var, int i2) {
        int i3;
        uy0Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-935766916);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(uy0Var) : wceVar.j(uy0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i2 & 48;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            uhl uhlVarD0 = ut3.d0(uy0Var.c, wceVar, 0);
            o7l o7lVarK = a930.k(phw.d(l7lVar, 1.0f), 0.7f);
            mx8 mx8Var = zfx.a;
            f(48, szr.K(1891374386, wceVar, new zy0(uhlVarD0, b2)), wceVar, yg8.n(o7lVarK, my8.d.d(wceVar), bb20.k));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(uy0Var, i2);
        }
    }

    public static final void b(sv1 sv1Var, g6d g6dVar, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        long jC;
        float f2;
        float f3;
        long j2;
        o7l o7lVarY;
        sv1Var.getClass();
        g6dVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(863039880);
        int i3 = 196608 | i2 | (wceVar2.h(sv1Var) ? 4 : 2) | (wceVar2.h(g6dVar) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192);
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            sqw sqwVar = g6dVar.a;
            long j3 = sv1Var.a;
            tv1 tv1Var = sv1Var.d;
            e6d e6dVar = (e6d) sqwVar.get(new gz1(j3));
            if (e6dVar == null) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new wk((Object) sv1Var, (Object) g6dVar, z, (b4e) function0, (Object) function1, i2, (byte) 1);
                    return;
                }
                return;
            }
            ixu ixuVar = e6dVar.a;
            float f4 = ixuVar.a;
            float f5 = ixuVar.b;
            ixu ixuVar2 = e6dVar.b;
            float f6 = ixuVar2.a;
            float f7 = ixuVar2.b;
            boolean z2 = tv1Var.isActive() || z;
            if (tv1Var.isActive()) {
                wceVar2.F0(1147408911);
                jC = tv1Var.getBackgroundColor().a(wceVar2, 0).a;
                wceVar2.w(false);
            } else {
                wceVar2.F0(1147489883);
                jC = vz4.c(tv1Var.getBackgroundColor().a(wceVar2, 0).a, 0.9f);
                wceVar2.w(false);
            }
            long j4 = jC;
            l7l l7lVar = l7l.b;
            if (z2) {
                rv1 rv1Var = new rv1(j4, f4, f5, f6, f7, (byte) 1);
                j2 = j4;
                f2 = f6;
                f3 = f7;
                o7lVarY = yg8.y(l7lVar, rv1Var);
            } else {
                f2 = f6;
                f3 = f7;
                j2 = j4;
                o7lVarY = l7lVar;
            }
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarY);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            long j5 = j2;
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            float fA0 = cn1.a0(f4, wceVar2);
            float f8 = kv1.c / 2.0f;
            wceVar = wceVar2;
            d((i3 >> 9) & SyslogConstants.LOG_ALERT, j5, wceVar, ln1.p0(l7lVar, fA0 - f8, cn1.a0(f5, wceVar2) - f8), function1);
            if (z2) {
                wceVar.F0(1656508996);
                float f9 = -((float) e6dVar.c);
                boolean zE = wceVar.e(f2) | wceVar.e(f3);
                Object objO0 = wceVar.o0();
                if (zE || objO0 == qk5.a) {
                    objO0 = new mv1(f2, f3, (byte) 0);
                    wceVar.R0(objO0);
                }
                c(sv1Var, f9, function0, vbh.S(l7lVar, (y3e) objO0), wceVar, (i3 & 14) | ((i3 >> 3) & 896));
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1657047156);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new ia0((Object) sv1Var, (Object) g6dVar, z, function0, function1, o7lVar2, i2, (byte) 1);
        }
    }

    public static final void c(sv1 sv1Var, float f2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1467600074);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(sv1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.e(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.a(0.0f);
                wceVar.R0(objO0);
            }
            fqw fqwVar = (fqw) objO0;
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            o7l o7lVarB0 = ln1.b0(o7lVar, 0.0f, 0.0f, 0.0f, f2 - 45.0f, go00.a(fqwVar.g(), 0.5f), null, 523007);
            owt owtVar = kv1.a;
            o7l o7lVarC = androidx.compose.foundation.b.c(hzg.i(o7lVarB0, owtVar), false, null, null, function0, 15);
            tv1 tv1Var = sv1Var.d;
            if (tv1Var.isActive()) {
                o7lVarC = uq50.m(o7lVarC, 2.0f, jD, owtVar);
            }
            o7l o7lVarI0 = ut3.I0(yg8.n(o7lVarC, tv1Var.getBackgroundColor().a(wceVar, 0).a, owtVar), tv1Var.m646getPaddingD9Ej5fM(), tv1Var.m646getPaddingD9Ej5fM(), y29.E, tv1Var.m646getPaddingD9Ej5fM());
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new rc1(fqwVar, b2);
                wceVar.R0(objO1);
            }
            o7l o7lVarF = eo1.F(o7lVarI0, (Function1) objO1);
            idu iduVarA = hdu.a(new j42(y29.A, false, new pe(jy9.o, (byte) 6)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF);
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
            h7z.f(wceVar, o7lVarF2, ik5.d);
            int i4 = i3 & 14;
            t(sv1Var, wceVar, i4);
            u(sv1Var, wceVar, i4);
            s(sv1Var, wceVar, i4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) sv1Var, f2, (Object) function0, (Object) o7lVar, i2, (byte) 0);
        }
    }

    public static final void d(int i2, long j2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1364152609);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.g(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            float f2 = kv1.c;
            o7l o7lVarN = phw.n(o7lVar, f2);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            rj3.a(yg8.n(ut3.F0(androidx.compose.foundation.b.b(o7lVarN, (lgl) objO0, null, false, null, null, function0, 28), (f2 - kv1.b) / 2.0f), j2, pwt.a), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pv1(j2, function0, o7lVar, i2);
        }
    }

    public static final void e(gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, float f2, rk5 rk5Var, int i2) {
        int i3;
        float f3;
        float f4;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-286775074);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(gh5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                f4 = y29.A;
                i4 = i3 & (-7169);
            } else {
                wceVar.w0();
                i4 = i3 & (-7169);
                f4 = f2;
            }
            wceVar.x();
            int iN = ((j39) wceVar.n(lm5.h)).N(f4);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var2 = jy9.i;
            fk3 fk3Var = fk3.a;
            int i5 = i4;
            l7l l7lVar = l7l.b;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var2);
            float f5 = f4;
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            hza.i((i5 >> 3) & 14, gh5Var2, wceVar, true);
            o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.e);
            boolean zF = wceVar.f(iN);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new vu1(iN, (byte) 1);
                wceVar.R0(objO0);
            }
            o7l o7lVarS = vbh.S(o7lVarA2, (y3e) objO0);
            mok mokVarC3 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarS);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            gh5Var.invoke(wceVar, Integer.valueOf(i5 & 14));
            wceVar.w(true);
            wceVar.w(true);
            f3 = f5;
        } else {
            wceVar.w0();
            f3 = f2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) gh5Var, (Object) gh5Var2, (Object) o7lVar, f3, i2, (byte) 1);
        }
    }

    public static final void f(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1970889297);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.c;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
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
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(o7lVar, gh5Var, i2, b2);
        }
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1230482194);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            isi.F(wceVar, 0);
            bx9 bx9Var = biw.a;
            jy9.G.F(phw.g(phw.e(l7l.b, 1.0f), 355.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i2, b2);
        }
    }

    public static final void h(final gjb gjbVar, final ikb ikbVar, final ekb ekbVar, final gdb gdbVar, final tmw tmwVar, final ahz ahzVar, final r6p r6pVar, final pz1 pz1Var, final lse lseVar, final z7b z7bVar, final acb acbVar, rk5 rk5Var, int i2) {
        wce wceVar;
        int i3;
        final dol dolVar;
        wce wceVar2;
        gjbVar.getClass();
        ikbVar.getClass();
        gdbVar.getClass();
        ahzVar.getClass();
        r6pVar.getClass();
        pz1Var.getClass();
        lseVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1324175035);
        byte b2 = 4;
        int i4 = i2 | (wceVar3.h(gjbVar) ? 4 : 2) | (wceVar3.h(ikbVar) ? 32 : 16) | (wceVar3.h(ekbVar) ? 256 : 128) | (wceVar3.h(gdbVar) ? 2048 : 1024) | (wceVar3.j(tmwVar) ? 16384 : 8192) | (wceVar3.h(ahzVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.h(r6pVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.h(pz1Var) ? 8388608 : 4194304) | (wceVar3.h(lseVar) ? 67108864 : 33554432) | (wceVar3.j(z7bVar) ? 536870912 : 268435456);
        char c2 = wceVar3.j(acbVar) ? (char) 4 : (char) 2;
        if (wceVar3.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar3);
            boolean zH = wceVar3.h(dolVarP);
            Object objO0 = wceVar3.o0();
            byte b3 = 3;
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new tj2(dolVarP, b3);
                wceVar3.R0(objO0);
            }
            final Function0 function0 = (Function0) objO0;
            boolean zH2 = wceVar3.h(dolVarP);
            Object objO1 = wceVar3.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new tj2(dolVarP, b2);
                wceVar3.R0(objO1);
            }
            final Function0 function1 = (Function0) objO1;
            final uhl uhlVarT = hvo.t(tmwVar.n, Boolean.FALSE, null, null, null, wceVar3, 48, 14);
            boolean zH3 = ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((57344 & i4) == 16384 || wceVar3.j(tmwVar)) | ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576) | ((29360128 & i4) == 8388608) | ((234881024 & i4) == 67108864) | ((1879048192 & i4) == 536870912) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | wceVar3.h(uhlVarT) | wceVar3.h(function0) | wceVar3.h(function1) | ((c2 & 14) == 4) | wceVar3.j(dolVarP) | ((i4 & 14) == 4);
            Object objO2 = wceVar3.o0();
            if (zH3 || objO2 == pk5Var) {
                i3 = i4;
                dolVar = dolVarP;
                Function1 function2 = new Function1() { // from class: ljb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vnl vnlVar = (vnl) obj;
                        vnlVar.getClass();
                        final tmw tmwVar2 = tmwVar;
                        final ikb ikbVar2 = ikbVar;
                        final ahz ahzVar2 = ahzVar;
                        final r6p r6pVar2 = r6pVar;
                        final pz1 pz1Var2 = pz1Var;
                        final lse lseVar2 = lseVar;
                        final z7b z7bVar2 = z7bVar;
                        final ekb ekbVar2 = ekbVar;
                        final gdb gdbVar2 = gdbVar;
                        final w5x w5xVar = uhlVarT;
                        final Function0 function3 = function0;
                        final Function0 function4 = function1;
                        final acb acbVar2 = acbVar;
                        gh5 gh5Var = new gh5(true, -123640196, new a4e() { // from class: mjb
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                ((Integer) obj5).getClass();
                                ((ic1) obj2).getClass();
                                ((nml) obj3).getClass();
                                boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
                                bkb.a(tmwVar2, ikbVar2, ahzVar2, r6pVar2, pz1Var2, lseVar2, z7bVar2, ekbVar2, gdbVar2, zBooleanValue, function3, function4, acbVar2, (rk5) obj4, 8);
                                return Unit.a;
                            }
                        });
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        y9a y9aVar = y9a.b;
                        uos uosVar = tos.a;
                        uq50.s(vnlVar, uosVar.b(cjb.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                        b7a b7aVar = new b7a((byte) 27);
                        b7a b7aVar2 = new b7a((byte) 28);
                        b7a b7aVar3 = new b7a((byte) 29);
                        b7a b7aVar4 = new b7a((byte) 22);
                        dol dolVar2 = dolVar;
                        gjb gjbVar2 = gjbVar;
                        uq50.s(vnlVar, uosVar.b(fjb.class), aaaVar, y9aVar, b7aVar, b7aVar2, b7aVar3, b7aVar4, new gh5(true, 1150213619, new jjb(tmwVar2, dolVar2, ahzVar2, gjbVar2, ekbVar2, acbVar2, function4)));
                        b7a b7aVar5 = new b7a((byte) 23);
                        b7a b7aVar6 = new b7a((byte) 24);
                        uq50.s(vnlVar, uosVar.b(ejb.class), aaaVar, y9aVar, b7aVar5, b7aVar6, b7aVar5, b7aVar6, new gh5(true, 1624191540, new fv1((Object) tmwVar2, (Object) ekbVar2, (Object) dolVar2, (Object) gjbVar2, (byte) 8)));
                        return Unit.a;
                    }
                };
                wceVar2 = wceVar3;
                wceVar2.R0(function2);
                objO2 = function2;
            } else {
                i3 = i4;
                dolVar = dolVarP;
                wceVar2 = wceVar3;
            }
            wce wceVar4 = wceVar2;
            p45.h(dolVar, gjbVar, null, null, null, null, null, null, null, (Function1) objO2, wceVar4, (i3 << 3) & SyslogConstants.LOG_ALERT, 2044);
            wceVar = wceVar4;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qz5(gjbVar, ikbVar, ekbVar, gdbVar, tmwVar, ahzVar, r6pVar, pz1Var, lseVar, z7bVar, acbVar, i2);
        }
    }

    public static final void i(int i2, int i3, int i4, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-363545076);
        int i5 = (wceVar.f(i2) ? 4 : 2) | i4 | (wceVar.f(i3) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, i2);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new zac(strD0, (byte) 6);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVar, true, (Function1) objO0);
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            b2p b2pVarO0 = cn3.o0(i3, wceVar, (i5 >> 3) & 14);
            yh6 yh6Var = ofj.i;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            owt owtVarB = pwt.b(y29.p);
            o7lVarE.getClass();
            oo3.h(b2pVarO0, null, isg.X(o7lVarE, 12.0f, owtVarB, false, 28), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(i2);
            viy viyVar = viy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.J(bpyVar, null, new uhy(3), l29.d, viyVar, 0, 0, null, null, null, wceVar, 24576, 994);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a1e(i2, i3, i4, o7lVar);
        }
    }

    public static final void j(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-511693304);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            kdu kduVar = kdu.a;
            l7l l7lVar = l7l.b;
            i(R.string.navigator_better_navigation_real_time_directions, 2131232662, 0, wceVar, kduVar.a(1.0f, l7lVar, true));
            i(R.string.navigator_better_navigation_upsell_feature_wrong_turn, 2131232864, 0, wceVar, kduVar.a(1.0f, l7lVar, true));
            i(R.string.navigator_better_navigation_upsell_feature_offline_maps, 2131232521, 0, wceVar, kduVar.a(1.0f, l7lVar, true));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 3);
        }
    }

    public static final void k(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2073008777);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.navigator_better_navigation_upsell_learn_more);
            bpy bpyVar2 = new bpy(R.string.navigator_better_navigation_upsell_learn_more);
            xp3 xp3Var = xp3.MEDIUM;
            l7l l7lVar = l7l.b;
            jy9Var.E(bpyVar, bpyVar2, function0, phw.e(l7lVar, 1.0f), xp3Var, false, false, null, null, 0, 0, wceVar, ((i3 << 6) & 896) | 27648, 4064);
            wceVar = wceVar;
            jy9Var.B(new bpy(R.string.navigator_better_navigation_upsell_not_now), new bpy(R.string.navigator_better_navigation_upsell_not_now), function1, phw.e(l7lVar, 1.0f), xp3Var, false, false, null, 0, 0, wceVar, ((i3 << 3) & 896) | 27648, 4064);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b1e(function0, function1, o7lVar, i2, (byte) 0);
        }
    }

    public static final void l(boolean z, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function1 function4, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(773105391);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(1968388964);
                boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new kp5(function1, (byte) 19);
                    wceVar.R0(objO0);
                }
                yg8.b(0, 1, wceVar, (Function0) objO0, false);
                Unit unit = Unit.a;
                boolean z3 = ((57344 & i3) == 16384) | ((458752 & i3) == 131072);
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new hkd(function3, function4, null, (byte) 5);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, unit, (Function2) objO1);
                wceVar.w(false);
            } else {
                wceVar.F0(1968680147);
                wceVar.w(false);
            }
            float f2 = y29.G;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z4 = i4 == 32;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var) {
                objO2 = new kp5(function1, (byte) 20);
                wceVar.R0(objO2);
            }
            Function0 function5 = (Function0) objO2;
            boolean z5 = i4 == 32;
            Object objO3 = wceVar.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new kp5(function1, (byte) 21);
                wceVar.R0(objO3);
            }
            gh5 gh5VarK = szr.K(749725731, wceVar, new zfc(function0, function4, function2, b2));
            int i5 = (i3 & 14) | 1575984;
            o7lVar2 = l7l.b;
            c5q.e(z, o7lVar2, f2, true, function5, (Function0) objO3, gh5VarK, wceVar, i5, 0);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2(z, (Object) function1, (Object) function0, (Object) function2, function3, (b4e) function4, (Object) o7lVar2, i2, (byte) 2);
        }
    }

    public static final void m(j6a j6aVar, Function0 function0, Function0 function1, o7l o7lVar, ufx ufxVar, cpy cpyVar, rk5 rk5Var, int i2) {
        wce wceVar;
        bbt bbtVar;
        cpy cpyVar2;
        int i3;
        bbt bbtVar2;
        cpy bpyVar;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1356466162);
        int i4 = i2 | (wceVar2.h(j6aVar) ? 4 : 2) | (wceVar2.j(function1) ? 256 : 128) | 76800;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar2.y0();
            int i5 = i2 & 1;
            l7l l7lVar = l7l.b;
            if (i5 == 0 || wceVar2.R()) {
                mx8 mx8Var = zfx.a;
                i3 = i4 & (-516097);
                bbtVar2 = kz8.d;
                bpyVar = new bpy(R.string.embedded_upsell_open_upgrade_on_click_label);
                o7lVar2 = l7lVar;
            } else {
                wceVar2.w0();
                bbtVar2 = ufxVar;
                bpyVar = cpyVar;
                i3 = i4 & (-516097);
                o7lVar2 = o7lVar;
            }
            wceVar2.x();
            Object objO0 = wceVar2.o0();
            Continuation continuation = null;
            if (objO0 == qk5.a) {
                objO0 = new mc5(function0, continuation, (byte) 5);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, null, (Function2) objO0);
            r(wceVar2, 0);
            o7l o7lVarC = androidx.compose.foundation.b.c(o41.Y(yg8.n(phw.e(o7lVar2, 1.0f), bbtVar2.a(wceVar2, 0).a, bb20.k)), false, bpyVar.c(wceVar2, 0), new put(0), function1, 9);
            zfx.b.getClass();
            o7l o7lVarY = kf60.y(ut3.H0(o7lVarC, 0.0f, y29.E, 1), j6aVar, wceVar2, (i3 << 3) & SyslogConstants.LOG_ALERT);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarY);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            n(j6aVar, phw.n(ut3.J0(l7lVar, 0.0f, 0.0f, y29.C, 0.0f, 11), m8g.ExtraSmall.mo568getMeasurementD9Ej5fM()), wceVar2, i3 & 14);
            vlf vlfVar = vlf.u;
            bpy bpyVar2 = j6aVar.b;
            f29 f29Var = f29.d;
            wceVar = wceVar2;
            o7lVar = o7lVar2;
            vlfVar.J(bpyVar2, null, null, f29Var, viy.Size150, 0, 0, null, null, null, wceVar, 24576, 998);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.w, null, null, m8g.Small, f29Var, wceVar, 3120, 4);
            wceVar.w(true);
            bbtVar = bbtVar2;
            cpyVar2 = bpyVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            bbtVar = ufxVar;
            cpyVar2 = cpyVar;
        }
        o7l o7lVar3 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(j6aVar, function0, function1, o7lVar3, bbtVar, cpyVar2, i2, (byte) 8);
        }
    }

    public static final void n(j6a j6aVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1128868317);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(j6aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.F0(-1784265829);
            h1r h1rVar = i1r.Companion;
            i1r i1rVarB = ((n6a) j6aVar.a()).b();
            h1rVar.getClass();
            h1r.a(i1rVarB).a(o7lVar, wceVar, (i3 >> 3) & 14);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(j6aVar, o7lVar, i2, b2);
        }
    }

    public static final void o(i4w i4wVar, Function2 function2, Function1 function1, Function1 function3, Function2 function4, Function1 function5, rk5 rk5Var, int i2) {
        int i3;
        Function1 function6;
        Function2 function7;
        Function1 function8;
        i4wVar.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(7188309);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(i4wVar) : wceVar.j(i4wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function6 = function1;
            i3 |= wceVar.j(function6) ? 256 : 128;
        } else {
            function6 = function1;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function7 = function4;
            i3 |= wceVar.j(function7) ? 16384 : 8192;
        } else {
            function7 = function4;
        }
        if ((196608 & i2) == 0) {
            function8 = function5;
            i3 |= wceVar.j(function8) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function8 = function5;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            Unit unit = Unit.a;
            boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(i4wVar))) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 896) == 256) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                Function1 function9 = function8;
                fu fuVar = new fu((Object) i4wVar, (Object) function9, (Object) function7, (Object) function6, (Object) function2, (Object) function3, (Continuation) null, (byte) 8);
                wceVar.R0(fuVar);
                objO0 = fuVar;
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) i4wVar, (Object) function2, (Object) function1, (Object) function3, (Object) function4, (Object) function5, i2, (byte) 9);
        }
    }

    public static final void p(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2085773201);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            oo3.h(cn3.o0(R.drawable.alltrails_logo_color_24, wceVar, 0), null, phw.o(l7l.b, 26.0f, 20.0f), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.navigator_better_navigation_upsell_title);
            riy riyVar = riy.Size400;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 2);
        }
    }

    public static final void q(String str, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i2) {
        Function2 function2;
        wce wceVar;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1810414697);
        int i3 = i2 | (wceVar2.h(str) ? 4 : 2);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Object[] objArr = new Object[0];
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new a7f((byte) 26);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            uhl uhlVar = (uhl) al6.K0(objArr, null, str, (Function0) objO0, wceVar2, 3072, 2);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-2134775237);
                function2 = gh5Var2;
                function2.invoke(wceVar, 6);
                wceVar.w(false);
            } else {
                function2 = gh5Var2;
                wceVar.F0(-2134726009);
                boolean zJ = wceVar.j(context) | ((i3 & 14) == 4) | wceVar.h(uhlVar);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    z1c z1cVar = new z1c((Object) context, (Object) str, (Object) uhlVar, (Continuation) null, (byte) 19);
                    wceVar.R0(z1cVar);
                    objO1 = z1cVar;
                }
                isg.k(wceVar, str, (Function2) objO1);
                gh5Var.invoke(wceVar, 6);
                wceVar.w(false);
            }
        } else {
            function2 = gh5Var2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(str, gh5Var, function2, i2, (byte) 10);
        }
    }

    public static final void r(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1422908465);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new x2e(view, b2);
                wceVar.R0(objO0);
            }
            isg.f(view, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 14);
        }
    }

    public static final void s(sv1 sv1Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(767368369);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(sv1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf.u.I(sv1Var.c, null, null, sv1Var.d.getSubtextColor(), uiy.Size50, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qv1(sv1Var, i2, (byte) 0);
        }
    }

    public static final void t(sv1 sv1Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1268454227);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(sv1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float f2 = y29.A;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(yg8.n(ut3.J0(l7lVar, 0.0f, 0.0f, f2, 0.0f, 11), sv1Var.d.getIconBackgroundColor().a(wceVar, 0).a, pwt.a), 20.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            ofj.p.o(gx8.f, "POI Icon", fk3.a.a(a930.P(ut3.F0(phw.n(phw.n(l7lVar, 20.0f), 12.0f), 0.75f), 45.0f), jy9.g), m8g.Small, sv1Var.d.getIconColor(), wceVar, 3120, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qv1(sv1Var, i2, b2);
        }
    }

    public static final void u(sv1 sv1Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1964342154);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(sv1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf.u.J(sv1Var.b, null, null, sv1Var.d.getLabelColor(), viy.Size50, 0, 1, null, null, null, wceVar, 1597440, 934);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qv1(sv1Var, i2, (byte) 1);
        }
    }

    public static final add v(add addVar, CoroutineContext coroutineContext) {
        return ((addVar instanceof dlv) || (addVar instanceof j6n)) ? addVar : new ywr(addVar, coroutineContext);
    }

    public static ti3 w() {
        if (ti3.d) {
            return new ti3();
        }
        return null;
    }

    public static byte[] x(ArrayDeque arrayDeque, int i2) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i2) {
            return bArr;
        }
        int length = i2 - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i2 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static final t0i y(e1i e1iVar) {
        e1iVar.getClass();
        List list = e1iVar.h().k;
        Object obj = null;
        if (list.isEmpty()) {
            return null;
        }
        for (Object obj2 : list) {
            if (S(e1iVar, (t0i) obj2) >= 100.0f) {
                obj = obj2;
                break;
            }
        }
        return (t0i) obj;
    }

    public static final List z(e1i e1iVar) {
        List list = e1iVar.h().k;
        if (list.isEmpty()) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (S(e1iVar, (t0i) obj) >= 100.0f) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
