package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Trace;
import android.widget.FrameLayout;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.CoroutineWorker;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import io.github.crow_misia.libyuv.Yuv;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l3j {
    public static final /* synthetic */ int a = 0;

    public static final int A(float f) {
        return (int) Math.ceil(f);
    }

    public static final LinkedHashMap B(pb2 pb2Var) {
        pb2Var.getClass();
        Map mapA = pb2Var.a();
        mapA.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(mapA.size()));
        for (Map.Entry entry : mapA.entrySet()) {
            linkedHashMap.put(((iwg) entry.getKey()).b, entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List] */
    public static a410 C(ArrayList arrayList, a410 a410Var, lgh lghVar, ClassLoader classLoader) {
        lgh lghVarU;
        arrayList.getClass();
        classLoader.getClass();
        ArrayList<jgh> arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pkh pkhVar = (pkh) it.next();
            dos dosVar = lghVar instanceof dos ? (dos) lghVar : null;
            if (dosVar == null || (lghVarU = fos.U(dosVar)) == null) {
                lghVarU = lghVar;
            }
            String str = pkhVar.b;
            rgh rghVarR = wv7.R(pkhVar.d);
            nb2.D.p(pkhVar, nb2.a[54]);
            arrayList2.add(new jgh(lghVarU, str, rghVarR));
        }
        u52 u52VarT0 = CollectionsKt.T0(arrayList);
        int iA = rjk.a(jz4.q(10, u52VarT0));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it2 = u52VarT0.iterator();
        while (true) {
            s3 s3Var = (s3) it2;
            if (!((Iterator) s3Var.d).hasNext()) {
                break;
            }
            IndexedValue indexedValue = (IndexedValue) s3Var.next();
            linkedHashMap.put(Integer.valueOf(((pkh) indexedValue.b).c), arrayList2.get(indexedValue.a));
        }
        a410 a410Var2 = new a410(arrayList2, linkedHashMap, a410Var);
        int i = 0;
        for (jgh jghVar : arrayList2) {
            int i2 = i + 1;
            ArrayList arrayList3 = ((pkh) arrayList.get(i)).e;
            ?? arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(wv7.Q((nkh) it3.next(), classLoader, a410Var2, null, 8));
            }
            if (arrayList4.isEmpty()) {
                arrayList4 = a.c(h2x.b);
            }
            List list = (List) arrayList4;
            jghVar.getClass();
            list.getClass();
            jghVar.h = list;
            i = i2;
        }
        return a410Var2;
    }

    public static cuq D(String str, guq guqVar) {
        int i;
        str.getClass();
        guqVar.getClass();
        ArrayList<isq> arrayList = new ArrayList();
        List list = guqVar.a;
        int size = list.size();
        int length = str.length();
        long[] jArr = new long[size];
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            long j2 = 0;
            int i5 = 0;
            while (true) {
                i = i2 + 1;
                long jCharAt = str.charAt(i2) - '?';
                j2 |= (jCharAt & 31) << i5;
                i5 += 5;
                if (jCharAt < 32) {
                    break;
                }
                i2 = i;
            }
            j++;
            long j3 = ((1 & j2) != 0 ? ~(j2 >> 1) : j2 >> 1) + jArr[i3];
            jArr[i3] = j3;
            arrayList.add(new isq(j3 / ((Double) guqVar.b.get(i3)).doubleValue(), i4, i3));
            long j4 = size;
            if (j < j4 || j % j4 != 0) {
                i3++;
            } else {
                i4++;
                i3 = 0;
            }
            i2 = i;
        }
        int size2 = list.size() == 1 ? arrayList.size() : (arrayList.size() + 1) / list.size();
        double[][] dArr = new double[size2][];
        for (int i6 = 0; i6 < size2; i6++) {
            dArr[i6] = new double[list.size()];
        }
        for (isq isqVar : arrayList) {
            dArr[isqVar.a][isqVar.b] = isqVar.c;
        }
        return new cuq(dArr, guqVar);
    }

    public static final mtk E(mgl mglVar) {
        mtk mtkVar;
        zks zksVar = new zks();
        zksVar.b = true;
        if (mglVar.e != xqi.k) {
            zksVar.b = false;
            mtkVar = new mtk(mglVar.d());
        } else {
            mtkVar = new mtk();
        }
        mtkVar.l(mglVar, new vs6(new zd00(mtkVar, zksVar, (byte) 8), (byte) 8));
        return mtkVar;
    }

    public static void F() {
        Trace.endSection();
    }

    public static final Type G(gos gosVar) {
        Type[] lowerBounds;
        if (gosVar.isSuspend()) {
            Object objF0 = CollectionsKt.f0(gosVar.v().a());
            ParameterizedType parameterizedType = objF0 instanceof ParameterizedType ? (ParameterizedType) objF0 : null;
            if (Intrinsics.f(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                actualTypeArguments.getClass();
                Object objM = w52.M(actualTypeArguments);
                WildcardType wildcardType = objM instanceof WildcardType ? (WildcardType) objM : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) w52.w(lowerBounds);
                }
            }
        }
        return null;
    }

    public static String H() {
        return w7v.a;
    }

    public static final wkk I(wkk wkkVar) {
        vbd vbdVar = wkkVar.c;
        float f = vbdVar.c;
        vbd vbdVar2 = wkkVar.d;
        float f2 = vbdVar2.d;
        float f3 = f * f2;
        float f4 = vbdVar2.c;
        float f5 = vbdVar.d;
        float f6 = f4 * f5;
        vbd vbdVar3 = wkkVar.b;
        float f7 = vbdVar3.c;
        float f8 = f7 * f2;
        float f9 = vbdVar3.d;
        float f10 = f4 * f9;
        float f11 = f7 * f5;
        float f12 = f * f9;
        vbd vbdVar4 = wkkVar.a;
        float f13 = vbdVar4.c;
        float f14 = f2 * f13;
        float f15 = vbdVar4.d;
        float f16 = f4 * f15;
        float f17 = f5 * f13;
        float f18 = f * f15;
        float f19 = f9 * f13;
        float f20 = f7 * f15;
        float f21 = vbdVar3.b;
        float f22 = f3 * f21;
        float f23 = vbdVar.b;
        float f24 = (f10 * f23) + f22;
        float f25 = vbdVar2.b;
        float f26 = ((f11 * f25) + f24) - ((f12 * f25) + ((f8 * f23) + (f6 * f21)));
        float f27 = ((f18 * f25) + ((f23 * f14) + (vbdVar4.b * f6))) - ((vbdVar2.b * f17) + ((vbdVar.b * f16) + (vbdVar4.b * f3)));
        float f28 = vbdVar4.b;
        float f29 = f8 * f28;
        float f30 = vbdVar3.b;
        float f31 = (f16 * f30) + f29;
        float f32 = vbdVar2.b;
        float f33 = ((f19 * f32) + f31) - ((f32 * f20) + ((f14 * f30) + (f10 * f28)));
        float f34 = (f17 * f30) + (f12 * f28);
        float f35 = vbdVar.b;
        float f36 = ((f20 * f35) + f34) - ((f35 * f19) + ((f30 * f18) + (f28 * f11)));
        float f37 = ((vbdVar2.a * f12) + ((vbdVar.a * f8) + (vbdVar3.a * f6))) - ((vbdVar2.a * f11) + ((vbdVar.a * f10) + (vbdVar3.a * f3)));
        float f38 = vbdVar4.a;
        float f39 = f3 * f38;
        float f40 = vbdVar.a;
        float f41 = (f16 * f40) + f39;
        float f42 = vbdVar2.a;
        float f43 = ((f17 * f42) + f41) - ((f18 * f42) + ((f14 * f40) + (f6 * f38)));
        float f44 = vbdVar3.a;
        float f45 = f19 * f42;
        float f46 = ((f20 * f42) + ((f14 * f44) + (f10 * f38))) - (f45 + ((f16 * f44) + (f8 * f38)));
        float f47 = f19 * f40;
        float f48 = f20 * f40;
        float f49 = (f47 + ((f18 * f44) + (f11 * f38))) - (f48 + ((f17 * f44) + (f12 * f38)));
        float f50 = vbdVar2.b;
        float f51 = f40 * f50;
        float f52 = vbdVar.b;
        float f53 = f42 * f52;
        float f54 = f44 * f50;
        float f55 = vbdVar3.b;
        float f56 = f42 * f55;
        float f57 = f44 * f52;
        float f58 = f40 * f55;
        float f59 = f50 * f38;
        float f60 = vbdVar4.b;
        float f61 = f42 * f60;
        float f62 = f52 * f38;
        float f63 = f40 * f60;
        float f64 = f55 * f38;
        float f65 = f44 * f60;
        float f66 = vbdVar3.d;
        float f67 = f51 * f66;
        float f68 = vbdVar.d;
        float f69 = (f56 * f68) + f67;
        float f70 = vbdVar2.d;
        float f71 = ((f57 * f70) + f69) - ((f58 * f70) + ((f54 * f68) + (f53 * f66)));
        float f72 = vbdVar4.d;
        float f73 = ((f63 * f70) + ((f59 * f68) + (f53 * f72))) - ((f62 * f70) + ((f61 * f68) + (f51 * f72)));
        float f74 = f70 * f65;
        float f75 = ((f64 * f70) + ((f61 * f66) + (f54 * f72))) - (f74 + ((f59 * f66) + (f56 * f72)));
        float f76 = ((f65 * f68) + ((f66 * f62) + (f72 * f58))) - ((vbdVar.d * f64) + ((vbdVar3.d * f63) + (vbdVar4.d * f57)));
        float f77 = vbdVar.c;
        float f78 = f54 * f77;
        float f79 = vbdVar2.c;
        float f80 = (f58 * f79) + f78;
        float f81 = vbdVar3.c;
        float f82 = ((f53 * f81) + f80) - ((f56 * f77) + ((f51 * f81) + (f57 * f79)));
        float f83 = f62 * f79;
        float f84 = vbdVar4.c;
        float f85 = f53 * f84;
        float f86 = ((f61 * f77) + ((f51 * f84) + f83)) - (f85 + ((f63 * f79) + (f59 * f77)));
        float f87 = f56 * f84;
        float f88 = (f87 + ((f65 * f79) + (f59 * f81))) - ((f61 * vbdVar3.c) + ((f54 * vbdVar4.c) + (vbdVar2.c * f64)));
        float f89 = vbdVar.c;
        float f90 = vbdVar4.c;
        float f91 = vbdVar3.c;
        float f92 = f63 * f91;
        float f93 = f58 * f90;
        float f94 = (f92 + ((f57 * f90) + (f64 * f89))) - (f93 + ((f65 * f89) + (f62 * f91)));
        float f95 = (vbdVar2.a * f36) + (vbdVar.a * f33) + (vbdVar3.a * f27) + (vbdVar4.a * f26);
        return new wkk(new vbd(f26 / f95, f27 / f95, f33 / f95, f36 / f95), new vbd(f37 / f95, f43 / f95, f46 / f95, f49 / f95), new vbd(f71 / f95, f73 / f95, f75 / f95, f76 / f95), new vbd(f82 / f95, f86 / f95, f88 / f95, f94 / f95));
    }

    public static final mtk J(xqi xqiVar, Function1 function1) {
        xqiVar.getClass();
        mtk mtkVar = xqiVar.e != xqi.k ? new mtk(function1.invoke(xqiVar.d())) : new mtk();
        mtkVar.l(xqiVar, new vs6(new zd00(mtkVar, function1, (byte) 7), (byte) 8));
        return mtkVar;
    }

    public static final i550 K(gos gosVar, String str) {
        str.getClass();
        tab tabVarO = xa20.o(str);
        ArrayList arrayList = (ArrayList) tabVarO.b;
        boolean zF = Intrinsics.f(CollectionsKt.f0(arrayList), "Lkotlin/jvm/internal/DefaultConstructorMarker;");
        int size = mwr.J(gosVar).size() + (zF ? 1 : 0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(CollectionsKt.F0(arrayList.size() - size, arrayList));
        for (Pair pair : CollectionsKt.U0(mwr.J(gosVar), CollectionsKt.G0(size, arrayList))) {
            vfh vfhVar = (vfh) pair.b;
            String str2 = (String) pair.c;
            vfhVar.getClass();
            if ((vfhVar instanceof hos) && ((hos) vfhVar).n() && xa20.i(vfhVar.getType())) {
                Iterator it = zlv.g(vlv.e(vfhVar.getType(), hbw.y), 1).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (xa20.k((fgh) it.next())) {
                            linkedHashSet.add(Integer.valueOf(arrayList2.size()));
                            peh pehVarO = vfhVar.getType().o();
                            pehVarO.getClass();
                            StringBuilder sb = new StringBuilder("L");
                            String strReplace = ((ieh) ((ceh) pehVarO)).c.getName().replace(CoreConstants.DOT, '/');
                            strReplace.getClass();
                            sb.append(strReplace);
                            sb.append(';');
                            arrayList2.add(sb.toString());
                            break;
                        }
                    }
                }
            }
            arrayList2.add(str2);
        }
        if (zF) {
            arrayList2.add("Lkotlin/jvm/internal/DefaultConstructorMarker;");
        }
        return linkedHashSet.isEmpty() ? new i550(str, jaa.b) : new i550(CollectionsKt.b0(arrayList2, "", "(", ")", null, 56).concat((String) tabVarO.c), linkedHashSet);
    }

    public static final fhl L(String str, Function1 function1, rk5 rk5Var, int i) {
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.G0(923020361);
        if ((i & 2) != 0) {
            function1 = zoa.J;
        }
        wceVar.G0(1424240517);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(str);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            context.getClass();
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    k530.f("Permissions should be called in the context of an Activity");
                    return null;
                }
                if (baseContext instanceof Activity) {
                    objO0 = new fhl(str, context, (Activity) baseContext);
                    wceVar.R0(objO0);
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                baseContext.getClass();
            }
        }
        wceVar.w(false);
        fhl fhlVar = (fhl) objO0;
        vzd.d(fhlVar, null, wceVar, 0);
        wj wjVar = new wj(false);
        wceVar.G0(511388516);
        boolean zH2 = wceVar.h(fhlVar) | wceVar.h(function1);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = new d81(fhlVar, function1, (byte) 15);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        foj fojVarT = nh60.t(wjVar, (Function1) objO1, wceVar, 8);
        isg.e(fhlVar, fojVarT, new d81(fhlVar, fojVarT, (byte) 14), wceVar);
        wceVar.w(false);
        wceVar.w(false);
        return fhlVar;
    }

    public static void M(Context context, Uri uri, int i) {
        int i2 = (i & 32) != 0 ? 2 : 1;
        context.getClass();
        uri.getClass();
        o0n o0nVar = new o0n();
        o0nVar.e(false);
        o0nVar.f();
        o0nVar.d(i2);
        o0nVar.a().w(context, uri);
    }

    public static final mtk N(mgl mglVar, Function1 function1) {
        xqi xqiVar;
        els elsVar = new els();
        Object obj = mglVar.e;
        Object obj2 = xqi.k;
        mtk mtkVar = (obj == obj2 || (xqiVar = (xqi) function1.invoke(mglVar.d())) == null || xqiVar.e == obj2) ? new mtk() : new mtk(xqiVar.d());
        mtkVar.l(mglVar, new vs6(new y5z(function1, elsVar, mtkVar, (byte) 8), (byte) 8));
        return mtkVar;
    }

    public static final o7l O(lly llyVar, boolean z, lgl lglVar, x5i x5iVar, vmd vmdVar, e2o e2oVar) {
        o7l o7lVarA = owx.a(l7l.b, 8675309, new szh(new dn6(x5iVar, (byte) 4), (byte) 1));
        m0c m0cVar = new m0c(x5iVar, vmdVar, z, llyVar, e2oVar);
        if (z) {
            o7lVarA = e78.p(o7lVarA, new y7l(m0cVar, lglVar, (byte) 3));
        }
        o7l o7lVarD = o7lVarA.d(new mwx(llyVar.A, llyVar.z, null, new s51(llyVar, (byte) 5), 4));
        qsq.a.getClass();
        return j740.P(o7lVarD, hzg.e);
    }

    public static final void P(bvt bvtVar) {
        if (((AtomicBoolean) bvtVar.g.f).get()) {
            k530.f("Database is closed");
        }
    }

    public static final void Q(bvt bvtVar, ia8 ia8Var) {
        boolean zContainsKey;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setN = bvtVar.n();
        List list = ia8Var.r;
        pnj pnjVar = ia8Var.d;
        int size = list.size();
        boolean[] zArr = new boolean[size];
        Iterator it = setN.iterator();
        while (true) {
            int i = -1;
            if (!it.hasNext()) {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            k530.l("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            return;
                        } else if (i2 < 0) {
                            break;
                        } else {
                            size2 = i2;
                        }
                    }
                }
                for (r3l r3lVar : bvtVar.e(linkedHashMap)) {
                    int i3 = r3lVar.a;
                    byte b = r3lVar.b;
                    LinkedHashMap linkedHashMap2 = pnjVar.a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i3))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i3));
                        if (map == null) {
                            map = aaa.b;
                            map.getClass();
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(b));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        pnjVar.a(r3lVar);
                    }
                }
                return;
            }
            ceh cehVar = (ceh) it.next();
            int size3 = list.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i4 = size3 - 1;
                    if (cehVar.q(list.get(size3))) {
                        zArr[size3] = true;
                        i = size3;
                        break;
                    } else if (i4 < 0) {
                        break;
                    } else {
                        size3 = i4;
                    }
                }
            }
            if (i < 0) {
                bwm.t("A required auto migration spec (", cehVar.t(), ") is missing in the database configuration.");
                return;
            }
            linkedHashMap.put(cehVar, list.get(i));
        }
    }

    public static final void R(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                wg3.l(fbu.f(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                return;
            }
        }
    }

    public static final void S(bvt bvtVar, ia8 ia8Var) {
        LinkedHashMap linkedHashMapP = bvtVar.p();
        List list = ia8Var.q;
        boolean[] zArr = new boolean[list.size()];
        for (Map.Entry entry : linkedHashMapP.entrySet()) {
            ceh cehVar = (ceh) entry.getKey();
            for (ceh cehVar2 : (List) entry.getValue()) {
                int size = list.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i = size - 1;
                    if (cehVar2.q(list.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i < 0) {
                            size = -1;
                            break;
                        }
                        size = i;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + cehVar2.t() + ") for " + cehVar.t() + " is missing in the database configuration.").toString());
                }
                Object obj = list.get(size);
                cehVar2.getClass();
                obj.getClass();
                bvtVar.j.put(cehVar2, obj);
            }
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            if (!zArr[size2]) {
                k530.l(d6e.n("Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", list.get(size2)));
                return;
            } else if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    public static void T(int i, int i2) {
        String strI;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strI = vzd.I("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    k530.l(fbu.f(i2, "negative size: "));
                    return;
                }
                strI = vzd.I("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strI);
        }
    }

    public static void U(int i, int i2, int i3) {
        String strV;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strV = V(i, i3, "start index");
            } else {
                strV = (i2 < 0 || i2 > i3) ? V(i2, i3, "end index") : vzd.I("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strV);
        }
    }

    public static String V(int i, int i2, String str) {
        if (i < 0) {
            return vzd.I("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return vzd.I("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        k530.l(fbu.f(i2, "negative size: "));
        return null;
    }

    public static final void a(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1613499113);
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            jy9.r.t(new bpy(R.string.navigator_start), null, function0, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, y29.C, 7), null, false, false, a9g.b, ex8.k, 0, 0, wceVar, ((i2 << 6) & 896) | 113246256, 0, 3696);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 12);
        }
    }

    public static final void b(boolean z, a8g a8gVar, Function0 function0, rk5 rk5Var, int i) {
        bx8 bx8Var;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(858229842);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8Var = bx8.u;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.D;
            }
            vlf.j.x(bx8Var, uq50.d0(wceVar, R.string.accessibility_navigator_close_button_content_description), uq50.d0(wceVar, R.string.accessibility_navigator_close_button_on_click_label), u2j.C(l7l.b, "close_button_for_map", wceVar), false, a8gVar, null, y7g.b, function0, wceVar, 12779520 | ((i2 << 18) & 234881024), 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy(z, (Object) a8gVar, (b4e) function0, i, (byte) 18);
        }
    }

    public static final void c(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1960423167);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            zfx.b.getClass();
            float f = y29.D;
            l7l l7lVar = l7l.b;
            vlfVar.I(cpyVar, ut3.H0(l7lVar, f, 0.0f, 2), new uhy(3), l29Var, uiyVar, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 992);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 3);
        }
    }

    public static final void d(String str, String str2, ufx ufxVar, x8g x8gVar, boolean z, rk5 rk5Var, int i) {
        String str3 = str;
        String str4 = str2;
        str3.getClass();
        str4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(822272482);
        int i2 = i | (wceVar.h(str3) ? 4 : 2) | (wceVar.h(str4) ? 32 : 16) | (wceVar.h(ufxVar) ? 256 : 128) | (wceVar.h(x8gVar) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj.p.o(x8gVar, cy3.h(R.string.trail_difficulty_icon_content_description, 0, wceVar), null, m8g.Medium, ufxVar, wceVar, ((i2 >> 9) & 14) | 3072 | ((i2 << 6) & 57344), 4);
            o7l o7lVarJ0 = ut3.J0(l7lVar, y29.D, 0.0f, 0.0f, 0.0f, 14);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            str3 = str;
            vlfVar.J(new apy(str3), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar.w(true);
            wceVar.w(true);
            str4 = str2;
            apy apyVar = new apy(str4);
            mx8 mx8Var = zfx.a;
            vlfVar.C(apyVar, tiy.Size150, ut3.J0(l7lVar, 0.0f, y29.A, 0.0f, y29.E, 5), null, null, o29.d, 0, 0, null, wceVar, 48, 0, 984);
            wceVar = wceVar;
            if (z) {
                wceVar.F0(-1518920120);
                j62.i(null, hz8.d.d(wceVar), 1.0f, wceVar, 384, 9);
                wceVar.w(false);
            } else {
                wceVar.F0(-1518814410);
                wceVar.w(false);
            }
            jwo.t(l7lVar, y29.G, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(str3, str4, ufxVar, x8gVar, z, i);
        }
    }

    public static final void e(bpy bpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(216336977);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.H;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            b2p b2pVarO0 = cn3.o0(R.drawable.img_navigate_free, wceVar, 0);
            o7l o7lVarG = phw.g(phw.r(l7lVar, 90.0f), 120.0f);
            owt owtVarB = pwt.b(y29.p);
            o7lVarG.getClass();
            oo3.h(b2pVarO0, uq50.d0(wceVar, R.string.navigator_free_dialog_content_description_img), isg.X(o7lVarG, 12.0f, owtVarB, false, 28), null, ofj.l, 0.0f, null, wceVar, 24584, SyslogConstants.LOG_AUDIT);
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            vlf.u.y(bpyVar, null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 994);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, y29.E));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new an9(bpyVar, i, (byte) 1);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-958596168);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarR = phw.r(phw.g(l7l.b, 16.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 10);
        }
    }

    public static final void g(qux quxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1792208519);
        int i2 = i | (wceVar.h(quxVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new o0x((byte) 27);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO0);
            zfx.b.getClass();
            byte b = 25;
            j42 j42Var = new j42(y29.B, true, new b31(b));
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            rj3.a(yg8.n(phw.n(l7lVar, 16.0f), quxVar.b, pwt.b(y29.k)), wceVar, 0);
            idu iduVarA2 = hdu.a(new j42(y29.A, true, new b31(b)), ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.J(quxVar.a, null, null, null, viy.Size100, 0, 1, null, null, null, wceVar, 1597440, 942);
            vlfVar.I(quxVar.c.b, null, null, o29.d, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(quxVar, i, (byte) 10);
        }
    }

    public static final void h(k2j k2jVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        k2jVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1310512699);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(k2jVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            elj eljVarV = shj.V(k2jVar.getDotRes(), wceVar2, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, Integer.MAX_VALUE, wceVar2, 958);
            boolean zH = wceVar2.h(rkjVarM);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new haf(rkjVarM, b);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            e78.c(eljVarV, (Function0) objO0, null, false, false, false, false, null, false, null, null, ofj.h, false, false, null, null, false, wceVar, 0, 48, 129020);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k3j(k2jVar, i, (byte) 0);
        }
    }

    public static final void i(o7l o7lVar, g3j g3jVar, gh5 gh5Var, long j, k2j k2jVar, rk5 rk5Var, int i) {
        int i2;
        long j2;
        o7lVar.getClass();
        k2jVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2021754531);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(g3jVar) : wceVar.j(g3jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            j2 = j;
            i2 |= wceVar.g(j2) ? 2048 : 1024;
        } else {
            j2 = j;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.f(k2jVar.ordinal()) ? 16384 : 8192;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (g3jVar instanceof e3j) {
            wceVar.F0(-1762564660);
            ((e3j) g3jVar).b.invoke(o7lVar, wceVar, Integer.valueOf(i2 & 14));
            wceVar.w(false);
        } else {
            wceVar.F0(-1762482386);
            gh5Var.invoke(o7lVar, wceVar, Integer.valueOf(((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 14)));
            j740.g(g3jVar instanceof f3j, null, null, bpa.g(null, 3), null, szr.K(2120558500, wceVar, new my9((Object) o7lVar, j2, (Object) k2jVar, (byte) 3)), wceVar, 199680, 22);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j3j(o7lVar, g3jVar, gh5Var, j, k2jVar, i);
        }
    }

    public static final void j(k2j k2jVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1891693106);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(k2jVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            eo1.h(null, null, vz4.c(k2jVar.getBackgroundColor().a(wceVar, 0).a, 0.4f), 0L, null, 0.0f, szr.K(1037644306, wceVar, new i3j(k2jVar)), wceVar, 1572864, 59);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k3j(k2jVar, i, b);
        }
    }

    public static final void k(k2j k2jVar, rk5 rk5Var, int i) {
        k2jVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(532546719);
        if (wceVar.t0(i & 1, (i & 19) != 18)) {
            j740.g(true, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1048226953, wceVar, new pqg((Object) k2jVar, (byte) 5)), wceVar, 200070, 18);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i3j(k2jVar, i);
        }
    }

    public static final void l(int i, int i2, rk5 rk5Var, Function0 function0, boolean z) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-70875082);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(1684505080);
            float f = xbg.a;
            int i4 = i3;
            gsv.k.u(function0, null, i, null, wceVar, (i4 & 14) | ((i4 << 3) & 896), 10);
            wceVar.w(false);
        } else {
            int i5 = i3;
            wceVar.F0(1684639248);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            elv elvVar = elv.j;
            ka3 ka3Var = jy9.g;
            fk3 fk3Var = fk3.a;
            elvVar.M(i5 & 14, wceVar, fk3Var.a(l7lVar, ka3Var), function0);
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.k);
            zfx.b.getClass();
            e250.y(i, (i5 >> 3) & 14, 0, wceVar, ut3.J0(o7lVarA, 0.0f, 0.0f, y29.D, y29.C, 3));
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ouj(i, i2, function0, z);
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
    public static final void m(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        boolean z2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1472897171);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 3456;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zyu zyuVarL = szr.L(wceVar);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(szr.V(phw.e(l7lVar, 1.0f), zyuVarL, 14), y29.E);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wceVar.F0(662643774);
            x2j.y(function0, function1, wceVar, i2 & 126);
            e78.d(wceVar, phw.g(l7lVar, y29.H));
            wceVar.w(false);
            cpy bpyVar = new bpy(R.string.trail_difficulty_more_about_difficulty_title);
            vlf vlfVar = vlf.u;
            riy riyVar = riy.Size300;
            float f = y29.G;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            cpy cpyVarG = dpy.g(R.string.trail_difficulty_more_about_difficulty_disclaimer_one, new bpy(R.string.trail_link_difficulty_ratings_url));
            mx8 mx8Var = zfx.a;
            ufx ufxVar = o29.d;
            yiy yiyVar = tiy.Size150;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7);
            boolean zJ = wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new k2k(context, b);
                wceVar.R0(objO0);
            }
            vlfVar.z(cpyVarG, yiyVar, o7lVarJ0, ufxVar, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1904);
            boolean z3 = false;
            vlfVar.C(new bpy(R.string.trail_difficulty_more_about_difficulty_disclaimer_two), tiy.Size200, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, ufxVar, 0, 0, null, wceVar, 48, 0, 984);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, y29.D));
            List listJ = iz4.j(b600.f, d600.f, c600.f, e600.f);
            wceVar.F0(-1641140053);
            int i3 = 0;
            for (Object obj : listJ) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                f600 f600Var = (f600) obj;
                boolean z4 = z3;
                d(f600Var.b.c(wceVar, z4 ? 1 : 0), f600Var.c.c(wceVar, z4 ? 1 : 0), f600Var.d, f600Var.e, i3 != iz4.i(listJ), wceVar, 0);
                i3 = i4;
                z3 = false;
            }
            wceVar.w(z3);
            z2 = true;
            wceVar.w(true);
        } else {
            wceVar.w0();
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh8(i, function0, function1, z2);
        }
    }

    public static final void n(FrameLayout frameLayout, rk5 rk5Var, int i) {
        frameLayout.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-572314197);
        int i2 = (wceVar.e(307.0f) ? 4 : 2) | i | (wceVar.j(frameLayout) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(phw.g(l7l.b, 307.0f), 1.0f);
            boolean zJ = wceVar.j(frameLayout);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new qyj((Object) frameLayout, (byte) 21);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new i1m((byte) 11);
                wceVar.R0(objO1);
            }
            szr.d(function1, o7lVarE, null, (Function1) objO1, null, wceVar, 3072, 20);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pfm(frameLayout, i);
        }
    }

    public static final void o(ikp ikpVar, o7l o7lVar, rk5 rk5Var, int i) {
        ikpVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-433750451);
        byte b = 4;
        int i2 = (wceVar.h(ikpVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            float fW = yg8.w(wceVar, R.dimen.space_300);
            jy9 jy9Var = jy9.t;
            o7l o7lVarQ = yg8.Q(o7lVar, ikpVar.a, new z24(fW, b), wceVar, (i2 >> 3) & 14);
            mx8 mx8Var = zfx.a;
            jy9Var.C(yg8.n(o7lVarQ, py8.d.d(wceVar), bb20.k), null, 0.0f, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(ikpVar, o7lVar, i, b);
        }
    }

    public static final void p(boolean z, cpy cpyVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        cpyVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-344376653);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            if (z) {
                wceVar.F0(1352209005);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new ryp((byte) 25);
                    wceVar.R0(objO0);
                }
                yg8.b(48, 1, wceVar, (Function0) objO0, false);
                wceVar.w(false);
            } else {
                wceVar.F0(1352303183);
                wceVar.w(false);
            }
            c5q.e(z, null, 0.0f, false, null, null, szr.K(364483815, wceVar, new xjr(function0, function2, cpyVar, function1)), wceVar, (i2 & 14) | 1572864, 62);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(z, cpyVar, function0, function1, function2, i);
        }
    }

    public static final void q(final Function0 function0, final o7l o7lVar, int i, int i2, int i3, rk5 rk5Var, final int i4, final int i5) {
        Function0 function1;
        int i6;
        final int i7;
        final int i8;
        final int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(759866274);
        if ((i4 & 6) == 0) {
            function1 = function0;
            i6 = (wceVar.j(function1) ? 4 : 2) | i4;
        } else {
            function1 = function0;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= 128;
        }
        if ((i4 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                i7 = i2;
                int i14 = wceVar.f(i7) ? 2048 : 1024;
                i6 |= i14;
            } else {
                i7 = i2;
            }
            i6 |= i14;
        } else {
            i7 = i2;
        }
        if ((i4 & 24576) == 0) {
            i6 |= 8192;
        }
        if (wceVar.t0(i6 & 1, (i6 & 9363) != 9362)) {
            wceVar.y0();
            if ((i4 & 1) == 0 || wceVar.R()) {
                int i15 = i6 & (-897);
                if ((i5 & 8) != 0) {
                    i15 = i6 & (-8065);
                    i10 = R.string.gallery_retry_message;
                } else {
                    i10 = i7;
                }
                int i16 = i15 & (-57345);
                i11 = R.string.gallery_retry_title;
                i12 = i16;
                i13 = R.string.gallery_retry_cta;
            } else {
                wceVar.w0();
                int i17 = i6 & (-897);
                if ((i5 & 8) != 0) {
                    i17 = i6 & (-8065);
                }
                int i18 = i17 & (-57345);
                i11 = i;
                i12 = i18;
                i10 = i7;
                i13 = i3;
            }
            wceVar.x();
            x05 x05VarA = v05.a(new j42(8.0f, false, new pt3((byte) 25)), jy9.p, wceVar, 54);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(i11), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.C(new bpy(i10), tiy.Size200, null, null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1004);
            jy9.r.y(new bpy(i13), null, function1, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i12 << 6) & 896) | 24624, 4072);
            wceVar = wceVar;
            wceVar.w(true);
            int i19 = i13;
            i7 = i10;
            i8 = i11;
            i9 = i19;
        } else {
            wceVar.w0();
            i8 = i;
            i9 = i3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cdt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l3j.q(function0, o7lVar, i8, i7, i9, (rk5) obj, p45.i0(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final void r(dol dolVar, bou bouVar, imi imiVar, osu osuVar, lse lseVar, Function0 function0, Function0 function1, usf usfVar, j4y j4yVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        int i2;
        dolVar.getClass();
        imiVar.getClass();
        osuVar.getClass();
        lseVar.getClass();
        function0.getClass();
        function1.getClass();
        j4yVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1167598471);
        int i3 = i | (wceVar2.j(dolVar) ? 4 : 2) | (wceVar2.h(bouVar) ? 32 : 16) | (wceVar2.j(imiVar) ? 256 : 128) | (wceVar2.j(osuVar) ? 2048 : 1024) | (wceVar2.h(lseVar) ? 16384 : 8192) | (wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(usfVar) ? 8388608 : 4194304) | (wceVar2.h(j4yVar) ? 67108864 : 33554432) | (wceVar2.h(o7lVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, (i3 & 306783379) != 306783378)) {
            String strA = bouVar.a();
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            boolean z = ((i3 & 896) == 256 || wceVar2.j(imiVar)) | ((234881024 & i3) == 67108864) | ((458752 & i3) == 131072) | ((i3 & 7168) == 2048 || wceVar2.j(osuVar)) | ((57344 & i3) == 16384) | ((29360128 & i3) == 8388608 || wceVar2.j(usfVar));
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                i2 = i3;
                tx4 tx4Var = new tx4(j4yVar, imiVar, function0, function1, osuVar, lseVar, usfVar, (byte) 7);
                wceVar2.R0(tx4Var);
                objO0 = tx4Var;
            } else {
                i2 = i3;
            }
            wceVar = wceVar2;
            p45.i(dolVar, strA, o7lVarD, null, null, null, null, null, (Function1) objO0, wceVar, i2 & 14, 1016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xi7(dolVar, bouVar, imiVar, osuVar, lseVar, function0, function1, usfVar, j4yVar, o7lVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x012d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x016e  */
    /* JADX WARN: Code duplicated, block: B:118:0x017b  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void s(l3w l3wVar, Function1 function1, boolean z, boolean z2, Function1 function2, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        Function1 function3;
        int i7;
        int i8;
        y3e y3eVar2;
        int i9;
        boolean z5;
        boolean z6;
        boolean z7;
        Function1 function4;
        y3e y3eVar3;
        f6s f6sVarE;
        boolean z8;
        boolean z9;
        pk5 pk5Var;
        Function1 function5;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objO0;
        boolean z14;
        Object objO1;
        boolean z15;
        Object objO2;
        Object objO3;
        l3wVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(718222290);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(l3wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= wceVar.i(z3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (wceVar.i(z4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function3 = function2;
                        if (wceVar.j(function3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            y3eVar2 = y3eVar;
                            if (wceVar.j(y3eVar2)) {
                                i9 = 131072;
                            } else {
                                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 74899) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (wceVar.t0(i3 & 1, z5)) {
                            if (i11 != 0) {
                                z8 = false;
                            } else {
                                z8 = z3;
                            }
                            if (i4 != 0) {
                                z9 = true;
                            } else {
                                z9 = z4;
                            }
                            pk5Var = qk5.a;
                            if (i6 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qhv((byte) 14);
                                    wceVar.R0(objO3);
                                }
                                function5 = (Function1) objO3;
                            } else {
                                function5 = function3;
                            }
                            if (i8 != 0) {
                                y3eVar2 = coj.f;
                            }
                            if ((i3 & 7168) == 2048) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            i10 = i3 & SyslogConstants.LOG_ALERT;
                            if (i10 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            boolean z16 = z10 | z11;
                            if ((57344 & i3) == 16384) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = z16 | z12;
                            objO0 = wceVar.o0();
                            if (z13 || objO0 == pk5Var) {
                                objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                                wceVar.R0(objO0);
                            }
                            Function1 function6 = (Function1) objO0;
                            if (i10 == 32) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            objO1 = wceVar.o0();
                            if (z14 || objO1 == pk5Var) {
                                objO1 = new jrr(function1, (byte) 21);
                                wceVar.R0(objO1);
                            }
                            Function0 function0 = (Function0) objO1;
                            z15 = i10 == 32;
                            objO2 = wceVar.o0();
                            if (z15 || objO2 == pk5Var) {
                                objO2 = new jrr(function1, (byte) 22);
                                wceVar.R0(objO2);
                            }
                            int i12 = i3 & 14;
                            int i13 = i3 << 3;
                            u2j.p(l3wVar, function6, null, z8, function0, (Function0) objO2, y3eVar2, wceVar, i12 | (i13 & 7168) | (i13 & 3670016), 4);
                            function4 = function5;
                            z6 = z8;
                            z7 = z9;
                        } else {
                            wceVar.w0();
                            z6 = z3;
                            z7 = z4;
                            function4 = function3;
                        }
                        y3eVar3 = y3eVar2;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                        }
                    }
                    i3 |= 196608;
                    y3eVar2 = y3eVar;
                    if ((i3 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i3 & 1, z5)) {
                        if (i11 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        pk5Var = qk5.a;
                        if (i6 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qhv((byte) 14);
                                wceVar.R0(objO3);
                            }
                            function5 = (Function1) objO3;
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            y3eVar2 = coj.f;
                        }
                        if ((i3 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i10 = i3 & SyslogConstants.LOG_ALERT;
                        if (i10 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z17 = z10 | z11;
                        if ((57344 & i3) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z17 | z12;
                        objO0 = wceVar.o0();
                        if (z13) {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        }
                        Function1 function7 = (Function1) objO0;
                        if (i10 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z14) {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        }
                        Function0 function8 = (Function0) objO1;
                        if (i10 == 32) {
                        }
                        objO2 = wceVar.o0();
                        if (z15) {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        } else {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        }
                        int i14 = i3 & 14;
                        int i15 = i3 << 3;
                        u2j.p(l3wVar, function7, null, z8, function8, (Function0) objO2, y3eVar2, wceVar, i14 | (i15 & 7168) | (i15 & 3670016), 4);
                        function4 = function5;
                        z6 = z8;
                        z7 = z9;
                    } else {
                        wceVar.w0();
                        z6 = z3;
                        z7 = z4;
                        function4 = function3;
                    }
                    y3eVar3 = y3eVar2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                    }
                }
                i3 |= 24576;
                function3 = function2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        y3eVar2 = y3eVar;
                        if (wceVar.j(y3eVar2)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i3 & 1, z5)) {
                        if (i11 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        pk5Var = qk5.a;
                        if (i6 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qhv((byte) 14);
                                wceVar.R0(objO3);
                            }
                            function5 = (Function1) objO3;
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            y3eVar2 = coj.f;
                        }
                        if ((i3 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i10 = i3 & SyslogConstants.LOG_ALERT;
                        if (i10 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z18 = z10 | z11;
                        if ((57344 & i3) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z18 | z12;
                        objO0 = wceVar.o0();
                        if (z13) {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        }
                        Function1 function9 = (Function1) objO0;
                        if (i10 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z14) {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        }
                        Function0 function10 = (Function0) objO1;
                        if (i10 == 32) {
                        }
                        objO2 = wceVar.o0();
                        if (z15) {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        } else {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        }
                        int i16 = i3 & 14;
                        int i17 = i3 << 3;
                        u2j.p(l3wVar, function9, null, z8, function10, (Function0) objO2, y3eVar2, wceVar, i16 | (i17 & 7168) | (i17 & 3670016), 4);
                        function4 = function5;
                        z6 = z8;
                        z7 = z9;
                    } else {
                        wceVar.w0();
                        z6 = z3;
                        z7 = z4;
                        function4 = function3;
                    }
                    y3eVar3 = y3eVar2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                    }
                }
                i3 |= 196608;
                y3eVar2 = y3eVar;
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z19 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z19 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function11 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function12 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i18 = i3 & 14;
                    int i19 = i3 << 3;
                    u2j.p(l3wVar, function11, null, z8, function12, (Function0) objO2, y3eVar2, wceVar, i18 | (i19 & 7168) | (i19 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 3072;
            z4 = z2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function3 = function2;
                    if (wceVar.j(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        y3eVar2 = y3eVar;
                        if (wceVar.j(y3eVar2)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i3 & 1, z5)) {
                        if (i11 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        pk5Var = qk5.a;
                        if (i6 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qhv((byte) 14);
                                wceVar.R0(objO3);
                            }
                            function5 = (Function1) objO3;
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            y3eVar2 = coj.f;
                        }
                        if ((i3 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i10 = i3 & SyslogConstants.LOG_ALERT;
                        if (i10 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z110 = z10 | z11;
                        if ((57344 & i3) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z110 | z12;
                        objO0 = wceVar.o0();
                        if (z13) {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        }
                        Function1 function13 = (Function1) objO0;
                        if (i10 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z14) {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        }
                        Function0 function14 = (Function0) objO1;
                        if (i10 == 32) {
                        }
                        objO2 = wceVar.o0();
                        if (z15) {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        } else {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        }
                        int i110 = i3 & 14;
                        int i111 = i3 << 3;
                        u2j.p(l3wVar, function13, null, z8, function14, (Function0) objO2, y3eVar2, wceVar, i110 | (i111 & 7168) | (i111 & 3670016), 4);
                        function4 = function5;
                        z6 = z8;
                        z7 = z9;
                    } else {
                        wceVar.w0();
                        z6 = z3;
                        z7 = z4;
                        function4 = function3;
                    }
                    y3eVar3 = y3eVar2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                    }
                }
                i3 |= 196608;
                y3eVar2 = y3eVar;
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z111 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z111 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function15 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function16 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i112 = i3 & 14;
                    int i113 = i3 << 3;
                    u2j.p(l3wVar, function15, null, z8, function16, (Function0) objO2, y3eVar2, wceVar, i112 | (i113 & 7168) | (i113 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 24576;
            function3 = function2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z112 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z112 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function17 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function18 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i114 = i3 & 14;
                    int i115 = i3 << 3;
                    u2j.p(l3wVar, function17, null, z8, function18, (Function0) objO2, y3eVar2, wceVar, i114 | (i115 & 7168) | (i115 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 196608;
            y3eVar2 = y3eVar;
            if ((i3 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i3 & 1, z5)) {
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 14);
                        wceVar.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    y3eVar2 = coj.f;
                }
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i10 = i3 & SyslogConstants.LOG_ALERT;
                if (i10 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z113 = z10 | z11;
                if ((57344 & i3) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z113 | z12;
                objO0 = wceVar.o0();
                if (z13) {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                }
                Function1 function19 = (Function1) objO0;
                if (i10 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                }
                Function0 function110 = (Function0) objO1;
                if (i10 == 32) {
                }
                objO2 = wceVar.o0();
                if (z15) {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                }
                int i116 = i3 & 14;
                int i117 = i3 << 3;
                u2j.p(l3wVar, function19, null, z8, function110, (Function0) objO2, y3eVar2, wceVar, i116 | (i117 & 7168) | (i117 & 3670016), 4);
                function4 = function5;
                z6 = z8;
                z7 = z9;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
                function4 = function3;
            }
            y3eVar3 = y3eVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
            }
        }
        i3 |= 384;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (wceVar.i(z4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function3 = function2;
                    if (wceVar.j(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        y3eVar2 = y3eVar;
                        if (wceVar.j(y3eVar2)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i3 & 1, z5)) {
                        if (i11 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        pk5Var = qk5.a;
                        if (i6 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qhv((byte) 14);
                                wceVar.R0(objO3);
                            }
                            function5 = (Function1) objO3;
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            y3eVar2 = coj.f;
                        }
                        if ((i3 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i10 = i3 & SyslogConstants.LOG_ALERT;
                        if (i10 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z114 = z10 | z11;
                        if ((57344 & i3) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z114 | z12;
                        objO0 = wceVar.o0();
                        if (z13) {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                            wceVar.R0(objO0);
                        }
                        Function1 function111 = (Function1) objO0;
                        if (i10 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z14) {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new jrr(function1, (byte) 21);
                            wceVar.R0(objO1);
                        }
                        Function0 function112 = (Function0) objO1;
                        if (i10 == 32) {
                        }
                        objO2 = wceVar.o0();
                        if (z15) {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        } else {
                            objO2 = new jrr(function1, (byte) 22);
                            wceVar.R0(objO2);
                        }
                        int i118 = i3 & 14;
                        int i119 = i3 << 3;
                        u2j.p(l3wVar, function111, null, z8, function112, (Function0) objO2, y3eVar2, wceVar, i118 | (i119 & 7168) | (i119 & 3670016), 4);
                        function4 = function5;
                        z6 = z8;
                        z7 = z9;
                    } else {
                        wceVar.w0();
                        z6 = z3;
                        z7 = z4;
                        function4 = function3;
                    }
                    y3eVar3 = y3eVar2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                    }
                }
                i3 |= 196608;
                y3eVar2 = y3eVar;
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z115 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z115 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function113 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function114 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i1110 = i3 & 14;
                    int i1111 = i3 << 3;
                    u2j.p(l3wVar, function113, null, z8, function114, (Function0) objO2, y3eVar2, wceVar, i1110 | (i1111 & 7168) | (i1111 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 24576;
            function3 = function2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z116 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z116 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function115 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function116 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i1112 = i3 & 14;
                    int i1113 = i3 << 3;
                    u2j.p(l3wVar, function115, null, z8, function116, (Function0) objO2, y3eVar2, wceVar, i1112 | (i1113 & 7168) | (i1113 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 196608;
            y3eVar2 = y3eVar;
            if ((i3 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i3 & 1, z5)) {
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 14);
                        wceVar.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    y3eVar2 = coj.f;
                }
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i10 = i3 & SyslogConstants.LOG_ALERT;
                if (i10 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z117 = z10 | z11;
                if ((57344 & i3) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z117 | z12;
                objO0 = wceVar.o0();
                if (z13) {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                }
                Function1 function117 = (Function1) objO0;
                if (i10 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                }
                Function0 function118 = (Function0) objO1;
                if (i10 == 32) {
                }
                objO2 = wceVar.o0();
                if (z15) {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                }
                int i1114 = i3 & 14;
                int i1115 = i3 << 3;
                u2j.p(l3wVar, function117, null, z8, function118, (Function0) objO2, y3eVar2, wceVar, i1114 | (i1115 & 7168) | (i1115 & 3670016), 4);
                function4 = function5;
                z6 = z8;
                z7 = z9;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
                function4 = function3;
            }
            y3eVar3 = y3eVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
            }
        }
        i3 |= 3072;
        z4 = z2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function3 = function2;
                if (wceVar.j(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i3 & 1, z5)) {
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 14);
                            wceVar.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        y3eVar2 = coj.f;
                    }
                    if ((i3 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = i3 & SyslogConstants.LOG_ALERT;
                    if (i10 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z118 = z10 | z11;
                    if ((57344 & i3) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z118 | z12;
                    objO0 = wceVar.o0();
                    if (z13) {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    Function1 function119 = (Function1) objO0;
                    if (i10 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z14) {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new jrr(function1, (byte) 21);
                        wceVar.R0(objO1);
                    }
                    Function0 function1110 = (Function0) objO1;
                    if (i10 == 32) {
                    }
                    objO2 = wceVar.o0();
                    if (z15) {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new jrr(function1, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    int i1116 = i3 & 14;
                    int i1117 = i3 << 3;
                    u2j.p(l3wVar, function119, null, z8, function1110, (Function0) objO2, y3eVar2, wceVar, i1116 | (i1117 & 7168) | (i1117 & 3670016), 4);
                    function4 = function5;
                    z6 = z8;
                    z7 = z9;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                    function4 = function3;
                }
                y3eVar3 = y3eVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
                }
            }
            i3 |= 196608;
            y3eVar2 = y3eVar;
            if ((i3 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i3 & 1, z5)) {
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 14);
                        wceVar.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    y3eVar2 = coj.f;
                }
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i10 = i3 & SyslogConstants.LOG_ALERT;
                if (i10 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z119 = z10 | z11;
                if ((57344 & i3) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z119 | z12;
                objO0 = wceVar.o0();
                if (z13) {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                }
                Function1 function1111 = (Function1) objO0;
                if (i10 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                }
                Function0 function1112 = (Function0) objO1;
                if (i10 == 32) {
                }
                objO2 = wceVar.o0();
                if (z15) {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                }
                int i1118 = i3 & 14;
                int i1119 = i3 << 3;
                u2j.p(l3wVar, function1111, null, z8, function1112, (Function0) objO2, y3eVar2, wceVar, i1118 | (i1119 & 7168) | (i1119 & 3670016), 4);
                function4 = function5;
                z6 = z8;
                z7 = z9;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
                function4 = function3;
            }
            y3eVar3 = y3eVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
            }
        }
        i3 |= 24576;
        function3 = function2;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar.j(y3eVar2)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i9;
            }
            if ((i3 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i3 & 1, z5)) {
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 14);
                        wceVar.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    y3eVar2 = coj.f;
                }
                if ((i3 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i10 = i3 & SyslogConstants.LOG_ALERT;
                if (i10 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1110 = z10 | z11;
                if ((57344 & i3) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1110 | z12;
                objO0 = wceVar.o0();
                if (z13) {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                    wceVar.R0(objO0);
                }
                Function1 function1113 = (Function1) objO0;
                if (i10 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new jrr(function1, (byte) 21);
                    wceVar.R0(objO1);
                }
                Function0 function1114 = (Function0) objO1;
                if (i10 == 32) {
                }
                objO2 = wceVar.o0();
                if (z15) {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new jrr(function1, (byte) 22);
                    wceVar.R0(objO2);
                }
                int i11110 = i3 & 14;
                int i11111 = i3 << 3;
                u2j.p(l3wVar, function1113, null, z8, function1114, (Function0) objO2, y3eVar2, wceVar, i11110 | (i11111 & 7168) | (i11111 & 3670016), 4);
                function4 = function5;
                z6 = z8;
                z7 = z9;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
                function4 = function3;
            }
            y3eVar3 = y3eVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
            }
        }
        i3 |= 196608;
        y3eVar2 = y3eVar;
        if ((i3 & 74899) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i3 & 1, z5)) {
            if (i11 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z9 = true;
            } else {
                z9 = z4;
            }
            pk5Var = qk5.a;
            if (i6 != 0) {
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new qhv((byte) 14);
                    wceVar.R0(objO3);
                }
                function5 = (Function1) objO3;
            } else {
                function5 = function3;
            }
            if (i8 != 0) {
                y3eVar2 = coj.f;
            }
            if ((i3 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i10 = i3 & SyslogConstants.LOG_ALERT;
            if (i10 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1111 = z10 | z11;
            if ((57344 & i3) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z1111 | z12;
            objO0 = wceVar.o0();
            if (z13) {
                objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                wceVar.R0(objO0);
            } else {
                objO0 = new e43(z9, (Object) function1, (Object) function5, (byte) 7);
                wceVar.R0(objO0);
            }
            Function1 function1115 = (Function1) objO0;
            if (i10 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objO1 = wceVar.o0();
            if (z14) {
                objO1 = new jrr(function1, (byte) 21);
                wceVar.R0(objO1);
            } else {
                objO1 = new jrr(function1, (byte) 21);
                wceVar.R0(objO1);
            }
            Function0 function1116 = (Function0) objO1;
            if (i10 == 32) {
            }
            objO2 = wceVar.o0();
            if (z15) {
                objO2 = new jrr(function1, (byte) 22);
                wceVar.R0(objO2);
            } else {
                objO2 = new jrr(function1, (byte) 22);
                wceVar.R0(objO2);
            }
            int i11112 = i3 & 14;
            int i11113 = i3 << 3;
            u2j.p(l3wVar, function1115, null, z8, function1116, (Function0) objO2, y3eVar2, wceVar, i11112 | (i11113 & 7168) | (i11113 & 3670016), 4);
            function4 = function5;
            z6 = z8;
            z7 = z9;
        } else {
            wceVar.w0();
            z6 = z3;
            z7 = z4;
            function4 = function3;
        }
        y3eVar3 = y3eVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dc3(l3wVar, function1, z6, z7, function4, y3eVar3, i, i2);
        }
    }

    public static final void t(cpy cpyVar, Function0 function0, o7l o7lVar, boolean z, boolean z2, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        boolean z3;
        bx8 bx8Var;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-920646713);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z2) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7l o7lVarI = hzg.i(o7lVar, pwt.b(40.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), !z2, null, null, function1, 14);
            zfx.b.getClass();
            o7l o7lVarI0 = ut3.I0(o7lVarC, y29.D, 6.0f, y29.C, 6.0f);
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            if (z2) {
                wceVar.F0(1007700022);
                bx9 bx9Var = biw.a;
                z3 = true;
                jy9.G.F(phw.g(phw.r(l7l.b, 71.0f), 8.0f), 0.0f, false, wceVar, 6, 6);
                wceVar.w(false);
            } else {
                z3 = true;
                wceVar.F0(1007896810);
                vlf.u.J(cpyVar, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 1006);
                wceVar = wceVar;
                wceVar.w(false);
            }
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.A;
            } else {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                bx8Var = bx8.x;
            }
            wce wceVar2 = wceVar;
            ofj.p.o(bx8Var, null, null, m8g.ExtraSmall, null, wceVar2, 3120, 20);
            wceVar = wceVar2;
            wceVar.w(z3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(cpyVar, function0, o7lVar, z, z2, i);
        }
    }

    public static final void u(List list, int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-252248015);
        int i3 = (wceVar.h(list) ? 4 : 2) | i2 | (wceVar.f(i) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarQ = szr.Q(phw.e(l7l.b, 1.0f), szr.L(wceVar), true, false);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-953481535);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                qux quxVar = (qux) obj;
                if (i4 > 0) {
                    wceVar.F0(654172124);
                    f(wceVar, 0);
                } else {
                    wceVar.F0(-1195486219);
                }
                wceVar.w(false);
                g(quxVar, wceVar, 0);
                i4 = i5;
            }
            wceVar.w(false);
            if (i > 0) {
                wceVar.F0(507025924);
                f(wceVar, 0);
                vlf vlfVar = vlf.u;
                apy apyVarF = dpy.f(uq50.V(R.plurals.surface_type_summary_others, i, new Object[]{Integer.valueOf(i)}, wceVar));
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVarF, null, null, o29.d, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                wceVar.w(false);
            } else {
                wceVar.F0(507380533);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dic(i, i2, list);
        }
    }

    public static final void v(rux ruxVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        kux kuxVar;
        tfg tfgVar = ruxVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1625174743);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ruxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            List list = tfgVar.b;
            if (list.isEmpty()) {
                kuxVar = null;
            } else {
                List listB0 = CollectionsKt.B0(tfgVar, new lsw(b));
                if (listB0.size() > 3) {
                    listB0 = CollectionsKt.F0(2, listB0);
                }
                kuxVar = new kux(list.size() - listB0.size(), listB0);
            }
            if (kuxVar == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jr(ruxVar, i);
                    return;
                }
                return;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (ruxVar.b) {
                wceVar.F0(-203587254);
                b3j.h(tfgVar, null, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-203501725);
                wceVar.w(false);
            }
            u(kuxVar.a, kuxVar.b, wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new lux(ruxVar, o7lVar, i, b2);
        }
    }

    public static bfn w(int i, int i2) {
        Rect rect = new Rect(0, 0, i, i2);
        List listJ = iz4.j(new u74(i * i2), new u74(((i + 1) >> 1) * i2));
        listJ.getClass();
        if (listJ.isEmpty()) {
            k530.f("Check failed.");
            return null;
        }
        Yuv yuv = Yuv.INSTANCE;
        Iterator it = listJ.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((u74) it.next()).a;
        }
        ByteBuffer[] byteBufferArrF = cm60.F(yuv.allocNativeBuffer(i3), listJ);
        return new bfn(new xeq(i, byteBufferArrF[0]), new xeq(i, byteBufferArrF[1]), rect, new vke(byteBufferArrF[2], (byte) 15));
    }

    public static final v2y x(hax haxVar, xxg xxgVar, Function0 function0, Function0 function1) {
        haxVar.getClass();
        return myh.b(new sxs(function0, haxVar, xxgVar, function1, (byte) 8));
    }

    public static void y(String str) {
        Trace.beginSection(str);
    }

    public static final boolean z(CoroutineWorker coroutineWorker, Throwable th) {
        th.getClass();
        if (th instanceof ExecuteNetworkCall$ResponseFailureException) {
            if (((ExecuteNetworkCall$ResponseFailureException) th).b < 500) {
                return false;
            }
        } else if (!(th instanceof NetworkDisconnectedException) && !(th instanceof IOException)) {
            return false;
        }
        return coroutineWorker.getRunAttemptCount() < 4;
    }
}
